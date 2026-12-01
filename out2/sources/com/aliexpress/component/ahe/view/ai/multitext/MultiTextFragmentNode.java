package com.aliexpress.component.ahe.view.ai.multitext;

import android.content.Context;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class MultiTextFragmentNode extends AHELayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_FRAGMENT_TEXT_NODE = -2537076228943935755L;

    @WidgetNode(id = MultiTextFragmentNode.AHE_FRAGMENT_TEXT_NODE)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1917140276") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1917140276", new Object[]{this, obj}) : new MultiTextFragmentNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "715363741") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("715363741", new Object[]{this, obj}) : new MultiTextFragmentNode();
    }

    public boolean isDisableFlatten() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-257963201")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-257963201", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean isVirtualWidgetNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1616070778")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1616070778", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-832861271")) {
            return (View) iSurgeon.surgeon$dispatch("-832861271", new Object[]{this, context});
        }
        return null;
    }
}
