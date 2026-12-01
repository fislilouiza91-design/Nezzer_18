package pl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l {
    public static void a(String str) {
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        for (int i12 = 2; i12 < stackTrace.length; i12++) {
            if (!stackTrace[i12].getClass().equals(l.class)) {
                String className = stackTrace[i12].getClassName();
                className.substring(className.lastIndexOf(46) + 1);
                break;
            }
        }
        b(str);
    }

    public static void b(String str) {
        if (str.length() > 4000) {
            int i12 = 0;
            while (i12 < str.length()) {
                int i13 = i12 + 4000;
                if (str.length() > i13) {
                    str.substring(i12, i13);
                } else {
                    str.substring(i12);
                }
                i12 = i13;
            }
        }
    }
}
