package com.aliexpress.common.io.net.akita.exception;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.exception.AeExceptionHandler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(AeExceptionHandler aeExceptionHandler, AkException akException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-933954706")) {
            iSurgeon.surgeon$dispatch("-933954706", new Object[]{aeExceptionHandler, akException});
        } else {
            aeExceptionHandler.handle(akException);
        }
    }
}
