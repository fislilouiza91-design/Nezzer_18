package ys1;

import android.os.Build;
import android.text.TextUtils;
import eu0.i;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.LineNumberReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public static String a;
    public static String b;

    public static boolean a(String str) throws Throwable {
        String str2 = a;
        if (str2 != null) {
            return str2.equals(str);
        }
        String strB = b("ro.miui.ui.version.name");
        b = strB;
        if (TextUtils.isEmpty(strB)) {
            String strB2 = b("ro.build.version.emui");
            b = strB2;
            if (TextUtils.isEmpty(strB2)) {
                String strB3 = b("ro.build.version.opporom");
                b = strB3;
                if (TextUtils.isEmpty(strB3)) {
                    String strB4 = b("ro.vivo.os.version");
                    b = strB4;
                    if (TextUtils.isEmpty(strB4)) {
                        String strB5 = b("ro.smartisan.version");
                        b = strB5;
                        if (TextUtils.isEmpty(strB5)) {
                            String strB6 = b("ro.yunos.version");
                            b = strB6;
                            if (TextUtils.isEmpty(strB6)) {
                                String str3 = Build.DISPLAY;
                                b = str3;
                                if (str3.toUpperCase().contains("FLYME")) {
                                    a = "FLYME";
                                } else {
                                    b = "unknown";
                                    a = Build.MANUFACTURER.toUpperCase();
                                }
                            } else {
                                a = "YunOS";
                            }
                        } else {
                            a = "SMARTISAN";
                        }
                    } else {
                        a = "VIVO";
                    }
                } else {
                    a = "OPPO";
                }
            } else {
                a = "EMUI";
            }
        } else {
            a = "MIUI";
        }
        return a.equals(str);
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
                    } catch (Exception e) {
                        i.a("RomUtil_close", e);
                        e.printStackTrace();
                        return line;
                    }
                } catch (Exception e2) {
                    e = e2;
                    i.a("RomUtil_getProp", e);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e3) {
                            i.a("RomUtil_close", e3);
                            e3.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                lineNumberReader = "getprop ";
                if (lineNumberReader != 0) {
                    try {
                        lineNumberReader.close();
                    } catch (Exception e4) {
                        i.a("RomUtil_close", e4);
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            if (lineNumberReader != 0) {
                lineNumberReader.close();
            }
            throw th;
        }
    }
}
