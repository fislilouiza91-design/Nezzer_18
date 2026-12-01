package com.aliexpress.android.placeorder.ui.popup;

import android.view.View;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity$showBenefitDialog$6;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity$showBenefitDialog$7;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity$showBenefitDialog$helper$1;
import com.aliexpress.android.placeorder.ui.ahe.AHEAeTradePageEventEventHandler;
import com.aliexpress.framework.base.AEBasicActivity;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m implements AHEAeTradePageEventEventHandler.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final PlaceOrderActivity a;

    @NotNull
    public final PlaceOrderActivity$showBenefitDialog$helper$1 b;

    @NotNull
    public final x0 c;

    public m(@NotNull PlaceOrderActivity placeOrderActivity, @NotNull PlaceOrderActivity$showBenefitDialog$helper$1 placeOrderActivity$showBenefitDialog$helper$1) {
        this.a = placeOrderActivity;
        this.b = placeOrderActivity$showBenefitDialog$helper$1;
        x0 x0Var = new x0(com.lazada.msg.ui.component.translationpanel.i.a("placeorder", true));
        x0Var.n(AHEAeTradePageEventEventHandler.AHE_EVENT_AETRADEPAGEEVENT, new AHEAeTradePageEventEventHandler(this));
        this.c = x0Var;
    }

    public static void a(PlaceOrderActivity$showBenefitDialog$6 placeOrderActivity$showBenefitDialog$6) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1628179139")) {
            iSurgeon.surgeon$dispatch("1628179139", new Object[]{placeOrderActivity$showBenefitDialog$6});
        } else {
            placeOrderActivity$showBenefitDialog$6.invoke();
        }
    }

    public static void b(m mVar, JSONObject jSONObject, FrameLayout frameLayout, int i, PlaceOrderActivity$showBenefitDialog$6 placeOrderActivity$showBenefitDialog$6, PlaceOrderActivity$showBenefitDialog$7 placeOrderActivity$showBenefitDialog$7, d5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1900596282")) {
            iSurgeon.surgeon$dispatch("-1900596282", new Object[]{mVar, jSONObject, frameLayout, Integer.valueOf(i), placeOrderActivity$showBenefitDialog$6, placeOrderActivity$showBenefitDialog$7, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(mVar, "this$0");
        ArrayList arrayList = cVar.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            Object obj = arrayList.get(0);
            kotlin.jvm.internal.i.e(obj, "items[0]");
            mVar.c(jSONObject, (AHETemplateItem) obj, frameLayout, i, placeOrderActivity$showBenefitDialog$6);
        } else {
            frameLayout.setVisibility(8);
            if (placeOrderActivity$showBenefitDialog$7 != null) {
                placeOrderActivity$showBenefitDialog$7.invoke();
            }
        }
    }

    public final void c(JSONObject jSONObject, AHETemplateItem aHETemplateItem, FrameLayout frameLayout, int i, final PlaceOrderActivity$showBenefitDialog$6 placeOrderActivity$showBenefitDialog$6) {
        final int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-822393878")) {
            iSurgeon.surgeon$dispatch("-822393878", new Object[]{this, jSONObject, aHETemplateItem, frameLayout, Integer.valueOf(i), placeOrderActivity$showBenefitDialog$6});
            return;
        }
        AEBasicActivity aEBasicActivity = this.a;
        x0 x0Var = this.c;
        f0 f0VarD = x0Var.d(aEBasicActivity, frameLayout, aHETemplateItem);
        kotlin.jvm.internal.i.e(f0VarD, "engineRouter.createView(context, container, item)");
        AHERootView aHERootView = (AHERootView) f0VarD.a;
        if (aHERootView != null) {
            int iF = i != 0 ? i : o6.d.f();
            View.MeasureSpec.makeMeasureSpec(aEBasicActivity.getResources().getDisplayMetrics().heightPixels, Integer.MIN_VALUE);
            this.c.r(aEBasicActivity, jSONObject, aHERootView, iF, o6.d.e(), (Object) null);
            x0Var.h().F(aHERootView);
            frameLayout.addView(aHERootView);
            frameLayout.post(new Runnable() { // from class: com.aliexpress.android.placeorder.ui.popup.k
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i2) {
                        case 0:
                            m.a((PlaceOrderActivity$showBenefitDialog$6) placeOrderActivity$showBenefitDialog$6);
                            break;
                        case 1:
                            ((com.facebook.internal.n.a) placeOrderActivity$showBenefitDialog$6).onCompleted();
                            break;
                        default:
                            zl0.e.e((zl0.e) placeOrderActivity$showBenefitDialog$6);
                            break;
                    }
                }
            });
        }
    }

    public final void d(@NotNull final FrameLayout frameLayout, @NotNull final JSONObject jSONObject, @NotNull d80.j jVar, final int i, @Nullable final PlaceOrderActivity$showBenefitDialog$6 placeOrderActivity$showBenefitDialog$6, @Nullable final PlaceOrderActivity$showBenefitDialog$7 placeOrderActivity$showBenefitDialog$7) {
        char c;
        char c2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1388739171")) {
            iSurgeon.surgeon$dispatch("-1388739171", new Object[]{this, frameLayout, jSONObject, jVar, Integer.valueOf(i), placeOrderActivity$showBenefitDialog$6, placeOrderActivity$showBenefitDialog$7});
            return;
        }
        try {
            long j = Long.parseLong(jVar.c());
            AHETemplateItem aHETemplateItem = new AHETemplateItem();
            aHETemplateItem.name = jVar.a();
            aHETemplateItem.templateUrl = jVar.b();
            aHETemplateItem.version = j;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-612828767")) {
                iSurgeon2.surgeon$dispatch("-612828767", new Object[]{this, jSONObject, aHETemplateItem, frameLayout, Integer.valueOf(i), placeOrderActivity$showBenefitDialog$6, placeOrderActivity$showBenefitDialog$7});
                return;
            }
            x0 x0Var = this.c;
            AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
            if (aHETemplateItemF != null) {
                c = 6;
                c2 = 5;
                if (aHETemplateItemF.version == aHETemplateItem.version) {
                    c(jSONObject, aHETemplateItemF, frameLayout, i, placeOrderActivity$showBenefitDialog$6);
                    return;
                }
            } else {
                c = 6;
                c2 = 5;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon3, "538816508")) {
                x0Var.o(new d5.g() { // from class: com.aliexpress.android.placeorder.ui.popup.l
                    public final void onNotificationListener(d5.c cVar) {
                        PlaceOrderActivity$showBenefitDialog$6 placeOrderActivity$showBenefitDialog$8 = placeOrderActivity$showBenefitDialog$6;
                        m.b(this.a, jSONObject, frameLayout, i, placeOrderActivity$showBenefitDialog$8, placeOrderActivity$showBenefitDialog$7, cVar);
                    }
                });
                x0Var.e(r.c(new AHETemplateItem[]{aHETemplateItem}));
                return;
            }
            Integer numValueOf = Integer.valueOf(i);
            Object[] objArr = new Object[7];
            objArr[0] = this;
            objArr[1] = jSONObject;
            objArr[2] = aHETemplateItem;
            objArr[3] = frameLayout;
            objArr[4] = numValueOf;
            objArr[c2] = placeOrderActivity$showBenefitDialog$6;
            objArr[c] = placeOrderActivity$showBenefitDialog$7;
            iSurgeon3.surgeon$dispatch("538816508", objArr);
        } catch (NumberFormatException unused) {
            frameLayout.setVisibility(8);
            if (placeOrderActivity$showBenefitDialog$7 != null) {
                placeOrderActivity$showBenefitDialog$7.invoke();
            }
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.ahe.AHEAeTradePageEventEventHandler.b
    public final void k(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1466980796")) {
            iSurgeon.surgeon$dispatch("1466980796", new Object[]{this, str, null});
            return;
        }
        if (str.equals(AHEAeTradePageEventEventHandler.AHE_EVENT_DISMISS)) {
            try {
                invoke();
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }
}
