package com.aliexpress.android.aesearch.recommend.module.pager;

import com.aliexpress.android.moduleaidetail.ui.foldabletitle.FoldableTitleTextView;
import com.aliexpress.module.home.ahe.ahenode.HomeAHEAEImageViewWidgetNode;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;
import com.taobao.tao.log.logger.CustomEventLogger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19083b;

    public /* synthetic */ c(Object obj, int i12) {
        this.f19082a = i12;
        this.f19083b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19082a) {
            case 0:
                PagerFloorHolder.a.a((PagerFloorHolder) this.f19083b);
                break;
            case 1:
                FoldableTitleTextView.a((FoldableTitleTextView) this.f19083b);
                break;
            case 2:
                SkyCreatePasskeyActivity.t((SkyCreatePasskeyActivity) this.f19083b);
                break;
            case 3:
                ((CustomEventLogger) this.f19083b).lambda$log$0();
                break;
            default:
                ((HomeAHEAEImageViewWidgetNode) this.f19083b).lambda$recordImageLoadEvent$4();
                break;
        }
    }
}
