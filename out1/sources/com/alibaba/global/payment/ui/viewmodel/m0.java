package com.alibaba.global.payment.ui.viewmodel;

import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.pojo.RadioSelectList;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m0 extends hk.c implements com.alibaba.global.payment.sdk.viewmodel.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f11776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final RadioSelectList f11778f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(@NotNull IDMComponent iDMComponent) {
        Object obj;
        super(iDMComponent, "native$radioSelectList");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11775c = iDMComponent;
        JSONObject fields = iDMComponent.getFields();
        String string = fields != null ? fields.getString("commitKey") : null;
        this.f11776d = string == null ? "selectedId" : string;
        this.f11777e = new C0250e0<>();
        try {
            obj = Result.constructor-impl((RadioSelectList) JSON.parseObject(iDMComponent.getFields().toString(), RadioSelectList.class));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        this.f11778f = (RadioSelectList) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Override // hk.c
    public final void V(@NotNull kv1.p<? super Boolean, Object, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-429760530")) {
            iSurgeon.surgeon$dispatch("-429760530", new Object[]{this, pVar});
        } else {
            super.V(pVar);
        }
    }

    @Override // hk.c
    public final void X(@NotNull kv1.p<? super Boolean, ? super Map<String, ? extends Object>, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1046592068")) {
            iSurgeon.surgeon$dispatch("-1046592068", new Object[]{this, pVar});
            return;
        }
        IDMComponent iDMComponent = this.f11775c;
        iDMComponent.record();
        Boolean bool = Boolean.TRUE;
        Pair pair = new Pair("showEdit", bool);
        JSONObject fields = iDMComponent.getFields();
        String str = this.f11776d;
        pVar.invoke(bool, kotlin.collections.i0.i(new Pair[]{pair, new Pair("collectParams", kotlin.collections.h0.b(new Pair(str, fields.get(str))))}));
    }

    @Nullable
    public final RadioSelectList X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1282337236") ? (RadioSelectList) iSurgeon.surgeon$dispatch("1282337236", new Object[]{this}) : this.f11778f;
    }

    public final void Y0(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1032875198")) {
            iSurgeon.surgeon$dispatch("1032875198", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "selectId");
        IDMComponent iDMComponent = this.f11775c;
        iDMComponent.record();
        iDMComponent.writeFields(this.f11776d, str);
        RadioSelectList radioSelectList = this.f11778f;
        if (radioSelectList != null) {
            radioSelectList.selectedId = str;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon2, "525822297") ? (C0250e0) iSurgeon2.surgeon$dispatch("525822297", new Object[]{this}) : this.f11777e).j(new com.alibaba.arch.lifecycle.b<>(this));
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.b
    public final LiveData f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "525822297") ? (C0250e0) iSurgeon.surgeon$dispatch("525822297", new Object[]{this}) : this.f11777e;
    }
}
