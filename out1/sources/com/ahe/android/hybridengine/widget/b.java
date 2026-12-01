package com.ahe.android.hybridengine.widget;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-342955403")) {
            iSurgeon.surgeon$dispatch("-342955403", new Object[]{aHEWidgetNode});
            return;
        }
        AHEWidgetNode sourceWidget = aHEWidgetNode.getSourceWidget();
        if (sourceWidget == null) {
            return;
        }
        aHEWidgetNode.setAutoId(d(sourceWidget));
        sourceWidget.setLastAutoId(sourceWidget.getLastAutoId() + 1);
        List<AHEWidgetNode> children = aHEWidgetNode.getChildren();
        if (children != null) {
            children.size();
        }
    }

    public static AHEWidgetNode b(AHEWidgetNode aHEWidgetNode, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1939382731")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("1939382731", new Object[]{aHEWidgetNode, aHERuntimeContext});
        }
        AHEWidgetNode aHEWidgetNode2 = (AHEWidgetNode) aHEWidgetNode.shallowClone(aHERuntimeContext, true);
        aHEWidgetNode2.setSourceWidget(aHEWidgetNode.getSourceWidget());
        a(aHEWidgetNode2);
        if (aHEWidgetNode.getChildren() != null) {
            aHEWidgetNode2.children = new ArrayList();
            for (int i10 = 0; i10 < aHEWidgetNode.getChildrenCount(); i10++) {
                aHEWidgetNode2.addChild(b(aHEWidgetNode.getChildAt(i10), aHERuntimeContext));
            }
        }
        return aHEWidgetNode2;
    }

    public static AHEWidgetNode c(AHEWidgetNode aHEWidgetNode, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1893478479")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1893478479", new Object[]{aHEWidgetNode, aHERuntimeContext, Boolean.FALSE});
        }
        AHEWidgetNode aHEWidgetNode2 = (AHEWidgetNode) aHEWidgetNode.shallowClone(aHERuntimeContext, true);
        aHEWidgetNode2.setSourceWidget(aHEWidgetNode.getSourceWidget());
        a(aHEWidgetNode2);
        if (aHEWidgetNode.getChildren() != null) {
            aHEWidgetNode2.children = new ArrayList();
            for (int i10 = 0; i10 < aHEWidgetNode.getChildrenCount(); i10++) {
                AHEWidgetNode childAt = aHEWidgetNode.getChildAt(i10);
                aHEWidgetNode2.addChild(childAt instanceof AHETemplateWidgetNode ? ((AHETemplateWidgetNode) childAt).deepCopyChildNode(aHERuntimeContext) : c(childAt, aHERuntimeContext), false);
            }
        }
        return aHEWidgetNode2;
    }

    public static int d(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1217332813") ? ((Integer) iSurgeon.surgeon$dispatch("-1217332813", new Object[]{aHEWidgetNode})).intValue() : aHEWidgetNode.getLastAutoId() + (aHEWidgetNode.getAutoId() << 16);
    }
}
