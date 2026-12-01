package com.aliexpress.component.ahe.view.ai.multitext;

import android.os.Build;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import bc0.j;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.view.richtext.span.CloneableUnderlineSpan;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements d<VirtualTextNode> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.component.ahe.view.ai.multitext.d
    public final c a(AHEWidgetNode aHEWidgetNode) {
        VirtualTextNode virtualTextNode = (VirtualTextNode) aHEWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1416621585")) {
            return (c) iSurgeon.surgeon$dispatch("-1416621585", new Object[]{this, virtualTextNode});
        }
        AHEWidgetNode parentWidget = virtualTextNode.getParentWidget();
        if (parentWidget == null) {
            return new c();
        }
        if (parentWidget instanceof MultiTextFragmentNode) {
            parentWidget = parentWidget.getParentWidget();
        }
        if (!(parentWidget instanceof MultiTextNode)) {
            return new c();
        }
        MultiTextNode multiTextNode = (MultiTextNode) parentWidget;
        if (TextUtils.isEmpty(virtualTextNode.getText())) {
            return new c();
        }
        LinkedList linkedList = new LinkedList();
        if (virtualTextNode.getFontSize() != VirtualTextNode.DEFAULT_TEXT_SIZE) {
            linkedList.add(new AbsoluteSizeSpan(virtualTextNode.getFontSize(), false));
        }
        if (virtualTextNode.getColor() != -16777216) {
            linkedList.add(new ForegroundColorSpan(virtualTextNode.getColor()));
        }
        if (virtualTextNode.getDecorationLine() != 0) {
            if (virtualTextNode.getDecorationLine() == 2) {
                linkedList.add(new StrikethroughSpan());
            }
            if (virtualTextNode.getDecorationLine() == 1) {
                linkedList.add(new CloneableUnderlineSpan(virtualTextNode.getColor()));
            }
        }
        if (virtualTextNode.getFontFamily() != null && ((!virtualTextNode.getFontFamily().equals(multiTextNode.getFontFamily()) || virtualTextNode.getTextStyle() != multiTextNode.getTextStyle()) && Build.VERSION.SDK_INT >= 28)) {
            linkedList.add(h.a(j.a.a(AHEngine.p(), virtualTextNode.getTextStyle(), virtualTextNode.getFontFamily())));
        }
        h6.b bVar = new h6.b();
        h6.a aVar = new h6.a();
        linkedList.add(bVar);
        linkedList.add(aVar);
        return new c(linkedList, bVar, aVar);
    }
}
