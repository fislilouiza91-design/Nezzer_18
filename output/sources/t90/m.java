package t90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.module.launcher.perf.PerfOptimize;
import com.aliexpress.service.utils.u;
import com.bytedance.shadowhook.ShadowHook;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f69047a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final AtomicBoolean f69048b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final AtomicBoolean f69049c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final AtomicBoolean f69050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final AtomicBoolean f69051e;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        public final void a(@Nullable AEApp aEApp) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2058643635")) {
                ((Boolean) iSurgeon.surgeon$dispatch("2058643635", new Object[]{this, aEApp})).getClass();
                return;
            }
            if (u.a(aEApp) && StartupAB.G().Y() && m.f69051e.compareAndSet(false, true)) {
                System.out.println((Object) "LauncherPerfEnhance: bindBigCoreForMainThread start");
                boolean z12 = PerfOptimize.a("main") == 0;
                System.out.println((Object) androidx.work.impl.utils.d.a("LauncherPerfEnhance: bindBigCoreForMainThread success: ", z12));
                ed0.g.a aVar = ed0.g.f52138a;
                aVar.b("bindBigCoreForMainThread", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                aVar.b("bindBigCoreForMainThreadSuccess", String.valueOf(z12));
            }
        }

        @JvmStatic
        public final void b(@Nullable AEApp aEApp) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-365376752")) {
                ((Boolean) iSurgeon.surgeon$dispatch("-365376752", new Object[]{this, aEApp})).getClass();
            } else if (u.a(aEApp) && m.f69049c.compareAndSet(false, true)) {
                System.out.println((Object) "LauncherPerfEnhance: bindBigCoreForRenderThread start");
                System.out.println((Object) androidx.work.impl.utils.d.a("LauncherPerfEnhance: bindBigCoreForRenderThread success: ", PerfOptimize.a("RenderThread") == 0));
            }
        }

        @JvmStatic
        public final boolean c(@Nullable AEApp aEApp) {
            Object objM197constructorimpl;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "892642142")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("892642142", new Object[]{this, aEApp})).booleanValue();
            }
            if (!u.a(aEApp) || !m.f69050d.compareAndSet(false, true)) {
                return false;
            }
            System.out.println((Object) "LauncherPerfEnhance: proxyRenderProxySetStopped start");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1179695645")) {
                iSurgeon2.surgeon$dispatch("1179695645", new Object[]{this});
            } else {
                AtomicBoolean atomicBoolean = m.f69048b;
                if (!atomicBoolean.get()) {
                    synchronized (m.class) {
                        if (!atomicBoolean.get()) {
                            try {
                                boolean z12 = ShadowHook.f41905a;
                                int value = ShadowHook.Mode.UNIQUE.getValue();
                                ShadowHook.a aVar = new ShadowHook.a();
                                aVar.f41906a = value;
                                ShadowHook.a(aVar);
                                atomicBoolean.set(true);
                                objM197constructorimpl = Result.m197constructorimpl(kotlin.l.f58020a);
                            } catch (Throwable th2) {
                                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
                            }
                            Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
                            if (thM200exceptionOrNullimpl != null) {
                                thM200exceptionOrNullimpl.printStackTrace();
                            }
                        }
                    }
                }
            }
            boolean z13 = PerfOptimize.d() == 0;
            System.out.println((Object) androidx.work.impl.utils.d.a("LauncherPerfEnhance: proxyRenderProxySetStopped success: ", z13));
            return z13;
        }
    }

    static {
        new AtomicBoolean(false);
        f69050d = new AtomicBoolean(false);
        f69051e = new AtomicBoolean(false);
    }

    @JvmStatic
    public static final void a(@Nullable AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "378157910")) {
            ((Boolean) iSurgeon.surgeon$dispatch("378157910", new Object[]{aEApp})).getClass();
        } else {
            f69047a.c(aEApp);
        }
    }
}
