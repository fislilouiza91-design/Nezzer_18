package com.alibaba.global.payment.sdk.request;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import mtopsdk.mtop.domain.MethodEnum;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, String str2, HashMap<String, String> map, HashMap<String, String> map2, MethodEnum methodEnum, Request.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1789870886")) {
            iSurgeon.surgeon$dispatch("1789870886", new Object[]{str, str2, map, map2, methodEnum, aVar});
            return;
        }
        Request request = new Request();
        request.setApiName(str);
        request.setVersion(str2);
        request.putAll(map);
        request.setMethod(methodEnum);
        request.addHeaders(map2);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "485231095")) {
            iSurgeon2.surgeon$dispatch("485231095", new Object[]{request, aVar});
        } else {
            request.sendRequest(new a(aVar));
        }
    }
}
