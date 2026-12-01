package com.alibaba.aliexpress.android.search.recommend.net;

import android.util.Log;
import com.alibaba.aliexpress.android.search.recommend.RcmdController;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ia.d;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;
import u9.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nRcmdRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RcmdRequester.kt\ncom/alibaba/aliexpress/android/search/recommend/net/RcmdRequester$syncLoadSearchCache$1\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,212:1\n24#2,4:213\n*S KotlinDebug\n*F\n+ 1 RcmdRequester.kt\ncom/alibaba/aliexpress/android/search/recommend/net/RcmdRequester$syncLoadSearchCache$1\n*L\n129#1:213,4\n*E\n"})
public final class a implements u9.b<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RcmdRequester f7499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RcmdController.d f7500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c<d> f7501c;

    public a(RcmdRequester rcmdRequester, RcmdController.d dVar, c cVar) {
        this.f7499a = rcmdRequester;
        this.f7500b = dVar;
        this.f7501c = cVar;
    }

    @Override // u9.b
    public final void b(@Nullable JSONObject jSONObject, boolean z10, @Nullable String str, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1315278288")) {
            iSurgeon.surgeon$dispatch("-1315278288", new Object[]{this, jSONObject, Boolean.valueOf(z10), str, Boolean.valueOf(z11)});
            return;
        }
        if (!tb.a.f16105a.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        ga.a<d> aVarF = this.f7499a.f();
        d dVar = aVarF != null ? (d) aVarF.h(jSONObject) : null;
        if (dVar != null) {
            dVar.r(true);
        }
        this.f7500b.d(dVar, this.f7501c);
    }

    @Override // u9.b
    public final void c(w9.b bVar) {
        d dVar = (d) bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1133124104")) {
            iSurgeon.surgeon$dispatch("-1133124104", new Object[]{this, dVar});
        } else {
            u9.b.a.c(this, dVar);
        }
    }

    @Override // u9.b
    public final void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-245134519")) {
            iSurgeon.surgeon$dispatch("-245134519", new Object[]{this});
        } else {
            u9.b.a.b(this);
        }
    }
}
