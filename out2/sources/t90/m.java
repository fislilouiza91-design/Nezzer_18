package t90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.module.launcher.perf.PerfOptimize;
import com.aliexpress.service.utils.u;
import com.bytedance.shadowhook.ShadowHook;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @NotNull
    public static final AtomicBoolean c = new AtomicBoolean(false);

    @NotNull
    public static final AtomicBoolean d;

    @NotNull
    public static final AtomicBoolean e;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @JvmStatic
        public final void a(@Nullable AEApp aEApp) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2058643635")) {
                ((Boolean) iSurgeon.surgeon$dispatch("2058643635", new Object[]{this, aEApp})).getClass();
                return;
            }
            if (u.a(aEApp) && StartupAB.G().Y() && m.e.compareAndSet(false, true)) {
                System.out.println((Object) "LauncherPerfEnhance: bindBigCoreForMainThread start");
                boolean z = PerfOptimize.a("main") == 0;
                System.out.println((Object) androidx.work.impl.utils.d.a("LauncherPerfEnhance: bindBigCoreForMainThread success: ", z));
                ed0.g.a aVar = ed0.g.a;
                aVar.b("bindBigCoreForMainThread", "true");
                aVar.b("bindBigCoreForMainThreadSuccess", String.valueOf(z));
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @JvmStatic
        public final void b(@Nullable AEApp aEApp) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-365376752")) {
                ((Boolean) iSurgeon.surgeon$dispatch("-365376752", new Object[]{this, aEApp})).getClass();
            } else if (u.a(aEApp) && m.c.compareAndSet(false, true)) {
                System.out.println((Object) "LauncherPerfEnhance: bindBigCoreForRenderThread start");
                System.out.println((Object) androidx.work.impl.utils.d.a("LauncherPerfEnhance: bindBigCoreForRenderThread success: ", PerfOptimize.a("RenderThread") == 0));
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @JvmStatic
        public final boolean c(@Nullable AEApp aEApp) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "892642142")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("892642142", new Object[]{this, aEApp})).booleanValue();
            }
            if (!u.a(aEApp) || !m.d.compareAndSet(false, true)) {
                return false;
            }
            System.out.println((Object) "LauncherPerfEnhance: proxyRenderProxySetStopped start");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1179695645")) {
                iSurgeon2.surgeon$dispatch("1179695645", new Object[]{this});
            } else {
                AtomicBoolean atomicBoolean = m.b;
                if (!atomicBoolean.get()) {
                    synchronized (m.class) {
                        if (!atomicBoolean.get()) {
                            try {
                                boolean z = ShadowHook.a;
                                int value = ShadowHook.Mode.UNIQUE.getValue();
                                ShadowHook.a aVar = new ShadowHook.a();
                                aVar.a = value;
                                ShadowHook.a(aVar);
                                atomicBoolean.set(true);
                                obj = Result.constructor-impl(kotlin.l.a);
                            } catch (Throwable th) {
                                obj = Result.constructor-impl(kotlin.g.a(th));
                            }
                            Throwable th2 = Result.exceptionOrNull-impl(obj);
                            if (th2 != null) {
                                th2.printStackTrace();
                            }
                        }
                    }
                }
            }
            boolean z2 = PerfOptimize.d() == 0;
            System.out.println((Object) androidx.work.impl.utils.d.a("LauncherPerfEnhance: proxyRenderProxySetStopped success: ", z2));
            return z2;
        }
    }

    static {
        new AtomicBoolean(false);
        d = new AtomicBoolean(false);
        e = new AtomicBoolean(false);
    }

    @JvmStatic
    public static final void a(@Nullable AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "378157910")) {
            ((Boolean) iSurgeon.surgeon$dispatch("378157910", new Object[]{aEApp})).getClass();
        } else {
            a.c(aEApp);
        }
    }
}
