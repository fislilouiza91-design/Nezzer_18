package com.aliexpress.android.order.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e0 extends u implements x70.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @Nullable
    public com.aliexpress.android.order.ui.c0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    public e0(@NotNull IGalaxyComponent iGalaxyComponent) {
        String string;
        super(iGalaxyComponent, "native", "app_oml_recommend_std", InitSecurityBridge.BLANK_STRING);
        String str = InitSecurityBridge.BLANK_STRING;
        this.a = true;
        JSONObject fields = iGalaxyComponent.getFields();
        if (fields != null && (string = fields.getString("scenario")) != null) {
            string = string.length() <= 0 ? null : string;
            string = string == null ? "appOrderListRecommend" : string;
        }
        this.b = string;
        String string2 = fields != null ? fields.getString("recommendInfo") : null;
        this.c = string2 == null ? InitSecurityBridge.BLANK_STRING : string2;
        String string3 = fields != null ? fields.getString("currentItemList") : null;
        this.d = string3 != null ? string3 : str;
    }

    @Override // x70.c
    public final boolean I0(@NotNull x70.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1276173830")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1276173830", new Object[]{this, fVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(fVar, "event");
        return false;
    }

    public final boolean N0() {
        j0 j0VarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2048392232")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2048392232", new Object[]{this})).booleanValue();
        }
        com.aliexpress.android.order.ui.c0 c0Var = this.e;
        if (c0Var == null || (j0VarA = c0Var.a()) == null) {
            return false;
        }
        boolean zA = j0VarA.a();
        if (zA) {
            j0VarA.f(false);
        }
        return zA;
    }

    @NotNull
    public final String O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "667436750") ? (String) iSurgeon.surgeon$dispatch("667436750", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1142513070") ? (String) iSurgeon.surgeon$dispatch("1142513070", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "604217442") ? (String) iSurgeon.surgeon$dispatch("604217442", new Object[]{this}) : this.b;
    }

    public final void T0() {
        r rVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1345573667")) {
            iSurgeon.surgeon$dispatch("-1345573667", new Object[]{this});
            return;
        }
        com.aliexpress.android.order.ui.c0 c0Var = this.e;
        if (c0Var != null && (rVarB = c0Var.b()) != null) {
            rVarB.l(this);
        }
        this.e = null;
    }

    public final void U0(@NotNull com.aliexpress.android.order.ui.c0 c0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1637641464")) {
            iSurgeon.surgeon$dispatch("-1637641464", new Object[]{this, c0Var});
            return;
        }
        kotlin.jvm.internal.i.f(c0Var, "ctx");
        this.e = c0Var;
        c0Var.b().f(this, this);
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final boolean isScrollable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "435834361") ? ((Boolean) iSurgeon.surgeon$dispatch("435834361", new Object[]{this})).booleanValue() : this.a;
    }
}
