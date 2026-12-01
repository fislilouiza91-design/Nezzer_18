package com.etao.feimagesearch.cip.ar;

import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import xf1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class ArTabPresenter$4 implements IRemoteBaseListener {
    final /* synthetic */ a this$0;

    public ArTabPresenter$4(a aVar) {
    }

    public void onError(int i, MtopResponse mtopResponse, Object obj) {
        e.a("Mtop onError: [code]%d, [msg]%s", Integer.valueOf(mtopResponse.getResponseCode()), mtopResponse.getRetMsg());
        a.a();
        throw null;
    }

    public void onSuccess(int i, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
        throw null;
    }

    public void onSystemError(int i, MtopResponse mtopResponse, Object obj) {
        e.a("Mtop onSystemError: [code]%d, [msg]%s", Integer.valueOf(mtopResponse.getResponseCode()), mtopResponse.getRetMsg());
        a.a();
        throw null;
    }
}
