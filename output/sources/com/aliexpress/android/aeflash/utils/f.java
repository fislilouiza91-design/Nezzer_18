package com.aliexpress.android.aeflash.utils;

import android.animation.ValueAnimator;
import android.app.Application;
import com.aliexpress.android.aehome.ahe.ahenode.HomeAHEAEImageViewWidgetNode;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment;
import com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageProvider;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;
import kotlin.jvm.internal.Lambda;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17644b;

    public /* synthetic */ f(Object obj, int i12) {
        this.f17643a = i12;
        this.f17644b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.internal.Lambda, kv1.a] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17643a) {
            case 0:
                h.a((Lambda) this.f17644b);
                break;
            case 1:
                RcmdTabPageFragment.H2((RcmdTabPageFragment) this.f17644b);
                break;
            case 2:
                HeaderImageProvider.HeaderImageHolder.Y((HeaderImageProvider.HeaderImageHolder) this.f17644b);
                break;
            case 3:
                AISkuPanelFragment.E2((AISkuPanelFragment) this.f17644b);
                break;
            case 4:
                SkyCreatePasskeyActivity.u((SkyCreatePasskeyActivity) this.f17644b);
                break;
            case 5:
                g0.x((m61.c) this.f17644b);
                break;
            case 6:
                sf.f.b((Application) this.f17644b);
                break;
            case 7:
                ((HomeAHEAEImageViewWidgetNode) this.f17644b).lambda$recordImageLoadEvent$3();
                break;
            default:
                zl0.e.b((ValueAnimator) this.f17644b);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f(kv1.a aVar) {
        this.f17643a = 0;
        this.f17644b = (Lambda) aVar;
    }
}
