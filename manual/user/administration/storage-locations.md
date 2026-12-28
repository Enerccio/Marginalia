---
label: Storage locations
order: 84
---

# Storage locations

Marginalia keeps the files of its users in its [data folder](index.md#the-data-folder). Big files, above all videos, may be
better on another disk. A **storage location** is a folder outside the data folder that you open to chosen users.
[Extensions](extensions.md) that work with big files offer the locations a user may use; the files appear in the user's
[Resources](../resources.md) as *External file*.

## Adding a location

1. Open the **Storage locations** tab of the admin page and click **Add storage location**.
2. Enter a **Name**, which the users see, and the **Folder on the server**, its full path. The folder must exist.
3. Choose the **Use of the files**. It can't be changed later.

    | | |
    |---|---|
    | **Managed** | Files that users upload are written here, in a folder for each user. A user can use only their own files. The [Resource Files](resource-files.md) tab finds and deletes those that nothing uses any more. |
    | **Linked** | The folder already has files, for example a video collection. Users can browse and use them. Marginalia only reads them: it never writes, moves or deletes anything here. |

4. Choose the **Users who may use it**. This holds for administrators too: add yourself if you want to use the location.
5. **Test** checks that the folder is there and can be read, and for a managed one that Marginalia can write into it. **Save**
   makes the same checks.

![Adding a storage location](../../images/admin-storage-locations.png)

!!!warning
Every user of a linked location can see and use **all files in the folder and its subfolders**, except hidden ones (their name
starts with a dot). Links that lead out of the folder are not followed.
!!!

The folder can't be the data folder of Marginalia, lie in it or contain it. A managed folder must not overlap the folder of
another location, and no two installations can share one.

## With Docker

The container sees only the folders you mount into it. Add each as a volume in `docker-compose.yml`, `:ro` (read only) for a
linked one:

```yaml
    volumes:
      - ./data:/var/marginalia/.marginalia
      - /mnt/disk2/marginalia-videos:/media/managed
      - /mnt/disk2/film-archive:/media/archive:ro
```

Restart the container and enter the path **in the container** as the folder: `/media/managed`, `/media/archive`.

A managed folder must be writable for the user `jetty` of the container. Marginalia doesn't change the owner of these
folders; do it once:

```sh
docker compose exec -u root marginalia chown jetty:jetty /media/managed
```

## When the disk is not there

The files of a location that is not mounted are **unavailable**, not lost: books and resources keep pointing to them, and they
work again once the disk is back. *Resource Files* skips the location in the meantime.

Marginalia puts a small file named `.storage-location` into a managed folder. When it is missing, the disk is taken for not
mounted and nothing is written, so uploads never land in an empty mount point. Leave the file where it is, and move it along when
you move the folder.

## Changing and removing a location

- **Moving the folder**: move it with everything in it, then edit the location and enter the new folder. The files are found there.
- **Taking a user off the list**: the files they use from the location become unavailable to them, and to the readers of their
  published books, until you add them again.
- **Removing a location** deletes no file. The message says how many of its files are in use; they become unavailable. Add a
  location with the same folder and the same use of the files to get them back.

## Backups

External files are in no backup Marginalia makes: neither in a [book backup](../books/backups.md#external-files) nor in a
[database backup](database-backups.md). Back the folders up yourself.
