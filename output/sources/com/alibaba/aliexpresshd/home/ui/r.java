package com.alibaba.aliexpresshd.home.ui;

import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10654b;

    public /* synthetic */ r(Object obj, int i12) {
        this.f10653a = i12;
        this.f10654b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10653a) {
            case 0:
                MainActivity.o((MainActivity) this.f10654b);
                break;
            default:
                KRHomeFragmentV5.d3((KRHomeFragmentV5) this.f10654b);
                break;
        }
    }
}
