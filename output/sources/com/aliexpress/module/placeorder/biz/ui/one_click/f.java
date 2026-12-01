package com.aliexpress.module.placeorder.biz.ui.one_click;

import aq0.b0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.placeorder.biz.data.OneClickGalaxyPlaceOrderRepositoryImpl;
import com.aliexpress.module.placeorder.biz.ui.s;
import com.aliexpress.module.placeorder.engine.data.CheckoutData;
import com.aliexpress.module.placeorder.engine.exception.CheckoutException;
import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderEngine;
import com.aliexpress.module.placeorder.engine.galaxy.r;
import com.aliexpress.module.placeorder.engine.galaxy.t;
import io.reactivex.internal.functions.Functions;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import uu1.l;
import uu1.o;
import uu1.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f extends s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final a f34343r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final b f34344s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final c f34345t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.module.placeorder.biz.ui.one_click.c] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.aliexpress.module.placeorder.biz.ui.one_click.a] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.aliexpress.module.placeorder.biz.ui.one_click.b] */
    public f(@NotNull final PlaceOrderOneClickActivity placeOrderOneClickActivity, @NotNull final cx0.h viewModel, @NotNull OneClickGalaxyPlaceOrderRepositoryImpl oneClickGalaxyPlaceOrderRepositoryImpl, @NotNull final GalaxyPlaceOrderEngine openContext) {
        super(placeOrderOneClickActivity, viewModel, oneClickGalaxyPlaceOrderRepositoryImpl, openContext);
        kotlin.jvm.internal.i.f(viewModel, "viewModel");
        kotlin.jvm.internal.i.f(openContext, "openContext");
        this.f34343r = new p() { // from class: com.aliexpress.module.placeorder.biz.ui.one_click.a
            @Override // uu1.p
            public final o apply(l lVar) {
                return f.A(this.f34334a, placeOrderOneClickActivity, lVar);
            }
        };
        this.f34344s = new p() { // from class: com.aliexpress.module.placeorder.biz.ui.one_click.b
            @Override // uu1.p
            public final o apply(l lVar) {
                return f.w(this.f34336a, placeOrderOneClickActivity, viewModel, lVar);
            }
        };
        this.f34345t = new p() { // from class: com.aliexpress.module.placeorder.biz.ui.one_click.c
            @Override // uu1.p
            public final o apply(l lVar) {
                return f.v(openContext, lVar);
            }
        };
    }

    public static o A(f this$0, final PlaceOrderOneClickActivity placeOrderOneClickActivity, l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-382266615")) {
            return (o) iSurgeon.surgeon$dispatch("-382266615", new Object[]{this$0, placeOrderOneClickActivity, lVar});
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        return new io.reactivex.internal.operators.observable.s(lVar.b(super.h()), new yu1.h() { // from class: com.aliexpress.module.placeorder.biz.ui.one_click.e
            @Override // yu1.h
            public final Object apply(Object obj) {
                return f.z(placeOrderOneClickActivity, (Throwable) obj);
            }
        });
    }

    public static o v(final GalaxyPlaceOrderEngine openContext, l lVar) {
        int i12 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1531320433")) {
            return (o) iSurgeon.surgeon$dispatch("-1531320433", new Object[]{openContext, lVar});
        }
        kotlin.jvm.internal.i.f(openContext, "$openContext");
        return new io.reactivex.internal.operators.observable.g(lVar, new b0(new kv1.l<CheckoutData, kotlin.l>() { // from class: com.aliexpress.module.placeorder.biz.ui.one_click.OneClickGalaxyPlaceOrderLifecycleImpl$beforePayment$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(CheckoutData checkoutData) {
                invoke2(checkoutData);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CheckoutData checkoutData) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-491696259")) {
                    iSurgeon2.surgeon$dispatch("-491696259", new Object[]{this, checkoutData});
                    return;
                }
                Map<String, Object> mapC = openContext.c();
                PlaceOrderOneClickActivity.Companion companion = PlaceOrderOneClickActivity.INSTANCE;
                Object obj = mapC.get(companion.a());
                JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject != null) {
                    checkoutData.getPaymentParams().put(companion.a(), jSONObject.toJSONString());
                }
                checkoutData.getPaymentParams().put("loading_apply_payment", "false");
            }
        }, i12), Functions.f56073d);
    }

    public static o w(f this$0, final PlaceOrderOneClickActivity placeOrderOneClickActivity, final cx0.h viewModel, l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1921539271")) {
            return (o) iSurgeon.surgeon$dispatch("1921539271", new Object[]{this$0, placeOrderOneClickActivity, viewModel, lVar});
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        kotlin.jvm.internal.i.f(viewModel, "$viewModel");
        return new io.reactivex.internal.operators.observable.s(lVar.b(super.g()), new yu1.h() { // from class: com.aliexpress.module.placeorder.biz.ui.one_click.d
            @Override // yu1.h
            public final Object apply(Object obj) {
                return f.x(placeOrderOneClickActivity, viewModel, (Throwable) obj);
            }
        });
    }

    public static l x(PlaceOrderOneClickActivity placeOrderOneClickActivity, cx0.h viewModel, Throwable akException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1027374648")) {
            return (l) iSurgeon.surgeon$dispatch("-1027374648", new Object[]{placeOrderOneClickActivity, viewModel, akException});
        }
        kotlin.jvm.internal.i.f(viewModel, "$viewModel");
        kotlin.jvm.internal.i.f(akException, "akException");
        if (akException instanceof CheckoutException) {
            CheckoutException checkoutException = (CheckoutException) akException;
            if (checkoutException.getInfo() instanceof OneClickCheckoutData.ExtraInfo) {
                CheckoutData.ExtraInfo info = checkoutException.getInfo();
                kotlin.jvm.internal.i.d(info, "null cannot be cast to non-null type com.aliexpress.module.placeorder.biz.ui.one_click.OneClickCheckoutData.ExtraInfo");
                OneClickCheckoutData.ExtraInfo extraInfo = (OneClickCheckoutData.ExtraInfo) info;
                OneClickCheckoutData.a oneClickPayData = extraInfo.getOneClickPayData();
                String strB = oneClickPayData != null ? oneClickPayData.b() : null;
                OneClickCheckoutData.a oneClickPayData2 = extraInfo.getOneClickPayData();
                placeOrderOneClickActivity.bindMainButton(strB, oneClickPayData2 != null ? Integer.valueOf(oneClickPayData2.a()) : null);
                viewModel.i0(new zv0.a("one_click", akException.getMessage()));
                return io.reactivex.internal.operators.observable.i.f56267a;
            }
        }
        placeOrderOneClickActivity.gotoNormalPlaceOrder();
        placeOrderOneClickActivity.finish();
        return l.d(akException);
    }

    public static void y(OneClickGalaxyPlaceOrderLifecycleImpl$beforePayment$1$1 oneClickGalaxyPlaceOrderLifecycleImpl$beforePayment$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1355434729")) {
            iSurgeon.surgeon$dispatch("1355434729", new Object[]{oneClickGalaxyPlaceOrderLifecycleImpl$beforePayment$1$1, obj});
        } else {
            oneClickGalaxyPlaceOrderLifecycleImpl$beforePayment$1$1.invoke(obj);
        }
    }

    public static l z(PlaceOrderOneClickActivity placeOrderOneClickActivity, Throwable akException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1877577700")) {
            return (l) iSurgeon.surgeon$dispatch("-1877577700", new Object[]{placeOrderOneClickActivity, akException});
        }
        kotlin.jvm.internal.i.f(akException, "akException");
        if ("ONE_CLICK_PAY_RENDER_TOAST".equals(r.f34580e.a(akException))) {
            placeOrderOneClickActivity.finish();
            return l.d(akException);
        }
        placeOrderOneClickActivity.gotoNormalPlaceOrder();
        placeOrderOneClickActivity.finish();
        return io.reactivex.internal.operators.observable.i.f56267a;
    }

    @Override // com.aliexpress.module.placeorder.biz.ui.s, cx0.f
    @NotNull
    public final p<Object, Object> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1848348019") ? (p) iSurgeon.surgeon$dispatch("-1848348019", new Object[]{this}) : this.f34344s;
    }

    @Override // com.aliexpress.module.placeorder.biz.ui.s, cx0.f
    @NotNull
    public final p<t, t> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1544998823") ? (p) iSurgeon.surgeon$dispatch("1544998823", new Object[]{this}) : this.f34343r;
    }

    @Override // cx0.f
    @NotNull
    public final p<CheckoutData, CheckoutData> j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1331417508") ? (p) iSurgeon.surgeon$dispatch("-1331417508", new Object[]{this}) : this.f34345t;
    }
}
