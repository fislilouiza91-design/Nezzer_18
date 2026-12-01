package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.global.payment.sdk.floorcontainer.UltronParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class PaymentAutoSubmitActionViewModel extends hk.o implements com.alibaba.global.payment.sdk.viewmodel.v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final IDMComponent f13810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final androidx.p004lifecycle.e0<com.alibaba.arch.lifecycle.b<hk.a>> f13811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public String f13812g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f13813h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final PaymentAutoSubmitActionViewModel$submitRunnable$1 f13814i;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent component) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1823240148")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-1823240148", new Object[]{this, component});
            }
            kotlin.jvm.internal.i.f(component, "component");
            if (!com.alibaba.global.payment.sdk.util.t.c(component, "native$auto_submit_pay")) {
                return null;
            }
            PaymentAutoSubmitActionViewModel paymentAutoSubmitActionViewModel = new PaymentAutoSubmitActionViewModel(component);
            paymentAutoSubmitActionViewModel.i1(component.getFields().getString("loadingImageUrl"));
            Long l12 = component.getFields().getLong("delayTime");
            paymentAutoSubmitActionViewModel.h1(l12 == null ? OrderTotalData.PriceReminder.DEFAULT_DURATION_MS : l12.longValue());
            paymentAutoSubmitActionViewModel.e1();
            return paymentAutoSubmitActionViewModel;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.alibaba.global.payment.ui.viewmodel.PaymentAutoSubmitActionViewModel$submitRunnable$1] */
    public PaymentAutoSubmitActionViewModel(@NotNull IDMComponent component) {
        super(component, "native$auto_submit_pay");
        kotlin.jvm.internal.i.f(component, "component");
        this.f13810e = component;
        this.f13811f = new androidx.p004lifecycle.e0<>();
        this.f13813h = OrderTotalData.PriceReminder.DEFAULT_DURATION_MS;
        this.f13814i = new kv1.a<kotlin.l>() { // from class: com.alibaba.global.payment.ui.viewmodel.PaymentAutoSubmitActionViewModel$submitRunnable$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Override // kv1.a
            public /* bridge */ /* synthetic */ kotlin.l invoke() {
                invoke2();
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-556547913")) {
                    iSurgeon.surgeon$dispatch("-556547913", new Object[]{this});
                } else {
                    this.this$0.g().j(new com.alibaba.arch.lifecycle.b<>(this.this$0));
                }
            }
        };
    }

    public static void c1(PaymentAutoSubmitActionViewModel$submitRunnable$1 tmp0) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1280276931")) {
            iSurgeon.surgeon$dispatch("-1280276931", new Object[]{tmp0});
        } else {
            kotlin.jvm.internal.i.f(tmp0, "$tmp0");
            tmp0.invoke();
        }
    }

    public static void d1(PaymentAutoSubmitActionViewModel$submitRunnable$1 tmp0) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1094236911")) {
            iSurgeon.surgeon$dispatch("1094236911", new Object[]{tmp0});
        } else {
            kotlin.jvm.internal.i.f(tmp0, "$tmp0");
            tmp0.invoke();
        }
    }

    public final void e1() {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1568521469")) {
            iSurgeon.surgeon$dispatch("1568521469", new Object[]{this});
        } else {
            this.f55040c.postDelayed(new l(this.f13814i, i12), this.f13813h);
        }
    }

    @Nullable
    public final String f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-222022841") ? (String) iSurgeon.surgeon$dispatch("-222022841", new Object[]{this}) : this.f13812g;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.v
    @NotNull
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public final androidx.p004lifecycle.e0<com.alibaba.arch.lifecycle.b<hk.a>> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "133488651") ? (androidx.p004lifecycle.e0) iSurgeon.surgeon$dispatch("133488651", new Object[]{this}) : this.f13811f;
    }

    public final void h1(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-289776033")) {
            iSurgeon.surgeon$dispatch("-289776033", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f13813h = j12;
        }
    }

    public final void i1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1989039887")) {
            iSurgeon.surgeon$dispatch("1989039887", new Object[]{this, str});
        } else {
            this.f13812g = str;
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.n, androidx.p004lifecycle.v0
    public final void onCleared() {
        int i12 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "984841034")) {
            iSurgeon.surgeon$dispatch("984841034", new Object[]{this});
        } else {
            this.f55040c.removeCallbacks(new androidx.core.app.a(this.f13814i, i12));
            super.onCleared();
        }
    }
}
