package com.alibaba.global.payment.cards;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.d1;
import androidx.p002lifecycle.f0;
import androidx.p002lifecycle.v0;
import com.alibaba.global.payment.sdk.repo.PaymentRepository;
import com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel;
import com.alibaba.global.payment.ui.fragments.BasePaymentFragment2;
import com.alibaba.global.payment.ui.utils.p;
import com.alibaba.global.payment.ui.widgets.b1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventMode;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.android.moduleaisku.ui.AISkuUSPropertiesProvider;
import com.aliexpress.android.tracking.ui.tracking.TrackingFragment;
import dp0.h;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/payment/cards/AuthCardPollingResultFragment2;", "Lcom/alibaba/global/payment/ui/fragments/BasePaymentFragment2;", "<init>", "()V", "a", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAuthCardPollingResultFragment2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthCardPollingResultFragment2.kt\ncom/alibaba/global/payment/cards/AuthCardPollingResultFragment2\n+ 2 AppKt.kt\ncom/aliexpress/android/ktx/arch/AppKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 KTX.kt\ncom/alibaba/kotlin/utils/KTXKt\n*L\n1#1,225:1\n74#2:226\n1#3:227\n28#4:228\n*S KotlinDebug\n*F\n+ 1 AuthCardPollingResultFragment2.kt\ncom/alibaba/global/payment/cards/AuthCardPollingResultFragment2\n*L\n63#1:226\n136#1:228\n*E\n"})
public final class AuthCardPollingResultFragment2 extends BasePaymentFragment2 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public b1 f10975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final e f10976i = f.b(new kv1.a<AuthCardPollingResultPageViewModel2>() { // from class: com.alibaba.global.payment.cards.AuthCardPollingResultFragment2$resultViewModel$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final AuthCardPollingResultPageViewModel2 m206invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-159463618")) {
                return (AuthCardPollingResultPageViewModel2) iSurgeon.surgeon$dispatch("-159463618", new Object[]{this});
            }
            PaymentPageViewModel paymentPageViewModelX2 = this.this$0.X2();
            i.d(paymentPageViewModelX2, "null cannot be cast to non-null type com.alibaba.global.payment.cards.AuthCardPollingResultPageViewModel2");
            return (AuthCardPollingResultPageViewModel2) paymentPageViewModelX2;
        }
    });

    public static final class a implements xj.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final xj.a.C0229a f10977a = new xj.a.C0229a("mtop.global.payment.ae.card.verification");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final xj.a.C0229a f10978b = new xj.a.C0229a("mtop.global.payment.ae.card.verificationResult");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f10979c = true;

        @Override // xj.a
        @Nullable
        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-123035314") ? (Map) iSurgeon.surgeon$dispatch("-123035314", new Object[]{this}) : xj.a.b.b(this);
        }

        @Override // xj.a
        @NotNull
        public final xj.a.C0229a b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1010827612") ? (xj.a.C0229a) iSurgeon.surgeon$dispatch("1010827612", new Object[]{this}) : this.f10978b;
        }

        @Override // xj.a
        @NotNull
        public final xj.a.C0229a c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1723063098") ? (xj.a.C0229a) iSurgeon.surgeon$dispatch("-1723063098", new Object[]{this}) : this.f10977a;
        }

        @Override // xj.a
        public final boolean d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "94084652") ? ((Boolean) iSurgeon.surgeon$dispatch("94084652", new Object[]{this})).booleanValue() : this.f10979c;
        }

        @Override // xj.a
        @Nullable
        public final String e(@NotNull Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2073753693") ? (String) iSurgeon.surgeon$dispatch("-2073753693", new Object[]{this, context}) : xj.a.b.a(this, context);
        }
    }

    public static void p3(AuthCardPollingResultFragment2 authCardPollingResultFragment2, Pair pair) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1899578496")) {
            iSurgeon.surgeon$dispatch("-1899578496", new Object[]{authCardPollingResultFragment2, pair});
            return;
        }
        i.f(authCardPollingResultFragment2, "this$0");
        Intent intent = null;
        if ("success".equals(pair.getFirst())) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-959476392")) {
                iSurgeon2.surgeon$dispatch("-959476392", new Object[]{authCardPollingResultFragment2});
                return;
            }
            vm.d dVarA = vm.e.a();
            xm.a aVar = new xm.a();
            aVar.a = "AuthCardPollingResultSuccess";
            dVarA.e(aVar, EventMode.BROADCAST);
            authCardPollingResultFragment2.r3(true, null);
            return;
        }
        String str = (String) pair.getFirst();
        BindCardResultActionViewModel.ToastDTO toastDTO = (BindCardResultActionViewModel.ToastDTO) pair.getSecond();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-851300884")) {
            iSurgeon3.surgeon$dispatch("-851300884", new Object[]{authCardPollingResultFragment2, str, toastDTO});
            return;
        }
        if (toastDTO != null) {
            intent = new Intent();
            intent.putExtra("msg", toastDTO.getText());
            intent.putExtra("title", toastDTO.getTitle());
            intent.putExtra("confirmBtnText", toastDTO.getConfirmBtnText());
        }
        vm.d dVarA2 = vm.e.a();
        xm.a aVar2 = new xm.a();
        aVar2.a = "AuthCardPollingResultFailed";
        aVar2.b = intent;
        dVarA2.e(aVar2, EventMode.BROADCAST);
        authCardPollingResultFragment2.r3(false, intent);
    }

    public static final PaymentPageViewModel q3(AuthCardPollingResultFragment2 authCardPollingResultFragment2) {
        authCardPollingResultFragment2.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1534814319")) {
            return (PaymentPageViewModel) iSurgeon.surgeon$dispatch("1534814319", new Object[]{authCardPollingResultFragment2});
        }
        PaymentRepository paymentRepository = new PaymentRepository(authCardPollingResultFragment2.getContext(), new a(), null);
        HashMap<String, String> mapV2 = authCardPollingResultFragment2.V2();
        C0250e0 c0250e0 = new C0250e0();
        if (mapV2 != null) {
            c0250e0.m(mapV2);
        }
        AuthCardPollingResultPageViewModel2 authCardPollingResultPageViewModel2 = new AuthCardPollingResultPageViewModel2(c0250e0, paymentRepository);
        authCardPollingResultPageViewModel2.V1(authCardPollingResultFragment2.getActivity());
        return authCardPollingResultPageViewModel2;
    }

    @Override // com.alibaba.global.payment.ui.fragments.BasePaymentFragment2
    @NotNull
    public final String U2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1464444017") ? (String) iSurgeon.surgeon$dispatch("1464444017", new Object[]{this}) : "BindCardResult";
    }

    @Override // com.alibaba.global.payment.ui.fragments.BasePaymentFragment2
    public final void a3() {
        b1 b1Var;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-213006208")) {
            iSurgeon.surgeon$dispatch("-213006208", new Object[]{this});
            return;
        }
        try {
            b1 b1Var2 = this.f10975h;
            if (b1Var2 != null && b1Var2.isShowing() && (b1Var = this.f10975h) != null) {
                b1Var.dismiss();
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    @Override // com.alibaba.global.payment.ui.fragments.BasePaymentFragment2
    public final void c3(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1885347044")) {
            iSurgeon.surgeon$dispatch("-1885347044", new Object[]{this, view});
        }
    }

    @Override // com.alibaba.global.payment.ui.fragments.BasePaymentFragment2
    public final void e3() {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "774696640")) {
            iSurgeon.surgeon$dispatch("774696640", new Object[]{this});
            return;
        }
        super.e3();
        X2().N0().l(this);
        X2().N0().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<List<? extends IAncItemModel>, l>() { // from class: com.alibaba.global.payment.cards.AuthCardPollingResultFragment2$onBindViewModels$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends IAncItemModel>) obj);
                return l.a;
            }

            public final void invoke(@Nullable List<? extends IAncItemModel> list) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "983415482")) {
                    iSurgeon2.surgeon$dispatch("983415482", new Object[]{this, list});
                    return;
                }
                if (list != null) {
                    AuthCardPollingResultFragment2 authCardPollingResultFragment2 = this.this$0;
                    for (IAncItemModel iAncItemModel : list) {
                        if (iAncItemModel instanceof BindCardResultActionViewModel) {
                            authCardPollingResultFragment2.s3().R1((BindCardResultActionViewModel) iAncItemModel);
                        }
                    }
                }
            }
        }));
        s3().Q1().l(this);
        s3().Q1().f(this, new f0() { // from class: com.alibaba.global.payment.cards.a
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                switch (i10) {
                    case 0:
                        AuthCardPollingResultFragment2.p3((AuthCardPollingResultFragment2) this, (Pair) obj);
                        break;
                    case 1:
                        AIProductDetailFragment.V2((AIProductDetailFragment) this, (Boolean) obj);
                        break;
                    case 2:
                        AISkuUSPropertiesProvider.AISkuANCPropertiesViewHolder.U((AISkuUSPropertiesProvider.AISkuANCPropertiesViewHolder) this, (List) obj);
                        break;
                    default:
                        TrackingFragment.J2((TrackingFragment) this, (List) obj);
                        break;
                }
            }
        });
    }

    @Override // com.alibaba.global.payment.ui.fragments.BasePaymentFragment2
    @NotNull
    public final PaymentPageViewModel f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-403336470")) {
            return (PaymentPageViewModel) iSurgeon.surgeon$dispatch("-403336470", new Object[]{this});
        }
        BasePaymentFragment2.a aVar = new BasePaymentFragment2.a();
        aVar.c(new kv1.a<v0>() { // from class: com.alibaba.global.payment.cards.AuthCardPollingResultFragment2$onCreateViewModel$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final v0 m205invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "-1854950856") ? (v0) iSurgeon2.surgeon$dispatch("-1854950856", new Object[]{this}) : AuthCardPollingResultFragment2.q3(this.this$0);
            }
        });
        return (PaymentPageViewModel) d1.a(this, aVar).a(PaymentPageViewModel.class);
    }

    @Override // com.alibaba.global.payment.ui.fragments.BasePaymentFragment2
    @Nullable
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-713893550") ? (String) iSurgeon.surgeon$dispatch("-713893550", new Object[]{this}) : "bindcardresult";
    }

    @Override // com.alibaba.global.payment.ui.fragments.BasePaymentFragment2
    public final void h3() {
        com.alibaba.global.payment.sdk.model.c cVar = com.alibaba.global.payment.sdk.model.c.f11061a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1245251411")) {
            iSurgeon.surgeon$dispatch("-1245251411", new Object[]{this, cVar});
        } else {
            super.h3();
            cVar.c("bind_result_action", BindCardResultActionViewModel.f10981m.a());
        }
    }

    @Override // com.alibaba.global.payment.ui.fragments.BasePaymentFragment2
    public final void l3() {
        b1 b1Var;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "396010235")) {
            iSurgeon.surgeon$dispatch("396010235", new Object[]{this});
            return;
        }
        try {
            if (this.f10975h == null && getContext() != null) {
                Context context = getContext();
                i.c(context);
                this.f10975h = new b1(context);
            }
            b1 b1Var2 = this.f10975h;
            if (b1Var2 != null && !b1Var2.isShowing() && (b1Var = this.f10975h) != null) {
                b1Var.show();
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    @Override // com.alibaba.global.payment.ui.fragments.BasePaymentFragment2
    public final void n3(@Nullable String str, boolean z10, @Nullable String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "561859110")) {
            iSurgeon.surgeon$dispatch("561859110", new Object[]{this, str, Boolean.valueOf(z10), null, null});
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        String stringExtra;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1332850595")) {
            iSurgeon.surgeon$dispatch("-1332850595", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), intent});
            return;
        }
        if (i10 != 0) {
            super.onActivityResult(i10, i11, intent);
            return;
        }
        if (i11 == -1) {
            s3().K1();
            if (intent == null || (stringExtra = intent.getStringExtra("bindResultUrl")) == null) {
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-346440429")) {
                iSurgeon2.surgeon$dispatch("-346440429", new Object[]{this, stringExtra});
                return;
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                Uri uri = Uri.parse(stringExtra);
                if (i.a(uri.getPath(), "/app/card_polling_result.html")) {
                    s3().W1(uri);
                    return;
                }
                h hVar = yj.a.f17351e;
                if (hVar != null) {
                    rh.g.a(hVar, activity, stringExtra, null, null, 16);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        Intent intent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1623496060")) {
            iSurgeon.surgeon$dispatch("-1623496060", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        try {
            l lVar = null;
            if (getArguments() != null) {
                FragmentActivity activity = getActivity();
                Map<String, String> mapB = p.b((activity == null || (intent = activity.getIntent()) == null) ? null : intent.getDataString());
                if (mapB != null) {
                    V2().putAll(mapB);
                    lVar = l.a;
                }
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Context context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1372984704")) {
            return (View) iSurgeon.surgeon$dispatch("-1372984704", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        if (viewGroup == null || (context = viewGroup.getContext()) == null) {
            return null;
        }
        return new FrameLayout(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-542066817")) {
            iSurgeon.surgeon$dispatch("-542066817", new Object[]{this});
        } else {
            super.onResume();
            s3().L1();
        }
    }

    public final void r3(boolean z10, @Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "394056740")) {
            iSurgeon.surgeon$dispatch("394056740", new Object[]{this, Boolean.valueOf(z10), intent});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(z10 ? -1 : 0, intent);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    public final AuthCardPollingResultPageViewModel2 s3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "570924966") ? (AuthCardPollingResultPageViewModel2) iSurgeon.surgeon$dispatch("570924966", new Object[]{this}) : (AuthCardPollingResultPageViewModel2) this.f10976i.getValue();
    }
}
