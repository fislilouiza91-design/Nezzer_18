package com.aliexpress.component.ahe.view.ai.multitext;

import android.graphics.Typeface;
import android.text.TextUtils;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements d<VirtualIconNode> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static Typeface a;

    @Override // com.aliexpress.component.ahe.view.ai.multitext.d
    public final c a(AHEWidgetNode aHEWidgetNode) {
        VirtualIconNode virtualIconNode = (VirtualIconNode) aHEWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196690809")) {
            return (c) iSurgeon.surgeon$dispatch("-196690809", new Object[]{this, virtualIconNode});
        }
        ArrayList arrayList = new ArrayList();
        int iconSize = virtualIconNode.getIconSize();
        if (iconSize == 0) {
            iconSize = o6.d.c(AHEngine.p(), 15.0f);
        }
        a aVar = new a(virtualIconNode.getWidth() == 0 ? iconSize : virtualIconNode.getWidth(), virtualIconNode.getHeight() == 0 ? iconSize : virtualIconNode.getHeight());
        aVar.d(iconSize);
        aVar.c(virtualIconNode.getIconColor());
        if (!TextUtils.isEmpty(virtualIconNode.getName())) {
            if (a == null) {
                a = androidx.core.content.res.a.c(2131296256, AHEngine.p());
            }
            Typeface typeface = a;
            if (typeface != null) {
                aVar.e(typeface);
            }
        }
        arrayList.add(aVar);
        h6.b bVar = new h6.b();
        h6.a aVar2 = new h6.a();
        arrayList.add(bVar);
        arrayList.add(aVar2);
        return new c(arrayList, bVar, aVar2);
    }
}
