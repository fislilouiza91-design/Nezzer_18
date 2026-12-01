package com.alibaba.global.verifysdk.password;

import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import androidx.p002lifecycle.d0;
import androidx.p002lifecycle.u0;
import androidx.p002lifecycle.v0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.viewholder2.d1;
import com.alibaba.global.verifysdk.base.SubmitResp;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.ObservableObserveOn;
import io.reactivex.internal.operators.observable.r;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uu1.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class PasswordViewModel extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.verifysdk.base.d f12587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C0250e0<Integer> f12588b = new C0250e0<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.reactivex.disposables.a f12589c = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C0250e0<SubmitResp> f12590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.global.verifysdk.base.e.a> f12591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final d0 f12592f;

    public PasswordViewModel(@NotNull com.alibaba.global.verifysdk.base.d dVar) {
        this.f12587a = dVar;
        C0250e0<SubmitResp> c0250e0 = new C0250e0<>();
        this.f12590d = c0250e0;
        this.f12591e = new C0250e0<>();
        this.f12592f = u0.b(c0250e0, new k());
    }

    public static o N0(PasswordViewModel$submit$1 passwordViewModel$submit$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1795182833") ? (o) iSurgeon.surgeon$dispatch("1795182833", new Object[]{passwordViewModel$submit$1, obj}) : (o) passwordViewModel$submit$1.invoke(obj);
    }

    public static void O0(PasswordViewModel$submit$3 passwordViewModel$submit$3, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-233439947")) {
            iSurgeon.surgeon$dispatch("-233439947", new Object[]{passwordViewModel$submit$3, obj});
        } else {
            passwordViewModel$submit$3.invoke(obj);
        }
    }

    public static Boolean P0(SubmitResp submitResp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-260998945")) {
            return (Boolean) iSurgeon.surgeon$dispatch("-260998945", new Object[]{submitResp});
        }
        return Boolean.valueOf(submitResp.getValidateRemainTimes() < 1);
    }

    public static void S0(PasswordViewModel$submit$4 passwordViewModel$submit$4, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "204569556")) {
            iSurgeon.surgeon$dispatch("204569556", new Object[]{passwordViewModel$submit$4, obj});
        } else {
            passwordViewModel$submit$4.invoke(obj);
        }
    }

    public static SubmitResp T0(PasswordViewModel$submit$2 passwordViewModel$submit$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-886899742")) {
            return (SubmitResp) iSurgeon.surgeon$dispatch("-886899742", new Object[]{passwordViewModel$submit$2, obj});
        }
        kotlin.jvm.internal.i.f(passwordViewModel$submit$2, "$tmp0");
        return (SubmitResp) passwordViewModel$submit$2.invoke(obj);
    }

    @NotNull
    public final C0250e0<Integer> H0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1363392693") ? (C0250e0) iSurgeon.surgeon$dispatch("-1363392693", new Object[]{this}) : this.f12588b;
    }

    @NotNull
    public final C0250e0<com.alibaba.global.verifysdk.base.e.a> U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-138419718") ? (C0250e0) iSurgeon.surgeon$dispatch("-138419718", new Object[]{this}) : this.f12591e;
    }

    @NotNull
    public final LiveData<Boolean> V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-621558759") ? (LiveData) iSurgeon.surgeon$dispatch("-621558759", new Object[]{this}) : this.f12592f;
    }

    @NotNull
    public final C0250e0<SubmitResp> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "435426210") ? (C0250e0) iSurgeon.surgeon$dispatch("435426210", new Object[]{this}) : this.f12590d;
    }

    public final void X0(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "479284449")) {
            iSurgeon.surgeon$dispatch("479284449", new Object[]{this, "ERROR_TYPE_SHOW", str2, th2, str3});
        } else {
            this.f12588b.m(3);
            this.f12591e.m(new com.alibaba.global.verifysdk.base.e.a("ERROR_TYPE_SHOW", str2, str3, th2));
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.alibaba.global.verifysdk.password.PasswordViewModel$submit$1] */
    public final void Y0(@NotNull final String str, @NotNull final String str2, @NotNull final Map<String, String> map) {
        int i10 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2003954252")) {
            iSurgeon.surgeon$dispatch("-2003954252", new Object[]{this, str, str2, map});
            return;
        }
        kotlin.jvm.internal.i.f(str, "pwd");
        this.f12588b.m(2);
        ObservableObserveOn observableObserveOnG = uu1.l.f(str).g(cv1.a.a);
        final ?? r6 = new kv1.l<String, o<? extends JSONObject>>() { // from class: com.alibaba.global.verifysdk.password.PasswordViewModel$submit$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final o<? extends JSONObject> invoke(@NotNull String str3) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "865946710")) {
                    return (o) iSurgeon2.surgeon$dispatch("865946710", new Object[]{this, str3});
                }
                kotlin.jvm.internal.i.f(str3, "it");
                uk.c cVar = uk.c.f16541a;
                String strA = uk.b.a(str);
                kotlin.jvm.internal.i.e(strA, "getMd5Hex(pwd)");
                LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("identityCode", cVar.b(strA, str2)), new Pair("identityCodeType", "PIN_CODE")});
                linkedHashMapK.putAll(map);
                return this.f12587a.b(linkedHashMapK);
            }
        };
        uu1.l lVarE = observableObserveOnG.e(new yu1.h() { // from class: com.alibaba.global.verifysdk.password.i
            public final Object apply(Object obj) {
                return PasswordViewModel.N0(r6, obj);
            }
        });
        final PasswordViewModel$submit$2 passwordViewModel$submit$2 = PasswordViewModel$submit$2.INSTANCE;
        yu1.h hVar = new yu1.h() { // from class: com.alibaba.global.verifysdk.password.j
            public final Object apply(Object obj) {
                return PasswordViewModel.T0(passwordViewModel$submit$2, obj);
            }
        };
        lVarE.getClass();
        r rVar = new r(lVarE, hVar);
        uu1.r rVar2 = wu1.a.a;
        ar1.e.b(rVar2);
        this.f12589c.b(rVar.g(rVar2).i(new d1(new kv1.l<SubmitResp, kotlin.l>() { // from class: com.alibaba.global.verifysdk.password.PasswordViewModel$submit$3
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
                if (InstrumentAPI.support(iSurgeon2, "-901951502")) {
                    iSurgeon2.surgeon$dispatch("-901951502", new Object[]{this, submitResp});
                } else if (submitResp.getIdentityResult()) {
                    this.this$0.W0().m(submitResp);
                    this.this$0.H0().m(0);
                } else {
                    this.this$0.W0().m(submitResp);
                    this.this$0.X0("ERROR_TYPE_SHOW", submitResp.getErrorMsg(), submitResp.getErrorCode(), null);
                }
            }
        }), new androidx.credentials.playservices.a(new kv1.l<Throwable, kotlin.l>() { // from class: com.alibaba.global.verifysdk.password.PasswordViewModel$submit$4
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
                if (InstrumentAPI.support(iSurgeon2, "-259453338")) {
                    iSurgeon2.surgeon$dispatch("-259453338", new Object[]{this, th2});
                } else {
                    this.this$0.X0("ERROR_TYPE_SHOW", th2.getMessage(), null, th2);
                }
            }
        }, i10), Functions.c));
    }

    @Override // androidx.p002lifecycle.v0
    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-632565560")) {
            iSurgeon.surgeon$dispatch("-632565560", new Object[]{this});
        } else {
            super.onCleared();
            this.f12589c.d();
        }
    }
}
