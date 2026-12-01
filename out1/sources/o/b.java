package o;

import com.alipay.apmobilesecuritysdk.face.APExpansion;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static APExpansion.1 f14912a;

    public interface a {
        void print(String str, String str2);
    }

    public static String a() {
        StackTraceElement[] stackTrace = new Exception().getStackTrace();
        StringBuilder sb2 = new StringBuilder();
        for (int length = stackTrace.length - 1; length > 0; length--) {
            if (stackTrace[length - 1].getClassName().contains(b.class.getName())) {
                sb2.append("(");
                sb2.append(stackTrace[length].getFileName());
                sb2.append(":");
                sb2.append(stackTrace[length].getLineNumber());
                sb2.append(")");
                sb2.append(stackTrace[length].getMethodName());
                break;
            }
        }
        return sb2.toString();
    }

    public static void b(String str, int i10, String str2, boolean z10) {
        if (str2 == null) {
            return;
        }
        APExpansion.1 r6 = f14912a;
        if (r6 != null) {
            r6.print(str, str2);
        }
        if (z10) {
            for (String str3 : str2.split("\n")) {
                ArrayList<String> arrayList = new ArrayList();
                if (str3.length() < 10000) {
                    arrayList.add(str3);
                } else {
                    int i11 = 0;
                    while (i11 < str3.length()) {
                        int length = 10000 + i11;
                        if (length >= str3.length()) {
                            length = str3.length();
                        }
                        arrayList.add(str3.substring(i11, length));
                        i11 = length;
                    }
                }
                for (String str4 : arrayList) {
                    if (i10 == 0) {
                        String.format("%-60s %s", a(), str4);
                    } else if (i10 == 1) {
                        String.format("%-60s %s", a(), str4);
                    } else if (i10 != 2) {
                        String.format("%-60s %s", a(), str4);
                    } else {
                        String.format("%-60s %s", a(), str4);
                    }
                }
            }
        }
    }

    public static void c(String str, String str2) {
        b(str, 2, str2, false);
    }

    public static void d(String str, String str2, Throwable th2) {
        b(str, 2, str2, false);
        b(str, 2, th2.getMessage(), true);
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            b(str, 2, "\t" + stackTraceElement.toString(), false);
        }
    }

    public static void e(String str, Throwable th2) {
        b(str, 2, th2.getMessage(), false);
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            b(str, 2, "\t" + stackTraceElement.toString(), false);
        }
    }
}
