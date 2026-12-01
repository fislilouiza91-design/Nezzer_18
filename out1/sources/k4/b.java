package k4;

import android.taobao.windvane.extra.uc.i;
import android.text.TextUtils;
import android.view.View;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final View a(View view, String str) {
        AHEWidgetNode flattenWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1366943461")) {
            return (View) iSurgeon.surgeon$dispatch("-1366943461", new Object[]{this, view, str});
        }
        if (view != null && !TextUtils.isEmpty(str)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1705106706")) {
                flattenWidgetNode = (AHEWidgetNode) iSurgeon2.surgeon$dispatch("1705106706", new Object[]{this, view});
            } else if (view instanceof AHERootView) {
                flattenWidgetNode = ((AHERootView) view).getFlattenWidgetNode();
            } else {
                Object tag = view.getTag(AHEWidgetNode.TAG_WIDGET_NODE);
                flattenWidgetNode = !(tag instanceof AHEWidgetNode) ? null : (AHEWidgetNode) tag;
            }
            if (flattenWidgetNode != null && flattenWidgetNode.getReferenceNode() != null) {
                AHEWidgetNode referenceNode = flattenWidgetNode.getReferenceNode();
                if (referenceNode != view.getTag(2131362119)) {
                    if (AHEngine.y()) {
                        b5.a.m(i.b("未找到", str, "对应的view  原因为： expandWidget != view.getTag(AHEPublicConstant.TAG_ANIMATION_EXPANDED_WIDGET_ON_VIEW)"));
                        return null;
                    }
                } else if (!e.a(referenceNode)) {
                    String strL = a.l(str);
                    if (!"this".equalsIgnoreCase(strL)) {
                        AHEWidgetNode aHEWidgetNodeQueryWTByUserId = !m4.a.B(referenceNode.getAHERuntimeContext()) ? referenceNode.queryWTByUserId(strL) : null;
                        if (aHEWidgetNodeQueryWTByUserId == null || aHEWidgetNodeQueryWTByUserId.getReferenceNode() == null) {
                            aHEWidgetNodeQueryWTByUserId = referenceNode.queryWidgetNodeByUserId(strL);
                        }
                        if (aHEWidgetNodeQueryWTByUserId != null && aHEWidgetNodeQueryWTByUserId.getReferenceNode() != null && aHEWidgetNodeQueryWTByUserId.getReferenceNode().getWRView() != null) {
                            return aHEWidgetNodeQueryWTByUserId.getReferenceNode().getWRView().get();
                        }
                        if (AHEngine.y()) {
                            b5.a.m(i.b("未找到", str, "对应的view  原因为： 找不到对应的节点，或者对应节点的view不存，请检查模版bindingX.json是否书写正确"));
                            return null;
                        }
                    } else {
                        if (referenceNode.getReferenceNode() != null && referenceNode.getReferenceNode().getWRView() != null) {
                            return referenceNode.getReferenceNode().getWRView().get();
                        }
                        if (AHEngine.y()) {
                            b5.a.m(i.b("未找到", str, "对应的view  原因为： 对应的节点上面的view已经不存在"));
                            return null;
                        }
                    }
                } else if (AHEngine.y()) {
                    b5.a.m(i.b("未找到", str, "对应的view  原因为： 当前rootview已经被复用"));
                    return null;
                }
            } else if (AHEngine.y()) {
                b5.a.m(i.b("未找到", str, "对应的view  原因为： 拍平节点是空或者其对应的展开节点是空flattenWidget == null || flattenWidget.getReferenceNode() == null"));
                return null;
            }
        } else if (AHEngine.y()) {
            b5.a.m(i.b("未找到", str, "对应的view  原因为：  view == null || TextUtils.isEmpty(ref)"));
        }
        return null;
    }
}
