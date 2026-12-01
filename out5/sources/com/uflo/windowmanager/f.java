package com.uflo.windowmanager;

import android.app.AppOpsManager;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import com.ugc.aaf.base.net.error.NetError;
import eu0.i;
import f6.k;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f {
    public static boolean a = true;
    public static int b = 2038;
    public static a c;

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
        int i;
        int i2;
        c();
        boolean z = a;
        if (view == null || layoutParams == null) {
            return new d(2, str.concat(", status param invalid"));
        }
        boolean zB = false;
        if ("Xiaomi".equals(Build.MANUFACTURER) && Build.VERSION.SDK_INT == 24) {
            try {
                Class.forName("android.widget.Toast$TN").getDeclaredMethod("handleShow", new Class[0]);
                if (Build.VERSION.SDK_INT < 25) {
                    sf.a.a("push_flow_headsUp", "canUseToast & isCanUseToastInNormalMode");
                    layoutParams.type = NetError.CODE_SERVER_REFRESHTOKEN;
                } else if (z) {
                    context = view.getContext();
                    i = Build.VERSION.SDK_INT;
                    if (i <= 24) {
                        if (!"Xiaomi".equals(Build.MANUFACTURER)) {
                            zB = true;
                        } else if (i == 24) {
                            Class.forName("android.widget.Toast$TN").getDeclaredMethod("handleShow", new Class[0]);
                            zB = true;
                        } else if (i != 23) {
                            zB = true;
                        } else {
                            zB = true;
                        }
                    } else if (!AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO.equalsIgnoreCase(Build.MANUFACTURER)) {
                        if (Build.VERSION.SDK_INT >= 23) {
                            zB = k.b(context);
                        } else {
                            zB = b(context);
                        }
                    } else if (Build.VERSION.SDK_INT >= 23) {
                        zB = k.b(context);
                    } else {
                        zB = b(context);
                    }
                    if (!zB) {
                        b = layoutParams.type;
                        layoutParams.type = 2037;
                        sf.a.a("push_flow_headsUp", "set layoutParams.type = 2037");
                    }
                }
            } catch (Exception e) {
                i.a("WindowManagerCompat_isCanUseToast", e);
            }
        } else if (Build.VERSION.SDK_INT < 25) {
            sf.a.a("push_flow_headsUp", "canUseToast & isCanUseToastInNormalMode");
            layoutParams.type = NetError.CODE_SERVER_REFRESHTOKEN;
        } else if (z) {
            context = view.getContext();
            i = Build.VERSION.SDK_INT;
            if (i <= 24) {
                if (!"Xiaomi".equals(Build.MANUFACTURER)) {
                    zB = true;
                } else if (i == 24) {
                    try {
                        Class.forName("android.widget.Toast$TN").getDeclaredMethod("handleShow", new Class[0]);
                        zB = true;
                    } catch (Exception e2) {
                        i.a("WindowManagerCompat_canDrawOverlays", e2);
                        zB = b(context);
                    }
                } else if (i != 23 && ys1.a.a("MIUI") && "V9".equals(ys1.a.b)) {
                    zB = b(context);
                } else {
                    zB = true;
                }
            } else if (!AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO.equalsIgnoreCase(Build.MANUFACTURER) && (i == 25 || i == 27)) {
                try {
                    Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.vivo.permissionmanager.provider.permission/float_window_apps"), null, "pkgname=?", new String[]{context.getPackageName()}, null);
                    if (cursorQuery == null || !cursorQuery.moveToNext()) {
                        i2 = -1;
                    } else {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("currentmode"));
                        cursorQuery.close();
                    }
                    if (i2 == 0) {
                        zB = true;
                    }
                } catch (Exception e3) {
                    i.a("WindowManagerCompat_canDrawOverlays", e3);
                    if (Build.VERSION.SDK_INT >= 23) {
                        zB = k.b(context);
                    } else {
                        zB = b(context);
                    }
                }
            } else if (Build.VERSION.SDK_INT >= 23) {
                zB = k.b(context);
            } else {
                zB = b(context);
            }
            if (!zB && Build.VERSION.SDK_INT >= 26) {
                try {
                    b = layoutParams.type;
                    layoutParams.type = 2037;
                    sf.a.a("push_flow_headsUp", "set layoutParams.type = 2037");
                } catch (Exception e4) {
                    rg.a.a(str.concat(", WindowManagerCompat.addView 2037"), e4);
                }
            }
        }
        sf.a.a("push_flow_headsUp", "mWinManagerMode.addView, mWinManagerMode = " + c.getClass().toString());
        return c.a(view, layoutParams, str);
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
            } catch (Exception e) {
                i.a("WindowManagerCompat_invokeMethod", e);
                e.printStackTrace();
                objInvoke = -1;
            }
            return ((Integer) objInvoke).intValue() == 0;
        } catch (Exception e2) {
            i.a("WindowManagerCompat_checkOp", e2);
            return false;
        }
    }

    public static void c() {
        if (c != null) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        char c2 = 0;
        if (i < 25) {
            String str = Build.MANUFACTURER;
            if ("HUAWEI".equals(str) && i == 24) {
                c2 = 1;
            } else if ("Oppo".equalsIgnoreCase(str) || AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO.equalsIgnoreCase(str) || "Meizu".equals(str)) {
                c2 = 3;
            } else if (ys1.a.a("MIUI") && i < 25) {
                if (i == 24) {
                    try {
                        Class.forName("android.widget.Toast$TN").getDeclaredMethod("handleShow", new Class[0]);
                    } catch (Exception e) {
                        i.a("WindowManagerCompat_init", e);
                    }
                }
                c2 = 1;
            }
        }
        if (c2 == 1) {
            c = new e();
        } else if (c2 == 3) {
            c = new c();
        } else {
            c = new b();
        }
    }
}
