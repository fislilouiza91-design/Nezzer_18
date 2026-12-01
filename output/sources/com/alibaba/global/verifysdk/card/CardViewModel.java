package com.alibaba.global.verifysdk.card;

import android.content.Context;
import android.text.TextUtils;
import androidx.p004lifecycle.LiveData;
import androidx.p004lifecycle.d0;
import androidx.p004lifecycle.e0;
import androidx.p004lifecycle.u0;
import androidx.p004lifecycle.v0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.viewholder2.t0;
import com.alibaba.global.verifysdk.base.SubmitResp;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.ObservableCreate;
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
    public final com.alibaba.global.verifysdk.base.d f14658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e0<Integer> f14659b = new e0<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.reactivex.disposables.a f14660c = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final e0<SubmitResp> f14661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final e0<com.alibaba.global.verifysdk.base.e.a> f14662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final d0 f14663f;

    public CardViewModel(@NotNull com.alibaba.global.verifysdk.base.d dVar) {
        this.f14658a = dVar;
        e0<SubmitResp> e0Var = new e0<>();
        this.f14661d = e0Var;
        this.f14662e = new e0<>();
        this.f14663f = u0.b(e0Var, new o(0));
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
        return InstrumentAPI.support(iSurgeon, "-1823809489") ? (uu1.o) iSurgeon.surgeon$dispatch("-1823809489", new Object[]{cardViewModel$handleConfirm$3, obj}) : cardViewModel$handleConfirm$3.invoke(obj);
    }

    public static void P0(CardViewModel$handleConfirm$6 cardViewModel$handleConfirm$6, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-764171374")) {
            iSurgeon.surgeon$dispatch("-764171374", new Object[]{cardViewModel$handleConfirm$6, obj});
        } else {
            cardViewModel$handleConfirm$6.invoke(obj);
        }
    }

    public static SubmitResp S0(CardViewModel$handleConfirm$4 tmp0, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-505657116")) {
            return (SubmitResp) iSurgeon.surgeon$dispatch("-505657116", new Object[]{tmp0, obj});
        }
        kotlin.jvm.internal.i.f(tmp0, "$tmp0");
        return tmp0.invoke(obj);
    }

    public static void T0(String str, String str2, String str3, String str4, Map data, final uu1.m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2067207770")) {
            iSurgeon.surgeon$dispatch("-2067207770", new Object[]{str, str2, str3, str4, data, mVar});
        } else {
            kotlin.jvm.internal.i.f(data, "$data");
            sj.c.f68307a.d(str, str2, str3, str4, data, new kv1.p<Boolean, String, kotlin.l>() { // from class: com.alibaba.global.verifysdk.card.CardViewModel$handleConfirm$2$callback$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kv1.p
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ kotlin.l mo0invoke(Boolean bool, String str5) {
                    invoke(bool.booleanValue(), str5);
                    return kotlin.l.f58020a;
                }

                public final void invoke(boolean z12, @Nullable String str5) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2145989879")) {
                        iSurgeon2.surgeon$dispatch("2145989879", new Object[]{this, Boolean.valueOf(z12), str5});
                        return;
                    }
                    if (z12 && str5 != null && str5.length() > 0) {
                        mVar.onNext(str5);
                        mVar.onComplete();
                    } else {
                        uu1.m<String> mVar2 = mVar;
                        Context context = sj.f.f68316b;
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
    public final e0<Integer> H0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-594234965") ? (e0) iSurgeon.surgeon$dispatch("-594234965", new Object[]{this}) : this.f14659b;
    }

    @NotNull
    public final e0<com.alibaba.global.verifysdk.base.e.a> V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1904802726") ? (e0) iSurgeon.surgeon$dispatch("-1904802726", new Object[]{this}) : this.f14662e;
    }

    @NotNull
    public final LiveData<Boolean> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1541769799") ? (LiveData) iSurgeon.surgeon$dispatch("-1541769799", new Object[]{this}) : this.f14663f;
    }

    @NotNull
    public final e0<SubmitResp> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "861627906") ? (e0) iSurgeon.surgeon$dispatch("861627906", new Object[]{this}) : this.f14661d;
    }

    /* JADX WARN: Type inference failed for: r12v5, types: [com.alibaba.global.verifysdk.card.CardViewModel$handleConfirm$3, kotlin.jvm.internal.Lambda] */
    public final void Y0(@NotNull final Map<String, Object> data, @Nullable CardVerifyData cardVerifyData, @Nullable final String str) throws Exception {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1259153240")) {
            iSurgeon.surgeon$dispatch("-1259153240", new Object[]{this, data, cardVerifyData, str});
            return;
        }
        kotlin.jvm.internal.i.f(data, "data");
        if (cardVerifyData == null) {
            return;
        }
        String permToken = cardVerifyData.getPermToken();
        if (permToken != null) {
            data.put("cardToken", permToken);
        }
        final String clientId = cardVerifyData.getClientId();
        final String tokenServerUrl = cardVerifyData.getTokenServerUrl();
        final String publicKey = cardVerifyData.getPublicKey();
        final String customerId = cardVerifyData.getCustomerId();
        if (TextUtils.isEmpty(tokenServerUrl) || TextUtils.isEmpty(publicKey)) {
            return;
        }
        this.f14659b.m(2);
        uu1.l<R> lVarE = new ObservableCreate(new uu1.n() { // from class: com.alibaba.global.verifysdk.card.k
            @Override // uu1.n
            public final void subscribe(uu1.m mVar) {
                CardViewModel.T0(tokenServerUrl, clientId, publicKey, customerId, data, mVar);
            }
        }).k(cv1.a.f50481b).e(new l(new kv1.l<String, uu1.o<? extends JSONObject>>() { // from class: com.alibaba.global.verifysdk.card.CardViewModel$handleConfirm$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public final uu1.o<? extends JSONObject> invoke(@NotNull String it) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1619106974")) {
                    return (uu1.o) iSurgeon2.surgeon$dispatch("1619106974", new Object[]{this, it});
                }
                kotlin.jvm.internal.i.f(it, "it");
                return this.this$0.f14658a.b(i0.k(new Pair("token", str), new Pair("cacheCardToken", it)));
            }
        }, i12));
        final CardViewModel$handleConfirm$4 cardViewModel$handleConfirm$4 = CardViewModel$handleConfirm$4.INSTANCE;
        yu1.h hVar = new yu1.h() { // from class: com.alibaba.global.verifysdk.card.m
            @Override // yu1.h
            public final Object apply(Object obj) {
                return CardViewModel.S0(cardViewModel$handleConfirm$4, obj);
            }
        };
        lVarE.getClass();
        r rVar = new r(lVarE, hVar);
        uu1.r rVar2 = wu1.a.f72510a;
        ar1.e.b(rVar2);
        this.f14660c.b(rVar.g(rVar2).i(new t0(new kv1.l<SubmitResp, kotlin.l>() { // from class: com.alibaba.global.verifysdk.card.CardViewModel$handleConfirm$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(SubmitResp submitResp) {
                invoke2(submitResp);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SubmitResp submitResp) {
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

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th2) {
                invoke2(th2);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "714378014")) {
                    iSurgeon2.surgeon$dispatch("714378014", new Object[]{this, th2});
                } else {
                    this.this$0.Z0("ERROR_TYPE_SHOW", th2.getMessage(), null, th2);
                }
            }
        }), Functions.f56072c));
    }

    public final void Z0(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-376578431")) {
            iSurgeon.surgeon$dispatch("-376578431", new Object[]{this, "ERROR_TYPE_SHOW", str2, th2, str3});
        } else {
            this.f14659b.m(3);
            this.f14662e.m(new com.alibaba.global.verifysdk.base.e.a("ERROR_TYPE_SHOW", str2, str3, th2));
        }
    }

    @Override // androidx.p004lifecycle.v0
    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1950155560")) {
            iSurgeon.surgeon$dispatch("1950155560", new Object[]{this});
        } else {
            super.onCleared();
            this.f14660c.d();
        }
    }
}
