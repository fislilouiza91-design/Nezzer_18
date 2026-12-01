package pl1;

import com.alipay.android.phone.mobilesdk.socketcraft.api.DefaultWebSocketClient;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l {
    public static void a(String str) {
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        for (int i = 2; i < stackTrace.length; i++) {
            if (!stackTrace[i].getClass().equals(l.class)) {
                String className = stackTrace[i].getClassName();
                className.substring(className.lastIndexOf(46) + 1);
                break;
            }
        }
        b(str);
    }

    public static void b(String str) {
        if (str.length() > 4000) {
            int i = 0;
            while (i < str.length()) {
                int length = str.length();
                int i2 = i + DefaultWebSocketClient.MIN_CONNECTION_TIMEOUT;
                if (length > i2) {
                    str.substring(i, i2);
                } else {
                    str.substring(i);
                }
                i = i2;
            }
        }
    }
}
