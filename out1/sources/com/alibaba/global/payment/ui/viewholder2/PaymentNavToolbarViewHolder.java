package com.alibaba.global.payment.ui.viewholder2;

import android.view.View;
import android.view.ViewGroup;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.pojo.NavToolbarData;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentNavToolbarViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentNavToolbarViewHolder$c;", "a", "b", "c", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentNavToolbarViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f11449d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final nk.c f11450c;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f11451a;

        public /* synthetic */ a() {
            this("native$navigationBar");
        }

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "366795695")) {
                return (hk.a) iSurgeon.surgeon$dispatch("366795695", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            String str = this.f11451a;
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, str)) {
                return new c(iDMComponent, str);
            }
            return null;
        }

        public a(@NotNull String str) {
            this.f11451a = str;
        }
    }

    public static final class b extends PaymentBaseComponent<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final nk.c f11452a;

        public b(@Nullable nk.c cVar) {
            this.f11452a = cVar;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1194243465")) {
                return (PaymentNavToolbarViewHolder) iSurgeon.surgeon$dispatch("-1194243465", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            View view = new View(viewGroup.getContext());
            view.setLayoutParams(new ViewGroup.LayoutParams(-2, 0));
            return new PaymentNavToolbarViewHolder(this.f11452a, view);
        }
    }

    public static final class c extends hk.c implements com.alibaba.global.payment.sdk.viewmodel.b, com.alibaba.global.payment.sdk.viewmodel.p, hk.m {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11453c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final C0250e0<com.alibaba.arch.lifecycle.b<com.alibaba.global.payment.sdk.viewmodel.p.a>> f11454d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final C0250e0<com.alibaba.arch.lifecycle.b<NavToolbarData>> f11455e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public final NavToolbarData f11456f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull IDMComponent iDMComponent, @NotNull String str) {
            Object obj;
            super(iDMComponent, str);
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            kotlin.jvm.internal.i.f(str, "floorName");
            this.f11453c = new C0250e0<>();
            this.f11454d = new C0250e0<>();
            this.f11455e = new C0250e0<>();
            try {
                obj = Result.constructor-impl((NavToolbarData) JSON.parseObject(iDMComponent.getFields().toString(), NavToolbarData.class));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            this.f11456f = (NavToolbarData) (Result.isFailure-impl(obj) ? null : obj);
        }

        public static void a1(c cVar, String str) {
            cVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "861256422")) {
                iSurgeon.surgeon$dispatch("861256422", new Object[]{cVar, str, null, true});
                return;
            }
            kotlin.jvm.internal.i.f(str, "url");
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "2081126086") ? (C0250e0) iSurgeon2.surgeon$dispatch("2081126086", new Object[]{cVar}) : cVar.f11454d).j(new com.alibaba.arch.lifecycle.b<>(new com.alibaba.global.payment.sdk.viewmodel.p.a(str, "common", true, null, 8)));
            if (cVar.getData().getFields().containsKey("collectRuleList")) {
                cVar.V0("click", kotlin.collections.h0.b(new Pair("redirectUrl", str)));
            }
        }

        @Override // hk.m
        public final void E0() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-436855664")) {
                iSurgeon.surgeon$dispatch("-436855664", new Object[]{this, "onResume"});
            } else {
                this.f11455e.j(new com.alibaba.arch.lifecycle.b<>(this.f11456f));
            }
        }

        @Override // com.alibaba.global.payment.sdk.viewmodel.b
        @NotNull
        /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
        public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "785214754") ? (C0250e0) iSurgeon.surgeon$dispatch("785214754", new Object[]{this}) : this.f11453c;
        }

        @NotNull
        public final C0250e0<com.alibaba.arch.lifecycle.b<NavToolbarData>> Y0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "381877028") ? (C0250e0) iSurgeon.surgeon$dispatch("381877028", new Object[]{this}) : this.f11455e;
        }

        @Nullable
        public final NavToolbarData Z0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1825890278") ? (NavToolbarData) iSurgeon.surgeon$dispatch("-1825890278", new Object[]{this}) : this.f11456f;
        }

        @Override // com.alibaba.global.payment.sdk.viewmodel.p
        public final LiveData u() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2081126086") ? (C0250e0) iSurgeon.surgeon$dispatch("2081126086", new Object[]{this}) : this.f11454d;
        }
    }

    public static final /* synthetic */ class d implements androidx.p002lifecycle.f0, kotlin.jvm.internal.f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PaymentNavToolbarViewHolder$onBindData$1$1 f11457a;

        public d(PaymentNavToolbarViewHolder$onBindData$1$1 paymentNavToolbarViewHolder$onBindData$1$1) {
            this.f11457a = paymentNavToolbarViewHolder$onBindData$1$1;
        }

        @NotNull
        public final kotlin.c<?> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "893406366") ? (kotlin.c) iSurgeon.surgeon$dispatch("893406366", new Object[]{this}) : this.f11457a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1998964485")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1998964485", new Object[]{this, obj})).booleanValue();
            }
            if ((obj instanceof androidx.p002lifecycle.f0) && (obj instanceof kotlin.jvm.internal.f)) {
                return kotlin.jvm.internal.i.a(b(), ((kotlin.jvm.internal.f) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-513645380") ? ((Integer) iSurgeon.surgeon$dispatch("-513645380", new Object[]{this})).intValue() : b().hashCode();
        }

        @Override // androidx.p002lifecycle.f0
        public final /* synthetic */ void onChanged(Object obj) {
            invoke(obj);
        }
    }

    public PaymentNavToolbarViewHolder(@Nullable nk.c cVar, @NotNull View view) {
        super(view, 0);
        this.f11450c = cVar;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.alibaba.global.payment.ui.viewholder2.PaymentNavToolbarViewHolder$onBindData$1$1] */
    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    public final void T(hk.a aVar) {
        final c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-898338463")) {
            iSurgeon.surgeon$dispatch("-898338463", new Object[]{this, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "viewModel");
        androidx.p002lifecycle.x owner = getOwner();
        if (owner != null) {
            cVar.Y0().f(owner, new d(new kv1.l<com.alibaba.arch.lifecycle.b<? extends NavToolbarData>, kotlin.l>() { // from class: com.alibaba.global.payment.ui.viewholder2.PaymentNavToolbarViewHolder$onBindData$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((com.alibaba.arch.lifecycle.b<? extends NavToolbarData>) obj);
                    return kotlin.l.a;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final void invoke(com.alibaba.arch.lifecycle.b<? extends NavToolbarData> bVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-938158538")) {
                        iSurgeon2.surgeon$dispatch("-938158538", new Object[]{this, bVar});
                        return;
                    }
                    PaymentNavToolbarViewHolder paymentNavToolbarViewHolder = this.this$0;
                    NavToolbarData navToolbarData = (NavToolbarData) bVar.f9337b;
                    PaymentNavToolbarViewHolder.c cVar2 = cVar;
                    int i10 = PaymentNavToolbarViewHolder.f11449d;
                    paymentNavToolbarViewHolder.V(navToolbarData, cVar2);
                }
            }));
        }
        V(cVar.Z0(), cVar);
    }

    @Nullable
    public final nk.c U() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "63855078") ? (nk.c) iSurgeon.surgeon$dispatch("63855078", new Object[]{this}) : this.f11450c;
    }

    public final void V(final NavToolbarData navToolbarData, final c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-894210727")) {
            iSurgeon.surgeon$dispatch("-894210727", new Object[]{this, navToolbarData, cVar});
            return;
        }
        if (navToolbarData != null) {
            nk.c cVar2 = this.f11450c;
            if (cVar2 != null) {
                cVar2.setBarTitle(navToolbarData.title, navToolbarData);
            }
            if (cVar2 != null) {
                cVar2.setImgTitle(navToolbarData.titleImage, null);
            }
            if (cVar2 != null) {
                cVar2.setBackIcon(navToolbarData.canBack, new kv1.a<Boolean>() { // from class: com.alibaba.global.payment.ui.viewholder2.PaymentNavToolbarViewHolder$setToolBar$1$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @NotNull
                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                    public final Boolean m224invoke() {
                        String str;
                        boolean z10 = false;
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1730465966")) {
                            return (Boolean) iSurgeon2.surgeon$dispatch("1730465966", new Object[]{this});
                        }
                        if (!navToolbarData.enableAppAsync) {
                            if (!this.U().isCloseIconEnable() && (str = navToolbarData.redirectUrl) != null && true == (!kotlin.text.w.E(str))) {
                                PaymentNavToolbarViewHolder.c cVar3 = cVar;
                                String str2 = navToolbarData.redirectUrl;
                                kotlin.jvm.internal.i.e(str2, "it.redirectUrl");
                                PaymentNavToolbarViewHolder.c.a1(cVar3, str2);
                            }
                            return Boolean.valueOf(z10);
                        }
                        cVar.f().j(new com.alibaba.arch.lifecycle.b<>(cVar));
                        z10 = true;
                        return Boolean.valueOf(z10);
                    }
                });
            }
            if (cVar2 != null) {
                cVar2.setCloseIcon(cVar2.isCloseIconEnable(), new kv1.a<Boolean>() { // from class: com.alibaba.global.payment.ui.viewholder2.PaymentNavToolbarViewHolder$setToolBar$1$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @NotNull
                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                    public final Boolean m225invoke() {
                        boolean z10 = false;
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1741782093")) {
                            return (Boolean) iSurgeon2.surgeon$dispatch("1741782093", new Object[]{this});
                        }
                        String str = navToolbarData.redirectUrl;
                        if (str != null && true == (!kotlin.text.w.E(str))) {
                            PaymentNavToolbarViewHolder.c cVar3 = cVar;
                            String str2 = navToolbarData.redirectUrl;
                            kotlin.jvm.internal.i.e(str2, "it.redirectUrl");
                            PaymentNavToolbarViewHolder.c.a1(cVar3, str2);
                            z10 = true;
                        }
                        return Boolean.valueOf(z10);
                    }
                });
            }
        }
    }
}
