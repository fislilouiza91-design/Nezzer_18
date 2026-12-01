package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.ui.pojo.ResultAlert;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends hk.n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final ResultAlert f11769g;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "988618229")) {
                return (hk.a) iSurgeon.surgeon$dispatch("988618229", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$alert")) {
                return new k(iDMComponent);
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(@NotNull IDMComponent iDMComponent) {
        Object obj;
        super(iDMComponent, "native$alert");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11768f = iDMComponent;
        try {
            obj = Result.constructor-impl((ResultAlert) JSON.parseObject(iDMComponent.getFields().toString(), ResultAlert.class));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        this.f11769g = (ResultAlert) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Nullable
    public final ResultAlert d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1379391244") ? (ResultAlert) iSurgeon.surgeon$dispatch("-1379391244", new Object[]{this}) : this.f11769g;
    }
}
