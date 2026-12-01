package com.aliexpress.android.order.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c0 extends u implements x70.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;
    public final long b;
    public final boolean c;

    @NotNull
    public final String d;

    @Nullable
    public final String e;

    @Nullable
    public com.aliexpress.android.order.ui.c0 f;

    public c0(@NotNull IGalaxyComponent iGalaxyComponent) {
        String string;
        Long lI;
        super(iGalaxyComponent);
        JSONObject fields = iGalaxyComponent.getFields();
        String string2 = fields != null ? fields.getString(AEDetailRichTextBannerItem.TYPE_TEXT) : null;
        this.a = string2 == null ? InitSecurityBridge.BLANK_STRING : string2;
        this.b = (fields == null || (string = fields.getString("endTimeMills")) == null || (lI = kotlin.text.s.i(string)) == null) ? 0L : lI.longValue();
        this.c = kotlin.jvm.internal.i.a(fields != null ? fields.getString("endTimeDisplayType") : null, "outer");
        String string3 = fields != null ? fields.getString("endTimePattern") : null;
        this.d = (string3 == null || string3.length() == 0) ? "{0} days" : string3;
        this.e = fields != null ? fields.getString("title") : null;
    }

    @Override // x70.c
    public final boolean I0(@NotNull x70.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1156051799")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1156051799", new Object[]{this, fVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(fVar, "event");
        return false;
    }

    public final long N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1481963772") ? ((Long) iSurgeon.surgeon$dispatch("-1481963772", new Object[]{this})).longValue() : this.b;
    }

    @NotNull
    public final String O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1933360823") ? (String) iSurgeon.surgeon$dispatch("-1933360823", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1688890702") ? (String) iSurgeon.surgeon$dispatch("1688890702", new Object[]{this}) : this.a;
    }

    public final boolean S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1784286695") ? ((Boolean) iSurgeon.surgeon$dispatch("-1784286695", new Object[]{this})).booleanValue() : this.c;
    }

    public final void T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1758017039")) {
            iSurgeon.surgeon$dispatch("-1758017039", new Object[]{this});
        }
    }

    public final void U0() {
        r rVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1319622830")) {
            iSurgeon.surgeon$dispatch("1319622830", new Object[]{this});
            return;
        }
        com.aliexpress.android.order.ui.c0 c0Var = this.f;
        if (c0Var != null && (rVarB = c0Var.b()) != null) {
            rVarB.l(this);
        }
        this.f = null;
    }

    public final void V0(@NotNull com.aliexpress.android.order.ui.c0 c0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-118429481")) {
            iSurgeon.surgeon$dispatch("-118429481", new Object[]{this, c0Var});
            return;
        }
        kotlin.jvm.internal.i.f(c0Var, "ctx");
        this.f = c0Var;
        c0Var.b().f(this, this);
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "701105165") ? (String) iSurgeon.surgeon$dispatch("701105165", new Object[]{this}) : this.e;
    }
}
