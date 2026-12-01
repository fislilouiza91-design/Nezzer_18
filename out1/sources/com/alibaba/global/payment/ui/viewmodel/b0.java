package com.alibaba.global.payment.ui.viewmodel;

import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.pojo.TrackItem;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b0 extends hk.c implements com.alibaba.global.payment.sdk.viewmodel.v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f11735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f11736f;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1604345359")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-1604345359", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$payButton")) {
                return new b0(iDMComponent);
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent, "native$payButton");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11733c = iDMComponent;
        this.f11734d = new C0250e0<>();
        String string = iDMComponent.getFields().getString("text");
        String str = CodeInputView.EMPTY_TEXT;
        this.f11735e = string == null ? CodeInputView.EMPTY_TEXT : string;
        String string2 = iDMComponent.getFields().getString("bgColor");
        this.f11736f = string2 != null ? string2 : str;
    }

    @Nullable
    public final String X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1815659900") ? (String) iSurgeon.surgeon$dispatch("-1815659900", new Object[]{this}) : this.f11736f;
    }

    @Nullable
    public final String Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1909387587") ? (String) iSurgeon.surgeon$dispatch("-1909387587", new Object[]{this}) : this.f11735e;
    }

    public final void Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-626834881")) {
            iSurgeon.surgeon$dispatch("-626834881", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon2, "496540764") ? (C0250e0) iSurgeon2.surgeon$dispatch("496540764", new Object[]{this}) : this.f11734d).j(new com.alibaba.arch.lifecycle.b<>(this));
        V0("click", null);
        String strB = fk.a.f13387a.B();
        if (strB != null) {
            String str = sj.f.f15911c;
            if (str == null) {
                str = "payment";
            }
            TrackItem trackItemP0 = P0("click");
            com.alibaba.global.payment.sdk.util.p.b(str, strB, trackItemP0 != null ? trackItemP0.getTrackParams() : null);
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.v
    public final LiveData g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "496540764") ? (C0250e0) iSurgeon.surgeon$dispatch("496540764", new Object[]{this}) : this.f11734d;
    }
}
