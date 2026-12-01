package com.aliexpress.android.aeflash.health;

import com.aliexpress.android.aeaicart.ui.widget.choicebar.CartChoiceBarView;
import com.aliexpress.component.ahe.view.snap.AHESnapScrollerLayoutWidgetNode;
import com.aliexpress.module.home.v4.viewholder.ANCESVenueWarmUpEntranceViewHolderSimple;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17502b;

    public /* synthetic */ t(Object obj, int i12) {
        this.f17501a = i12;
        this.f17502b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17501a) {
            case 0:
                HealthWatcher.d((String) this.f17502b);
                break;
            case 1:
                ((AHESnapScrollerLayoutWidgetNode) this.f17502b).lambda$startScroll$0();
                break;
            case 2:
                ANCESVenueWarmUpEntranceViewHolderSimple.m0((ANCESVenueWarmUpEntranceViewHolderSimple) this.f17502b);
                break;
            case 3:
                hq.a.a((hq.a) this.f17502b);
                break;
            default:
                CartChoiceBarView.h((CartChoiceBarView) this.f17502b);
                break;
        }
    }
}
