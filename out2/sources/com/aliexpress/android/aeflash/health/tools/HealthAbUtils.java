package com.aliexpress.android.aeflash.health.tools;

import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.Variation;
import com.aliexpress.android.abtest.VariationSet;
import com.aliexpress.module.update.service.IUpdateService;
import kotlin.Result;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HealthAbUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final HealthAbUtils a = new HealthAbUtils();
    public static final SharedPreferences b;

    @NotNull
    public static final kotlin.e c;
    public static final int d;
    public static final boolean e;
    public static final boolean f;

    static {
        SharedPreferences sharedPreferences = com.aidc.immortal.a.a.getSharedPreferences("safemode_native", 0);
        b = sharedPreferences;
        c = f.b(new kv1.a<Integer>() { // from class: com.aliexpress.android.aeflash.health.tools.HealthAbUtils$deviceLevel$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m170invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "727114748")) {
                    return (Integer) iSurgeon.surgeon$dispatch("727114748", new Object[]{this});
                }
                IUpdateService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IUpdateService.class);
                return Integer.valueOf(serviceInstance != null ? serviceInstance.getDeviceLevel() : 0);
            }
        });
        int i = sharedPreferences.getInt("frame_scroll_opt", 0);
        d = i;
        e = (i & 1) != 0;
        f = (i & 4) != 0;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-268491192") ? ((Boolean) iSurgeon.surgeon$dispatch("-268491192", new Object[]{this})).booleanValue() : e;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1109593243")) {
            return ((Long) iSurgeon.surgeon$dispatch("1109593243", new Object[]{this})).longValue();
        }
        try {
            VariationSet variationSetB = vf0.c.d().b("page@1", "1757583903061");
            if (variationSetB == null) {
                return 0L;
            }
            return variationSetB.getExperimentBucketId();
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return 0L;
        }
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1528428412")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1528428412", new Object[]{this})).longValue();
        }
        try {
            VariationSet variationSetB = vf0.c.d().b("page@1", "1756800036523");
            if (variationSetB == null) {
                return 0L;
            }
            return variationSetB.getExperimentBucketId();
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return 0L;
        }
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "752774012") ? ((Integer) iSurgeon.surgeon$dispatch("752774012", new Object[]{this})).intValue() : d;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1573635764") ? ((Boolean) iSurgeon.surgeon$dispatch("1573635764", new Object[]{this})).booleanValue() : f;
    }

    public final void f() {
        SharedPreferences.Editor editorPutInt;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716245793")) {
            iSurgeon.surgeon$dispatch("1716245793", new Object[]{this});
            return;
        }
        SharedPreferences.Editor editorEdit = b.edit();
        if (editorEdit == null || (editorPutInt = editorEdit.putInt("frame_scroll_opt", 0)) == null) {
            return;
        }
        editorPutInt.commit();
    }

    public final void g() {
        SharedPreferences.Editor editorPutInt;
        int valueAsInt = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1599973687")) {
            iSurgeon.surgeon$dispatch("-1599973687", new Object[]{this});
            return;
        }
        try {
            VariationSet variationSetB = vf0.c.d().b("ae_android", "scroll_opt");
            if (variationSetB == null) {
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            Variation variation = variationSetB.getVariation(i.l(Integer.valueOf(InstrumentAPI.support(iSurgeon2, "-2045903392") ? ((Integer) iSurgeon2.surgeon$dispatch("-2045903392", new Object[]{a})).intValue() : ((Number) c.getValue()).intValue()), "flag_"));
            if (variation == null) {
                variation = variationSetB.getVariation("flag");
            }
            if (variation != null) {
                valueAsInt = variation.getValueAsInt(0);
            }
            SharedPreferences.Editor editorEdit = b.edit();
            Boolean boolValueOf = null;
            if (editorEdit != null && (editorPutInt = editorEdit.putInt("frame_scroll_opt", valueAsInt)) != null) {
                boolValueOf = Boolean.valueOf(editorPutInt.commit());
            }
            Result.constructor-impl(boolValueOf);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
