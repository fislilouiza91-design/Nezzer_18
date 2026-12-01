package com.aliexpress.android.aehome.page.repo;

import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamErrorResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamFinishResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class v implements nc.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ HomeStreamMergeSession a;

    public v(HomeStreamMergeSession homeStreamMergeSession) {
        this.a = homeStreamMergeSession;
    }

    public final void onError(@NotNull GdmMtopStreamErrorResponse gdmMtopStreamErrorResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "462594839")) {
            iSurgeon.surgeon$dispatch("462594839", new Object[]{this, gdmMtopStreamErrorResponse});
        } else {
            kotlin.jvm.internal.i.f(gdmMtopStreamErrorResponse, "response");
            this.a.b(gdmMtopStreamErrorResponse, null);
        }
    }

    public final void onFinish(@NotNull GdmMtopStreamFinishResponse gdmMtopStreamFinishResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1435219805")) {
            iSurgeon.surgeon$dispatch("1435219805", new Object[]{this, gdmMtopStreamFinishResponse});
        } else {
            this.a.c();
        }
    }

    public final void onReceiveData(@NotNull GdmMtopStreamResponse gdmMtopStreamResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1008559670")) {
            iSurgeon.surgeon$dispatch("-1008559670", new Object[]{this, gdmMtopStreamResponse});
        } else {
            this.a.a(gdmMtopStreamResponse);
        }
    }
}
