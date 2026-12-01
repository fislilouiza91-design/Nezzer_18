package com.aliexpress.android.moduleaidetail.ui.event;

import com.alibaba.aliexpress.android.search.core.ahe.srp.SrpAHEViewHolder;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.home.v4.viewholder.ANCVenueEntranceViewHolderV2;
import com.facebook.GraphRequest;
import com.taobao.tao.log.interceptor.RealTimeLogMtopUploader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class j implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(GraphRequest.b bVar, long j, long j2) {
        this.a = 2;
        this.b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                k.b((k) this.b);
                break;
            case 1:
                ANCVenueEntranceViewHolderV2.r0((ANCVenueEntranceViewHolderV2) this.b);
                break;
            case 2:
                ((GraphRequest.b) this.b).b();
                break;
            case 3:
                RealTimeLogMtopUploader.b((RealTimeLogMtopUploader) this.b);
                break;
            default:
                SrpAHEViewHolder.L0((JSONObject) this.b);
                break;
        }
    }

    public /* synthetic */ j(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}
