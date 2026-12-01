package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeRepository;
import com.aliexpress.android.placeorder.types.summary.SummaryData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent a;

    @NotNull
    public final d80.g b;

    public i(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull d80.g gVar) {
        kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
        kotlin.jvm.internal.i.f(gVar, "eventHub");
        this.a = iGalaxyComponent;
        this.b = gVar;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1702502705")) {
            iSurgeon.surgeon$dispatch("-1702502705", new Object[]{this});
            return;
        }
        IGalaxyComponent iGalaxyComponent = this.a;
        JSONObject fields = iGalaxyComponent.getFields();
        String string = fields != null ? fields.getString("useCouponCodeStatus") : null;
        if (string == null) {
            return;
        }
        JSONObject fields2 = iGalaxyComponent.getFields();
        String string2 = fields2 != null ? fields2.getString("tips") : null;
        JSONObject fields3 = iGalaxyComponent.getFields();
        String string3 = fields3 != null ? fields3.getString(CouponCodeRepository.VIEW_FIELDS_COUPON_CODE) : null;
        String str = InitSecurityBridge.BLANK_STRING;
        if (string3 == null) {
            string3 = InitSecurityBridge.BLANK_STRING;
        }
        if (string.equalsIgnoreCase("success")) {
            ke.i.E("Page_PlaceOrder", "ApplyPromoCodeSuccess", "a1z65.placeorder.applypromocodesuccess.0", i0.k(new Pair[]{new Pair("promoCode", string3)}));
        } else if (string.equalsIgnoreCase("failed")) {
            Pair pair = new Pair("promoCode", string3);
            if (string2 != null) {
                str = string2;
            }
            ke.i.E("Page_PlaceOrder", "ApplyPromoCodeFailed", "a1z65.placeorder.applypromocodefailed.0", i0.k(new Pair[]{pair, new Pair("tips", str)}));
        }
        SummaryData.PromoCodeApplyRet promoCodeApplyRet = new SummaryData.PromoCodeApplyRet();
        promoCodeApplyRet.usePromoCodeStatus = string;
        promoCodeApplyRet.promoTip = string2;
        this.b.a(new e80.a.j("code_dialog_event_v3", 0, promoCodeApplyRet));
    }
}
