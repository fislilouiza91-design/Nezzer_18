package com.aliexpress.component.ahe.view.looper;

import android.view.ViewGroup;
import cc0.c;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.r;
import com.ahe.android.hybridengine.widget.AHEOptimizeWrapperLayout;
import com.ahe.android.hybridengine.widget.AHEOptimizeWrapperWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.b0;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.AHENativeLoopViewLayout;
import e5.f;
import java.util.ArrayList;
import java.util.List;
import n5.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHELooperWrapperLayoutWidgetNode extends AHEOptimizeWrapperLayout<AHENativeLoopViewLayout, c> implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_AELOOPVIEWLAYOUTV2_AELOOPVIEWLAYOUTV2 = 741305028109891027L;
    private ArrayList<AHEWidgetNode> itemWidget;
    private List<AHEWidgetNode> path;
    private r renderPipeline;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private final f<AHENativeLoopViewLayout, c> description;

        public Builder(f<AHENativeLoopViewLayout, c> fVar) {
            this.description = fVar;
        }

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "471095337") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("471095337", new Object[]{this, obj}) : new AHELooperWrapperLayoutWidgetNode(this.description);
        }
    }

    public AHELooperWrapperLayoutWidgetNode(f<AHENativeLoopViewLayout, c> fVar) {
        super(fVar);
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1631810962") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1631810962", new Object[]{this, obj}) : new AHELooperWrapperLayoutWidgetNode(((AHEOptimizeWrapperWidgetNode) this).description);
    }

    public void cloneChildNode(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2142924553")) {
            iSurgeon.surgeon$dispatch("-2142924553", new Object[]{this, aHERuntimeContext});
        }
    }

    public ArrayList<AHEWidgetNode> getItemWidget() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1054411733") ? (ArrayList) iSurgeon.surgeon$dispatch("-1054411733", new Object[]{this}) : this.itemWidget;
    }

    public List<AHEWidgetNode> getPath() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "202798724") ? (List) iSurgeon.surgeon$dispatch("202798724", new Object[]{this}) : this.path;
    }

    public r getPipeline() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1284114380") ? (r) iSurgeon.surgeon$dispatch("-1284114380", new Object[]{this}) : this.renderPipeline;
    }

    public void handleOriginChild() {
        AHEWidgetNode originNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1814710384")) {
            iSurgeon.surgeon$dispatch("-1814710384", new Object[]{this});
            return;
        }
        if (this.itemWidget != null || getAHERuntimeContext() == null || (originNode = getOriginNode()) == null) {
            return;
        }
        this.itemWidget = new ArrayList<>();
        if (this.renderPipeline == null) {
            this.renderPipeline = new r(getAHERuntimeContext().v());
        }
        List children = originNode.getChildren();
        if (children != null) {
            for (int i = 0; i < children.size(); i++) {
                this.itemWidget.add(((AHEWidgetNode) children.get(i)).shallowOptimizeClone(getAHERuntimeContext()));
            }
        }
    }

    public void onBeforeBindChildDataWithOptimize() {
        List children;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1674840304")) {
            iSurgeon.surgeon$dispatch("1674840304", new Object[]{this});
            return;
        }
        if (!isHandleListData()) {
            handleOriginChild();
            return;
        }
        AHEWidgetNode originNode = getOriginNode();
        if (originNode == null || (children = originNode.getChildren()) == null) {
            return;
        }
        if (this.renderPipeline == null) {
            this.renderPipeline = new r(getAHERuntimeContext().v());
        }
        if (((AHEOptimizeWrapperLayout) this).recycledPool == null) {
            ((AHEOptimizeWrapperLayout) this).recycledPool = new b0();
            ((AHEOptimizeWrapperLayout) this).templateSize = originNode.getChildrenCount();
        }
        ArrayList<AHEWidgetNode> arrayList = this.itemWidget;
        int size = arrayList != null ? arrayList.size() : 0;
        JSONArray listData = getListData();
        if (listData == null || listData.isEmpty()) {
            for (int i = size - 1; i >= 0; i--) {
                recyclerItemWidget(i);
            }
            return;
        }
        if (this.itemWidget == null) {
            this.itemWidget = new ArrayList<>();
        }
        int size2 = listData.size() * ((AHEOptimizeWrapperLayout) this).templateSize;
        if (size > size2) {
            for (int i2 = size - 1; i2 >= size2; i2--) {
                recyclerItemWidget(i2);
            }
        }
        for (int i3 = 0; i3 < listData.size(); i3++) {
            Object obj = listData.get(i3);
            int i4 = 0;
            while (true) {
                int i5 = ((AHEOptimizeWrapperLayout) this).templateSize;
                if (i4 < i5) {
                    int i6 = (i5 * i3) + i4;
                    if (i6 < size) {
                        AHEWidgetNode aHEWidgetNode = this.itemWidget.get(i6);
                        if (aHEWidgetNode.getVisibility() == 2) {
                            aHEWidgetNode.setVisibility(0);
                        }
                        bindContextWithOptimize(aHEWidgetNode, obj, i3);
                    } else {
                        AHEWidgetNode cacheWidgetNode = getCacheWidgetNode(i4);
                        if (cacheWidgetNode == null) {
                            AHEWidgetNode aHEWidgetNode2 = (AHEWidgetNode) children.get(i4);
                            AHERuntimeContext aHERuntimeContextB = getAHERuntimeContext().b(aHEWidgetNode2);
                            aHERuntimeContextB.C0(obj);
                            aHERuntimeContextB.D0(i3);
                            AHEWidgetNode aHEWidgetNodeShallowOptimizeClone = aHEWidgetNode2.shallowOptimizeClone(aHERuntimeContextB);
                            aHEWidgetNodeShallowOptimizeClone.setAutoId(com.ahe.android.hybridengine.widget.b.d(aHEWidgetNode2));
                            aHEWidgetNode2.setLastAutoId(aHEWidgetNode2.getAutoId() + 1);
                            cacheWidgetNode = aHEWidgetNodeShallowOptimizeClone;
                        } else {
                            if (cacheWidgetNode.getVisibility() == 2) {
                                cacheWidgetNode.setVisibility(0);
                            }
                            bindContextWithOptimize(cacheWidgetNode, obj, i3);
                        }
                        this.itemWidget.add(cacheWidgetNode);
                    }
                    i4++;
                }
            }
        }
    }

    public void recyclerItemWidget(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-818382099")) {
            iSurgeon.surgeon$dispatch("-818382099", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        ArrayList<AHEWidgetNode> arrayList = this.itemWidget;
        if (arrayList == null || i >= arrayList.size()) {
            return;
        }
        AHEWidgetNode aHEWidgetNode = this.itemWidget.get(i);
        this.itemWidget.remove(i);
        ViewGroup viewContainer = aHEWidgetNode.getViewContainer();
        if (viewContainer != null) {
            removeNativeView(viewContainer, aHEWidgetNode);
        }
        ((AHEOptimizeWrapperLayout) this).recycledPool.b(aHEWidgetNode, i % ((AHEOptimizeWrapperLayout) this).templateSize);
    }

    public void setPath(List<AHEWidgetNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1738692040")) {
            iSurgeon.surgeon$dispatch("1738692040", new Object[]{this, list});
        } else {
            this.path = list;
        }
    }
}
