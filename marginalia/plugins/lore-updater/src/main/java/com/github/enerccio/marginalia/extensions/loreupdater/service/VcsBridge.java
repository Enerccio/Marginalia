package com.github.enerccio.marginalia.extensions.loreupdater.service;

import com.github.enerccio.llm.commons.domain.service.OsgiService;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * Keeps the history of an entry in the Lorebook VCS plugin when a version is written into the entry: the text before is kept as a
 * revision, the new text becomes the next one. The plugin is another bundle that can be missing, so it is found among the loaded
 * extensions at every call by the name of its class and called by reflection, with types of the application only; without it the
 * entry is just written.
 */
public class VcsBridge {

    static final String EXTENSION = "com.github.enerccio.marginalia.extensions.lorebookvcs.LorebookVCSExtension";

    private final OsgiService osgiService;

    public VcsBridge(OsgiService osgiService) {
        this.osgiService = osgiService;
    }

    /** Whether the Lorebook VCS keeps the history. */
    public boolean isAvailable() {
        Object vcs = vcs();
        return vcs != null && method(vcs, "addRevision") != null;
    }

    /** Before the entry is written: its text now goes into its history. Nothing without the plugin. */
    public void before(Lorebook lorebook, LorebookEntry entry) throws Exception {
        call("keepCurrentRevision", lorebook, entry);
    }

    /** After the entry was written: the new text becomes the current revision. Nothing without the plugin. */
    public void after(Lorebook lorebook, LorebookEntry entry) throws Exception {
        call("addRevision", lorebook, entry);
    }

    private void call(String name, Lorebook lorebook, LorebookEntry entry) throws Exception {
        Object vcs = vcs();
        Method method = vcs == null ? null : method(vcs, name);
        if (method == null) {
            return;
        }
        try {
            method.invoke(vcs, lorebook, entry);
        } catch (InvocationTargetException e) {
            if (e.getCause() instanceof Exception cause) {
                throw cause;
            }
            throw e;
        }
    }

    private static Method method(Object vcs, String name) {
        try {
            return vcs.getClass().getMethod(name, Lorebook.class, LorebookEntry.class);
        } catch (NoSuchMethodException e) {
            // an older Lorebook VCS
            return null;
        }
    }

    private Object vcs() {
        if (osgiService == null) {
            return null;
        }
        return osgiService.getLoadedExtensions().stream().map(OsgiService.LoadedExtension::extension)
                .filter(extension -> EXTENSION.equals(extension.getClass().getName())).findFirst().orElse(null);
    }
}
