package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.ui.pojo.CreditAccountData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q extends hk.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public CreditAccountData f11809d;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1389270839")) {
                return (hk.a) iSurgeon.surgeon$dispatch("1389270839", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (!com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$creditAccount")) {
                return null;
            }
            q qVar = new q(iDMComponent);
            try {
                JSONObject fields = iDMComponent.getFields();
                obj = Result.constructor-impl((CreditAccountData) JSON.parseObject(fields != null ? fields.toString() : null, CreditAccountData.class));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            qVar.Y0((CreditAccountData) (Result.isFailure-impl(obj) ? null : obj));
            return qVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent, "native$creditAccount");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11808c = iDMComponent;
    }

    @Nullable
    public final CreditAccountData X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2037653557") ? (CreditAccountData) iSurgeon.surgeon$dispatch("2037653557", new Object[]{this}) : this.f11809d;
    }

    public final void Y0(@Nullable CreditAccountData creditAccountData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1569090647")) {
            iSurgeon.surgeon$dispatch("1569090647", new Object[]{this, creditAccountData});
        } else {
            this.f11809d = creditAccountData;
        }
    }
}
