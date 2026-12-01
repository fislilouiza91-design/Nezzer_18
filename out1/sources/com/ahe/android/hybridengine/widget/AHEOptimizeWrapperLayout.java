package com.ahe.android.hybridengine.widget;

import android.view.View;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEListDataDataParser;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import h5.a;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEOptimizeWrapperLayout<K extends View, T extends h5.a> extends AHEOptimizeWrapperWidgetNode<K, T> implements v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    boolean disableFlatten;
    Map<String, WeakReference<AHEWidgetNode>> dxUserIdMap;
    private e5.g flattenHolder;
    protected JSONArray listData;
    protected b0 recycledPool;
    protected int templateSize;

    public static class Builder<K extends View, T extends e5.b> implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private final e5.f<K, T> description;

        public Builder(e5.f<K, T> fVar) {
            this.description = fVar;
        }

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1204641033") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1204641033", new Object[]{this, obj}) : new AHEOptimizeWrapperLayout(this.description);
        }
    }

    public AHEOptimizeWrapperLayout(e5.f<K, T> fVar) {
        super(fVar);
        this.templateSize = 0;
        this.flattenHolder = null;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void beforeBindChildDataWithOptimize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1577544145")) {
            iSurgeon.surgeon$dispatch("1577544145", new Object[]{this});
        } else {
            super.beforeBindChildDataWithOptimize();
        }
    }

    public void bindContextWithOptimize(AHEWidgetNode aHEWidgetNode, Object obj, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1327354330")) {
            iSurgeon.surgeon$dispatch("1327354330", new Object[]{this, aHEWidgetNode, obj, Integer.valueOf(i10)});
            return;
        }
        aHEWidgetNode.getAHERuntimeContext().C0(obj);
        aHEWidgetNode.getAHERuntimeContext().D0(i10);
        HashMap map = new HashMap();
        aHEWidgetNode.getAHERuntimeContext().t0(map);
        map.put("i", s4.d.G(i10));
        map.put("listData", s4.d.B(getListData()));
        aHEWidgetNode.setSourceWidget(aHEWidgetNode);
        List<AHEWidgetNode> children = aHEWidgetNode.getChildren();
        if (children == null || children.size() == 0) {
            return;
        }
        Iterator<AHEWidgetNode> it = children.iterator();
        while (it.hasNext()) {
            bindContextWithOptimize(it.next(), obj, i10);
        }
    }

    public void cloneChildNode(AHERuntimeContext aHERuntimeContext) {
        List<AHEWidgetNode> children;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "46659607")) {
            iSurgeon.surgeon$dispatch("46659607", new Object[]{this, aHERuntimeContext});
            return;
        }
        AHEWidgetNode originNode = getOriginNode();
        if (originNode == null || (children = originNode.getChildren()) == null) {
            return;
        }
        for (int i10 = 0; i10 < children.size(); i10++) {
            AHEWidgetNode aHEWidgetNodeShallowOptimizeClone = children.get(i10).shallowOptimizeClone(aHERuntimeContext);
            if (aHEWidgetNodeShallowOptimizeClone instanceof AHELayout) {
                ((AHELayout) aHEWidgetNodeShallowOptimizeClone).setDisableFlatten(true);
            }
            addChild(aHEWidgetNodeShallowOptimizeClone, false);
        }
    }

    public ViewGroup.LayoutParams generateLayoutParams(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2101756092") ? (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("2101756092", new Object[]{this, aHEWidgetNode}) : this.description.a(aHEWidgetNode);
    }

    public AHEWidgetNode getCacheWidgetNode(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2039845425") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-2039845425", new Object[]{this, Integer.valueOf(i10)}) : this.recycledPool.a(i10);
    }

    public e5.g getFlattenHolder() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "344548307")) {
            return (e5.g) iSurgeon.surgeon$dispatch("344548307", new Object[]{this});
        }
        if (this.flattenHolder == null) {
            this.flattenHolder = new e5.g();
        }
        return this.flattenHolder;
    }

    public JSONArray getListData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1287029346") ? (JSONArray) iSurgeon.surgeon$dispatch("-1287029346", new Object[]{this}) : this.listData;
    }

    public Object getNodePropByKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1516944791")) {
            return iSurgeon.surgeon$dispatch("-1516944791", new Object[]{this, str});
        }
        return null;
    }

    public boolean isDisableFlatten() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1356090166")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1356090166", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.ahe.android.hybridengine.widget.v
    public boolean isHandleListData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2035804822")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2035804822", new Object[]{this})).booleanValue();
        }
        return (this.propertyInitFlag & 2) != 0;
    }

    @Override // com.ahe.android.hybridengine.widget.v
    public boolean isLayoutFlat() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1519104547")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1519104547", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeforeBindChildDataWithOptimize() {
        AHEWidgetNode originNode;
        List<AHEWidgetNode> children;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1505866288")) {
            iSurgeon.surgeon$dispatch("-1505866288", new Object[]{this});
            return;
        }
        if (!isHandleListData() || (originNode = getOriginNode()) == null || (children = originNode.getChildren()) == null) {
            return;
        }
        if (this.recycledPool == null) {
            this.recycledPool = new b0();
            this.templateSize = originNode.getChildrenCount();
        }
        int childrenCount = getChildrenCount();
        JSONArray listData = getListData();
        if (listData == null || listData.isEmpty()) {
            for (int i10 = childrenCount - 1; i10 >= 0; i10--) {
                recycleView(i10);
            }
            return;
        }
        int size = listData.size() * this.templateSize;
        if (childrenCount > size) {
            for (int i11 = childrenCount - 1; i11 >= size; i11--) {
                recycleView(i11);
            }
        }
        for (int i12 = 0; i12 < listData.size(); i12++) {
            Object obj = listData.get(i12);
            int i13 = 0;
            while (true) {
                int i14 = this.templateSize;
                if (i13 < i14) {
                    int i15 = (i14 * i12) + i13;
                    if (i15 < getChildrenCount()) {
                        AHEWidgetNode childAt = getChildAt(i15);
                        if (childAt.getVisibility() == 2) {
                            childAt.setVisibility(0);
                        }
                        bindContextWithOptimize(childAt, obj, i12);
                    } else {
                        AHEWidgetNode cacheWidgetNode = getCacheWidgetNode(i13);
                        if (cacheWidgetNode == null) {
                            AHEWidgetNode aHEWidgetNode = children.get(i13);
                            AHERuntimeContext aHERuntimeContextB = getAHERuntimeContext().b(aHEWidgetNode);
                            aHERuntimeContextB.C0(obj);
                            aHERuntimeContextB.D0(i12);
                            AHEWidgetNode aHEWidgetNodeShallowOptimizeClone = aHEWidgetNode.shallowOptimizeClone(aHERuntimeContextB);
                            aHEWidgetNodeShallowOptimizeClone.setAutoId(b.d(aHEWidgetNode));
                            aHEWidgetNode.setLastAutoId(aHEWidgetNode.getAutoId() + 1);
                            cacheWidgetNode = aHEWidgetNodeShallowOptimizeClone;
                        } else {
                            if (cacheWidgetNode.getVisibility() == 2) {
                                cacheWidgetNode.setVisibility(0);
                            }
                            bindContextWithOptimize(cacheWidgetNode, obj, i12);
                        }
                        addChild(cacheWidgetNode, false);
                    }
                    i13++;
                }
            }
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEOptimizeWrapperWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetListAttribute(long j10, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-120295493")) {
            iSurgeon.surgeon$dispatch("-120295493", new Object[]{this, Long.valueOf(j10), jSONArray});
        } else if (AHEListDataDataParser.AHE_PARSER_LISTDATA != j10) {
            super.onSetListAttribute(j10, jSONArray);
        } else {
            setListData(jSONArray);
            this.propertyInitFlag |= 2;
        }
    }

    public void recycleView(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1727839837")) {
            iSurgeon.surgeon$dispatch("1727839837", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        AHEWidgetNode childAt = getChildAt(i10);
        removeChildAt(i10);
        ViewGroup viewContainer = childAt.getViewContainer();
        if (viewContainer != null) {
            removeNativeView(viewContainer, childAt);
        }
        this.recycledPool.b(childAt, i10 % this.templateSize);
    }

    public void removeNativeView(ViewGroup viewGroup, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-371599381")) {
            iSurgeon.surgeon$dispatch("-371599381", new Object[]{this, viewGroup, aHEWidgetNode});
            return;
        }
        View nativeView = aHEWidgetNode.getNativeView();
        if (nativeView != null) {
            viewGroup.removeView(nativeView);
        } else if (aHEWidgetNode.getChildrenCount() > 0) {
            Iterator<AHEWidgetNode> it = aHEWidgetNode.getChildren().iterator();
            while (it.hasNext()) {
                removeNativeView(viewGroup, it.next());
            }
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void setListAttribute(long j10, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "548990332")) {
            iSurgeon.surgeon$dispatch("548990332", new Object[]{this, Long.valueOf(j10), jSONArray});
        } else {
            super.setListAttribute(j10, jSONArray);
        }
    }

    public void setListData(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1834648892")) {
            iSurgeon.surgeon$dispatch("1834648892", new Object[]{this, jSONArray});
        } else {
            this.listData = jSONArray;
        }
    }

    public boolean updateLayoutParams(ViewGroup.LayoutParams layoutParams, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "809079760") ? ((Boolean) iSurgeon.surgeon$dispatch("809079760", new Object[]{this, layoutParams, aHEWidgetNode})).booleanValue() : this.description.k(layoutParams, aHEWidgetNode);
    }
}
