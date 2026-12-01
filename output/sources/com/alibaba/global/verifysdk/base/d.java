package com.alibaba.global.verifysdk.base;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import io.reactivex.internal.operators.observable.ObservableCreate;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import uu1.l;
import uu1.m;
import uu1.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f14647a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m<JSONObject> f14648a;

        public a(m<JSONObject> mVar) {
            this.f14648a = mVar;
        }

        public final void a(@NotNull Exception exc) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1681176627")) {
                iSurgeon.surgeon$dispatch("1681176627", new Object[]{this, exc});
            } else {
                this.f14648a.tryOnError(exc);
            }
        }

        public final void b(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1192353560")) {
                iSurgeon.surgeon$dispatch("1192353560", new Object[]{this, jSONObject});
                return;
            }
            m<JSONObject> mVar = this.f14648a;
            mVar.onNext(jSONObject);
            mVar.onComplete();
        }
    }

    public d(@NotNull String str) {
        this.f14647a = str;
    }

    public static void a(d this$0, Map params, m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-967773267")) {
            iSurgeon.surgeon$dispatch("-967773267", new Object[]{this$0, params, mVar});
            return;
        }
        i.f(this$0, "this$0");
        i.f(params, "$params");
        lj.d dVar = sk.a.f68336c;
        if (dVar == null) {
            c.a("netWorkAdapter not init ", mVar);
        } else {
            dVar.b(this$0.f14647a, params, new a(mVar));
        }
    }

    @NotNull
    public final l<JSONObject> b(@NotNull final Map<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-343864178")) {
            return (l) iSurgeon.surgeon$dispatch("-343864178", new Object[]{this, params});
        }
        i.f(params, "params");
        return new ObservableCreate(new n() { // from class: com.alibaba.global.verifysdk.base.b
            @Override // uu1.n
            public final void subscribe(m mVar) {
                d.a(this.f14645a, params, mVar);
            }
        }).k(cv1.a.f50481b);
    }
}
