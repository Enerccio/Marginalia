---
label: External files
order: 62
verified: 04d4c5c88
covers:
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/service/impl/BackupServiceImpl.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/service/impl/BookSharedResources.java
---

# External files

Big files (videos) can stay outside the data folder, in a **storage location** an administrator set up
([user manual](../../user/administration/storage-locations.md)). For a plugin such a file is an ordinary `Resource` with
`isExternal()`: link it to a part, copy it and delete it like any other. The API is the platform's, all in
`com.github.enerccio.llm.commons`: `domain.service.StorageLocationService` (autowired) and `ui.widgets.ResourceStreamHandler`.

## Storing and referencing files

```java
// the locations the current user may use: id, name, mode (MANAGED or LINKED), available
List<UserLocation> locations = storageLocationService.findForUser();

// MANAGED: an upload goes from the stream to the disk, never into memory
Resource clip = storageLocationService.store(locationId, inputStream, "clip.mp4", "video/mp4", ChatMessage.class, part.getId());

// LINKED: browse the folder (null is its top), then reference a file that is there
List<LocationFile> files = storageLocationService.listFiles(locationId, null);
Resource film = storageLocationService.attach(locationId, files.getFirst().path(), ChatMessage.class, part.getId());

// is the folder, or the file of a resource, there now?
storageLocationService.isAvailable(locationId);
storageLocationService.isAvailable(clip);
```

- Call `store` **outside a transaction**: a long copy inside one would hold the only write lock of the database.
- `SecurityException`: the user may not use the location. `IllegalArgumentException`: the wrong mode, or a path that leads out of
  the location (`..`, an absolute path, a link, a hidden file). `IOException`: the location or the file is not available.
- Keep the uuid of the resource, never its path. `ResourceService.getResourceFile(resource)` gives the file; **always ask
  `isFile()`**: it is not there while the disk is not mounted, or when the user lost the right to the location.
- Don't write to the file, a linked one belongs to somebody else. `ResourceService.replace` stores the new content in the data
  folder and leaves the external file alone.
- `getResourceData` reads an external file only up to 256 MB (`MAX_EXTERNAL_BYTES_IN_MEMORY`). Stream it instead.

A managed file is deleted only by the administrator's *Resource Files*, once no resource uses it. Book backups carry the
reference, not the file; see *Resources in backups* in [Services](../services.md#books-and-the-story).

## Playing a video

`ResourceStreamHandler` serves the file of any resource, external or not, straight from the disk and answers HTTP range requests,
so the browser can seek in it:

```java
Element video = new Element("video");
video.setAttribute("controls", true);
video.setAttribute("preload", "metadata");
video.setAttribute("src", new ResourceStreamHandler(clip.getUuid()));
```

- For a file of a **published book** give the uuid of the book too: `new ResourceStreamHandler(uuid, manuscript.getUuid())`. Its
  readers then get the files linked to the parts of the book (`Resource.clazz` is `ChatMessage`), as with `readForReader`.
- The right is checked at every request. Without it, or while the file is unavailable, the answer is `404`.
- Video, audio and pictures play in the page; every other type (HTML, SVG) is sent as a download. `asDownload()` does that for all.
