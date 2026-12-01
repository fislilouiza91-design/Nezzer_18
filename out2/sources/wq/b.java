package wq;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.utils.j;
import com.aliexpress.adc.utils.v;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.taobao.android.riverlogger.RVLLog;
import com.ut.mini.module.trackerlistener.UTTrackerListenerMgr;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import pp.h;
import pp.k;
import vp.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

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
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "459051754")) {
            iSurgeon.surgeon$dispatch("459051754", new Object[]{this});
            return;
        }
        Long lA = v.a();
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        if (baseInitApplication != null) {
            b(baseInitApplication, true);
        }
        StringBuilder sb = new StringBuilder("adc core Init time: ");
        long jLongValue = v.a().longValue();
        i.e(lA, "startTime");
        sb.append(jLongValue - lA.longValue());
        d.A(sb.toString());
    }

    public final void b(@NotNull Application application, boolean z) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-752418186")) {
            iSurgeon.surgeon$dispatch("-752418186", new Object[]{this, application, Boolean.valueOf(z)});
            return;
        }
        i.f(application, "application");
        pp.d.a.f();
        if (!b.compareAndSet(false, true)) {
            d.c("AeAdcInit", "AdcContainerInit already initialize");
            return;
        }
        d.c("AeAdcInit", "AdcContainerInit start initialize");
        e.a.a();
        c.a.a();
        h.a.e();
        try {
            op.e.a.l();
            new op.a().d();
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            d.l("preCreate error " + th2);
        }
        try {
            pp.i.a.b();
            b bVar = a;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1642044060")) {
                iSurgeon2.surgeon$dispatch("1642044060", new Object[]{bVar});
            } else if (AdcConfigManager.a.e("enable_init_uc_webview_sync", true)) {
                k.a.b();
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1458338261")) {
                iSurgeon3.surgeon$dispatch("1458338261", new Object[]{bVar});
            } else if (j.a.f()) {
                UTTrackerListenerMgr.getInstance().registerListener(new a());
            }
            RVLLog.setup(application);
            Result.constructor-impl(l.a);
        } catch (Throwable th3) {
            Result.constructor-impl(g.a(th3));
        }
    }
}
