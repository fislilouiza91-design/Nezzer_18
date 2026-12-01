package com.alibaba.aliexpress.android.search.core.ahe.holder;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment;
import com.aliexpress.component.ahe.snapshot.view.AHESnapshotImageView;
import com.aliexpress.module.navigation.ahe.ANCTeslaUltronAHEAdapterDelegate;
import kotlin.jvm.internal.Lambda;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6873c;

    public /* synthetic */ g(Object obj, Object obj2, int i10) {
        this.f6871a = i10;
        this.f6872b = obj;
        this.f6873c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6871a) {
            case 0:
                h.a.a((AHESnapshotImageView) this.f6872b, (h.a) this.f6873c);
                break;
            case 1:
                com.aliexpress.android.aeflash.utils.h.b((Lambda) this.f6872b, (kv1.l) this.f6873c);
                break;
            case 2:
                RcmdTabPageFragment.E2((RcmdTabPageFragment) this.f6872b, (RecyclerView) this.f6873c);
                break;
            case 3:
                com.aliexpress.module.launcher.biz.task.a.a((Bundle) this.f6872b, (com.aliexpress.module.launcher.biz.task.a) this.f6873c);
                break;
            case 4:
                ANCTeslaUltronAHEAdapterDelegate.TeslaHolder.r0((ANCTeslaUltronAHEAdapterDelegate.TeslaHolder) this.f6872b, (ANCTeslaUltronAHEAdapterDelegate) this.f6873c);
                break;
            case 5:
                try {
                    ((Runnable) this.f6872b).run();
                } catch (Exception e10) {
                    ((com.google.firebase.concurrent.l.a) this.f6873c).a.setException(e10);
                    return;
                }
                break;
            default:
                g0.r((m61.f) this.f6872b, (Exception) this.f6873c);
                break;
        }
    }

    public /* synthetic */ g(kv1.a aVar, kv1.l lVar) {
        this.f6871a = 1;
        this.f6872b = (Lambda) aVar;
        this.f6873c = lVar;
    }
}
