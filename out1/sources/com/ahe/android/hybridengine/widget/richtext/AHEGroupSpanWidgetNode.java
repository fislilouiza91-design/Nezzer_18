package com.ahe.android.hybridengine.widget.richtext;

import android.content.Context;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEGroupSpanWidgetNode extends AHELayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEGROUPSPAN_GROUPSPAN = 3683034321248835496L;

    @WidgetNode(id = AHEGroupSpanWidgetNode.AHEGROUPSPAN_GROUPSPAN)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-30085295") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-30085295", new Object[]{this, obj}) : new AHEGroupSpanWidgetNode();
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1063367866") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1063367866", new Object[]{this, obj}) : new AHEGroupSpanWidgetNode();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    public boolean changed(AHEWidgetNode aHEWidgetNode, Map<Integer, AHEWidgetNode> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-246304059")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-246304059", new Object[]{this, aHEWidgetNode, map})).booleanValue();
        }
        if (!(aHEWidgetNode instanceof AHEGroupSpanWidgetNode) || basePropertyChanged(aHEWidgetNode)) {
            return true;
        }
        int childrenCount = aHEWidgetNode.getChildrenCount();
        int childrenCount2 = getChildrenCount();
        boolean z10 = childrenCount != childrenCount2;
        for (int i10 = 0; i10 < childrenCount2; i10++) {
            AHEWidgetNode childAt = getChildAt(i10);
            AHEWidgetNode aHEWidgetNode2 = map.get(Integer.valueOf(childAt.getAutoId()));
            if (aHEWidgetNode2 != null) {
                if (childAt.getChildrenCount() != aHEWidgetNode2.getChildrenCount()) {
                    z10 = true;
                }
                if (aHEWidgetNode2.changed(childAt)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
        }
        return z10;
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout
    public boolean isDisableFlatten() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1717991810")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1717991810", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "744695814")) {
            return (View) iSurgeon.surgeon$dispatch("744695814", new Object[]{this, context});
        }
        return null;
    }
}
