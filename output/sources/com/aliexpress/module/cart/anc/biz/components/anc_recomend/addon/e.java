package com.aliexpress.module.cart.anc.biz.components.anc_recomend.addon;

import android.app.Application;
import com.taobao.metrickit.upload.Uploader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28611b;

    public /* synthetic */ e(Object obj, int i12) {
        this.f28610a = i12;
        this.f28611b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28610a) {
            case 0:
                AddOnRecommendListPage.e((AddOnRecommendListPage) this.f28611b);
                break;
            default:
                Uploader.lambda$uploadFiles$13((Application) this.f28611b);
                break;
        }
    }
}
