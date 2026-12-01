package com.aliexpress.android.aeflash.health;

import com.aliexpress.android.aeaicart.ui.widget.choicebar.CartChoiceBarView;
import com.aliexpress.component.ahe.view.snap.AHESnapScrollerLayoutWidgetNode;
import com.aliexpress.module.home.v4.viewholder.ANCESVenueWarmUpEntranceViewHolderSimple;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class t implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                HealthWatcher.d((String) this.b);
                break;
            case 1:
                ((AHESnapScrollerLayoutWidgetNode) this.b).lambda$startScroll$0();
                break;
            case 2:
                ANCESVenueWarmUpEntranceViewHolderSimple.m0((ANCESVenueWarmUpEntranceViewHolderSimple) this.b);
                break;
            case 3:
                hq.a.a((hq.a) this.b);
                break;
            default:
                CartChoiceBarView.h((CartChoiceBarView) this.b);
                break;
        }
    }
}
