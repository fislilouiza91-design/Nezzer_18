package com.alibaba.global.payment.cards;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import androidx.p002lifecycle.f0;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.alibaba.global.payment.sdk.repo.PaymentRepository;
import com.alibaba.global.payment.sdk.util.Transformations;
import com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.ktx.arch.AppKtKt;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.w.library.page.open.fragment.OpenWalletResultFragment;
import dp0.h;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.e;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rh.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nAuthCardPollingResultPageViewModel2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthCardPollingResultPageViewModel2.kt\ncom/alibaba/global/payment/cards/AuthCardPollingResultPageViewModel2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,206:1\n1#2:207\n215#3,2:208\n*S KotlinDebug\n*F\n+ 1 AuthCardPollingResultPageViewModel2.kt\ncom/alibaba/global/payment/cards/AuthCardPollingResultPageViewModel2\n*L\n107#1:208,2\n*E\n"})
public final class AuthCardPollingResultPageViewModel2 extends PaymentPageViewModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public FragmentActivity C0;

    @NotNull
    public final LiveData<String> R0;

    @NotNull
    public final C0250e0<Pair<String, BindCardResultActionViewModel.ToastDTO>> S0;

    @Nullable
    public b T0;

    @NotNull
    public final C0250e0<Map<String, String>> Z;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    @NotNull
    public final e f10980c0;

    public AuthCardPollingResultPageViewModel2(@NotNull C0250e0<Map<String, String>> c0250e0, @NotNull PaymentRepository paymentRepository) {
        super(c0250e0, paymentRepository);
        this.Z = c0250e0;
        this.f10980c0 = AppKtKt.a(new kv1.a<Handler>() { // from class: com.alibaba.global.payment.cards.AuthCardPollingResultPageViewModel2$mainHandler$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Handler m207invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-562392805") ? (Handler) iSurgeon.surgeon$dispatch("-562392805", new Object[]{this}) : new Handler(Looper.getMainLooper());
            }
        });
        this.R0 = Transformations.a(c0250e0, new l<Map<String, String>, String>() { // from class: com.alibaba.global.payment.cards.AuthCardPollingResultPageViewModel2$transactionId$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final String invoke(@Nullable Map<String, String> map) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-93615521")) {
                    return (String) iSurgeon.surgeon$dispatch("-93615521", new Object[]{this, map});
                }
                if (map != null) {
                    return map.get("transactionId");
                }
                return null;
            }
        });
        this.S0 = new C0250e0<>();
    }

    public static void G1(AuthCardPollingResultPageViewModel2 authCardPollingResultPageViewModel2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1116372401")) {
            iSurgeon.surgeon$dispatch("1116372401", new Object[]{authCardPollingResultPageViewModel2});
        } else {
            i.f(authCardPollingResultPageViewModel2, "this$0");
            authCardPollingResultPageViewModel2.p1().m(new com.alibaba.arch.lifecycle.b<>(Boolean.TRUE));
        }
    }

    public static void H1(hk.a aVar, final AuthCardPollingResultPageViewModel2 authCardPollingResultPageViewModel2) {
        LiveData<com.alibaba.arch.i<com.alibaba.global.payment.sdk.model.e>> liveDataG1;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1196685420")) {
            iSurgeon.surgeon$dispatch("-1196685420", new Object[]{aVar, authCardPollingResultPageViewModel2});
            return;
        }
        i.f(authCardPollingResultPageViewModel2, "this$0");
        if (aVar != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1398974549")) {
                iSurgeon2.surgeon$dispatch("1398974549", new Object[]{authCardPollingResultPageViewModel2, aVar});
                return;
            }
            FragmentActivity fragmentActivity = authCardPollingResultPageViewModel2.C0;
            if (fragmentActivity == null || (liveDataG1 = authCardPollingResultPageViewModel2.g1(aVar)) == null) {
                return;
            }
            liveDataG1.f(fragmentActivity, new f0() { // from class: com.alibaba.global.payment.cards.c
                @Override // androidx.p002lifecycle.f0
                public final void onChanged(Object obj) {
                    switch (i10) {
                        case 0:
                            AuthCardPollingResultPageViewModel2.I1((AuthCardPollingResultPageViewModel2) authCardPollingResultPageViewModel2, (com.alibaba.arch.i) obj);
                            break;
                        case 1:
                            AIProductDetailFragment.L2((AIProductDetailFragment) authCardPollingResultPageViewModel2, (List) obj);
                            break;
                        case 2:
                            KRHomeFragmentV5.V2((KRHomeFragmentV5) authCardPollingResultPageViewModel2, (Boolean) obj);
                            break;
                        default:
                            OpenWalletResultFragment.o3((OpenWalletResultFragment) authCardPollingResultPageViewModel2, (com.alibaba.arch.i) obj);
                            break;
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void I1(AuthCardPollingResultPageViewModel2 authCardPollingResultPageViewModel2, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1938799712")) {
            iSurgeon.surgeon$dispatch("-1938799712", new Object[]{authCardPollingResultPageViewModel2, iVar});
        } else {
            i.f(authCardPollingResultPageViewModel2, "this$0");
            authCardPollingResultPageViewModel2.a1(iVar != null ? (com.alibaba.global.payment.sdk.model.e) iVar.f9330b : null);
        }
    }

    public static void J1(AuthCardPollingResultPageViewModel2 authCardPollingResultPageViewModel2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-266811244")) {
            iSurgeon.surgeon$dispatch("-266811244", new Object[]{authCardPollingResultPageViewModel2});
            return;
        }
        i.f(authCardPollingResultPageViewModel2, "this$0");
        authCardPollingResultPageViewModel2.U1("Cancel", null, null);
        FragmentActivity fragmentActivity = authCardPollingResultPageViewModel2.C0;
        if (fragmentActivity != null) {
            fragmentActivity.finish();
        }
    }

    public final void K1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "576262037")) {
            iSurgeon.surgeon$dispatch("576262037", new Object[]{this});
        } else {
            this.T0 = null;
        }
    }

    public final void L1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2072223619")) {
            iSurgeon.surgeon$dispatch("-2072223619", new Object[]{this});
            return;
        }
        b bVar = this.T0;
        if (bVar != null) {
            M1().post(bVar);
            this.T0 = null;
        }
    }

    public final Handler M1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "991960387") ? (Handler) iSurgeon.surgeon$dispatch("991960387", new Object[]{this}) : (Handler) this.f10980c0.getValue();
    }

    @NotNull
    public final C0250e0<Pair<String, BindCardResultActionViewModel.ToastDTO>> Q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1243802735") ? (C0250e0) iSurgeon.surgeon$dispatch("-1243802735", new Object[]{this}) : this.S0;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference failed for: r13v10, types: [com.alibaba.global.payment.cards.b] */
    public final void R1(@NotNull BindCardResultActionViewModel bindCardResultActionViewModel) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "16559364")) {
            iSurgeon.surgeon$dispatch("16559364", new Object[]{this, bindCardResultActionViewModel});
            return;
        }
        i.f(bindCardResultActionViewModel, "resultActionViewModel");
        String strD1 = bindCardResultActionViewModel.d1();
        if (strD1 != null) {
            Bundle bundle = null;
            switch (strD1.hashCode()) {
                case -1431966682:
                    if (strD1.equals("DONE_SUCCESS")) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "621873285")) {
                            iSurgeon2.surgeon$dispatch("621873285", new Object[]{this});
                            return;
                        } else {
                            this.S0.m(new Pair<>("success", (Object) null));
                            return;
                        }
                    }
                    return;
                case -994602680:
                    if (strD1.equals("QUERY_BIND_RESULT")) {
                        S1(bindCardResultActionViewModel);
                        return;
                    }
                    return;
                case -247384646:
                    if (!strD1.equals("DONE_PENDING")) {
                        return;
                    }
                    break;
                case -169750535:
                    if (strD1.equals("DONE_REDIRECT")) {
                        String strH1 = bindCardResultActionViewModel.h1();
                        Map<String, String> mapF1 = bindCardResultActionViewModel.f1();
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-846210891")) {
                            iSurgeon3.surgeon$dispatch("-846210891", new Object[]{this, strH1, mapF1});
                            return;
                        }
                        FragmentActivity fragmentActivity = this.C0;
                        if (strH1 == null || fragmentActivity == null) {
                            return;
                        }
                        if (mapF1 != null) {
                            bundle = new Bundle();
                            for (Map.Entry<String, String> entry : mapF1.entrySet()) {
                                bundle.putString(entry.getKey(), entry.getValue());
                            }
                        }
                        Bundle bundle2 = bundle;
                        h hVar = yj.a.f17351e;
                        if (hVar != null) {
                            g.a(hVar, fragmentActivity, strH1, null, bundle2, 20);
                        }
                        FragmentActivity fragmentActivity2 = this.C0;
                        if (fragmentActivity2 != null) {
                            fragmentActivity2.finish();
                            return;
                        }
                        return;
                    }
                    return;
                case -160927330:
                    if (strD1.equals("BIND_REDIRECT")) {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "126887307")) {
                            iSurgeon4.surgeon$dispatch("126887307", new Object[]{this, bindCardResultActionViewModel});
                            return;
                        }
                        String strH2 = bindCardResultActionViewModel.h1();
                        if (strH2 == null || w.E(strH2)) {
                            return;
                        }
                        String strH3 = bindCardResultActionViewModel.h1();
                        String strG1 = bindCardResultActionViewModel.g1();
                        Map<String, String> mapF2 = bindCardResultActionViewModel.f1();
                        Intent intent = new Intent("android.intent.action.NAV.ACTION", Uri.parse("https://m.aliexpress.com/app/pay_web_view.htm"));
                        intent.putExtra("url", strH3);
                        intent.putExtra("httpRequestMetod", i.a(strG1, "POST") ? 2 : 1);
                        if (mapF2 != null) {
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            String strN = InstrumentAPI.support(iSurgeon5, "1958444551") ? (String) iSurgeon5.surgeon$dispatch("1958444551", new Object[]{this, mapF2}) : y.N(mapF2.entrySet(), "&", (String) null, (String) null, new l<Map.Entry<? extends String, ? extends String>, CharSequence>() { // from class: com.alibaba.global.payment.cards.AuthCardPollingResultPageViewModel2$urlString$1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                @NotNull
                                public final CharSequence invoke(@NotNull Map.Entry<String, String> entry2) {
                                    ISurgeon iSurgeon6 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon6, "1617290560")) {
                                        return (CharSequence) iSurgeon6.surgeon$dispatch("1617290560", new Object[]{this, entry2});
                                    }
                                    i.f(entry2, "it");
                                    return entry2.getKey() + '=' + URLEncoder.encode(entry2.getValue(), "UTF-8");
                                }
                            }, 30);
                            if (strN != null) {
                                intent.putExtra("postParameter", strN);
                            }
                        }
                        this.T0 = new Runnable() { // from class: com.alibaba.global.payment.cards.b
                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (i10) {
                                    case 0:
                                        AuthCardPollingResultPageViewModel2.J1((AuthCardPollingResultPageViewModel2) this);
                                        break;
                                    default:
                                        com.aliexpress.adc.bridge.systemwebview.net.adapter.b.a((com.aliexpress.adc.bridge.systemwebview.net.adapter.b) this);
                                        break;
                                }
                            }
                        };
                        FragmentActivity fragmentActivity3 = this.C0;
                        if (fragmentActivity3 != null) {
                            fragmentActivity3.startActivityForResult(intent, 0);
                            return;
                        }
                        return;
                    }
                    return;
                case 948818842:
                    if (!strD1.equals("DONE_FAILED")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            U1(bindCardResultActionViewModel.d1(), bindCardResultActionViewModel.i1(), bindCardResultActionViewModel.e1());
        }
    }

    public final void S1(BindCardResultActionViewModel bindCardResultActionViewModel) {
        List<hk.a> listA;
        ISurgeon iSurgeon = $surgeonFlag;
        hk.a aVar = bindCardResultActionViewModel;
        if (InstrumentAPI.support(iSurgeon, "-1722671344")) {
            iSurgeon.surgeon$dispatch("-1722671344", new Object[]{this, bindCardResultActionViewModel});
            return;
        }
        if (bindCardResultActionViewModel == null) {
            com.alibaba.global.payment.sdk.model.e eVarD = S0().d();
            aVar = (eVarD == null || (listA = eVarD.a()) == null) ? null : (hk.a) y.I(listA);
        }
        M1().post(new a5.b(this, 4));
        M1().postDelayed(new androidx.profileinstaller.h(aVar, this, 1), 3000L);
    }

    public final void U1(String str, BindCardResultActionViewModel.ToastDTO toastDTO, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549318295")) {
            iSurgeon.surgeon$dispatch("-1549318295", new Object[]{this, str, toastDTO, str2});
            return;
        }
        C0250e0<Pair<String, BindCardResultActionViewModel.ToastDTO>> c0250e0 = this.S0;
        if (str == null) {
            str = AHERecyclerLayout.LOAD_MORE_FAIL_STRING;
        }
        c0250e0.m(new Pair<>(str, toastDTO));
    }

    public final void V1(@Nullable FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1358844982")) {
            iSurgeon.surgeon$dispatch("-1358844982", new Object[]{this, fragmentActivity});
        } else {
            this.C0 = fragmentActivity;
        }
    }

    public final void W1(@NotNull Uri uri) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "97635337")) {
            iSurgeon.surgeon$dispatch("97635337", new Object[]{this, uri});
            return;
        }
        try {
            obj = Result.constructor-impl(uri.getQueryParameter("transactionId"));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            return;
        }
        LiveData<String> liveData = this.R0;
        String strD = liveData.d();
        if (strD == null || w.E(strD) || i.a(liveData.d(), str)) {
            S1(null);
            return;
        }
        Map<String, String> mapA = d.a("transactionId", str);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1759109634")) {
            iSurgeon2.surgeon$dispatch("-1759109634", new Object[]{this, mapA});
        } else {
            this.Z.j(mapA);
        }
    }

    @Override // androidx.p002lifecycle.v0
    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "727884991")) {
            iSurgeon.surgeon$dispatch("727884991", new Object[]{this});
        } else {
            super.onCleared();
            this.C0 = null;
        }
    }
}
