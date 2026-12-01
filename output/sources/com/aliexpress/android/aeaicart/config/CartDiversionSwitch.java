package com.aliexpress.android.aeaicart.config;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.Variation;
import com.aliexpress.android.abtest.VariationSet;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import vf0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CartDiversionSwitch {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final CartDiversionSwitch f16430a = new CartDiversionSwitch();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final e f16431b = f.b(new a<Boolean>() { // from class: com.aliexpress.android.aeaicart.config.CartDiversionSwitch$enabled$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kv1.a
        @NotNull
        public final Boolean invoke() {
            Object objM197constructorimpl;
            VariationSet variationSetB;
            Variation variation;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "367024463")) {
                return (Boolean) iSurgeon.surgeon$dispatch("367024463", new Object[]{this});
            }
            if (Log.isLoggable("ae-ai-cart", 3)) {
                return Boolean.FALSE;
            }
            try {
                c cVarD = c.d();
                objM197constructorimpl = Result.m197constructorimpl((cVarD == null || (variationSetB = cVarD.b("ae-ai-cart", "enable")) == null || (variation = variationSetB.getVariation("enable")) == null) ? null : variation.getValueAsString(""));
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
            }
            return Boolean.valueOf(true ^ i.a((String) (Result.m203isFailureimpl(objM197constructorimpl) ? "" : objM197constructorimpl), "0"));
        }
    });

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "444878574") ? ((Boolean) iSurgeon.surgeon$dispatch("444878574", new Object[]{this})).booleanValue() : ((Boolean) f16431b.getValue()).booleanValue();
    }
}
