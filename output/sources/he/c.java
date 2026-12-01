package he;

import android.util.Log;
import com.aliexpress.service.utils.l;
import com.taobao.tao.log.TLog;
import com.taobao.tao.log.TLogInitializer;
import java.io.PrintStream;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements l.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f54938b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f54939c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f54940d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f54941e = Log.isLoggable("LoggerSystemPrint", 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f54942f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f54943a;

    public c(boolean z12) {
        this.f54943a = z12 || f54941e;
    }

    public static boolean g(int i12) {
        return i12 >= f54942f;
    }

    public static boolean h() {
        if (!f54938b.get()) {
            return false;
        }
        AtomicBoolean atomicBoolean = f54940d;
        if (atomicBoolean.get()) {
            return f54939c.get();
        }
        synchronized (c.class) {
            try {
                if (atomicBoolean.get()) {
                    return f54939c.get();
                }
                AtomicBoolean atomicBoolean2 = f54939c;
                atomicBoolean2.set(TLogInitializer.getInstance().getInitState() == 2);
                atomicBoolean.compareAndSet(false, true);
                return atomicBoolean2.get();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void a(String str, String str2, String str3) {
        if (this.f54943a && f54941e) {
            System.out.println(str + ": " + str2 + str3);
        }
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void b(String str, String str2) {
        if (this.f54943a && f54941e) {
            System.out.println(str + ": " + str2);
        }
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void c(String str, String str2, Throwable th2, Object... objArr) {
        if (h() && g(3)) {
            TLog.logw(str, d.a(str2, objArr), th2);
        }
        if (this.f54943a) {
            String strA = d.a(str2, objArr);
            if (f54941e) {
                System.out.println(str + ": " + strA);
            }
        }
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void d(String str, String str2, Throwable th2, Object... objArr) {
        if (h() && g(4)) {
            TLog.loge(str, d.a(str2, objArr), th2);
        }
        if (this.f54943a) {
            String strA = d.a(str2, objArr);
            if (f54941e) {
                System.out.println(str + ": " + strA);
            }
        }
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void e(String str, String str2, Object... objArr) {
        if (h() && g(4)) {
            TLog.loge(str, d.a(str2, objArr));
        }
        if (this.f54943a) {
            String strA = d.a(str2, objArr);
            if (f54941e) {
                System.out.println(str + ": " + strA);
            }
        }
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void f(String str, Throwable th2, Object... objArr) {
        if (h() && g(4)) {
            TLog.loge(str, d.a("", objArr), th2);
        }
        if (this.f54943a) {
            String strA = d.a("", objArr);
            if (f54941e) {
                PrintStream printStream = System.out;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(": ");
                sb2.append(strA);
                sb2.append(" ");
                sb2.append(th2 != null ? th2.getMessage() : "");
                printStream.println(sb2.toString());
            }
        }
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void i(String str, String str2, Object... objArr) {
        if (h() && g(2)) {
            TLog.logi(str, d.a(str2, objArr));
        }
        if (this.f54943a) {
            String strA = d.a(str2, objArr);
            if (f54941e) {
                System.out.println(str + ": " + strA);
            }
        }
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void v(String str, String str2, Object... objArr) {
        if (h() && g(0)) {
            TLog.logv(str, d.a(str2, objArr));
        }
        if (this.f54943a) {
            String strA = d.a(str2, objArr);
            if (f54941e) {
                System.out.println(str + ": " + strA);
            }
        }
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void w(String str, String str2, Object... objArr) {
        if (h() && g(3)) {
            TLog.logw(str, d.a(str2, objArr));
        }
        if (this.f54943a) {
            String strA = d.a(str2, objArr);
            if (f54941e) {
                System.out.println(str + ": " + strA);
            }
        }
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void d(String str, String str2, Object... objArr) {
        if (h() && g(1)) {
            TLog.logd(str, d.a(str2, objArr));
        }
        if (this.f54943a) {
            String strA = d.a(str2, objArr);
            if (f54941e) {
                System.out.println(str + ": " + strA);
            }
        }
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void e(String str, String str2, Throwable th2, Object... objArr) {
        if (h() && g(0)) {
            TLog.logv(str, d.a(str2, objArr));
        }
        if (this.f54943a) {
            String strA = d.a(str2, objArr);
            if (f54941e) {
                System.out.println(str + ": " + strA);
            }
        }
    }
}
