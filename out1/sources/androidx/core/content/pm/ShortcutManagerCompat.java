package androidx.core.content.pm;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import com.aliexpress.android.aeflash.monitor.ui.b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import m1.k0;
import m1.l0;
import m1.s0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ShortcutManagerCompat {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface ShortcutMatchFlags {
    }

    public static boolean a(@NonNull ContextWrapper contextWrapper) {
        if (Build.VERSION.SDK_INT >= 26) {
            return l0.a(contextWrapper.getSystemService(k0.a())).isRequestPinShortcutSupported();
        }
        if (ContextCompat.a(contextWrapper, "com.android.launcher.permission.INSTALL_SHORTCUT") == 0) {
            Iterator<ResolveInfo> it = contextWrapper.getPackageManager().queryBroadcastReceivers(new Intent("com.android.launcher.action.INSTALL_SHORTCUT"), 0).iterator();
            while (it.hasNext()) {
                String str = it.next().activityInfo.permission;
                if (TextUtils.isEmpty(str) || "com.android.launcher.permission.INSTALL_SHORTCUT".equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void b(@NonNull Activity activity, @NonNull ShortcutInfoCompat shortcutInfoCompat, @Nullable IntentSender intentSender) {
        if (Build.VERSION.SDK_INT >= 26) {
            l0.a(b.b(activity, k0.a())).requestPinShortcut(shortcutInfoCompat.c(), intentSender);
            return;
        }
        if (a(activity)) {
            Intent intent = new Intent("com.android.launcher.action.INSTALL_SHORTCUT");
            shortcutInfoCompat.a(intent);
            if (intentSender == null) {
                activity.sendBroadcast(intent);
            } else {
                activity.sendOrderedBroadcast(intent, null, new s0(intentSender), null, -1, null, null);
            }
        }
    }
}
