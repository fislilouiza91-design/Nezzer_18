package com.aliexpress.android.aehome.page.repo;

import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamErrorResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamFinishResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.stream.MtopStreamResponse;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class u implements nc.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ p a;
    public final /* synthetic */ HomeRepositoryImpl$executeStreamInternal$2 b;

    public u(p pVar, HomeRepositoryImpl$executeStreamInternal$2 homeRepositoryImpl$executeStreamInternal$2) {
        this.a = pVar;
        this.b = homeRepositoryImpl$executeStreamInternal$2;
    }

    public final void onError(@NotNull GdmMtopStreamErrorResponse gdmMtopStreamErrorResponse) {
        String message;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1755721144")) {
            iSurgeon.surgeon$dispatch("-1755721144", new Object[]{this, gdmMtopStreamErrorResponse});
            return;
        }
        kotlin.jvm.internal.i.f(gdmMtopStreamErrorResponse, "response");
        Exception exc = gdmMtopStreamErrorResponse.exception;
        if (exc == null || (message = exc.getMessage()) == null) {
            message = "unknown stream error";
        }
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            String strConcat = "[DataSource] stream onError msg=".concat(message);
            System.out.println((Object) ("HomeFlowLog_New: " + "[DataSource] stream onError msg=".concat(message)));
            if (eVar.g()) {
                eVar.a().add(strConcat);
            }
        }
        this.a.b(gdmMtopStreamErrorResponse);
        this.b.onError("mtop_stream_error", message);
    }

    public final void onFinish(@NotNull GdmMtopStreamFinishResponse gdmMtopStreamFinishResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-62661042")) {
            iSurgeon.surgeon$dispatch("-62661042", new Object[]{this, gdmMtopStreamFinishResponse});
            return;
        }
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [DataSource] stream onFinish");
            if (eVar.g()) {
                eVar.a().add("[DataSource] stream onFinish");
            }
        }
        this.a.c();
        this.b.onFinish();
    }

    public final void onReceiveData(@NotNull GdmMtopStreamResponse gdmMtopStreamResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1056878407")) {
            iSurgeon.surgeon$dispatch("-1056878407", new Object[]{this, gdmMtopStreamResponse});
            return;
        }
        this.a.d(gdmMtopStreamResponse);
        JSONObject jSONObject = gdmMtopStreamResponse.jsonObject;
        if (jSONObject == null) {
            return;
        }
        MtopStreamResponse mtopStreamResponse = gdmMtopStreamResponse.response;
        String str = mtopStreamResponse != null ? mtopStreamResponse.currentId : null;
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            String strC = android.taobao.windvane.embed.a.c("[DataSource] stream onReceiveData currentId=", str);
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[DataSource] stream onReceiveData currentId=" + str);
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(strC);
            }
        }
        HomeRepositoryImpl$executeStreamInternal$2 homeRepositoryImpl$executeStreamInternal$2 = this.b;
        if (str == null) {
            homeRepositoryImpl$executeStreamInternal$2.a(jSONObject, "full");
        } else {
            homeRepositoryImpl$executeStreamInternal$2.a(jSONObject, str);
        }
    }
}
