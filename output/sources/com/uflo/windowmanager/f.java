package com.uflo.windowmanager;

import android.app.AppOpsManager;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.provider.Settings;
import android.view.View;
import android.view.WindowManager;
import eu0.i;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f50322a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f50323b = 2038;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f50324c;

    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX WARN: Code duplicated, block: B:17:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX WARN: Code duplicated, block: B:22:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:52:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:69:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static d a(View view, WindowManager.LayoutParams layoutParams, String str) {
        Context context;
        int i12;
        int i13;
        c();
        boolean z12 = f50322a;
        if (view == null || layoutParams == null) {
            return new d(2, str.concat(", status param invalid"));
        }
        boolean zB = false;
        if ("Xiaomi".equals(Build.MANUFACTURER) && Build.VERSION.SDK_INT == 24) {
            try {
                Class.forName("android.widget.Toast$TN").getDeclaredMethod("handleShow", new Class[0]);
                if (Build.VERSION.SDK_INT < 25) {
                    sf.a.a("push_flow_headsUp", "canUseToast & isCanUseToastInNormalMode");
                    layoutParams.type = 2005;
                } else if (z12) {
                    context = view.getContext();
                    i12 = Build.VERSION.SDK_INT;
                    if (i12 <= 24) {
                        if (!"Xiaomi".equals(Build.MANUFACTURER)) {
                            zB = true;
                        } else if (i12 == 24) {
                            Class.forName("android.widget.Toast$TN").getDeclaredMethod("handleShow", new Class[0]);
                            zB = true;
                        } else if (i12 != 23) {
                            zB = true;
                        } else {
                            zB = true;
                        }
                    } else if (!AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO.equalsIgnoreCase(Build.MANUFACTURER)) {
                        if (Build.VERSION.SDK_INT >= 23) {
                            zB = Settings.canDrawOverlays(context);
                        } else {
                            zB = b(context);
                        }
                    } else if (Build.VERSION.SDK_INT >= 23) {
                        zB = Settings.canDrawOverlays(context);
                    } else {
                        zB = b(context);
                    }
                    if (!zB) {
                        f50323b = layoutParams.type;
                        layoutParams.type = 2037;
                        sf.a.a("push_flow_headsUp", "set layoutParams.type = 2037");
                    }
                }
            } catch (Exception e12) {
                i.a("WindowManagerCompat_isCanUseToast", e12);
            }
        } else if (Build.VERSION.SDK_INT < 25) {
            sf.a.a("push_flow_headsUp", "canUseToast & isCanUseToastInNormalMode");
            layoutParams.type = 2005;
        } else if (z12) {
            context = view.getContext();
            i12 = Build.VERSION.SDK_INT;
            if (i12 <= 24) {
                if (!"Xiaomi".equals(Build.MANUFACTURER)) {
                    zB = true;
                } else if (i12 == 24) {
                    try {
                        Class.forName("android.widget.Toast$TN").getDeclaredMethod("handleShow", new Class[0]);
                        zB = true;
                    } catch (Exception e13) {
                        i.a("WindowManagerCompat_canDrawOverlays", e13);
                        zB = b(context);
                    }
                } else if (i12 != 23 && ys1.a.a("MIUI") && "V9".equals(ys1.a.f74875b)) {
                    zB = b(context);
                } else {
                    zB = true;
                }
            } else if (!AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO.equalsIgnoreCase(Build.MANUFACTURER) && (i12 == 25 || i12 == 27)) {
                try {
                    Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.vivo.permissionmanager.provider.permission/float_window_apps"), null, "pkgname=?", new String[]{context.getPackageName()}, null);
                    if (cursorQuery == null || !cursorQuery.moveToNext()) {
                        i13 = -1;
                    } else {
                        i13 = cursorQuery.getInt(cursorQuery.getColumnIndex("currentmode"));
                        cursorQuery.close();
                    }
                    if (i13 == 0) {
                        zB = true;
                    }
                } catch (Exception e14) {
                    i.a("WindowManagerCompat_canDrawOverlays", e14);
                    if (Build.VERSION.SDK_INT >= 23) {
                        zB = Settings.canDrawOverlays(context);
                    } else {
                        zB = b(context);
                    }
                }
            } else if (Build.VERSION.SDK_INT >= 23) {
                zB = Settings.canDrawOverlays(context);
            } else {
                zB = b(context);
            }
            if (!zB && Build.VERSION.SDK_INT >= 26) {
                try {
                    f50323b = layoutParams.type;
                    layoutParams.type = 2037;
                    sf.a.a("push_flow_headsUp", "set layoutParams.type = 2037");
                } catch (Exception e15) {
                    rg.a.a(str.concat(", WindowManagerCompat.addView 2037"), e15);
                }
            }
        }
        sf.a.a("push_flow_headsUp", "mWinManagerMode.addView, mWinManagerMode = " + f50324c.getClass().toString());
        return f50324c.a(view, layoutParams, str);
    }

    public static boolean b(Context context) {
        Object objInvoke;
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        try {
            int callingUid = Binder.getCallingUid();
            String packageName = context.getPackageName();
            Class<?> cls = appOpsManager.getClass();
            try {
                Class<?> cls2 = Integer.TYPE;
                objInvoke = cls.getDeclaredMethod("checkOp", cls2, cls2, String.class).invoke(appOpsManager, 24, Integer.valueOf(callingUid), packageName);
            } catch (Exception e12) {
                i.a("WindowManagerCompat_invokeMethod", e12);
                e12.printStackTrace();
                objInvoke = -1;
            }
            return ((Integer) objInvoke).intValue() == 0;
        } catch (Exception e13) {
            i.a("WindowManagerCompat_checkOp", e13);
            return false;
        }
    }

    public static void c() {
        if (f50324c != null) {
            return;
        }
        int i12 = Build.VERSION.SDK_INT;
        char c12 = 0;
        if (i12 < 25) {
            String str = Build.MANUFACTURER;
            if ("HUAWEI".equals(str) && i12 == 24) {
                c12 = 1;
            } else if ("Oppo".equalsIgnoreCase(str) || AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO.equalsIgnoreCase(str) || "Meizu".equals(str)) {
                c12 = 3;
            } else if (ys1.a.a("MIUI") && i12 < 25) {
                if (i12 == 24) {
                    try {
                        Class.forName("android.widget.Toast$TN").getDeclaredMethod("handleShow", new Class[0]);
                    } catch (Exception e12) {
                        i.a("WindowManagerCompat_init", e12);
                    }
                }
                c12 = 1;
            }
        }
        if (c12 == 1) {
            f50324c = new e();
        } else if (c12 == 3) {
            f50324c = new c();
        } else {
            f50324c = new b();
        }
    }
}
