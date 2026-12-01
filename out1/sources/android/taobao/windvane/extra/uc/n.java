package android.taobao.windvane.extra.uc;

import android.app.Application;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import androidx.annotation.Nullable;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.uc.UCSoSettings;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f391a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Long f392b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Long f393c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f394d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f395e = new a();

    public static final class a extends android.taobao.windvane.webview.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.taobao.windvane.webview.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1669307896")) {
                iSurgeon.surgeon$dispatch("1669307896", new Object[]{this});
                return;
            }
            n.f391a.set(true);
            c1.n.f();
            n.f394d = 2;
        }

        @Override // android.taobao.windvane.webview.a
        public final void b(android.taobao.windvane.webview.d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1121610570")) {
                iSurgeon.surgeon$dispatch("-1121610570", new Object[]{this, dVar});
                return;
            }
            dVar.toString();
            c1.n.f();
            n.f391a.set(false);
            n.f394d = 3;
        }

        @Override // android.taobao.windvane.webview.a
        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1523432739")) {
                iSurgeon.surgeon$dispatch("1523432739", new Object[]{this});
            } else {
                c1.n.f();
                n.f394d = 1;
            }
        }
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1004443793")) {
            iSurgeon.surgeon$dispatch("1004443793", new Object[0]);
        } else {
            if (f392b == null || f393c != null) {
                return;
            }
            f393c = Long.valueOf(System.currentTimeMillis() - f392b.longValue());
        }
    }

    public static int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-965587316") ? ((Integer) iSurgeon.surgeon$dispatch("-965587316", new Object[0])).intValue() : f394d;
    }

    public static long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "930220687")) {
            return ((Long) iSurgeon.surgeon$dispatch("930220687", new Object[0])).longValue();
        }
        Long l10 = f393c;
        if (l10 != null) {
            return l10.longValue();
        }
        return -1L;
    }

    public static void d(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1814931927")) {
            iSurgeon.surgeon$dispatch("1814931927", new Object[]{application});
            return;
        }
        System.out.println("UCWebviewInitializer initUCCore start");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1438605674")) {
            iSurgeon2.surgeon$dispatch("1438605674", new Object[0]);
        } else if (f392b == null) {
            f392b = Long.valueOf(System.currentTimeMillis());
        }
        if (application == null) {
            application = y.a.f16949n;
        }
        if (application == null) {
            new AndroidRuntimeException("UCWebviewInitializer: can not init uc core for context is null").printStackTrace();
            return;
        }
        o.b().h(f395e);
        if (y.a.a().f16958h == null) {
            new AndroidRuntimeException("UCWebviewInitializer: can not init uc core for uc key is null").printStackTrace();
            return;
        }
        if (y.a.f16949n == null) {
            new AndroidRuntimeException("UCWebviewInitializer: can not init uc core for context is nulll").printStackTrace();
            return;
        }
        if (!s.c() && s.d()) {
            c1.n.f();
            return;
        }
        WVUCWebView.setUseSystemWebView(y.f.f16985a.f16993g);
        if (b0.a.a().c()) {
            System.out.println("UCWebviewInitializer uc already init isUCSupport true");
            return;
        }
        if (j.g(application)) {
            c1.n.f();
            return;
        }
        if (f391a.compareAndSet(false, true)) {
            try {
                System.out.println("UCWebviewInitializer init uclib inner");
                y.a aVarA = y.a.a();
                if (aVarA == null) {
                    System.out.println("UCWebviewInitializer init uclib config is null");
                    e(null, y.a.f16949n);
                    return;
                }
                System.out.println("UCWebviewInitializer init uclib config: ucLibDir:" + aVarA.f16955e + " uc7ZPath:" + aVarA.f16956f);
                e(aVarA.f16958h, y.a.f16949n);
            } catch (Throwable th2) {
                System.out.println("UCWebviewInitializer init uclib initUCCore failed: " + th2);
            }
        }
    }

    public static void e(String[] strArr, Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1877317698")) {
            iSurgeon.surgeon$dispatch("-1877317698", new Object[]{strArr, application});
            return;
        }
        j.b(application);
        String strA = m.a("type:", UCSoSettings.getInstance().UC_CORE_TYPE, ", ", "true".equals(UCSoSettings.getInstance().UC_DEBUGGABLE) ? CodeInputView.EMPTY_TEXT : "no", "  debuggable uc kernel");
        System.out.println("UCWebviewInitializer: initUCLib entry ".concat(strA));
        b0.a.a().getClass();
        if (b0.a.b(application)) {
            System.out.println("UCWebviewInitializercurrent:".concat(strA));
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            j.d(application, g.a(application), strArr);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            System.out.println("UCWebviewInitializer, initUCLIb, initU4ByCompressedLib cost: " + jElapsedRealtime2);
            return;
        }
        String str = y.a.a().f16955e;
        if (!TextUtils.isEmpty(str)) {
            System.out.println("UCWebviewInitializer当前已解压".concat(strA));
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            j.e(application, str, strArr);
            long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime3;
            System.out.println("UCWebviewInitializer, initUCLIb, initU4ByExtractedDir cost: " + jElapsedRealtime4);
            return;
        }
        String str2 = y.a.a().f16956f;
        if (TextUtils.isEmpty(str2)) {
            f391a.set(false);
            return;
        }
        System.out.println("UCWebviewInitializercurrent:".concat(strA));
        long jElapsedRealtime5 = SystemClock.elapsedRealtime();
        j.d(application, str2, strArr);
        long jElapsedRealtime6 = SystemClock.elapsedRealtime() - jElapsedRealtime5;
        System.out.println("UCWebviewInitializer, initUCLIb, initU4ByCompressedLib zip cost: " + jElapsedRealtime6);
    }
}
