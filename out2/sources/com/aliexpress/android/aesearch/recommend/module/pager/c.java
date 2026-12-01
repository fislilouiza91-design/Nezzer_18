package com.aliexpress.android.aesearch.recommend.module.pager;

import com.aliexpress.android.moduleaidetail.ui.foldabletitle.FoldableTitleTextView;
import com.aliexpress.module.home.ahe.ahenode.HomeAHEAEImageViewWidgetNode;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;
import com.taobao.tao.log.logger.CustomEventLogger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                PagerFloorHolder.a.a((PagerFloorHolder) this.b);
                break;
            case 1:
                FoldableTitleTextView.a((FoldableTitleTextView) this.b);
                break;
            case 2:
                SkyCreatePasskeyActivity.t((SkyCreatePasskeyActivity) this.b);
                break;
            case 3:
                CustomEventLogger.a((CustomEventLogger) this.b);
                break;
            default:
                HomeAHEAEImageViewWidgetNode.f((HomeAHEAEImageViewWidgetNode) this.b);
                break;
        }
    }
}
