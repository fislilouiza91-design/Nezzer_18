package he;

import android.util.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.service.utils.l;
import com.taobao.tao.log.TLog;
import com.taobao.tao.log.TLogInitializer;
import java.io.PrintStream;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements l.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f13753b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f13754c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f13755d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f13756e = Log.isLoggable("LoggerSystemPrint", 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f13757f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13758a;

    public c(boolean z10) {
        this.f13758a = z10 || f13756e;
    }

    public static boolean g(int i10) {
        return i10 >= f13757f;
    }

    public static boolean h() {
        if (!f13753b.get()) {
            return false;
        }
        AtomicBoolean atomicBoolean = f13755d;
        if (atomicBoolean.get()) {
            return f13754c.get();
        }
        synchronized (c.class) {
            try {
                if (atomicBoolean.get()) {
                    return f13754c.get();
                }
                AtomicBoolean atomicBoolean2 = f13754c;
                atomicBoolean2.set(TLogInitializer.getInstance().getInitState() == 2);
                atomicBoolean.compareAndSet(false, true);
                return atomicBoolean2.get();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void a(String str, String str2, String str3) {
        if (this.f13758a && f13756e) {
            System.out.println(str + ": " + str2 + str3);
        }
    }

    public final void b(String str, String str2) {
        if (this.f13758a && f13756e) {
            System.out.println(str + ": " + str2);
        }
    }

    public final void c(String str, String str2, Throwable th2, Object... objArr) {
        if (h() && g(3)) {
            TLog.logw(str, d.a(str2, objArr), th2);
        }
        if (this.f13758a) {
            String strA = d.a(str2, objArr);
            if (f13756e) {
                System.out.println(str + ": " + strA);
            }
        }
    }

    public final void d(String str, String str2, Throwable th2, Object... objArr) {
        if (h() && g(4)) {
            TLog.loge(str, d.a(str2, objArr), th2);
        }
        if (this.f13758a) {
            String strA = d.a(str2, objArr);
            if (f13756e) {
                System.out.println(str + ": " + strA);
            }
        }
    }

    public final void e(String str, String str2, Object... objArr) {
        if (h() && g(4)) {
            TLog.loge(str, d.a(str2, objArr));
        }
        if (this.f13758a) {
            String strA = d.a(str2, objArr);
            if (f13756e) {
                System.out.println(str + ": " + strA);
            }
        }
    }

    public final void f(String str, Throwable th2, Object... objArr) {
        boolean zH = h();
        String message = CodeInputView.EMPTY_TEXT;
        if (zH && g(4)) {
            TLog.loge(str, d.a(CodeInputView.EMPTY_TEXT, objArr), th2);
        }
        if (this.f13758a) {
            String strA = d.a(CodeInputView.EMPTY_TEXT, objArr);
            if (f13756e) {
                PrintStream printStream = System.out;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(": ");
                sb2.append(strA);
                sb2.append(" ");
                if (th2 != null) {
                    message = th2.getMessage();
                }
                sb2.append(message);
                printStream.println(sb2.toString());
            }
        }
    }

    public final void i(String str, String str2, Object... objArr) {
        if (h() && g(2)) {
            TLog.logi(str, d.a(str2, objArr));
        }
        if (this.f13758a) {
            String strA = d.a(str2, objArr);
            if (f13756e) {
                System.out.println(str + ": " + strA);
            }
        }
    }

    public final void v(String str, String str2, Object... objArr) {
        if (h() && g(0)) {
            TLog.logv(str, d.a(str2, objArr));
        }
        if (this.f13758a) {
            String strA = d.a(str2, objArr);
            if (f13756e) {
                System.out.println(str + ": " + strA);
            }
        }
    }

    public final void w(String str, String str2, Object... objArr) {
        if (h() && g(3)) {
            TLog.logw(str, d.a(str2, objArr));
        }
        if (this.f13758a) {
            String strA = d.a(str2, objArr);
            if (f13756e) {
                System.out.println(str + ": " + strA);
            }
        }
    }

    public final void d(String str, String str2, Object... objArr) {
        if (h() && g(1)) {
            TLog.logd(str, d.a(str2, objArr));
        }
        if (this.f13758a) {
            String strA = d.a(str2, objArr);
            if (f13756e) {
                System.out.println(str + ": " + strA);
            }
        }
    }

    public final void e(String str, String str2, Throwable th2, Object... objArr) {
        if (h() && g(0)) {
            TLog.logv(str, d.a(str2, objArr));
        }
        if (this.f13758a) {
            String strA = d.a(str2, objArr);
            if (f13756e) {
                System.out.println(str + ": " + strA);
            }
        }
    }
}
