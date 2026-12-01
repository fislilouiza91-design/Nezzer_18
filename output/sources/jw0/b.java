package jw0;

import bx0.c;
import com.alibaba.arch.lifecycle.e;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.module.placeorder.biz.components_v2.pay_after_delivery.data.PayAfterDeliveryBean;
import com.aliexpress.module.placeorder.engine.data.PageConfig;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public PayAfterDeliveryBean f57296l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f57297m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final e<Boolean> f57298n;

    public static final class a extends bx0.e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String name) {
            super(name);
            i.f(name, "name");
        }

        @Override // bx0.e
        @Nullable
        public final c f(@NotNull IGalaxyComponent iGalaxyComponent) {
            Object objM197constructorimpl;
            String jSONString;
            boolean zBooleanValue = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1181620933")) {
                return (c) iSurgeon.surgeon$dispatch("1181620933", new Object[]{this, iGalaxyComponent});
            }
            try {
                b bVar = new b(iGalaxyComponent);
                JSONObject fields = iGalaxyComponent.getFields();
                bVar.m1((fields == null || (jSONString = fields.toJSONString()) == null) ? null : (PayAfterDeliveryBean) JSON.parseObject(jSONString, PayAfterDeliveryBean.class));
                JSONObject fields2 = iGalaxyComponent.getFields();
                Boolean bool = fields2 != null ? fields2.getBoolean("radioSelected") : null;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                }
                bVar.n1(zBooleanValue);
                objM197constructorimpl = Result.m197constructorimpl(bVar);
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
            }
            return (c) (Result.m203isFailureimpl(objM197constructorimpl) ? null : objM197constructorimpl);
        }
    }

    public b(@NotNull IGalaxyComponent iGalaxyComponent) {
        super(iGalaxyComponent);
        this.f57298n = new e<>();
    }

    @Override // bx0.c
    public final void Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-712887733")) {
            iSurgeon.surgeon$dispatch("-712887733", new Object[]{this});
            return;
        }
        super.Z0();
        JSONObject fields = getData().getFields();
        Boolean bool = fields != null ? fields.getBoolean("radioSelected") : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        this.f57297m = zBooleanValue;
        this.f57298n.m(Boolean.valueOf(zBooleanValue));
    }

    public final void g1(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1893036777")) {
            iSurgeon.surgeon$dispatch("-1893036777", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        this.f57298n.m(Boolean.valueOf(z12));
        PageConfig pageConfigU0 = U0();
        if (pageConfigU0 != null) {
            pageConfigU0.setPaDSelected(z12);
        }
        record();
        getData().writeFields("radioSelected", Boolean.valueOf(z12));
        dispatch(new ax0.a("payAfterDelivery.radioSelected", this));
    }

    @Nullable
    public final PayAfterDeliveryBean h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1001018256") ? (PayAfterDeliveryBean) iSurgeon.surgeon$dispatch("1001018256", new Object[]{this}) : this.f57296l;
    }

    @NotNull
    public final e<Boolean> i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1811428287") ? (e) iSurgeon.surgeon$dispatch("-1811428287", new Object[]{this}) : this.f57298n;
    }

    public final boolean j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-595501505") ? ((Boolean) iSurgeon.surgeon$dispatch("-595501505", new Object[]{this})).booleanValue() : this.f57297m;
    }

    public final void m1(@Nullable PayAfterDeliveryBean payAfterDeliveryBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2021921694")) {
            iSurgeon.surgeon$dispatch("-2021921694", new Object[]{this, payAfterDeliveryBean});
        } else {
            this.f57296l = payAfterDeliveryBean;
        }
    }

    public final void n1(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1470607621")) {
            iSurgeon.surgeon$dispatch("1470607621", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f57297m = z12;
        }
    }
}
