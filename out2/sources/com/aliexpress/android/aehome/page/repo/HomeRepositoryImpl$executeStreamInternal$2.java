package com.aliexpress.android.aehome.page.repo;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HomeRepositoryImpl$executeStreamInternal$2 implements i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ i a;
    public final /* synthetic */ HomeRepositoryImpl b;

    public HomeRepositoryImpl$executeStreamInternal$2(i iVar, HomeRepositoryImpl homeRepositoryImpl) {
        this.a = iVar;
        this.b = homeRepositoryImpl;
    }

    @Override // com.aliexpress.android.aehome.page.repo.i
    public final void a(@NotNull JSONObject jSONObject, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1899664240")) {
            iSurgeon.surgeon$dispatch("-1899664240", new Object[]{this, str, jSONObject});
        } else {
            kotlin.jvm.internal.i.f(jSONObject, AHEWrapperView.DATA);
            this.a.a(jSONObject, str);
        }
    }

    @Override // com.aliexpress.android.aehome.page.repo.i
    public final void onError(@NotNull final String str, @Nullable final String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1467042992")) {
            iSurgeon.surgeon$dispatch("-1467042992", new Object[]{this, str, str2});
            return;
        }
        HomeRepositoryImpl homeRepositoryImpl = this.b;
        homeRepositoryImpl.b.invoke(new kv1.a<String>() { // from class: com.aliexpress.android.aehome.page.repo.HomeRepositoryImpl$executeStreamInternal$2$onError$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final String invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1323979931")) {
                    return (String) iSurgeon2.surgeon$dispatch("-1323979931", new Object[]{this});
                }
                return "[Repo] stream error code=" + str + " msg=" + str2;
            }
        });
        HomeRepositoryImpl.e(homeRepositoryImpl);
        this.a.onError(str, str2);
    }

    @Override // com.aliexpress.android.aehome.page.repo.i
    public final void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1546609645")) {
            iSurgeon.surgeon$dispatch("-1546609645", new Object[]{this});
            return;
        }
        HomeRepositoryImpl homeRepositoryImpl = this.b;
        homeRepositoryImpl.b.invoke(new kv1.a<String>() { // from class: com.aliexpress.android.aehome.page.repo.HomeRepositoryImpl$executeStreamInternal$2$onFinish$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "-470078216") ? (String) iSurgeon2.surgeon$dispatch("-470078216", new Object[]{this}) : "[Repo] stream finish";
            }
        });
        HomeRepositoryImpl.e(homeRepositoryImpl);
        this.a.onFinish();
    }
}
