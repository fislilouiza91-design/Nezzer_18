package com.taobao.tao.remotebusiness.listener;

import com.taobao.tao.remotebusiness.MtopBusiness;
import mtopsdk.mtop.common.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
abstract class MtopBaseListener {
    protected b listener;
    protected MtopBusiness mtopBusiness;

    public MtopBaseListener(MtopBusiness mtopBusiness, b bVar) {
        this.mtopBusiness = mtopBusiness;
        this.listener = bVar;
    }
}
