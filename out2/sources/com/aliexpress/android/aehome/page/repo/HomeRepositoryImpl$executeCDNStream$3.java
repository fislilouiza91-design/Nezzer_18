package com.aliexpress.android.aehome.page.repo;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HomeRepositoryImpl$executeCDNStream$3 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ HomeRepositoryImpl a;
    public final /* synthetic */ com.aliexpress.android.aehome.page.g.b b;

    public HomeRepositoryImpl$executeCDNStream$3(HomeRepositoryImpl homeRepositoryImpl, com.aliexpress.android.aehome.page.g.b bVar) {
        this.a = homeRepositoryImpl;
        this.b = bVar;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-400059009")) {
            iSurgeon.surgeon$dispatch("-400059009", new Object[]{this});
            return;
        }
        HomeRepositoryImpl homeRepositoryImpl = this.a;
        homeRepositoryImpl.c.set(false);
        homeRepositoryImpl.b.invoke(new kv1.a<String>() { // from class: com.aliexpress.android.aehome.page.repo.HomeRepositoryImpl$executeCDNStream$3$onFail$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "-1529642982") ? (String) iSurgeon2.surgeon$dispatch("-1529642982", new Object[]{this}) : "[Repo] CDN stream failed";
            }
        });
        this.b.onError("cdn_fail", "CDN stream download failed");
    }

    public final void b(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1182799494")) {
            iSurgeon.surgeon$dispatch("1182799494", new Object[]{this, jSONObject});
            return;
        }
        com.aliexpress.android.aehome.page.g.b bVar = this.b;
        bVar.a(jSONObject, "full");
        this.a.c.set(false);
        bVar.onFinish();
    }
}
