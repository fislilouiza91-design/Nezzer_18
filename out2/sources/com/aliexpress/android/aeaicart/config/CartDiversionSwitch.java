package com.aliexpress.android.aeaicart.config;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.Variation;
import com.aliexpress.android.abtest.VariationSet;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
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

    @NotNull
    public static final CartDiversionSwitch a = new CartDiversionSwitch();

    @NotNull
    public static final e b = f.b(new a<Boolean>() { // from class: com.aliexpress.android.aeaicart.config.CartDiversionSwitch$enabled$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m100invoke() {
            Object obj;
            VariationSet variationSetB;
            Variation variation;
            Object obj2 = InitSecurityBridge.BLANK_STRING;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "367024463")) {
                return (Boolean) iSurgeon.surgeon$dispatch("367024463", new Object[]{this});
            }
            if (Log.isLoggable("ae-ai-cart", 3)) {
                return Boolean.FALSE;
            }
            try {
                c cVarD = c.d();
                obj = Result.constructor-impl((cVarD == null || (variationSetB = cVarD.b("ae-ai-cart", "enable")) == null || (variation = variationSetB.getVariation("enable")) == null) ? null : variation.getValueAsString(InitSecurityBridge.BLANK_STRING));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (!Result.isFailure-impl(obj)) {
                obj2 = obj;
            }
            return Boolean.valueOf(true ^ i.a((String) obj2, "0"));
        }
    });

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "444878574") ? ((Boolean) iSurgeon.surgeon$dispatch("444878574", new Object[]{this})).booleanValue() : ((Boolean) b.getValue()).booleanValue();
    }
}
