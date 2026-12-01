package com.alibaba.aliexpresshd.home.ui;

import com.alibaba.aliexpresshd.push.dialog.NotificationDialogActivity;
import com.aliexpress.adc.manifest.provider.assets.AssetsBizManifestProvider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10612b;

    public /* synthetic */ e(Object obj, int i12) {
        this.f10611a = i12;
        this.f10612b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10611a) {
            case 0:
                MainActivity.x((MainActivity) this.f10612b);
                break;
            case 1:
                AssetsBizManifestProvider.d((AssetsBizManifestProvider) this.f10612b);
                break;
            default:
                NotificationDialogActivity.o((NotificationDialogActivity) this.f10612b);
                break;
        }
    }
}
