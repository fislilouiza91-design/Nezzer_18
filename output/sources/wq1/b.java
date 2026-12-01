package wq1;

import com.orhanobut.logger.LogLevel;
import com.taobao.ju.track.impl.TrackImpl;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadLocal<String> f72309b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ThreadLocal<Integer> f72310c = new ThreadLocal<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f72311d;

    public b() {
        c cVar = new c();
        cVar.f72313b = LogLevel.FULL;
        this.f72311d = cVar;
        this.f72308a = "PRETTYLOGGER";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String str) {
        c(3, str.getClass().isArray() ? Arrays.deepToString((Object[]) str) : str.toString(), new Object[0]);
    }

    public final synchronized void b(int i12, String str, String str2) {
        int iIntValue;
        try {
            if (this.f72311d.f72313b == LogLevel.NONE) {
                return;
            }
            if (str2 == null) {
                str2 = "No message/exception is set";
            }
            ThreadLocal<Integer> threadLocal = this.f72310c;
            Integer num = threadLocal.get();
            this.f72311d.getClass();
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
            d(i12, str);
            f(i12, iIntValue, str);
            byte[] bytes = str2.getBytes();
            int length = bytes.length;
            if (length <= 4000) {
                if (iIntValue > 0) {
                    d(i12, str);
                }
                e(i12, str, str2);
                d(i12, str);
                return;
            }
            if (iIntValue > 0) {
                d(i12, str);
            }
            for (int i13 = 0; i13 < length; i13 += 4000) {
                e(i12, str, new String(bytes, i13, Math.min(length - i13, 4000)));
            }
            d(i12, str);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void c(int i12, String str, Object... objArr) {
        if (this.f72311d.f72313b == LogLevel.NONE) {
            return;
        }
        ThreadLocal<String> threadLocal = this.f72309b;
        String str2 = threadLocal.get();
        if (str2 != null) {
            threadLocal.remove();
        } else {
            str2 = this.f72308a;
        }
        if (objArr.length != 0) {
            str = String.format(str, objArr);
        }
        b(i12, str2, str);
    }

    public final void d(int i12, String str) {
        String str2;
        if (str != null && str.length() != 0 && (str2 = this.f72308a) != str) {
            if (str2 != null && str != null && str2.length() == str.length()) {
                str2.equals(str);
            }
        }
        c cVar = this.f72311d;
        if (i12 == 2) {
            cVar.a().getClass();
            return;
        }
        if (i12 == 4) {
            cVar.a().getClass();
            return;
        }
        if (i12 == 5) {
            cVar.a().getClass();
            return;
        }
        if (i12 == 6) {
            cVar.a().getClass();
        } else if (i12 != 7) {
            cVar.a().getClass();
        } else {
            cVar.a().getClass();
        }
    }

    public final void e(int i12, String str, String str2) {
        for (String str3 : str2.split(System.getProperty("line.separator"))) {
            d(i12, str);
        }
    }

    public final void f(int i12, int i13, String str) {
        int i14;
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        this.f72311d.getClass();
        Thread.currentThread().getName();
        d(i12, str);
        d(i12, str);
        int i15 = 3;
        while (true) {
            i14 = -1;
            if (i15 >= stackTrace.length) {
                break;
            }
            String className = stackTrace[i15].getClassName();
            if (!className.equals(b.class.getName()) && !className.equals(a.class.getName())) {
                i14 = (-1) + i15;
                break;
            }
            i15++;
        }
        if (i13 + i14 > stackTrace.length) {
            i13 = (stackTrace.length - i14) - 1;
        }
        String str2 = "";
        while (i13 > 0) {
            int i16 = i13 + i14;
            if (i16 < stackTrace.length) {
                String className2 = stackTrace[i16].getClassName();
                className2.substring(className2.lastIndexOf(TrackImpl.PARAM_INTERNAL_SPM_SPLIT) + 1);
                stackTrace[i16].getMethodName();
                stackTrace[i16].getFileName();
                stackTrace[i16].getLineNumber();
                str2 = str2 + "   ";
                d(i12, str);
            }
            i13--;
        }
    }
}
