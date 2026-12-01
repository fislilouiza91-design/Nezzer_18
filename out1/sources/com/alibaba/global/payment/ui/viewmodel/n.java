package com.alibaba.global.payment.ui.viewmodel;

import android.text.TextUtils;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.pojo.TrackItem;
import com.alibaba.global.payment.ui.pojo.BottomSectionModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n extends hk.c implements hk.d, com.alibaba.global.payment.sdk.viewmodel.v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f11780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C0250e0<BottomSectionModel> f11781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f11783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String f11784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public String f11785i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(@NotNull IDMComponent iDMComponent, @Nullable String str) {
        super(iDMComponent, "native$payBottomSection");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11779c = iDMComponent;
        this.f11780d = str;
        this.f11781e = new C0250e0<>();
        this.f11782f = new C0250e0<>();
        this.f11783g = "SUMMARY_CLICK";
        this.f11784h = "PAYNOW_CLICK";
    }

    @Override // hk.c
    @Nullable
    public final TrackItem P0(@Nullable String str) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1403961371")) {
            return (TrackItem) iSurgeon.surgeon$dispatch("1403961371", new Object[]{this, str});
        }
        String str2 = this.f11785i;
        boolean zA = kotlin.jvm.internal.i.a(str2, this.f11784h);
        IDMComponent iDMComponent = this.f11779c;
        if (zA) {
            jSONObject = iDMComponent.getFields().getJSONObject("button");
        } else {
            jSONObject = kotlin.jvm.internal.i.a(str2, this.f11783g) ? iDMComponent.getFields().getJSONObject("orderSummary") : null;
        }
        if (TextUtils.isEmpty(str) || jSONObject == null || !(!jSONObject.isEmpty())) {
            return null;
        }
        return S0(jSONObject).get(str);
    }

    @NotNull
    public final IDMComponent X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-384736287") ? (IDMComponent) iSurgeon.surgeon$dispatch("-384736287", new Object[]{this}) : this.f11779c;
    }

    @Nullable
    public final String Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1220263030") ? (String) iSurgeon.surgeon$dispatch("-1220263030", new Object[]{this}) : this.f11780d;
    }

    @NotNull
    public final C0250e0<BottomSectionModel> Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "754443502") ? (C0250e0) iSurgeon.surgeon$dispatch("754443502", new Object[]{this}) : this.f11781e;
    }

    public final void a1() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1195929218")) {
            iSurgeon.surgeon$dispatch("-1195929218", new Object[]{this});
            return;
        }
        try {
            obj = Result.constructor-impl((BottomSectionModel) JSON.parseObject(this.f11779c.getFields().toString(), BottomSectionModel.class));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        if (Result.isSuccess-impl(obj)) {
            this.f11781e.j((BottomSectionModel) obj);
        }
    }

    public final void b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-986144469")) {
            iSurgeon.surgeon$dispatch("-986144469", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon2, "1695979420") ? (C0250e0) iSurgeon2.surgeon$dispatch("1695979420", new Object[]{this}) : this.f11782f).j(new com.alibaba.arch.lifecycle.b<>(this));
        this.f11785i = this.f11784h;
        V0("click", null);
        String str = sj.f.f15911c;
        if (str == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        String strE = fk.a.f13387a.e();
        TrackItem trackItemP0 = P0("click");
        com.alibaba.global.payment.sdk.util.p.b(str, strE, trackItemP0 != null ? trackItemP0.getTrackParams() : null);
    }

    public final void c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1221857373")) {
            iSurgeon.surgeon$dispatch("-1221857373", new Object[]{this});
        } else {
            this.f11785i = this.f11783g;
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.v
    public final LiveData g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1695979420") ? (C0250e0) iSurgeon.surgeon$dispatch("1695979420", new Object[]{this}) : this.f11782f;
    }
}
