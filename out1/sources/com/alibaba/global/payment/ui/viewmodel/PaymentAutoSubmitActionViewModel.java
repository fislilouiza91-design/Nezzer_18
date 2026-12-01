package com.alibaba.global.payment.ui.viewmodel;

import androidx.p002lifecycle.C0250e0;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class PaymentAutoSubmitActionViewModel extends hk.o implements com.alibaba.global.payment.sdk.viewmodel.v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public String f11695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f11696h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final PaymentAutoSubmitActionViewModel$submitRunnable$1 f11697i;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1823240148")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-1823240148", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (!com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$auto_submit_pay")) {
                return null;
            }
            PaymentAutoSubmitActionViewModel paymentAutoSubmitActionViewModel = new PaymentAutoSubmitActionViewModel(iDMComponent);
            paymentAutoSubmitActionViewModel.i1(iDMComponent.getFields().getString("loadingImageUrl"));
            Long l10 = iDMComponent.getFields().getLong("delayTime");
            paymentAutoSubmitActionViewModel.h1(l10 == null ? 3000L : l10.longValue());
            paymentAutoSubmitActionViewModel.e1();
            return paymentAutoSubmitActionViewModel;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.alibaba.global.payment.ui.viewmodel.PaymentAutoSubmitActionViewModel$submitRunnable$1] */
    public PaymentAutoSubmitActionViewModel(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent, "native$auto_submit_pay");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11693e = iDMComponent;
        this.f11694f = new C0250e0<>();
        this.f11696h = 3000L;
        this.f11697i = new kv1.a<kotlin.l>() { // from class: com.alibaba.global.payment.ui.viewmodel.PaymentAutoSubmitActionViewModel$submitRunnable$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m226invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m226invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-556547913")) {
                    iSurgeon.surgeon$dispatch("-556547913", new Object[]{this});
                } else {
                    this.this$0.g().j(new com.alibaba.arch.lifecycle.b<>(this.this$0));
                }
            }
        };
    }

    public static void c1(PaymentAutoSubmitActionViewModel$submitRunnable$1 paymentAutoSubmitActionViewModel$submitRunnable$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1280276931")) {
            iSurgeon.surgeon$dispatch("-1280276931", new Object[]{paymentAutoSubmitActionViewModel$submitRunnable$1});
        } else {
            kotlin.jvm.internal.i.f(paymentAutoSubmitActionViewModel$submitRunnable$1, "$tmp0");
            paymentAutoSubmitActionViewModel$submitRunnable$1.invoke();
        }
    }

    public static void d1(PaymentAutoSubmitActionViewModel$submitRunnable$1 paymentAutoSubmitActionViewModel$submitRunnable$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1094236911")) {
            iSurgeon.surgeon$dispatch("1094236911", new Object[]{paymentAutoSubmitActionViewModel$submitRunnable$1});
        } else {
            kotlin.jvm.internal.i.f(paymentAutoSubmitActionViewModel$submitRunnable$1, "$tmp0");
            paymentAutoSubmitActionViewModel$submitRunnable$1.invoke();
        }
    }

    public final void e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1568521469")) {
            iSurgeon.surgeon$dispatch("1568521469", new Object[]{this});
        } else {
            this.f13819c.postDelayed(new l(this.f11697i, 0), this.f11696h);
        }
    }

    @Nullable
    public final String f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-222022841") ? (String) iSurgeon.surgeon$dispatch("-222022841", new Object[]{this}) : this.f11695g;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.v
    @NotNull
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "133488651") ? (C0250e0) iSurgeon.surgeon$dispatch("133488651", new Object[]{this}) : this.f11694f;
    }

    public final void h1(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-289776033")) {
            iSurgeon.surgeon$dispatch("-289776033", new Object[]{this, Long.valueOf(j10)});
        } else {
            this.f11696h = j10;
        }
    }

    public final void i1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1989039887")) {
            iSurgeon.surgeon$dispatch("1989039887", new Object[]{this, str});
        } else {
            this.f11695g = str;
        }
    }

    public final void onCleared() {
        int i10 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "984841034")) {
            iSurgeon.surgeon$dispatch("984841034", new Object[]{this});
        } else {
            this.f13819c.removeCallbacks(new androidx.core.app.a(this.f11697i, i10));
            super/*com.aliexpress.anc.core.container.vm.n*/.onCleared();
        }
    }
}
