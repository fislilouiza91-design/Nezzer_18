package com.alibaba.aliexpresshd.home.ui;

import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.aliexpress.adc.sre.white.WhiteDetectConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10671b;

    public /* synthetic */ w(Object obj, int i12) {
        this.f10670a = i12;
        this.f10671b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10670a) {
            case 0:
                MainActivity.T((MainActivity) this.f10671b);
                break;
            case 1:
                WhiteDetectConfig.q((Map) this.f10671b);
                break;
            default:
                com.aliexpress.module.cart.dynamic_island.g.K2((RemoteImageView) this.f10671b);
                break;
        }
    }
}
