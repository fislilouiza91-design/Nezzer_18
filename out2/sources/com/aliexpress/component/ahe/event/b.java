package com.aliexpress.component.ahe.event;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.cart.anc.biz.ANCCartFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AHEAeMtopRequestEventHandler.lambda$requestMtop$0((AHERuntimeContext) this.b);
                break;
            case 1:
                ANCCartFragment.J2((ANCCartFragment) this.b);
                break;
            default:
                nw.d.a((JSONObject) this.b);
                break;
        }
    }
}
