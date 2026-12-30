package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.llm.commons.domain.components.ModelReplacement;
import com.github.enerccio.llm.commons.domain.model.ExtendableEntity;
import com.github.enerccio.llm.commons.domain.service.SettingService;
import com.github.enerccio.llm.commons.domain.traits.CommonTx;
import com.github.enerccio.marginalia.domain.model.impl.Folder;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.domain.service.AgentRunService;
import com.github.enerccio.marginalia.domain.service.FolderService;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.marginalia.domain.service.ModelReferenceService;
import com.github.enerccio.marginalia.extensions.InheritedSettingValues;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

/** The implementation of {@link com.github.enerccio.marginalia.domain.service.ModelReferenceService}. */
public class ModelReferenceServiceImpl implements ModelReferenceService {

    @Autowired
    private SettingService settingService;

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private FolderService folderService;

    @Autowired
    private AgentRunService agentRunService;

    @Override
    @CommonTx
    public int replace(ModelReplacement replacement, Places places) throws Exception {
        UserSetting settings = replacement.once("userSetting", () -> settingService.getOrCreate(UserSetting.class));
        int count = replaceIn(settings, replacement, places);
        if (count > 0) {
            settingService.save(settings);
        }
        for (Manuscript book : books(replacement)) {
            int replaced = replaceIn(book, replacement, places);
            if (replaced > 0) {
                saveBook(book);
                count += replaced;
            }
        }
        List<Folder> folders = replacement.once("folders", folderService::findAllForUser);
        for (Folder folder : folders) {
            int replaced = replaceIn(folder, replacement, places);
            if (replaced > 0) {
                folderService.saveWithoutModification(folder);
                count += replaced;
            }
        }
        return count;
    }

    private static int replaceIn(ExtendableEntity entity, ModelReplacement replacement, Places places) {
        JsonObject attributes = entity.getAttributes();
        if (attributes == null) {
            return 0;
        }
        int count = 0;
        for (String key : places.keys()) {
            count += replacement.replaceIn(attributes.get(key), places.fields());
        }
        for (String key : places.inherited()) {
            if (replacement.matches(InheritedSettingValues.get(entity, key))) {
                InheritedSettingValues.set(entity, key, replacement.getTo().getUuid());
                count++;
            }
        }
        return count;
    }

    @Override
    @CommonTx
    public List<Manuscript> books(ModelReplacement replacement) throws Exception {
        return replacement.once("books", () -> {
            List<Manuscript> books = new ArrayList<>(manuscriptService.findAllRegularForUser());
            books.addAll(manuscriptService.findAllAgenticForUser());
            return books;
        });
    }

    @Override
    @CommonTx
    public void saveBook(Manuscript book) throws Exception {
        agentRunService.checkNotLocked(book);
        manuscriptService.saveWithoutModification(book);
    }
}
