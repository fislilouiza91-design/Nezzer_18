package com.aliexpress.android.placeorder.ui.half;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.placeorder.types.half.SemiSummaryData;
import com.aliexpress.android.placeorder.ui.floors.semipaynow.SemiPayNowViewModel;
import com.aliexpress.android.placeorder.usecase.half.PromoApplyResult;
import com.aliexpress.android.placeorder.usecase.half.SummaryRefreshScope;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final void a(SemiSummaryPageFragment semiSummaryPageFragment, SemiSummaryData semiSummaryData) {
        View viewFindViewById;
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "730116362")) {
            iSurgeon.surgeon$dispatch("730116362", new Object[]{semiSummaryPageFragment, semiSummaryData});
            return;
        }
        boolean zR2 = semiSummaryPageFragment.R2();
        semiSummaryPageFragment.V2(semiSummaryData);
        com.aliexpress.android.placeorder.usecase.half.j jVarG = zR2 ? com.aliexpress.android.placeorder.usecase.half.f.a.g(semiSummaryData) : null;
        PromoApplyResult promoApplyResultH = jVarG != null ? com.aliexpress.android.placeorder.usecase.half.f.a.h(jVarG.a()) : null;
        semiSummaryPageFragment.U2();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-909657357")) {
            viewFindViewById = (View) iSurgeon2.surgeon$dispatch("-909657357", new Object[]{semiSummaryPageFragment});
        } else {
            LinearLayout linearLayoutQ2 = semiSummaryPageFragment.Q2();
            viewFindViewById = linearLayoutQ2 != null ? linearLayoutQ2.findViewById(2131366316) : null;
        }
        if (promoApplyResultH != null && com.aliexpress.android.placeorder.usecase.half.g.a(promoApplyResultH) == SummaryRefreshScope.PROMO_ONLY && viewFindViewById != null) {
            l.g(viewFindViewById, jVarG != null ? jVarG.b() : null);
            return;
        }
        semiSummaryPageFragment.P2();
        semiSummaryPageFragment.S2();
        if (promoApplyResultH == PromoApplyResult.SUCCESS) {
            Context context = semiSummaryPageFragment.getContext();
            if (jVarG != null && (strB = jVarG.b()) != null) {
                if (w.E(strB)) {
                    strB = null;
                }
                if (strB != null) {
                    c90.c.a aVarB = new c90.c.a().b(context);
                    String string = context != null ? context.getString(2131890329) : null;
                    if (string == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    Toast toastA = aVarB.d(string).c(strB).a();
                    if (toastA != null) {
                        toastA.show();
                    }
                }
            }
            try {
                semiSummaryPageFragment.getParentFragmentManager().P();
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public static final List b(List list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-757610375")) {
            return (List) iSurgeon.surgeon$dispatch("-757610375", new Object[]{list, Boolean.valueOf(z)});
        }
        if (!z) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!(((IAncItemModel) obj) instanceof SemiPayNowViewModel)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final String c(List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-484633090") ? (String) iSurgeon.surgeon$dispatch("-484633090", new Object[]{list}) : y.N(list, (String) null, "[", "]", new kv1.l<IAncItemModel, CharSequence>() { // from class: com.aliexpress.android.placeorder.ui.half.SemiSummaryPageFragmentKt$stickyDigest$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final CharSequence invoke(@NotNull IAncItemModel iAncItemModel) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1442932875")) {
                    return (CharSequence) iSurgeon2.surgeon$dispatch("1442932875", new Object[]{this, iAncItemModel});
                }
                kotlin.jvm.internal.i.f(iAncItemModel, "it");
                return iAncItemModel.getClass().getSimpleName();
            }
        }, 25);
    }
}
