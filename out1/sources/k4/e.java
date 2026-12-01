package k4;

import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "976818909")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("976818909", new Object[]{aHEWidgetNode})).booleanValue();
        }
        AHEWidgetNode aHEWidgetNodeB = b(aHEWidgetNode);
        AHERootView aHERootViewT = (aHEWidgetNode == null || aHEWidgetNode.getAHERuntimeContext() == null) ? null : aHEWidgetNode.getAHERuntimeContext().T();
        return aHERootViewT == null || aHERootViewT.getExpandWidgetNode() != aHEWidgetNodeB;
    }

    public static AHEWidgetNode b(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "949106264")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("949106264", new Object[]{aHEWidgetNode});
        }
        return aHEWidgetNode.getParentWidget() == null ? aHEWidgetNode : b(aHEWidgetNode.getParentWidget());
    }
}
