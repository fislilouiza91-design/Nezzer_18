package com.taobao.mtop;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class SsrDefaultService implements IssrService {
    private static final String MSG_SSRE_NOT_SUPPORT = "未集成MTOPSDK";
    private static final int SC_EXPECTATION_FAILED = 417;
    private static final String SSRE_NOT_SUPPORT = "SSRE_NOT_SUPPORT";

    @Override // com.taobao.mtop.IssrService
    public boolean asyncSend(final SsrRequest ssrRequest, final IssrRequestCallback issrRequestCallback, Handler handler) {
        final SsrResponse ssrResponseBuild = new SsrResponse.Builder().code(SC_EXPECTATION_FAILED).retCode(SSRE_NOT_SUPPORT).message(MSG_SSRE_NOT_SUPPORT).build();
        Runnable runnable = new Runnable() { // from class: com.taobao.mtop.SsrDefaultService.1
            @Override // java.lang.Runnable
            public void run() {
                IssrRequestCallback issrRequestCallback2 = issrRequestCallback;
                if (issrRequestCallback2 != null) {
                    issrRequestCallback2.onError(ssrRequest, ssrResponseBuild);
                }
            }
        };
        if (handler != null) {
            handler.post(runnable);
            return false;
        }
        new Handler(Looper.getMainLooper()).post(runnable);
        return false;
    }

    @Override // com.taobao.mtop.IssrService
    public boolean cancel(SsrRequest ssrRequest) {
        return false;
    }
}
