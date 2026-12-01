package com.alibaba.global.payment.ui.viewmodel;

import androidx.p002lifecycle.C0250e0;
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
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final BonusChannel f11774d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(@NotNull IDMComponent iDMComponent) {
        Object obj;
        super(iDMComponent, "native$bonusArea");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11773c = new C0250e0<>();
        try {
            JSONObject jSONObject = iDMComponent.getFields().getJSONObject("bonusChannel");
            obj = Result.constructor-impl(jSONObject != null ? (BonusChannel) jSONObject.toJavaObject(BonusChannel.class) : null);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        this.f11774d = (BonusChannel) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final void X0(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1467305855")) {
            iSurgeon.surgeon$dispatch("1467305855", new Object[]{this, Double.valueOf(d10)});
            return;
        }
        BonusChannel bonusChannel = this.f11774d;
        BonusChannel.StringMoneyVO stringMoneyVO = bonusChannel != null ? bonusChannel.amount : null;
        if (stringMoneyVO != null) {
            stringMoneyVO.amount = String.valueOf(d10);
        }
        getData().writeFields("bonusChannel", bonusChannel);
        B0().j(new com.alibaba.arch.lifecycle.b<>(this));
    }

    @Nullable
    public final BonusChannel Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-318909161") ? (BonusChannel) iSurgeon.surgeon$dispatch("-318909161", new Object[]{this}) : this.f11774d;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.t
    @NotNull
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> B0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1135698864") ? (C0250e0) iSurgeon.surgeon$dispatch("1135698864", new Object[]{this}) : this.f11773c;
    }

    public final void a1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1476841383")) {
            iSurgeon.surgeon$dispatch("1476841383", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        BonusChannel bonusChannel = this.f11774d;
        if (bonusChannel != null) {
            bonusChannel.isSelected = z10;
        }
        getData().writeFields("bonusChannel", bonusChannel);
        B0().j(new com.alibaba.arch.lifecycle.b<>(this));
        com.alibaba.global.payment.sdk.util.p.c("bonus_switch_btn", new LinkedHashMap(), "bonus_switch_btn");
    }
}
