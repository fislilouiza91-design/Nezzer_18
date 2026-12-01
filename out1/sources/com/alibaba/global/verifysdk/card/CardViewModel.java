package com.alibaba.global.verifysdk.card;

import android.content.Context;
import android.text.TextUtils;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import androidx.p002lifecycle.d0;
import androidx.p002lifecycle.u0;
import androidx.p002lifecycle.v0;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.viewholder2.t0;
import com.alibaba.global.verifysdk.base.SubmitResp;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.myae.profile.MyAEProfileRepository;
import com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.ObservableCreate;
import io.reactivex.internal.operators.observable.ObservableSubscribeOn;
import io.reactivex.internal.operators.observable.r;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nCardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardViewModel.kt\ncom/alibaba/global/verifysdk/card/CardViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
public final class CardViewModel extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.verifysdk.base.d f12541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C0250e0<Integer> f12542b = new C0250e0<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.reactivex.disposables.a f12543c = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C0250e0<SubmitResp> f12544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.global.verifysdk.base.e.a> f12545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final d0 f12546f;

    public CardViewModel(@NotNull com.alibaba.global.verifysdk.base.d dVar) {
        this.f12541a = dVar;
        C0250e0<SubmitResp> c0250e0 = new C0250e0<>();
        this.f12544d = c0250e0;
        this.f12545e = new C0250e0<>();
        final int i10 = 0;
        this.f12546f = u0.b(c0250e0, new h1.a() { // from class: com.alibaba.global.verifysdk.card.o
            @Override // h1.a
            public final Object apply(Object obj) {
                switch (i10) {
                    case 0:
                        return CardViewModel.U0((SubmitResp) obj);
                    default:
                        return BaseFloorContainerViewModel.Y0((lt.c) obj);
                }
            }
        });
    }

    public static void N0(CardViewModel$handleConfirm$5 cardViewModel$handleConfirm$5, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1202180877")) {
            iSurgeon.surgeon$dispatch("-1202180877", new Object[]{cardViewModel$handleConfirm$5, obj});
        } else {
            cardViewModel$handleConfirm$5.invoke(obj);
        }
    }

    public static uu1.o O0(CardViewModel$handleConfirm$3 cardViewModel$handleConfirm$3, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1823809489") ? (uu1.o) iSurgeon.surgeon$dispatch("-1823809489", new Object[]{cardViewModel$handleConfirm$3, obj}) : (uu1.o) cardViewModel$handleConfirm$3.invoke(obj);
    }

    public static void P0(CardViewModel$handleConfirm$6 cardViewModel$handleConfirm$6, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-764171374")) {
            iSurgeon.surgeon$dispatch("-764171374", new Object[]{cardViewModel$handleConfirm$6, obj});
        } else {
            cardViewModel$handleConfirm$6.invoke(obj);
        }
    }

    public static SubmitResp S0(CardViewModel$handleConfirm$4 cardViewModel$handleConfirm$4, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-505657116")) {
            return (SubmitResp) iSurgeon.surgeon$dispatch("-505657116", new Object[]{cardViewModel$handleConfirm$4, obj});
        }
        kotlin.jvm.internal.i.f(cardViewModel$handleConfirm$4, "$tmp0");
        return (SubmitResp) cardViewModel$handleConfirm$4.invoke(obj);
    }

    public static void T0(String str, String str2, String str3, String str4, Map map, final uu1.m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2067207770")) {
            iSurgeon.surgeon$dispatch("-2067207770", new Object[]{str, str2, str3, str4, map, mVar});
        } else {
            kotlin.jvm.internal.i.f(map, "$data");
            sj.c.f15901a.d(str, str2, str3, str4, map, new kv1.p<Boolean, String, kotlin.l>() { // from class: com.alibaba.global.verifysdk.card.CardViewModel$handleConfirm$2$callback$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke(((Boolean) obj).booleanValue(), (String) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(boolean z10, @Nullable String str5) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2145989879")) {
                        iSurgeon2.surgeon$dispatch("2145989879", new Object[]{this, Boolean.valueOf(z10), str5});
                        return;
                    }
                    if (z10 && str5 != null && str5.length() > 0) {
                        mVar.onNext(str5);
                        mVar.onComplete();
                    } else {
                        uu1.m<String> mVar2 = mVar;
                        Context context = sj.f.f15910b;
                        mVar2.tryOnError(new Exception(context != null ? context.getString(2131890093) : null));
                    }
                }
            });
        }
    }

    public static Boolean U0(SubmitResp submitResp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1888494207")) {
            return (Boolean) iSurgeon.surgeon$dispatch("1888494207", new Object[]{submitResp});
        }
        return Boolean.valueOf(submitResp.getValidateRemainTimes() < 1);
    }

    @NotNull
    public final C0250e0<Integer> H0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-594234965") ? (C0250e0) iSurgeon.surgeon$dispatch("-594234965", new Object[]{this}) : this.f12542b;
    }

    @NotNull
    public final C0250e0<com.alibaba.global.verifysdk.base.e.a> V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1904802726") ? (C0250e0) iSurgeon.surgeon$dispatch("-1904802726", new Object[]{this}) : this.f12545e;
    }

    @NotNull
    public final LiveData<Boolean> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1541769799") ? (LiveData) iSurgeon.surgeon$dispatch("-1541769799", new Object[]{this}) : this.f12546f;
    }

    @NotNull
    public final C0250e0<SubmitResp> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "861627906") ? (C0250e0) iSurgeon.surgeon$dispatch("861627906", new Object[]{this}) : this.f12544d;
    }

    public final void Y0(@NotNull final Map<String, Object> map, @Nullable CardVerifyData cardVerifyData, @Nullable final String str) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1259153240")) {
            iSurgeon.surgeon$dispatch("-1259153240", new Object[]{this, map, cardVerifyData, str});
            return;
        }
        kotlin.jvm.internal.i.f(map, AHEScrollableLayout.MSG_PROPERTY_data);
        if (cardVerifyData == null) {
            return;
        }
        String permToken = cardVerifyData.getPermToken();
        if (permToken != null) {
            map.put("cardToken", permToken);
        }
        final String clientId = cardVerifyData.getClientId();
        final String tokenServerUrl = cardVerifyData.getTokenServerUrl();
        final String publicKey = cardVerifyData.getPublicKey();
        final String customerId = cardVerifyData.getCustomerId();
        if (TextUtils.isEmpty(tokenServerUrl) || TextUtils.isEmpty(publicKey)) {
            return;
        }
        this.f12542b.m(2);
        ObservableSubscribeOn observableSubscribeOnK = new ObservableCreate(new uu1.n() { // from class: com.alibaba.global.verifysdk.card.k
            public final void subscribe(uu1.m mVar) {
                CardViewModel.T0(tokenServerUrl, clientId, publicKey, customerId, map, mVar);
            }
        }).k(cv1.a.b);
        final kv1.l<String, uu1.o<? extends JSONObject>> lVar = new kv1.l<String, uu1.o<? extends JSONObject>>() { // from class: com.alibaba.global.verifysdk.card.CardViewModel$handleConfirm$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final uu1.o<? extends JSONObject> invoke(@NotNull String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1619106974")) {
                    return (uu1.o) iSurgeon2.surgeon$dispatch("1619106974", new Object[]{this, str2});
                }
                kotlin.jvm.internal.i.f(str2, "it");
                return this.this$0.f12541a.b(i0.k(new Pair[]{new Pair("token", str), new Pair("cacheCardToken", str2)}));
            }
        };
        uu1.l lVarE = observableSubscribeOnK.e(new yu1.h() { // from class: com.alibaba.global.verifysdk.card.l
            public final Object apply(Object obj) {
                switch (i10) {
                    case 0:
                        return CardViewModel.O0((CardViewModel$handleConfirm$3) lVar, obj);
                    default:
                        return MyAEProfileRepository.c(lVar, obj);
                }
            }
        });
        final CardViewModel$handleConfirm$4 cardViewModel$handleConfirm$4 = CardViewModel$handleConfirm$4.INSTANCE;
        yu1.h hVar = new yu1.h() { // from class: com.alibaba.global.verifysdk.card.m
            public final Object apply(Object obj) {
                return CardViewModel.S0(cardViewModel$handleConfirm$4, obj);
            }
        };
        lVarE.getClass();
        r rVar = new r(lVarE, hVar);
        uu1.r rVar2 = wu1.a.a;
        ar1.e.b(rVar2);
        this.f12543c.b(rVar.g(rVar2).i(new t0(new kv1.l<SubmitResp, kotlin.l>() { // from class: com.alibaba.global.verifysdk.card.CardViewModel$handleConfirm$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SubmitResp) obj);
                return kotlin.l.a;
            }

            public final void invoke(SubmitResp submitResp) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-83291590")) {
                    iSurgeon2.surgeon$dispatch("-83291590", new Object[]{this, submitResp});
                } else if (submitResp.getIdentityResult()) {
                    this.this$0.X0().m(submitResp);
                    this.this$0.H0().m(0);
                } else {
                    this.this$0.X0().m(submitResp);
                    this.this$0.Z0("ERROR_TYPE_SHOW", submitResp.getErrorMsg(), submitResp.getErrorCode(), null);
                }
            }
        }), new n(new kv1.l<Throwable, kotlin.l>() { // from class: com.alibaba.global.verifysdk.card.CardViewModel$handleConfirm$6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return kotlin.l.a;
            }

            public final void invoke(Throwable th2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "714378014")) {
                    iSurgeon2.surgeon$dispatch("714378014", new Object[]{this, th2});
                } else {
                    this.this$0.Z0("ERROR_TYPE_SHOW", th2.getMessage(), null, th2);
                }
            }
        }), Functions.c));
    }

    public final void Z0(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-376578431")) {
            iSurgeon.surgeon$dispatch("-376578431", new Object[]{this, "ERROR_TYPE_SHOW", str2, th2, str3});
        } else {
            this.f12542b.m(3);
            this.f12545e.m(new com.alibaba.global.verifysdk.base.e.a("ERROR_TYPE_SHOW", str2, str3, th2));
        }
    }

    @Override // androidx.p002lifecycle.v0
    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1950155560")) {
            iSurgeon.surgeon$dispatch("1950155560", new Object[]{this});
        } else {
            super.onCleared();
            this.f12543c.d();
        }
    }
}
