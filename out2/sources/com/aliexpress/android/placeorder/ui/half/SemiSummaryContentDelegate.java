package com.aliexpress.android.placeorder.ui.half;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.placeorder.types.half.SemiSummaryData;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SemiSummaryContentDelegate extends com.aliexpress.android.placeorder.ui.h<m> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // st.a
    @NotNull
    public final ANCHolder<m> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-287726589")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-287726589", new Object[]{this, viewGroup});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
        linearLayout.setId(2131366313);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new ANCHolder<m>(linearLayout) { // from class: com.aliexpress.android.placeorder.ui.half.SemiSummaryContentDelegate.create.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ LinearLayout a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(linearLayout);
                this.a = linearLayout;
            }

            @Override // com.aliexpress.anc.core.container.vh.ANCHolder
            public final void onBind(dt.a aVar) {
                List<SemiSummaryData.SummaryLine> list;
                int i = 0;
                m mVar = (m) aVar;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "328299613")) {
                    iSurgeon2.surgeon$dispatch("328299613", new Object[]{this, mVar});
                    return;
                }
                if (mVar == null) {
                    return;
                }
                LinearLayout linearLayout2 = this.a;
                linearLayout2.removeAllViews();
                mVar.a1().invoke(linearLayout2);
                SemiSummaryData semiSummaryDataC1 = mVar.c1();
                if (semiSummaryDataC1 == null || (list = semiSummaryDataC1.summaryLines) == null) {
                    return;
                }
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        kotlin.collections.r.l();
                        throw null;
                    }
                    SemiSummaryData.SummaryLine summaryLine = (SemiSummaryData.SummaryLine) obj;
                    Context context = linearLayout2.getContext();
                    kotlin.jvm.internal.i.e(context, "content.context");
                    kotlin.jvm.internal.i.e(summaryLine, "line");
                    linearLayout2.addView(SemiSummaryLineBuilderKt.b(context, summaryLine, i, mVar.b1()));
                    i = i2;
                }
            }
        };
    }
}
