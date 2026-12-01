package com.aliexpress.android.placeorder.ui.half;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.half.SemiSummaryData;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class SemiSummaryPageFragment$renderLines$renderContext$2 extends FunctionReferenceImpl implements kv1.q<Integer, SemiSummaryData.SummaryLine, SemiSummaryData.LineBlock, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public SemiSummaryPageFragment$renderLines$renderContext$2(Object obj) {
        super(3, obj, SemiSummaryPageFragment.class, "onSummaryLineJump", "onSummaryLineJump(ILcom/aliexpress/android/placeorder/types/half/SemiSummaryData$SummaryLine;Lcom/aliexpress/android/placeorder/types/half/SemiSummaryData$LineBlock;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke(((Number) obj).intValue(), (SemiSummaryData.SummaryLine) obj2, (SemiSummaryData.LineBlock) obj3);
        return kotlin.l.a;
    }

    public final void invoke(int i, @NotNull SemiSummaryData.SummaryLine summaryLine, @NotNull SemiSummaryData.LineBlock lineBlock) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2101365307")) {
            iSurgeon.surgeon$dispatch("-2101365307", new Object[]{this, Integer.valueOf(i), summaryLine, lineBlock});
            return;
        }
        kotlin.jvm.internal.i.f(summaryLine, "p1");
        kotlin.jvm.internal.i.f(lineBlock, "p2");
        SemiSummaryPageFragment.O2((SemiSummaryPageFragment) ((CallableReference) this).receiver, i, summaryLine, lineBlock);
    }
}
