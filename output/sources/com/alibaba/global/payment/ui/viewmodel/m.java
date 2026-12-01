package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.widgets.BonusChannel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.LinkedHashMap;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m extends hk.c implements com.alibaba.global.payment.sdk.viewmodel.t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final androidx.p004lifecycle.e0<com.alibaba.arch.lifecycle.b<hk.a>> f13890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final BonusChannel f13891d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(@NotNull IDMComponent component) {
        Object objM197constructorimpl;
        super(component, "native$bonusArea");
        kotlin.jvm.internal.i.f(component, "component");
        this.f13890c = new androidx.p004lifecycle.e0<>();
        try {
            JSONObject jSONObject = component.getFields().getJSONObject("bonusChannel");
            objM197constructorimpl = Result.m197constructorimpl(jSONObject != null ? (BonusChannel) jSONObject.toJavaObject(BonusChannel.class) : null);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        this.f13891d = (BonusChannel) (Result.m203isFailureimpl(objM197constructorimpl) ? null : objM197constructorimpl);
    }

    public final void X0(double d12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1467305855")) {
            iSurgeon.surgeon$dispatch("1467305855", new Object[]{this, Double.valueOf(d12)});
            return;
        }
        BonusChannel bonusChannel = this.f13891d;
        BonusChannel.StringMoneyVO stringMoneyVO = bonusChannel != null ? bonusChannel.amount : null;
        if (stringMoneyVO != null) {
            stringMoneyVO.amount = String.valueOf(d12);
        }
        getData().writeFields("bonusChannel", bonusChannel);
        B0().j(new com.alibaba.arch.lifecycle.b<>(this));
    }

    @Nullable
    public final BonusChannel Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-318909161") ? (BonusChannel) iSurgeon.surgeon$dispatch("-318909161", new Object[]{this}) : this.f13891d;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.t
    @NotNull
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public final androidx.p004lifecycle.e0<com.alibaba.arch.lifecycle.b<hk.a>> B0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1135698864") ? (androidx.p004lifecycle.e0) iSurgeon.surgeon$dispatch("1135698864", new Object[]{this}) : this.f13890c;
    }

    public final void a1(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1476841383")) {
            iSurgeon.surgeon$dispatch("1476841383", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        BonusChannel bonusChannel = this.f13891d;
        if (bonusChannel != null) {
            bonusChannel.isSelected = z12;
        }
        getData().writeFields("bonusChannel", bonusChannel);
        B0().j(new com.alibaba.arch.lifecycle.b<>(this));
        com.alibaba.global.payment.sdk.util.p.c("bonus_switch_btn", new LinkedHashMap(), "bonus_switch_btn");
    }
}
