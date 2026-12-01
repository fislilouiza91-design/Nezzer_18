package com.alibaba.android.prefetchx.core.data;

import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
class PFMtop$DefaultMtopSender$1 implements IRemoteBaseListener {
    final /* synthetic */ c.b this$0;
    final /* synthetic */ c.InterfaceC0081c val$resultCallback;

    public PFMtop$DefaultMtopSender$1(c.b bVar, c.InterfaceC0081c interfaceC0081c) {
        this.this$0 = bVar;
        this.val$resultCallback = interfaceC0081c;
    }

    public void onError(int i10, MtopResponse mtopResponse, Object obj) throws Throwable {
        ((f) this.val$resultCallback).a(mtopResponse.getBytedata() == null ? "{}" : new String(mtopResponse.getBytedata()));
    }

    public void onSuccess(int i10, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) throws Throwable {
        try {
            ((f) this.val$resultCallback).b(mtopResponse.getBytedata() == null ? "{}" : new String(mtopResponse.getBytedata()));
        } catch (Exception e10) {
            ((f) this.val$resultCallback).a(e10.getMessage());
            if (uh.d.b()) {
                e10.printStackTrace();
            }
        }
    }

    public void onSystemError(int i10, MtopResponse mtopResponse, Object obj) throws Throwable {
        ((f) this.val$resultCallback).a(null);
    }
}
