package com.aliexpress.app.init.tasks;

import com.aliexpress.module.myae.MyProfileViewModel;
import com.aliexpress.module.qrcode.business.QRCodeLogic;
import com.aliexpress.module.traffic.service.interf.IOnReportShortUrlCallback;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class l implements APSecuritySdk.InitResultListener, yu1.g, IOnReportShortUrlCallback {
    public final /* synthetic */ Object a;

    public /* synthetic */ l(Object obj) {
        this.a = obj;
    }

    public void accept(Object obj) {
        com.aliexpress.module.myae.f.p1((MyProfileViewModel.refresh.1) this.a, obj);
    }

    public void onResult(APSecuritySdk.TokenResult tokenResult) {
        InitSecurityBridge.updateAliPayToken$lambda$3$lambda$2((InitSecurityBridge) this.a, tokenResult);
    }

    public void onResult(boolean z, String str, Exception exc) {
        QRCodeLogic qRCodeLogic = (QRCodeLogic) this.a;
        qRCodeLogic.getClass();
        if (za.b.a.k()) {
            qRCodeLogic.c.restartPreviewAfterDelay(1000L);
        }
    }
}
