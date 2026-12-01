package com.aliexpress.android.moduleaisku.ui;

import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.tracking.ui.ahe.event.AHEAEStartNextPageEventHandler;
import com.aliexpress.module.placeorder.biz.components_us.collect_order.galaxy.USCollectOrderVH;
import com.aliexpress.module.widget.widget.AESearch4x2NormalWidget;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class h2 implements ym.b, AHEAEStartNextPageEventHandler.a, yu1.g, d61.f.a {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // ym.b
    public EventStatus U(xm.a aVar) {
        return AISkuPanelFragment.b3((AISkuPanelFragment) this.b, aVar);
    }

    public void accept(Object obj) {
        USCollectOrderVH.AddOnViewHolder.W((USCollectOrderVH.AddOnViewHolder.onBind.1.2) this.b, obj);
    }

    public Object run(d61.f.b bVar) {
        switch (this.a) {
            case 3:
                return dh.e.a((String) this.b, (d61.f.e) bVar);
            default:
                return AESearch4x2NormalWidget.b((AESearch4x2NormalWidget) this.b, (d61.f.e) bVar);
        }
    }
}
