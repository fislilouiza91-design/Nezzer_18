package com.aliexpress.android.globalhouyiadapter.preloader;

import com.aliexpress.module.windvane.plugin.WVUserTrack;
import com.taobao.orange.OConfigListener;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements OConfigListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20612a;

    public /* synthetic */ c(int i12) {
        this.f20612a = i12;
    }

    @Override // com.taobao.orange.OConfigListener
    public final void onConfigUpdate(String str, Map map) {
        switch (this.f20612a) {
            case 0:
                h.b(str, map);
                break;
            default:
                WVUserTrack.lambda$static$0("windvane_ut", str, map);
                break;
        }
    }
}
