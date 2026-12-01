package com.alibaba.global.payment.ui.viewmodel;

import android.content.Context;
import android.widget.Toast;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.global.payment.ui.pojo.PreferredAccountData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f0 extends hk.c implements com.alibaba.global.payment.sdk.viewmodel.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public PreferredAccountData f11751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11752e;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-163337637")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-163337637", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (!com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$preferredAccount")) {
                return null;
            }
            f0 f0Var = new f0(iDMComponent);
            f0Var.a1((PreferredAccountData) JSON.toJavaObject(f0Var.getData().getFields(), PreferredAccountData.class));
            return f0Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent, "native$preferredAccount");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11750c = iDMComponent;
        this.f11752e = new C0250e0<>();
    }

    @Override // hk.c
    public final void X(@NotNull kv1.p<? super Boolean, ? super Map<String, ? extends Object>, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1846288231")) {
            iSurgeon.surgeon$dispatch("-1846288231", new Object[]{this, pVar});
            return;
        }
        String string = O0().getFields().getString("selectedSubItemId");
        if (string != null && !kotlin.text.w.E(string)) {
            pVar.invoke(Boolean.TRUE, (Object) null);
        } else {
            Toast.makeText(sj.f.f15910b, 2131887070, 0).show();
            pVar.invoke(Boolean.FALSE, (Object) null);
        }
    }

    @Nullable
    public final PreferredAccountData X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1108498136") ? (PreferredAccountData) iSurgeon.surgeon$dispatch("1108498136", new Object[]{this}) : this.f11751d;
    }

    public final void Y0(@Nullable Context context, @NotNull RadioItem radioItem) {
        dp0.h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "644226514")) {
            iSurgeon.surgeon$dispatch("644226514", new Object[]{this, context, radioItem});
            return;
        }
        String helpIconUrl = radioItem.getHelpIconUrl();
        if (helpIconUrl == null || context == null || (hVar = yj.a.f17351e) == null) {
            return;
        }
        rh.g.a(hVar, context, helpIconUrl, null, null, 16);
    }

    public final void Z0(@Nullable RadioItem radioItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "781900440")) {
            iSurgeon.surgeon$dispatch("781900440", new Object[]{this, radioItem});
            return;
        }
        O0().record();
        if (radioItem != null) {
            O0().writeFields("selectedSubItemId", radioItem.getId());
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon2, "1132088758") ? (C0250e0) iSurgeon2.surgeon$dispatch("1132088758", new Object[]{this}) : this.f11752e).j(new com.alibaba.arch.lifecycle.b<>(this));
    }

    public final void a1(@Nullable PreferredAccountData preferredAccountData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "41553146")) {
            iSurgeon.surgeon$dispatch("41553146", new Object[]{this, preferredAccountData});
        } else {
            this.f11751d = preferredAccountData;
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.b
    public final LiveData f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1132088758") ? (C0250e0) iSurgeon.surgeon$dispatch("1132088758", new Object[]{this}) : this.f11752e;
    }
}
