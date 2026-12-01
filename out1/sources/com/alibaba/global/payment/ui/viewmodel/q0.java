package com.alibaba.global.payment.ui.viewmodel;

import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.pojo.SelectInputFieldData;
import com.alibaba.global.payment.ui.widgets.SelectInputLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q0 extends hk.c implements com.alibaba.global.payment.sdk.viewmodel.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final SelectInputFieldData f11811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public SelectInputLayout f11812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11813f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(@NotNull IDMComponent iDMComponent) {
        Object obj;
        super(iDMComponent, "native$selectInput");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11810c = iDMComponent;
        try {
            JSONObject fields = iDMComponent.getFields();
            obj = Result.constructor-impl((SelectInputFieldData) JSON.parseObject(fields != null ? fields.toString() : null, SelectInputFieldData.class));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        this.f11811d = (SelectInputFieldData) (Result.isFailure-impl(obj) ? null : obj);
        this.f11813f = new C0250e0<>();
    }

    @Override // hk.c
    public final void V(@NotNull kv1.p<? super Boolean, Object, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1561802169")) {
            iSurgeon.surgeon$dispatch("-1561802169", new Object[]{this, pVar});
        } else {
            SelectInputLayout selectInputLayout = this.f11812e;
            pVar.invoke(Boolean.valueOf(selectInputLayout != null ? selectInputLayout.checkValid() : true), (Object) null);
        }
    }

    @Override // hk.c
    public final void X(@NotNull kv1.p<? super Boolean, ? super Map<String, ? extends Object>, kotlin.l> pVar) {
        String str;
        String selectedId;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1615851325")) {
            iSurgeon.surgeon$dispatch("-1615851325", new Object[]{this, pVar});
            return;
        }
        IDMComponent iDMComponent = this.f11810c;
        iDMComponent.record();
        SelectInputLayout selectInputLayout = this.f11812e;
        String str2 = "selectId";
        if (selectInputLayout != null && (selectedId = selectInputLayout.getSelectedId()) != null && (!kotlin.text.w.E(selectedId))) {
            SelectInputLayout selectInputLayout2 = this.f11812e;
            iDMComponent.writeFields("selectId", selectInputLayout2 != null ? selectInputLayout2.getSelectedId() : null);
        }
        Boolean bool = Boolean.TRUE;
        Pair pair = new Pair("showEdit", bool);
        SelectInputLayout selectInputLayout3 = this.f11812e;
        Pair pair2 = new Pair("foldTitle", selectInputLayout3 != null ? selectInputLayout3.getSelectedTitle() : null);
        SelectInputFieldData selectInputFieldData = this.f11811d;
        if (selectInputFieldData != null && (str = selectInputFieldData.commitKey) != null) {
            str2 = str;
        }
        SelectInputLayout selectInputLayout4 = this.f11812e;
        pVar.invoke(bool, kotlin.collections.i0.i(new Pair[]{pair, pair2, new Pair("collectParams", com.alibaba.global.payment.cards.d.a(str2, selectInputLayout4 != null ? selectInputLayout4.getSelectedId() : null))}));
    }

    @Nullable
    public final SelectInputFieldData X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1555699715") ? (SelectInputFieldData) iSurgeon.surgeon$dispatch("-1555699715", new Object[]{this}) : this.f11811d;
    }

    public final void Y0(@NotNull SelectInputFieldData.SelectItem selectItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1818349420")) {
            iSurgeon.surgeon$dispatch("-1818349420", new Object[]{this, selectItem});
            return;
        }
        IDMComponent iDMComponent = this.f11810c;
        iDMComponent.record();
        iDMComponent.writeFields("selectId", selectItem.id);
        ISurgeon iSurgeon2 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon2, "-1175562016") ? (C0250e0) iSurgeon2.surgeon$dispatch("-1175562016", new Object[]{this}) : this.f11813f).j(new com.alibaba.arch.lifecycle.b<>(this));
        V0("click", null);
    }

    public final void Z0(@Nullable SelectInputLayout selectInputLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "210131214")) {
            iSurgeon.surgeon$dispatch("210131214", new Object[]{this, selectInputLayout});
        } else {
            this.f11812e = selectInputLayout;
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.b
    public final LiveData f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1175562016") ? (C0250e0) iSurgeon.surgeon$dispatch("-1175562016", new Object[]{this}) : this.f11813f;
    }
}
