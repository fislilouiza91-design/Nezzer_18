package com.aliexpress.android.placeorder.ui.half;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class SemiSummaryPageFragment$renderLines$renderContext$1 extends FunctionReferenceImpl implements kv1.p<String, String, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public SemiSummaryPageFragment$renderLines$renderContext$1(Object obj) {
        super(2, obj, SemiSummaryPageFragment.class, "onPromoApply", "onPromoApply(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, (String) obj2);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1360755260")) {
            iSurgeon.surgeon$dispatch("1360755260", new Object[]{this, str, str2});
        } else {
            kotlin.jvm.internal.i.f(str, "p0");
            SemiSummaryPageFragment.N2((SemiSummaryPageFragment) ((CallableReference) this).receiver, str, str2);
        }
    }
}
