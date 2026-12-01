package com.aliexpress.android.aeflash.utils;

import android.animation.ValueAnimator;
import android.app.Application;
import com.aliexpress.android.aehome.widget.ahenode.HomeAHEAEImageViewWidgetNode;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment;
import com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;
import kotlin.jvm.internal.Lambda;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                h.a((Lambda) this.b);
                break;
            case 1:
                RcmdTabPageFragment.H2((RcmdTabPageFragment) this.b);
                break;
            case 2:
                HeaderImageProvider.HeaderImageHolder.Y((HeaderImageProvider.HeaderImageHolder) this.b);
                break;
            case 3:
                AISkuPanelFragment.E2((AISkuPanelFragment) this.b);
                break;
            case 4:
                SkyCreatePasskeyActivity.u((SkyCreatePasskeyActivity) this.b);
                break;
            case 5:
                g0.x((m61.c) this.b);
                break;
            case 6:
                sf.f.b((Application) this.b);
                break;
            case 7:
                ((HomeAHEAEImageViewWidgetNode) this.b).lambda$recordImageLoadEvent$3();
                break;
            default:
                zl0.e.b((ValueAnimator) this.b);
                break;
        }
    }

    public /* synthetic */ f(kv1.a aVar) {
        this.a = 0;
        this.b = (Lambda) aVar;
    }
}
