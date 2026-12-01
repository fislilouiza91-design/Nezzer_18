package com.aliexpress.sky.user.ui;

import com.aliexpress.adc.manifest.provider.AdcManifestProvider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39517a;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f39517a) {
            case 0:
                SkyCreatePasskeyActivity.k();
                break;
            default:
                AdcManifestProvider.d();
                break;
        }
    }
}
