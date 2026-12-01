package ya;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.Variation;
import com.aliexpress.android.abtest.VariationSet;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vf0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f17282a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f17283b = Log.isLoggable("enableOptimize", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static Boolean f17284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static Boolean f17285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public static Boolean f17286e;

    public final boolean a() {
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "123829866")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("123829866", new Object[]{this})).booleanValue();
        }
        if (f17285d == null) {
            try {
                if (!"true".equals(AEGlobalExperimentSDK.a.A("enable_frame_rate_optimize_v2")) && !f17283b) {
                    z10 = false;
                }
                f17285d = Boolean.valueOf(z10);
                Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
            }
        }
        Boolean bool = f17285d;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean b() {
        VariationSet variationSetB;
        Variation variation;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "596486107")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("596486107", new Object[]{this})).booleanValue();
        }
        try {
            c cVarD = c.d();
            return "1".equals((cVarD == null || (variationSetB = cVarD.b("page@62", "1775790745827")) == null || (variation = variationSetB.getVariation("auto_detect")) == null) ? null : variation.getValueAsString("auto_detect"));
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
            return false;
        }
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-837272561")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-837272561", new Object[]{this})).booleanValue();
        }
        if (f17284c == null) {
            try {
                f17284c = Boolean.valueOf("true".equals(AEGlobalExperimentSDK.a.A("enable_search_image_opt")));
                Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
            }
        }
        Boolean bool = f17284c;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-195968152")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-195968152", new Object[]{this})).booleanValue();
        }
        try {
            return "true".equals(AEGlobalExperimentSDK.a.A("enable_search_main_thread_opt"));
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
            return false;
        }
    }

    public final boolean e() {
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-881606243")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-881606243", new Object[]{this})).booleanValue();
        }
        if (f17286e == null) {
            try {
                if (!"true".equals(AEGlobalExperimentSDK.a.A("enable_search_template_downgrade")) || a41.a.b.d() < 2) {
                    if (!f17283b) {
                        z10 = false;
                    }
                }
                f17286e = Boolean.valueOf(z10);
                Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
            }
        }
        Boolean bool = f17286e;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-17302293")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-17302293", new Object[]{this})).booleanValue();
        }
        try {
            return !"close".equals(AEGlobalExperimentSDK.a.A("enable_thread_change_optimize")) || f17283b;
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
            return false;
        }
    }

    @Nullable
    public final String g() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1532286524")) {
            return (String) iSurgeon.surgeon$dispatch("1532286524", new Object[]{this});
        }
        try {
            obj = Result.constructor-impl(AEGlobalExperimentSDK.a.A("ae_search_sversion_config"));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (String) obj;
    }
}
