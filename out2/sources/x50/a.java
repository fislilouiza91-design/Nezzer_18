package x50;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$autoExposureAllowedProvider$1;
import com.taobao.orange.OrangeConfig;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @Nullable
    public static AIProductDetailFragment$autoExposureAllowedProvider$1 b;

    public final void a(@NotNull AIProductDetailFragment$autoExposureAllowedProvider$1 aIProductDetailFragment$autoExposureAllowedProvider$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "969030174")) {
            iSurgeon.surgeon$dispatch("969030174", new Object[]{this, aIProductDetailFragment$autoExposureAllowedProvider$1});
        } else {
            i.f(aIProductDetailFragment$autoExposureAllowedProvider$1, "provider");
            b = aIProductDetailFragment$autoExposureAllowedProvider$1;
        }
    }

    public final boolean b() {
        AIProductDetailFragment$autoExposureAllowedProvider$1 aIProductDetailFragment$autoExposureAllowedProvider$1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-472769373")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-472769373", new Object[]{this})).booleanValue();
        }
        if (c() && (aIProductDetailFragment$autoExposureAllowedProvider$1 = b) != null) {
            return ((Boolean) aIProductDetailFragment$autoExposureAllowedProvider$1.invoke()).booleanValue();
        }
        return true;
    }

    public final boolean c() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1659601396")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1659601396", new Object[]{this})).booleanValue();
        }
        try {
            obj = Result.constructor-impl(Boolean.valueOf(true ^ "false".equalsIgnoreCase(OrangeConfig.getInstance().getConfig("ae_detail_switches", "cacheExposureGateEnable", "true"))));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Boolean bool = Boolean.TRUE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final void d(@NotNull AIProductDetailFragment$autoExposureAllowedProvider$1 aIProductDetailFragment$autoExposureAllowedProvider$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "586928741")) {
            iSurgeon.surgeon$dispatch("586928741", new Object[]{this, aIProductDetailFragment$autoExposureAllowedProvider$1});
            return;
        }
        i.f(aIProductDetailFragment$autoExposureAllowedProvider$1, "provider");
        if (b == aIProductDetailFragment$autoExposureAllowedProvider$1) {
            b = null;
        }
    }
}
