package com.alibaba.aliexpress.android.search.image.presenter;

import com.taobao.message.common.inter.service.listener.DataInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f9369d;

    public /* synthetic */ j(int i12, Object obj, Object obj2, Object obj3) {
        this.f9366a = i12;
        this.f9367b = obj;
        this.f9368c = obj2;
        this.f9369d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9366a) {
            case 0:
                ImageSearchV3Presenter.a.d((ImageSearchV3Presenter.a) this.f9367b, (cb.a) this.f9368c, (ImageSearchV3Presenter) this.f9369d);
                break;
            default:
                lm1.g.f((lm1.g) this.f9367b, this.f9368c, (DataInfo) this.f9369d);
                break;
        }
    }
}
