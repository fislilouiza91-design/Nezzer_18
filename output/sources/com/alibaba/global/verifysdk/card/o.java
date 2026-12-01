package com.alibaba.global.verifysdk.card;

import com.alibaba.global.verifysdk.base.SubmitResp;
import com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class o implements h1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14701a;

    public /* synthetic */ o(int i12) {
        this.f14701a = i12;
    }

    @Override // h1.a
    public final Object apply(Object obj) {
        switch (this.f14701a) {
            case 0:
                return CardViewModel.U0((SubmitResp) obj);
            default:
                return BaseFloorContainerViewModel.Y0((lt.c) obj);
        }
    }
}
