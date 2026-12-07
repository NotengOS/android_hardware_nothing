package com.nothing.ext;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.UserHandle;
import com.android.internal.app.ResolverActivity;
import com.android.internal.app.ResolverListController;
import com.nothing.DualAppsManager;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface INtDualAppsManager {
    public static final INtDualAppsManager DEFAULT = new INtDualAppsManager() { // from class: com.nothing.ext.INtDualAppsManager.1
    };

    default void onInit() {
    }

    default boolean isDualAppsUserId(int userId) {
        return false;
    }

    default int getDualAppsUserId() {
        return -10000;
    }

    default int getOwnerOrCloneUserId(int userId) {
        return userId;
    }

    default String getActionDualSpaceCreated() {
        return "";
    }

    default boolean isDualSpaceExists() {
        return false;
    }

    default boolean isDualSpaceInitialized() {
        return false;
    }

    default void prepareDualSpace(DualAppsManager.DualSpaceCreationCallback callback) {
        if (callback != null) {
            callback.onFailure(1);
        }
    }

    default void clearDualSpace(DualAppsManager.DualSpaceDeletionCallback callback) {
        if (callback != null) {
            callback.onFailure();
        }
    }

    default int installApp(String packageName, int uid) {
        return 0;
    }

    default void uninstallApp(String packageName, int uid, DualAppsManager.DualAppDeletionCallback callback) {
        if (callback != null) {
            callback.onAppDeleted(packageName, -1);
        }
    }

    default List<ResolveInfo> queryRecommendedAppList(Intent intent, int flags) {
        return Collections.emptyList();
    }

    default List<ResolveInfo> queryAvailableAppList(Intent intent, int flags) {
        return Collections.emptyList();
    }

    default List<String> queryAllowPackages() {
        return Collections.emptyList();
    }

    default List<String> queryHiddenPackages() {
        return Collections.emptyList();
    }

    default void shouldTintBadgeBg(Context context, Drawable drawable, int userId) {
    }

    default boolean shouldTintBadgeForNoBackground(Context context, Drawable drawable, int userId) {
        return false;
    }

    default CharSequence getUserBadgedLabel(CharSequence label, int userId) {
        return null;
    }

    default CharSequence getUserBadgedLabel(CharSequence label, ApplicationInfo appInfo) {
        return null;
    }

    default boolean skipLoadBadgedIcon(Context context, ApplicationInfo appInfo) {
        return false;
    }

    default boolean isDualCallToOwner(int callingUserId, int targetUserId) {
        return false;
    }

    default boolean isAuthorityRedirectedForDualAppsProfile(String[] authorities, int userId) {
        return false;
    }

    default boolean isAuthorityRedirectedForDualAppsProfile(String authority, String[] authorities, int userId) {
        return false;
    }

    default List<ResolverActivity.ResolvedComponentInfo> overrideResolversForIntent(ResolverListController controller, boolean shouldGetResolvedFilter, boolean shouldGetActivityMetadata, boolean shouldGetOnlyDefaultActivities, List<Intent> intents, String callingPackage, int userId) {
        return null;
    }

    default void checkFromChooser(Activity target, Intent intent, int userId) {
    }

    default boolean shouldShowAlwaysButton(ResolveInfo resolveInfo, String launchPackage, Intent intent, UserHandle cloneUser) {
        return false;
    }

    default boolean skipFixUris(Uri uri, int contentUserHint, int targetUserId) {
        return false;
    }
}
