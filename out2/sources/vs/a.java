package vs;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final int a(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "575050717")) {
            return ((Integer) iSurgeon.surgeon$dispatch("575050717", new Object[]{this, activity})).intValue();
        }
        Intent intent = new Intent("com.android.launcher.action.INSTALL_SHORTCUT");
        try {
            Class<?> cls = Class.forName("com.huawei.hsm.permission.PermissionManager");
            Object objInvoke = cls.getDeclaredMethod("canSendBroadcast", Context.class, Intent.class).invoke(cls, activity, intent);
            if (objInvoke != null) {
                return ((Boolean) objInvoke).booleanValue() ? 0 : -1;
            }
        } catch (Exception e) {
            l.b("ShortcutPermissionCheck", e.getMessage(), e, new Object[0]);
        }
        return 2;
    }

    public final int b(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "270889425")) {
            return ((Integer) iSurgeon.surgeon$dispatch("270889425", new Object[]{this, activity})).intValue();
        }
        try {
            Object systemService = activity.getSystemService("appops");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.AppOpsManager");
            }
            Context applicationContext = activity.getApplicationContext();
            i.e(applicationContext, "context.applicationContext");
            String packageName = applicationContext.getPackageName();
            int i = activity.getApplicationInfo().uid;
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            Object objInvoke = cls.getDeclaredMethod("checkOpNoThrow", cls2, cls2, String.class).invoke((AppOpsManager) systemService, Integer.valueOf(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_INVALID_HANDLE_TOKEN_IS_INVALID_GET_TOKEN_OTHER_EXCEPTION), Integer.valueOf(i), packageName);
            if (objInvoke != null) {
                String string = objInvoke.toString();
                int iHashCode = string.hashCode();
                if (iHashCode != 48) {
                    if (iHashCode != 49) {
                        if (iHashCode == 53 && string.equals("5")) {
                            return 1;
                        }
                    } else if (string.equals("1")) {
                        return -1;
                    }
                } else if (string.equals("0")) {
                    return 0;
                }
            }
            return 2;
        } catch (Exception e) {
            l.b("ShortcutPermissionCheck", e.getMessage(), e, new Object[0]);
            return 2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:48:? A[SYNTHETIC] */
    public final int c(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1486656447")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1486656447", new Object[]{this, activity})).intValue();
        }
        ContentResolver contentResolver = activity.getContentResolver();
        if (contentResolver != null) {
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = contentResolver.query(Uri.parse("content://settings/secure/launcher_shortcut_permission_settings"), null, null, null, null);
                    if (cursorQuery != null) {
                        Context applicationContext = activity.getApplicationContext();
                        i.e(applicationContext, "context.applicationContext");
                        String packageName = applicationContext.getPackageName();
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                            if (!TextUtils.isEmpty(string)) {
                                i.e(string, "value");
                                if (w.u(string, packageName + ", 1", false)) {
                                    cursorQuery.close();
                                    return 0;
                                }
                                if (w.u(string, packageName + ", 0", false)) {
                                    cursorQuery.close();
                                    return -1;
                                }
                            }
                        }
                        cursorQuery.close();
                        return 2;
                    }
                } catch (Exception e) {
                    l.b("ShortcutPermissionCheck", e.getMessage(), e, new Object[0]);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    throw th;
                }
                cursorQuery.close();
                throw th;
            }
            if (cursorQuery != null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
        return 2;
    }

    public final int d(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-765216947")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-765216947", new Object[]{this, activity})).intValue();
        }
        ContentResolver contentResolver = activity.getContentResolver();
        if (contentResolver != null) {
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = contentResolver.query(Uri.parse("content://com.bbk.launcher2.settings/favorites"), null, null, null, null);
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("title"));
                            if (!TextUtils.isEmpty(string) && i.a(string, e(activity))) {
                                cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("shortcutPermission"));
                            }
                        }
                        cursorQuery.close();
                        return 2;
                    }
                } catch (Exception e) {
                    l.b("ShortcutPermissionCheck", e.getMessage(), e, new Object[0]);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                cursorQuery.close();
                throw th;
            }
        }
        return 2;
    }

    public final String e(Activity activity) {
        ApplicationInfo applicationInfo;
        CharSequence charSequenceLoadLabel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1087094891")) {
            return (String) iSurgeon.surgeon$dispatch("1087094891", new Object[]{this, activity});
        }
        try {
            PackageManager packageManager = activity.getPackageManager();
            Context applicationContext = activity.getApplicationContext();
            i.e(applicationContext, "context.applicationContext");
            PackageInfo packageInfo = packageManager.getPackageInfo(applicationContext.getPackageName(), 0);
            if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || (charSequenceLoadLabel = applicationInfo.loadLabel(packageManager)) == null) {
                return null;
            }
            return charSequenceLoadLabel.toString();
        } catch (Exception e) {
            l.b("ShortcutPermissionCheck", e.getMessage(), e, new Object[0]);
            return InitSecurityBridge.BLANK_STRING;
        }
    }
}
