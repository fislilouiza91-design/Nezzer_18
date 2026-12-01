package o6;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static AHEWidgetNode a(AHEWidgetNode aHEWidgetNode, AHERuntimeContext aHERuntimeContext) {
        Object objSurgeon$dispatch;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1958334887")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1958334887", new Object[]{aHERuntimeContext, aHEWidgetNode});
        }
        if (aHEWidgetNode != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-47522353")) {
                objSurgeon$dispatch = iSurgeon2.surgeon$dispatch("-47522353", new Object[]{aHERuntimeContext, aHEWidgetNode, Boolean.TRUE});
            } else {
                AHEWidgetNode aHEWidgetNodeBuild = aHEWidgetNode.build(null);
                if (aHEWidgetNodeBuild == null) {
                    objSurgeon$dispatch = null;
                } else {
                    if (aHEWidgetNode.getAHERuntimeContext() != null) {
                        aHEWidgetNodeBuild.setAHERuntimeContext(aHEWidgetNode.getAHERuntimeContext().b(aHEWidgetNodeBuild));
                    } else {
                        aHEWidgetNodeBuild.setAHERuntimeContext(aHERuntimeContext.b(aHEWidgetNodeBuild));
                    }
                    aHEWidgetNodeBuild.onClone(aHEWidgetNode, true);
                    objSurgeon$dispatch = aHEWidgetNodeBuild;
                }
            }
            AHEWidgetNode aHEWidgetNode2 = (AHEWidgetNode) objSurgeon$dispatch;
            if (aHEWidgetNode2 != null) {
                if (aHEWidgetNode.getChildren() != null) {
                    aHEWidgetNode2.removeAllChild();
                    for (int i10 = 0; i10 < aHEWidgetNode.getChildren().size(); i10++) {
                        aHEWidgetNode2.addChild(a(aHEWidgetNode.getChildren().get(i10), aHERuntimeContext), false);
                    }
                }
                return aHEWidgetNode2;
            }
        }
        return null;
    }
}
