package com.aliexpress.w.library.page.home.component.card2;

import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.bean.CardTransactionBean;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends zd1.a implements com.aliexpress.w.library.page.home.component.action.b, com.aliexpress.w.library.page.home.component.action.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<yd1.c>> d;

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<yd1.b>> e;

    public static final class a extends zd1.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // zd1.b
        public final zd1.a c(IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "561302316")) {
                return (e) iSurgeon.surgeon$dispatch("561302316", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            return new e(iDMComponent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent);
        kotlin.jvm.internal.i.f(iDMComponent, "data");
        this.d = new e0<>();
        this.e = new e0<>();
    }

    @Override // com.aliexpress.w.library.page.home.component.action.b
    @NotNull
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public final e0<com.alibaba.arch.lifecycle.b<yd1.b>> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "86343439") ? (e0) iSurgeon.surgeon$dispatch("86343439", new Object[]{this}) : this.e;
    }

    @Override // com.aliexpress.w.library.page.home.component.action.c
    @NotNull
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public final e0<com.alibaba.arch.lifecycle.b<yd1.c>> S() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-184651264") ? (e0) iSurgeon.surgeon$dispatch("-184651264", new Object[]{this}) : this.d;
    }

    @Nullable
    public final CardTransactionBean V0() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1044688617")) {
            return (CardTransactionBean) iSurgeon.surgeon$dispatch("-1044688617", new Object[]{this});
        }
        JSONObject fields = getData().getFields();
        if (fields == null) {
            return null;
        }
        try {
            obj = Result.constructor-impl((CardTransactionBean) JSON.parseObject(fields.toJSONString(), CardTransactionBean.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (CardTransactionBean) (Result.isFailure-impl(obj) ? null : obj);
    }
}
