package com.aliexpress.component.ahe.view.ai.multitext;

import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements d<VirtualImageNode> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.component.ahe.view.ai.multitext.d
    public final c a(AHEWidgetNode aHEWidgetNode) {
        VirtualImageNode virtualImageNode = (VirtualImageNode) aHEWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "115596343")) {
            return (c) iSurgeon.surgeon$dispatch("115596343", new Object[]{this, virtualImageNode});
        }
        double aspectRatio = virtualImageNode.getAspectRatio();
        int layoutWidth = virtualImageNode.getLayoutWidth();
        int layoutHeight = virtualImageNode.getLayoutHeight();
        ArrayList arrayList = new ArrayList();
        if (aspectRatio <= 0.0d) {
            aspectRatio = 1.0d;
        }
        if (layoutWidth <= 0 && layoutHeight > 0) {
            layoutWidth = (int) Math.round(aspectRatio * ((double) layoutHeight));
        } else if (layoutHeight <= 0 && layoutWidth > 0) {
            layoutHeight = (int) Math.round(((double) layoutWidth) / aspectRatio);
        }
        arrayList.add(new h6.c(Math.max(0, layoutWidth), Math.max(0, layoutHeight)));
        h6.b bVar = new h6.b();
        h6.a aVar = new h6.a();
        arrayList.add(bVar);
        arrayList.add(aVar);
        return new c(arrayList, bVar, aVar);
    }
}
