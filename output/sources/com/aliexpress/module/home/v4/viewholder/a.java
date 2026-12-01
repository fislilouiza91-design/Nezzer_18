package com.aliexpress.module.home.v4.viewholder;

import android.content.Intent;
import android.net.Uri;
import android.taobao.windvane.jsbridge.utils.WVUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31966b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f31965a = i12;
        this.f31966b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f31965a) {
            case 0:
                ANCBannerViewHolder.k0((ANCBannerViewHolder) this.f31966b);
                break;
            default:
                Intent intent = (Intent) this.f31966b;
                try {
                    String dataString = intent.getDataString();
                    if (dataString != null && dataString.startsWith(WVUtils.URL_SEPARATOR)) {
                        dataString = "https:".concat(dataString);
                    }
                    if (dataString != null) {
                        dataString = dataString.trim();
                    }
                    intent.setData(Uri.parse(dataString));
                    intent.putExtra("navPreMark", "fromApp");
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
                break;
        }
    }
}
