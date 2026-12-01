package com.alibaba.global.verifysdk.sms;

import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import androidx.p002lifecycle.a1;
import androidx.p002lifecycle.d0;
import androidx.p002lifecycle.u0;
import androidx.p002lifecycle.v0;
import androidx.p002lifecycle.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.base.SubmitResp;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.ObservableObserveOn;
import io.reactivex.internal.operators.observable.r;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class SMSVerifyViewModel extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.verifysdk.base.d f12623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.verifysdk.base.d f12624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C0250e0<Integer> f12625c = new C0250e0<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final io.reactivex.disposables.a f12626d = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C0250e0<SubmitResp> f12627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final C0250e0<SubmitResp> f12628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.global.verifysdk.base.e.a> f12629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final d0 f12630h;

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final com.alibaba.global.verifysdk.base.d f12631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final com.alibaba.global.verifysdk.base.d f12632b;

        public a(@NotNull com.alibaba.global.verifysdk.base.d dVar, @NotNull com.alibaba.global.verifysdk.base.d dVar2) {
            this.f12631a = dVar;
            this.f12632b = dVar2;
        }

        @Override // androidx.lifecycle.z0.b
        public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
            return a1.a(this, cls, cVar);
        }

        @Override // androidx.lifecycle.z0.b
        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2044692557")) {
                return (T) iSurgeon.surgeon$dispatch("2044692557", new Object[]{this, cls});
            }
            kotlin.jvm.internal.i.f(cls, "modelClass");
            return new SMSVerifyViewModel(this.f12631a, this.f12632b);
        }
    }

    public SMSVerifyViewModel(@NotNull com.alibaba.global.verifysdk.base.d dVar, @NotNull com.alibaba.global.verifysdk.base.d dVar2) {
        this.f12623a = dVar;
        this.f12624b = dVar2;
        C0250e0<SubmitResp> c0250e0 = new C0250e0<>();
        this.f12627e = c0250e0;
        this.f12628f = new C0250e0<>();
        this.f12629g = new C0250e0<>();
        this.f12630h = u0.b(c0250e0, new k());
    }

    public static void N0(SMSVerifyViewModel$submit$3 sMSVerifyViewModel$submit$3, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1120182877")) {
            iSurgeon.surgeon$dispatch("-1120182877", new Object[]{sMSVerifyViewModel$submit$3, obj});
        } else {
            sMSVerifyViewModel$submit$3.invoke(obj);
        }
    }

    public static void O0(SMSVerifyViewModel$sendCode$2 sMSVerifyViewModel$sendCode$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-437603420")) {
            iSurgeon.surgeon$dispatch("-437603420", new Object[]{sMSVerifyViewModel$sendCode$2, obj});
        } else {
            sMSVerifyViewModel$sendCode$2.invoke(obj);
        }
    }

    public static SubmitResp P0(SMSVerifyViewModel$submit$1 sMSVerifyViewModel$submit$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1075954061")) {
            return (SubmitResp) iSurgeon.surgeon$dispatch("-1075954061", new Object[]{sMSVerifyViewModel$submit$1, obj});
        }
        kotlin.jvm.internal.i.f(sMSVerifyViewModel$submit$1, "$tmp0");
        return (SubmitResp) sMSVerifyViewModel$submit$1.invoke(obj);
    }

    public static SubmitResp S0(SMSVerifyViewModel$sendCode$1 sMSVerifyViewModel$sendCode$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1767140819")) {
            return (SubmitResp) iSurgeon.surgeon$dispatch("1767140819", new Object[]{sMSVerifyViewModel$sendCode$1, obj});
        }
        kotlin.jvm.internal.i.f(sMSVerifyViewModel$sendCode$1, "$tmp0");
        return (SubmitResp) sMSVerifyViewModel$sendCode$1.invoke(obj);
    }

    public static void T0(SMSVerifyViewModel$submit$2 sMSVerifyViewModel$submit$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1558192380")) {
            iSurgeon.surgeon$dispatch("-1558192380", new Object[]{sMSVerifyViewModel$submit$2, obj});
        } else {
            sMSVerifyViewModel$submit$2.invoke(obj);
        }
    }

    public static void U0(SMSVerifyViewModel$sendCode$3 sMSVerifyViewModel$sendCode$3, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "406083")) {
            iSurgeon.surgeon$dispatch("406083", new Object[]{sMSVerifyViewModel$sendCode$3, obj});
        } else {
            sMSVerifyViewModel$sendCode$3.invoke(obj);
        }
    }

    public static Boolean V0(SubmitResp submitResp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1456720110")) {
            return (Boolean) iSurgeon.surgeon$dispatch("1456720110", new Object[]{submitResp});
        }
        return Boolean.valueOf(submitResp.getValidateRemainTimes() < 1);
    }

    public static /* synthetic */ void c1(SMSVerifyViewModel sMSVerifyViewModel, String str, String str2, Throwable th2, int i10) {
        if ((i10 & 4) != 0) {
            th2 = null;
        }
        sMSVerifyViewModel.b1(str, str2, null, th2);
    }

    @NotNull
    public final C0250e0<Integer> H0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-961618404") ? (C0250e0) iSurgeon.surgeon$dispatch("-961618404", new Object[]{this}) : this.f12625c;
    }

    @NotNull
    public final C0250e0<com.alibaba.global.verifysdk.base.e.a> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-387950581") ? (C0250e0) iSurgeon.surgeon$dispatch("-387950581", new Object[]{this}) : this.f12629g;
    }

    @NotNull
    public final C0250e0<SubmitResp> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "119244246") ? (C0250e0) iSurgeon.surgeon$dispatch("119244246", new Object[]{this}) : this.f12628f;
    }

    @NotNull
    public final LiveData<Boolean> Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1776289512") ? (LiveData) iSurgeon.surgeon$dispatch("1776289512", new Object[]{this}) : this.f12630h;
    }

    @NotNull
    public final C0250e0<SubmitResp> Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-6538701") ? (C0250e0) iSurgeon.surgeon$dispatch("-6538701", new Object[]{this}) : this.f12627e;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.alibaba.global.verifysdk.sms.SMSVerifyViewModel$sendCode$2] */
    public final void a1(@NotNull LinkedHashMap linkedHashMap) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-309572394")) {
            iSurgeon.surgeon$dispatch("-309572394", new Object[]{this, linkedHashMap});
            return;
        }
        this.f12625c.m(2);
        uu1.l<JSONObject> lVarB = this.f12623a.b(linkedHashMap);
        final SMSVerifyViewModel$sendCode$1 sMSVerifyViewModel$sendCode$1 = SMSVerifyViewModel$sendCode$1.INSTANCE;
        yu1.h hVar = new yu1.h() { // from class: com.alibaba.global.verifysdk.sms.h
            public final Object apply(Object obj) {
                return SMSVerifyViewModel.S0(sMSVerifyViewModel$sendCode$1, obj);
            }
        };
        lVarB.getClass();
        r rVar = new r(lVarB, hVar);
        uu1.r rVar2 = wu1.a.a;
        ar1.e.b(rVar2);
        ObservableObserveOn observableObserveOnG = rVar.g(rVar2);
        final ?? r1 = new kv1.l<SubmitResp, kotlin.l>() { // from class: com.alibaba.global.verifysdk.sms.SMSVerifyViewModel$sendCode$2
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
                if (InstrumentAPI.support(iSurgeon2, "521944903")) {
                    iSurgeon2.surgeon$dispatch("521944903", new Object[]{this, submitResp});
                } else if (submitResp.getIdentityResult()) {
                    this.this$0.X0().m(submitResp);
                    this.this$0.H0().m(0);
                } else {
                    this.this$0.X0().m(submitResp);
                    this.this$0.b1("ERROR_TYPE_SHOW", submitResp.getErrorMsg(), submitResp.getErrorCode(), null);
                }
            }
        };
        this.f12626d.b(observableObserveOnG.i(new yu1.g() { // from class: com.alibaba.global.verifysdk.sms.i
            public final void accept(Object obj) {
                SMSVerifyViewModel.O0(r1, obj);
            }
        }, new j(new kv1.l<Throwable, kotlin.l>() { // from class: com.alibaba.global.verifysdk.sms.SMSVerifyViewModel$sendCode$3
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
                if (InstrumentAPI.support(iSurgeon2, "1360662897")) {
                    iSurgeon2.surgeon$dispatch("1360662897", new Object[]{this, th2});
                } else {
                    SMSVerifyViewModel.c1(this.this$0, "ERROR_TYPE_TOAST", th2.getMessage(), th2, 8);
                }
            }
        }, i10), Functions.c));
    }

    public final void b1(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1343640752")) {
            iSurgeon.surgeon$dispatch("1343640752", new Object[]{this, str, str2, th2, str3});
        } else {
            this.f12625c.m(3);
            this.f12629g.m(new com.alibaba.global.verifysdk.base.e.a(str, str2, str3, th2));
        }
    }

    public final void d1(@NotNull Map<String, String> map) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1200141529")) {
            iSurgeon.surgeon$dispatch("1200141529", new Object[]{this, map});
            return;
        }
        kotlin.jvm.internal.i.f(map, "params");
        this.f12625c.m(2);
        uu1.l<JSONObject> lVarB = this.f12624b.b(map);
        final SMSVerifyViewModel$submit$1 sMSVerifyViewModel$submit$1 = SMSVerifyViewModel$submit$1.INSTANCE;
        yu1.h hVar = new yu1.h() { // from class: com.alibaba.global.verifysdk.sms.l
            public final Object apply(Object obj) {
                return SMSVerifyViewModel.P0(sMSVerifyViewModel$submit$1, obj);
            }
        };
        lVarB.getClass();
        r rVar = new r(lVarB, hVar);
        uu1.r rVar2 = wu1.a.a;
        ar1.e.b(rVar2);
        this.f12626d.b(rVar.g(rVar2).i(new m(new kv1.l<SubmitResp, kotlin.l>() { // from class: com.alibaba.global.verifysdk.sms.SMSVerifyViewModel$submit$2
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
                if (InstrumentAPI.support(iSurgeon2, "1915096548")) {
                    iSurgeon2.surgeon$dispatch("1915096548", new Object[]{this, submitResp});
                } else if (submitResp.getIdentityResult()) {
                    this.this$0.Z0().m(submitResp);
                    this.this$0.H0().m(0);
                } else {
                    this.this$0.Z0().m(submitResp);
                    SMSVerifyViewModel.c1(this.this$0, "ERROR_TYPE_SHOW", submitResp.getErrorMsg(), null, 12);
                }
            }
        }), new n(new kv1.l<Throwable, kotlin.l>() { // from class: com.alibaba.global.verifysdk.sms.SMSVerifyViewModel$submit$3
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
                if (InstrumentAPI.support(iSurgeon2, "962122804")) {
                    iSurgeon2.surgeon$dispatch("962122804", new Object[]{this, th2});
                } else {
                    SMSVerifyViewModel.c1(this.this$0, "ERROR_TYPE_SHOW", th2.getMessage(), th2, 8);
                }
            }
        }, i10), Functions.c));
    }

    @Override // androidx.p002lifecycle.v0
    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "623025241")) {
            iSurgeon.surgeon$dispatch("623025241", new Object[]{this});
        } else {
            super.onCleared();
            this.f12626d.d();
        }
    }
}
