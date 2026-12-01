package ys1;

import android.os.Build;
import android.text.TextUtils;
import eu0.i;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.LineNumberReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f74874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f74875b;

    public static boolean a(String str) throws Throwable {
        String str2 = f74874a;
        if (str2 != null) {
            return str2.equals(str);
        }
        String strB = b("ro.miui.ui.version.name");
        f74875b = strB;
        if (TextUtils.isEmpty(strB)) {
            String strB2 = b("ro.build.version.emui");
            f74875b = strB2;
            if (TextUtils.isEmpty(strB2)) {
                String strB3 = b("ro.build.version.opporom");
                f74875b = strB3;
                if (TextUtils.isEmpty(strB3)) {
                    String strB4 = b("ro.vivo.os.version");
                    f74875b = strB4;
                    if (TextUtils.isEmpty(strB4)) {
                        String strB5 = b("ro.smartisan.version");
                        f74875b = strB5;
                        if (TextUtils.isEmpty(strB5)) {
                            String strB6 = b("ro.yunos.version");
                            f74875b = strB6;
                            if (TextUtils.isEmpty(strB6)) {
                                String str3 = Build.DISPLAY;
                                f74875b = str3;
                                if (str3.toUpperCase().contains("FLYME")) {
                                    f74874a = "FLYME";
                                } else {
                                    f74875b = "unknown";
                                    f74874a = Build.MANUFACTURER.toUpperCase();
                                }
                            } else {
                                f74874a = "YunOS";
                            }
                        } else {
                            f74874a = "SMARTISAN";
                        }
                    } else {
                        f74874a = "VIVO";
                    }
                } else {
                    f74874a = "OPPO";
                }
            } else {
                f74874a = "EMUI";
            }
        } else {
            f74874a = "MIUI";
        }
        return f74874a.equals(str);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static String b(String str) throws Throwable {
        BufferedReader bufferedReader;
        LineNumberReader lineNumberReader = 0;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(str)).getInputStream()), 1024);
                try {
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    try {
                        bufferedReader.close();
                        return line;
                    } catch (Exception e12) {
                        i.a("RomUtil_close", e12);
                        e12.printStackTrace();
                        return line;
                    }
                } catch (Exception e13) {
                    e = e13;
                    i.a("RomUtil_getProp", e);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e14) {
                            i.a("RomUtil_close", e14);
                            e14.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                lineNumberReader = "getprop ";
                if (lineNumberReader != 0) {
                    try {
                        lineNumberReader.close();
                    } catch (Exception e15) {
                        i.a("RomUtil_close", e15);
                        e15.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e16) {
            e = e16;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            if (lineNumberReader != 0) {
                lineNumberReader.close();
            }
            throw th;
        }
    }
}
