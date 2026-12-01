package com.ahe.android.hybridengine.optimize.widget;

import android.view.ViewGroup;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.r;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.android.hybridengine.widget.AHEOptimizeWrapperLayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.b0;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import i5.f;
import java.util.ArrayList;
import java.util.List;
import n5.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEOptimizeScrollerWidgetNode extends AHEOptimizeWrapperLayout<AHENativeRecyclerView, f> implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private ArrayList<AHEWidgetNode> itemWidget;
    private List<AHEWidgetNode> path;
    private r renderPipeline;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private final e5.f<AHENativeRecyclerView, f> description;

        public Builder(e5.f<AHENativeRecyclerView, f> fVar) {
            this.description = fVar;
        }

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-326393441") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-326393441", new Object[]{this, obj}) : new AHEOptimizeScrollerWidgetNode(this.description);
        }
    }

    public AHEOptimizeScrollerWidgetNode(e5.f<AHENativeRecyclerView, f> fVar) {
        super(fVar);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEOptimizeWrapperWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1002345736") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1002345736", new Object[]{this, obj}) : new AHEOptimizeScrollerWidgetNode(this.description);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEOptimizeWrapperLayout, com.ahe.android.hybridengine.widget.v
    public void cloneChildNode(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "113475393")) {
            iSurgeon.surgeon$dispatch("113475393", new Object[]{this, aHERuntimeContext});
        }
    }

    public List<AHEWidgetNode> getItemWidget() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-954092512") ? (List) iSurgeon.surgeon$dispatch("-954092512", new Object[]{this}) : this.itemWidget;
    }

    @Override // n5.b
    public List<AHEWidgetNode> getPath() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "466089678") ? (List) iSurgeon.surgeon$dispatch("466089678", new Object[]{this}) : this.path;
    }

    public r getPipeline() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "206500094") ? (r) iSurgeon.surgeon$dispatch("206500094", new Object[]{this}) : this.renderPipeline;
    }

    public void handleOriginChild() {
        AHEWidgetNode originNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1168920314")) {
            iSurgeon.surgeon$dispatch("-1168920314", new Object[]{this});
            return;
        }
        if (this.itemWidget != null || getAHERuntimeContext() == null || (originNode = getOriginNode()) == null) {
            return;
        }
        this.itemWidget = new ArrayList<>();
        if (this.renderPipeline == null) {
            this.renderPipeline = new r(getAHERuntimeContext().v());
        }
        List<AHEWidgetNode> children = originNode.getChildren();
        if (children != null) {
            for (int i10 = 0; i10 < children.size(); i10++) {
                this.itemWidget.add(children.get(i10).shallowOptimizeClone(getAHERuntimeContext()));
            }
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEOptimizeWrapperLayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeforeBindChildDataWithOptimize() {
        List<AHEWidgetNode> children;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1468814950")) {
            iSurgeon.surgeon$dispatch("1468814950", new Object[]{this});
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
        if (this.recycledPool == null) {
            this.renderPipeline = new r(getAHERuntimeContext().v());
            this.recycledPool = new b0();
            this.templateSize = originNode.getChildrenCount();
        }
        ArrayList<AHEWidgetNode> arrayList = this.itemWidget;
        int size = arrayList != null ? arrayList.size() : 0;
        JSONArray listData = getListData();
        if (listData == null || listData.isEmpty()) {
            for (int i10 = size - 1; i10 >= 0; i10--) {
                recyclerItemWidget(i10);
            }
            return;
        }
        if (this.itemWidget == null) {
            this.itemWidget = new ArrayList<>();
        }
        int size2 = listData.size() * this.templateSize;
        if (size > size2) {
            for (int i11 = size - 1; i11 >= size2; i11--) {
                recyclerItemWidget(i11);
            }
        }
        for (int i12 = 0; i12 < listData.size(); i12++) {
            Object obj = listData.get(i12);
            int i13 = 0;
            while (true) {
                int i14 = this.templateSize;
                if (i13 < i14) {
                    int i15 = (i14 * i12) + i13;
                    if (i15 < size) {
                        AHEWidgetNode aHEWidgetNode = this.itemWidget.get(i15);
                        if (aHEWidgetNode.getVisibility() == 2) {
                            aHEWidgetNode.setVisibility(0);
                        }
                        bindContextWithOptimize(aHEWidgetNode, obj, i12);
                    } else {
                        AHEWidgetNode cacheWidgetNode = getCacheWidgetNode(i13);
                        if (cacheWidgetNode == null) {
                            AHEWidgetNode aHEWidgetNode2 = children.get(i13);
                            AHERuntimeContext aHERuntimeContextB = getAHERuntimeContext().b(aHEWidgetNode2);
                            aHERuntimeContextB.C0(obj);
                            aHERuntimeContextB.D0(i12);
                            AHEWidgetNode aHEWidgetNodeShallowOptimizeClone = aHEWidgetNode2.shallowOptimizeClone(aHERuntimeContextB);
                            aHEWidgetNodeShallowOptimizeClone.setAutoId(com.ahe.android.hybridengine.widget.b.d(aHEWidgetNode2));
                            aHEWidgetNode2.setLastAutoId(aHEWidgetNode2.getAutoId() + 1);
                            cacheWidgetNode = aHEWidgetNodeShallowOptimizeClone;
                        } else {
                            if (cacheWidgetNode.getVisibility() == 2) {
                                cacheWidgetNode.setVisibility(0);
                            }
                            bindContextWithOptimize(cacheWidgetNode, obj, i12);
                        }
                        this.itemWidget.add(cacheWidgetNode);
                    }
                    i13++;
                }
            }
        }
    }

    public void recyclerItemWidget(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1310584547")) {
            iSurgeon.surgeon$dispatch("1310584547", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        ArrayList<AHEWidgetNode> arrayList = this.itemWidget;
        if (arrayList == null || i10 >= arrayList.size()) {
            return;
        }
        AHEWidgetNode aHEWidgetNode = this.itemWidget.get(i10);
        this.itemWidget.remove(i10);
        ViewGroup viewContainer = aHEWidgetNode.getViewContainer();
        if (viewContainer != null) {
            removeNativeView(viewContainer, aHEWidgetNode);
        }
        this.recycledPool.b(aHEWidgetNode, i10 % this.templateSize);
    }

    @Override // n5.b
    public void setPath(List<AHEWidgetNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1310777022")) {
            iSurgeon.surgeon$dispatch("1310777022", new Object[]{this, list});
        } else {
            this.path = list;
        }
    }
}
