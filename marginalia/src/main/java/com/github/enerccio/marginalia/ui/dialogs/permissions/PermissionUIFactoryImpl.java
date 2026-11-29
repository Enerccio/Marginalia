package com.github.enerccio.marginalia.ui.dialogs.permissions;

import com.github.enerccio.llm.commons.ui.dialogs.permissions.NotificationsPermissionComponent;
import com.github.enerccio.llm.commons.ui.dialogs.permissions.PermissionUIComponent;
import com.github.enerccio.llm.commons.ui.dialogs.permissions.PermissionUIFactory;

import com.github.enerccio.llm.commons.domain.security.permissions.PermissionType;

public class PermissionUIFactoryImpl implements PermissionUIFactory {

    @Override
    public PermissionUIComponent createComponent(PermissionType permissionType) {
        return switch (permissionType) {
            case HELPER -> new HelperPermissionComponent();
            case AGENTS -> new AgentsPermissionComponent();
            case NOTIFICATIONS -> new NotificationsPermissionComponent();
            case VERSION_HISTORY -> new VersionHistoryPermissionComponent();
            default -> null;
        };
    }
}
