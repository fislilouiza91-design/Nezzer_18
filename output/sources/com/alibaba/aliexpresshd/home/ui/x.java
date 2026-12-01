package com.alibaba.aliexpresshd.home.ui;

import android.content.Context;
import com.aliexpress.adc.sre.white.WhiteScreenDetectorV2;
import com.aliexpress.app.init.tasks.InitSky;
import com.aliexpress.module.qrcode.view.QRScanActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10673b;

    public /* synthetic */ x(Object obj, int i12) {
        this.f10672a = i12;
        this.f10673b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10672a) {
            case 0:
                MainActivity.O((MainActivity) this.f10673b);
                break;
            case 1:
                WhiteScreenDetectorV2.a((WhiteScreenDetectorV2) this.f10673b);
                break;
            case 2:
                InitSky.initFirebase$lambda$3((Context) this.f10673b);
                break;
            case 3:
                QRScanActivity qRScanActivity = (QRScanActivity) this.f10673b;
                if (!qRScanActivity.f34885h) {
                    qRScanActivity.f34883f.setVisibility(0);
                    qRScanActivity.f34884g.setVisibility(0);
                }
                break;
            default:
                ((vg0.d.b) this.f10673b).c();
                break;
        }
    }
}
