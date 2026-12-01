package com.alibaba.aliexpress.android.search.activate.nav.activate;

import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.component.floorV1.base.widget.MarqueeLayout;
import com.aliexpress.module.home.v4.viewholder.ANCVenueEntranceViewHolderV2;
import com.aliexpress.module.shippingmethod.v2.engine.ShipTrackingSource;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class f implements yu1.g, ym.b, MarqueeLayout.e, com.google.firebase.components.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6677b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f6676a = i10;
        this.f6677b = obj;
    }

    public EventStatus U(xm.a aVar) {
        return com.aliexpress.android.moduleaidetail.ui.event.g.a((com.aliexpress.android.moduleaidetail.ui.event.g) this.f6677b, aVar);
    }

    public void a(long j10, MarqueeLayout.d dVar) {
        ANCVenueEntranceViewHolderV2.o0((ANCVenueEntranceViewHolderV2) this.f6677b, j10, dVar);
    }

    public void accept(Object obj) {
        switch (this.f6676a) {
            case 0:
                h.q1((ActivateViewModel$refresh$1) this.f6677b, obj);
                break;
            default:
                com.aliexpress.module.shippingmethod.v2.engine.g.L((ShipTrackingSource.loadData.2) this.f6677b, obj);
                break;
        }
    }

    public Object create(com.google.firebase.components.b bVar) {
        return this.f6677b;
    }
}
