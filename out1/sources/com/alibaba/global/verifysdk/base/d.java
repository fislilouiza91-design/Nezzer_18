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
    public final String f12530a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m<JSONObject> f12531a;

        public a(m<JSONObject> mVar) {
            this.f12531a = mVar;
        }

        public final void a(@NotNull Exception exc) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1681176627")) {
                iSurgeon.surgeon$dispatch("1681176627", new Object[]{this, exc});
            } else {
                this.f12531a.tryOnError(exc);
            }
        }

        public final void b(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1192353560")) {
                iSurgeon.surgeon$dispatch("1192353560", new Object[]{this, jSONObject});
                return;
            }
            m<JSONObject> mVar = this.f12531a;
            mVar.onNext(jSONObject);
            mVar.onComplete();
        }
    }

    public d(@NotNull String str) {
        this.f12530a = str;
    }

    public static void a(d dVar, Map map, m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-967773267")) {
            iSurgeon.surgeon$dispatch("-967773267", new Object[]{dVar, map, mVar});
            return;
        }
        i.f(dVar, "this$0");
        i.f(map, "$params");
        lj.d dVar2 = sk.a.f15917c;
        if (dVar2 == null) {
            c.a("netWorkAdapter not init ", mVar);
        } else {
            dVar2.b(dVar.f12530a, map, new a(mVar));
        }
    }

    @NotNull
    public final l<JSONObject> b(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-343864178")) {
            return (l) iSurgeon.surgeon$dispatch("-343864178", new Object[]{this, map});
        }
        i.f(map, "params");
        return new ObservableCreate(new n() { // from class: com.alibaba.global.verifysdk.base.b
            public final void subscribe(m mVar) {
                d.a(this.f12528a, map, mVar);
            }
        }).k(cv1.a.b);
    }
}
