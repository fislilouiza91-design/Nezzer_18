package com.aliexpress.service.utils;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Environment;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.aliexpress.app.AEApp;
import com.taobao.analysis.v3.Constants;
import com.taobao.ju.track.param.BaseParamBuilder;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile String f39280a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile int f39281b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f39282c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f39283d = -1;

    public static int a(Context context, float f12) {
        try {
            f12 *= context.getResources().getDisplayMetrics().density;
        } catch (Exception unused) {
        }
        return (int) (f12 + 0.5f);
    }

    public static String b(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return com.alibaba.fastjson.serializer.b.c(displayMetrics.heightPixels, "", new StringBuilder());
    }

    public static String c(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return com.alibaba.fastjson.serializer.b.c(displayMetrics.widthPixels, "", new StringBuilder());
    }

    public static String d(AEApp aEApp, int i12) throws Throwable {
        StringBuffer stringBuffer = new StringBuffer();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(aEApp.getResources().openRawResource(i12)));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        stringBuffer.append(line);
                    } catch (Exception unused) {
                        bufferedReader = bufferedReader2;
                        String string = stringBuffer.toString();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        return string;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused3) {
                            }
                        }
                        throw th;
                    }
                }
                String string2 = stringBuffer.toString();
                try {
                    bufferedReader2.close();
                } catch (Throwable unused4) {
                }
                return string2;
            } catch (Exception unused5) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String e() {
        return Locale.getDefault().getLanguage() + BaseParamBuilder.DIVIDER + Locale.getDefault().getCountry();
    }

    public static String f(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            int type = activeNetworkInfo.getType();
            int subtype = activeNetworkInfo.getSubtype();
            if (type == 1) {
                return "WIFI";
            }
            if (type == 0) {
                switch (subtype) {
                    case 0:
                    case 1:
                    case 2:
                        return "2G";
                    case 3:
                        return "3G";
                    case 4:
                        return "2G";
                    case 5:
                    case 6:
                        return "3G";
                    case 7:
                        return "2G";
                    case 8:
                    case 9:
                    case 10:
                        return "3G";
                    case 11:
                        return "2G";
                    case 12:
                    case 13:
                        return "4G";
                    case 14:
                        return "3G";
                    case 15:
                        return "4G";
                    default:
                        return "2G";
                }
            }
            return "";
        } catch (Exception unused) {
        }
    }

    public static String g(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable() || !activeNetworkInfo.isConnected()) {
                return "unknown";
            }
            String subtypeName = activeNetworkInfo.getSubtypeName();
            return x.f(subtypeName) ? subtypeName : activeNetworkInfo.getTypeName();
        } catch (Exception unused) {
            return "unknown";
        }
    }

    public static int h(Context context) {
        if (context == null) {
            context = com.aidc.immortal.a.f8351a;
        }
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public static int i(Context context) {
        if (context == null) {
            context = com.aidc.immortal.a.f8351a;
        }
        if (!k.a()) {
            return context.getResources().getDisplayMetrics().widthPixels;
        }
        if (k.f39294c < 1) {
            k.f39294c = com.aidc.immortal.a.f8351a.getResources().getDisplayMetrics().widthPixels;
        }
        if (k.f39293b < 1) {
            k.f39293b = a(com.aidc.immortal.a.f8351a, 600.0f);
        }
        if (k.f39294c > k.f39293b) {
            if (k.f39295d.equals("")) {
                k.f39295d = k.b();
            }
            if (!k.f39295d.equals("-1")) {
                return k.f39294c / 2;
            }
        }
        return k.f39294c;
    }

    public static int j(Context context) {
        if (f39281b != -1) {
            return f39281b;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception unused) {
            l.c("AndroidUtil", "Cannot find package and its version info.", new Object[0]);
            return -1;
        }
    }

    public static String k(Context context) {
        if (f39280a != null) {
            return f39280a;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            l.c("AndroidUtil", "Cannot find package and its version info.", new Object[0]);
            return "no version name";
        }
    }

    public static void l(Activity activity, boolean z12) {
        try {
            if (z12) {
                if (activity == null || activity.isFinishing()) {
                    return;
                }
                ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(activity.getCurrentFocus().getWindowToken(), 2);
                return;
            }
            if (activity == null || activity.isFinishing()) {
                return;
            }
            ((InputMethodManager) activity.getSystemService("input_method")).showSoftInput(activity.getCurrentFocus(), 1);
        } catch (Exception unused) {
        }
    }

    public static void m(Activity activity, View view) {
        if (activity != null) {
            try {
                if (activity.isFinishing()) {
                    return;
                }
                ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean n(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return false;
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception unused) {
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null) {
            return false;
        }
        return activeNetworkInfo.isConnectedOrConnecting();
    }

    public static boolean o(Context context, String str) {
        try {
            context.getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    @TargetApi(17)
    public static boolean p(Context context) {
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public static boolean q() {
        int i12 = f39282c;
        if (i12 != -1) {
            return i12 == 1;
        }
        try {
            for (String str : Arrays.asList(System.getenv("PATH").split(Constants.Symbol.COLON))) {
                String str2 = File.separator;
                if (!str.endsWith(str2)) {
                    str = str + str2;
                }
                if (new File(str + "su").exists()) {
                    f39282c = 1;
                    break;
                }
            }
            if (f39282c == 1) {
                return true;
            }
            f39282c = 0;
            return false;
        } catch (Exception e12) {
            l.b("AndroidUtil", "isRoot error", e12, new Object[0]);
            return false;
        }
    }

    public static boolean r() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    public static boolean s(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.getType() == 1;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean t() {
        int i12 = f39283d;
        if (i12 == 1) {
            return true;
        }
        if (i12 == 0) {
            return false;
        }
        if (i12 == -1) {
            synchronized (a.class) {
                try {
                    if (f39283d == -1) {
                        try {
                            ClassLoader.getSystemClassLoader().loadClass("de.robv.android.xposed.XposedBridge");
                            f39283d = 1;
                        } catch (ClassNotFoundException unused) {
                            f39283d = 0;
                        } catch (Throwable unused2) {
                            f39283d = 0;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f39283d == 1;
    }

    public static void u(Context context) {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        context.startActivity(intent);
    }

    public static float v(int i12, Context context) {
        try {
            return i12 / context.getResources().getDisplayMetrics().density;
        } catch (Exception unused) {
            return i12;
        }
    }

    public static void w(Dialog dialog) {
        try {
            dialog.getWindow().setSoftInputMode(5);
        } catch (Exception unused) {
        }
    }
}
