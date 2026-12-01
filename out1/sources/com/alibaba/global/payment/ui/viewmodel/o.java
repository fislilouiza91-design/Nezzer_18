package com.alibaba.global.payment.ui.viewmodel;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.C0250e0;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o extends hk.c implements hk.b, com.alibaba.global.payment.sdk.viewmodel.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11790c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent, "cardDDC");
        kotlin.jvm.internal.i.f(iDMComponent, AHEScrollableLayout.MSG_PROPERTY_data);
        this.f11790c = new C0250e0<>();
        if (kotlin.jvm.internal.i.a(com.alibaba.global.payment.sdk.model.f.a(iDMComponent), "confirm")) {
            return;
        }
        W().j(new com.alibaba.arch.lifecycle.b<>(this));
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.c
    @NotNull
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> W() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1109297164") ? (C0250e0) iSurgeon.surgeon$dispatch("-1109297164", new Object[]{this}) : this.f11790c;
    }

    @Override // hk.b
    public final void f0(@NotNull Context context, @NotNull Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1326214988")) {
            iSurgeon.surgeon$dispatch("-1326214988", new Object[]{this, context, map});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        if (context instanceof FragmentActivity) {
            if (!kotlin.jvm.internal.i.a(com.alibaba.global.payment.sdk.model.f.a(getData()), "confirm")) {
                ((dk.a) androidx.fragment.app.p.a((FragmentActivity) context, dk.a.class)).N0().c(this);
                return;
            }
            Object obj = map.get("tempToken");
            String str = null;
            String str2 = obj instanceof String ? (String) obj : null;
            if (str2 == null) {
                Object obj2 = getData().getFields().get("identityValue");
                if (obj2 instanceof String) {
                    str = (String) obj2;
                }
            } else {
                str = str2;
            }
            if (str == null || str.length() <= 0) {
                return;
            }
            getData().writeFields("identityValue", str);
            if (((dk.a) androidx.fragment.app.p.a((FragmentActivity) context, dk.a.class)).N0().c(this)) {
                return;
            }
            W().j(new com.alibaba.arch.lifecycle.b<>(this));
        }
    }
}
