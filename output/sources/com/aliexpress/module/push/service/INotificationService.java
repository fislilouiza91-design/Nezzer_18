package com.aliexpress.module.push.service;

import android.app.Activity;
import android.content.Context;
import com.aliexpress.module.push.service.subscribe.NotificationStatusCallback;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJk\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u0019\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0019\u0010\u001bJ#\u0010\u001c\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u001c\u0010\u001bJ#\u0010\u001d\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/aliexpress/module/push/service/INotificationService;", "Lcom/alibaba/droid/ripper/c;", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "title", "description", "button", "imageUrl", "", "forceOpen", "Lkotlin/l;", "showNotificationCloseGuide", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "bizCode", "Lcom/aliexpress/module/push/service/subscribe/NotificationStatusCallback;", "callback", "showNotificationEnableGuide", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/aliexpress/module/push/service/subscribe/NotificationStatusCallback;)V", "Landroid/content/Context;", "context", "isSystemPushEnabled", "(Landroid/content/Context;)Z", "gotoPermissionSetting", "(Landroid/app/Activity;)V", "(Landroid/app/Activity;Lcom/aliexpress/module/push/service/subscribe/NotificationStatusCallback;)V", "gotoSystemPushSettingPage", "gotoPushPermissionAlert", "updatePushPermissionStatus", "(Landroid/content/Context;)V", "module-push-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class INotificationService extends com.alibaba.droid.ripper.c {
    public static /* synthetic */ void showNotificationEnableGuide$default(INotificationService iNotificationService, Activity activity, String str, String str2, String str3, String str4, String str5, Boolean bool, NotificationStatusCallback notificationStatusCallback, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showNotificationEnableGuide");
        }
        if ((i12 & 2) != 0) {
            str = "";
        }
        if ((i12 & 4) != 0) {
            str2 = "";
        }
        if ((i12 & 8) != 0) {
            str3 = "";
        }
        if ((i12 & 16) != 0) {
            str4 = "";
        }
        if ((i12 & 32) != 0) {
            str5 = "";
        }
        if ((i12 & 64) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i12 & 128) != 0) {
            notificationStatusCallback = null;
        }
        iNotificationService.showNotificationEnableGuide(activity, str, str2, str3, str4, str5, bool, notificationStatusCallback);
    }

    public abstract void gotoPermissionSetting(@NotNull Activity activity);

    public abstract void gotoPermissionSetting(@Nullable Activity activity, @Nullable NotificationStatusCallback callback);

    public abstract void gotoPushPermissionAlert(@Nullable Activity activity, @Nullable NotificationStatusCallback callback);

    public abstract void gotoSystemPushSettingPage(@Nullable Activity context, @Nullable NotificationStatusCallback callback);

    public abstract boolean isSystemPushEnabled(@NotNull Context context);

    public abstract void showNotificationCloseGuide(@NotNull Activity activity, @Nullable String title, @Nullable String description, @Nullable String button, @Nullable String imageUrl, boolean forceOpen);

    public abstract void showNotificationEnableGuide(@NotNull Activity activity, @Nullable String bizCode, @Nullable String title, @Nullable String description, @Nullable String button, @Nullable String imageUrl, @Nullable Boolean forceOpen, @Nullable NotificationStatusCallback callback);

    public abstract void updatePushPermissionStatus(@NotNull Context context);
}
