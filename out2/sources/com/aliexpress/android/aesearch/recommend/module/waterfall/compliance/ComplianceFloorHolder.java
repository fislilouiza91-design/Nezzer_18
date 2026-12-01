package com.aliexpress.android.aesearch.recommend.module.waterfall.compliance;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.viewgroup.FelinFooterView;
import com.alibaba.global.payment.ui.widgets.n;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.android.aeaicart.ui.dialog.b0;
import com.aliexpress.android.aehome.modules.topBar.ui.CoinEntryView;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$2;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$3;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import dt.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yy.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/waterfall/compliance/ComplianceFloorHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ComplianceFloorHolder extends BaseViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final int j = Color.parseColor("#191919");
    public static final int k = Color.parseColor(CoinEntryView.PILL_BG_HEX);

    @Nullable
    public final x0 a;

    @NotNull
    public final RcmdTabPageFragment$registerDelegate$2 b;

    @NotNull
    public final RcmdTabPageFragment$registerDelegate$3 c;

    @NotNull
    public final TextView d;

    @NotNull
    public final FrameLayout e;

    @NotNull
    public final FelinFooterView f;

    @NotNull
    public final LinearLayout g;

    @NotNull
    public final FrameLayout h;

    @Nullable
    public AHERootView i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComplianceFloorHolder(@NotNull View view, @Nullable x0 x0Var, @NotNull RcmdTabPageFragment$registerDelegate$2 rcmdTabPageFragment$registerDelegate$2, @NotNull RcmdTabPageFragment$registerDelegate$3 rcmdTabPageFragment$registerDelegate$3) {
        super(view);
        i.f(rcmdTabPageFragment$registerDelegate$2, "onViewMoreClicked");
        i.f(rcmdTabPageFragment$registerDelegate$3, "onRefreshClicked");
        this.a = x0Var;
        this.b = rcmdTabPageFragment$registerDelegate$2;
        this.c = rcmdTabPageFragment$registerDelegate$3;
        View viewFindViewById = view.findViewById(2131362874);
        i.e(viewFindViewById, "view.findViewById(R.id.compliance_view_more_btn)");
        TextView textView = (TextView) viewFindViewById;
        this.d = textView;
        View viewFindViewById2 = view.findViewById(2131362871);
        i.e(viewFindViewById2, "view.findViewById(R.id.c…liance_loading_container)");
        this.e = (FrameLayout) viewFindViewById2;
        FelinFooterView felinFooterViewFindViewById = view.findViewById(2131362872);
        i.e(felinFooterViewFindViewById, "view.findViewById(R.id.compliance_loading_felin)");
        this.f = felinFooterViewFindViewById;
        View viewFindViewById3 = view.findViewById(2131362868);
        i.e(viewFindViewById3, "view.findViewById(R.id.compliance_error_container)");
        this.g = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131362873);
        i.e(viewFindViewById4, "view.findViewById(R.id.compliance_refresh_btn)");
        TextView textView2 = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(2131362867);
        i.e(viewFindViewById5, "view.findViewById(R.id.compliance_ahe_container)");
        this.h = (FrameLayout) viewFindViewById5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1097549023")) {
            iSurgeon.surgeon$dispatch("1097549023", new Object[]{this});
        } else {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(j);
            gradientDrawable.setCornerRadius(48.0f);
            textView.setBackground(gradientDrawable);
            textView.setOnClickListener(new n(this, 3));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1416788142")) {
            iSurgeon2.surgeon$dispatch("-1416788142", new Object[]{this});
            return;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(k);
        gradientDrawable2.setCornerRadius(300.0f);
        textView2.setBackground(gradientDrawable2);
        textView2.setOnClickListener(new b0(this, 3));
    }

    public static void S(ComplianceFloorHolder complianceFloorHolder, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "700282458")) {
            iSurgeon.surgeon$dispatch("700282458", new Object[]{complianceFloorHolder, view});
            return;
        }
        i.f(complianceFloorHolder, "this$0");
        complianceFloorHolder.g.setVisibility(8);
        complianceFloorHolder.e.setVisibility(0);
        complianceFloorHolder.f.setStatus(3);
        complianceFloorHolder.c.invoke();
    }

    public static void T(ComplianceFloorHolder complianceFloorHolder, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1203353775")) {
            iSurgeon.surgeon$dispatch("1203353775", new Object[]{complianceFloorHolder, view});
            return;
        }
        i.f(complianceFloorHolder, "this$0");
        complianceFloorHolder.d.setVisibility(8);
        complianceFloorHolder.e.setVisibility(0);
        complianceFloorHolder.f.setStatus(3);
        complianceFloorHolder.g.setVisibility(8);
        complianceFloorHolder.b.invoke();
    }

    public final JSONObject U(String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "417667688")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("417667688", new Object[]{this, str});
        }
        if (str == null || str.length() == 0) {
            return new JSONObject();
        }
        try {
            obj = Result.constructor-impl(JSON.parseObject(str));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder
    public final void bind(@Nullable a aVar, int i, @Nullable List<? extends Object> list) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "89113393")) {
            iSurgeon.surgeon$dispatch("89113393", new Object[]{this, aVar, Integer.valueOf(i), list});
            return;
        }
        AHETemplateItem aHETemplateItemL = null;
        b bVar = aVar instanceof b ? (b) aVar : null;
        if (bVar == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-2086641150");
        TextView textView = this.d;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-2086641150", new Object[]{this, bVar});
        } else {
            boolean zV0 = bVar.V0();
            LinearLayout linearLayout = this.g;
            FelinFooterView felinFooterView = this.f;
            FrameLayout frameLayout = this.e;
            if (zV0) {
                textView.setVisibility(8);
                frameLayout.setVisibility(8);
                felinFooterView.setStatus(0);
                linearLayout.setVisibility(8);
            } else if (bVar.U0()) {
                textView.setVisibility(8);
                frameLayout.setVisibility(8);
                felinFooterView.setStatus(0);
                linearLayout.setVisibility(0);
            } else if (bVar.W0()) {
                textView.setVisibility(8);
                frameLayout.setVisibility(0);
                felinFooterView.setStatus(3);
                linearLayout.setVisibility(8);
            } else if (bVar.X0()) {
                textView.setVisibility(0);
                frameLayout.setVisibility(8);
                felinFooterView.setStatus(0);
                linearLayout.setVisibility(8);
            } else {
                textView.setVisibility(8);
                frameLayout.setVisibility(8);
                felinFooterView.setStatus(0);
                linearLayout.setVisibility(8);
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1804608095")) {
            iSurgeon3.surgeon$dispatch("1804608095", new Object[]{this, bVar});
        } else {
            String strF = bVar.T0().f();
            if (strF.length() == 0) {
                strF = "View more";
            }
            textView.setText(strF);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-840117173")) {
            iSurgeon4.surgeon$dispatch("-840117173", new Object[]{this, bVar});
            return;
        }
        kz.a aVarT0 = bVar.T0();
        x0 x0Var = this.a;
        if (x0Var == null) {
            return;
        }
        boolean zT = t.t(aVarT0.c(), IGlobalHouyiService.Constant.TYPE_AHE, false);
        FrameLayout frameLayout2 = this.h;
        if (!zT) {
            frameLayout2.setVisibility(8);
            return;
        }
        if (aVarT0.d().length() == 0) {
            frameLayout2.setVisibility(8);
            return;
        }
        try {
            AHETemplateItem aHETemplateItem = new AHETemplateItem();
            aHETemplateItem.templateUrl = aVarT0.d();
            aHETemplateItem.version = aVarT0.e();
            aHETemplateItem.name = aVarT0.c();
            AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
            if (aHETemplateItemF == null) {
                AHEngine aHEngineH = x0Var.h();
                if (aHEngineH != null) {
                    aHETemplateItemL = aHEngineH.l(aHETemplateItem);
                }
            } else {
                aHETemplateItemL = aHETemplateItemF;
            }
            if (aHETemplateItemL == null) {
                frameLayout2.setVisibility(8);
                return;
            }
            frameLayout2.setVisibility(0);
            if (this.i == null) {
                f0 f0VarK = x0Var.k(frameLayout2.getContext(), aHETemplateItemL);
                if (!f0VarK.c() && (obj = f0VarK.a) != null) {
                    this.i = (AHERootView) obj;
                    frameLayout2.removeAllViews();
                    frameLayout2.addView(this.i);
                }
                frameLayout2.setVisibility(8);
                return;
            }
            AHERootView aHERootView = this.i;
            if (aHERootView == null) {
                return;
            }
            aHERootView.setAHETemplateItem(aHETemplateItemL);
            if (x0Var.s(frameLayout2.getContext(), U(aVarT0.b()), aHERootView, getBindingAdapterPosition(), new AHERenderOptions.a().a()).c()) {
                frameLayout2.setVisibility(8);
            }
        } catch (Exception unused) {
            frameLayout2.setVisibility(8);
        }
    }
}
