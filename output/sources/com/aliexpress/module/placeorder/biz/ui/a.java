package com.aliexpress.module.placeorder.biz.ui;

import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiSearchImgResultCallback;
import com.aliexpress.module.launcher.BaseInitApplication;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34251b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f34250a = i12;
        this.f34251b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f34250a) {
            case 0:
                AEGProductRemarksEditDialogV2Fragment.J2((AEGProductRemarksEditDialogV2Fragment) this.f34251b);
                break;
            case 1:
                ((r90.b) this.f34251b).b();
                break;
            case 2:
                v90.h.a((BaseInitApplication) this.f34251b);
                break;
            default:
                y30.b.d((IGlobalHouyiSearchImgResultCallback) this.f34251b);
                break;
        }
    }
}
