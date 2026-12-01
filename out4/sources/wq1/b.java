package wq1;

import com.alipay.android.phone.mobilesdk.socketcraft.api.DefaultWebSocketClient;
import com.orhanobut.logger.LogLevel;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public final String a;
    public final ThreadLocal<String> b = new ThreadLocal<>();
    public final ThreadLocal<Integer> c = new ThreadLocal<>();
    public final c d;

    public b() {
        c cVar = new c();
        cVar.b = LogLevel.FULL;
        this.d = cVar;
        this.a = "PRETTYLOGGER";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String str) {
        c(3, str.getClass().isArray() ? Arrays.deepToString((Object[]) str) : str.toString(), new Object[0]);
    }

    public final synchronized void b(int i, String str, String str2) {
        int iIntValue;
        try {
            if (this.d.b == LogLevel.NONE) {
                return;
            }
            if (str2 == null) {
                str2 = "No message/exception is set";
            }
            ThreadLocal<Integer> threadLocal = this.c;
            Integer num = threadLocal.get();
            this.d.getClass();
            if (num != null) {
                threadLocal.remove();
                iIntValue = num.intValue();
            } else {
                iIntValue = 2;
            }
            if (iIntValue < 0) {
                throw new IllegalStateException("methodCount cannot be negative");
            }
            if (str2.length() == 0) {
                str2 = "Empty/NULL log message";
            }
            d(i, str);
            f(i, iIntValue, str);
            byte[] bytes = str2.getBytes();
            int length = bytes.length;
            if (length <= 4000) {
                if (iIntValue > 0) {
                    d(i, str);
                }
                e(i, str, str2);
                d(i, str);
                return;
            }
            if (iIntValue > 0) {
                d(i, str);
            }
            for (int i2 = 0; i2 < length; i2 += DefaultWebSocketClient.MIN_CONNECTION_TIMEOUT) {
                e(i, str, new String(bytes, i2, Math.min(length - i2, DefaultWebSocketClient.MIN_CONNECTION_TIMEOUT)));
            }
            d(i, str);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(int i, String str, Object... objArr) {
        if (this.d.b == LogLevel.NONE) {
            return;
        }
        ThreadLocal<String> threadLocal = this.b;
        String str2 = threadLocal.get();
        if (str2 != null) {
            threadLocal.remove();
        } else {
            str2 = this.a;
        }
        if (objArr.length != 0) {
            str = String.format(str, objArr);
        }
        b(i, str2, str);
    }

    public final void d(int i, String str) {
        String str2;
        if (str != null && str.length() != 0 && (str2 = this.a) != str) {
            if (str2 != null && str != null && str2.length() == str.length()) {
                str2.equals(str);
            }
        }
        c cVar = this.d;
        if (i == 2) {
            cVar.a().getClass();
            return;
        }
        if (i == 4) {
            cVar.a().getClass();
            return;
        }
        if (i == 5) {
            cVar.a().getClass();
            return;
        }
        if (i == 6) {
            cVar.a().getClass();
        } else if (i != 7) {
            cVar.a().getClass();
        } else {
            cVar.a().getClass();
        }
    }

    public final void e(int i, String str, String str2) {
        for (String str3 : str2.split(System.getProperty("line.separator"))) {
            d(i, str);
        }
    }

    public final void f(int i, int i2, String str) {
        int i3;
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        this.d.getClass();
        Thread.currentThread().getName();
        d(i, str);
        d(i, str);
        int i4 = 3;
        while (true) {
            i3 = -1;
            if (i4 >= stackTrace.length) {
                break;
            }
            String className = stackTrace[i4].getClassName();
            if (!className.equals(b.class.getName()) && !className.equals(a.class.getName())) {
                i3 = (-1) + i4;
                break;
            }
            i4++;
        }
        if (i2 + i3 > stackTrace.length) {
            i2 = (stackTrace.length - i3) - 1;
        }
        String str2 = "";
        while (i2 > 0) {
            int i5 = i2 + i3;
            if (i5 < stackTrace.length) {
                String className2 = stackTrace[i5].getClassName();
                className2.substring(className2.lastIndexOf(".") + 1);
                stackTrace[i5].getMethodName();
                stackTrace[i5].getFileName();
                stackTrace[i5].getLineNumber();
                str2 = str2 + "   ";
                d(i, str);
            }
            i2--;
        }
    }
}
