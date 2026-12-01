package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEListDataDataParser;
import com.ahe.android.hybridengine.model.AHELayoutParamAttribute;
import com.ahe.android.hybridengine.widget.richtext.AHEImageSpanWidgetNode;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.extension.UCCore;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHELayout extends AHEWidgetNode implements v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHELAYOUT_MARKCONTAINER = 8182691489212564827L;
    Map<String, WeakReference<AHEWidgetNode>> AHEUserIdMap;
    boolean disableFlatten;
    JSONArray listData;
    List<AHEWidgetNode> originItems;
    b0 recycledPool;
    boolean markContainer = false;
    int templateSize = 0;
    protected boolean isLayoutFlat = true;

    /* JADX WARN: Code duplicated, block: B:12:0x0049  */
    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    public static int getChildMeasureSpec(int i12, int i13, int i14) {
        int i15 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137377583")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-137377583", new Object[]{Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)})).intValue();
        }
        int iA = AHEWidgetNode.AHEMeasureSpec.a(i12);
        int iMax = Math.max(0, AHEWidgetNode.AHEMeasureSpec.b(i12) - i13);
        if (iA != Integer.MIN_VALUE) {
            if (iA != 0) {
                if (iA == 1073741824) {
                    if (i14 >= 0) {
                        i15 = UCCore.VERIFY_POLICY_QUICK;
                    } else {
                        if (i14 == -1) {
                            i15 = UCCore.VERIFY_POLICY_QUICK;
                        } else if (i14 == -2) {
                            i15 = Integer.MIN_VALUE;
                        }
                        i14 = iMax;
                    }
                }
                i14 = 0;
            } else if (i14 >= 0) {
                i15 = UCCore.VERIFY_POLICY_QUICK;
            } else if (i14 == -1 || i14 == -2) {
                i14 = iMax;
            } else {
                i14 = 0;
            }
        } else if (i14 >= 0) {
            i15 = UCCore.VERIFY_POLICY_QUICK;
        } else if (i14 == -1 || i14 == -2) {
            i15 = Integer.MIN_VALUE;
            i14 = iMax;
        } else {
            i14 = 0;
        }
        return AHEWidgetNode.AHEMeasureSpec.c(i14, i15);
    }

    public void bindContext(AHEWidgetNode aHEWidgetNode, Object obj, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87708265")) {
            iSurgeon.surgeon$dispatch("-87708265", new Object[]{this, aHEWidgetNode, obj, Integer.valueOf(i12)});
            return;
        }
        aHEWidgetNode.getAHERuntimeContext().C0(obj);
        aHEWidgetNode.getAHERuntimeContext().D0(i12);
        HashMap map = new HashMap();
        aHEWidgetNode.getAHERuntimeContext().t0(map);
        map.put("i", s4.d.G(i12));
        map.put("listData", s4.d.B(getListData()));
        if (aHEWidgetNode.getSourceWidget() == null) {
            aHEWidgetNode.setSourceWidget(aHEWidgetNode);
        }
        List<AHEWidgetNode> children = aHEWidgetNode.getChildren();
        if (children == null || children.size() == 0) {
            return;
        }
        Iterator<AHEWidgetNode> it = children.iterator();
        while (it.hasNext()) {
            bindContext(it.next(), obj, i12);
        }
    }

    public void bindContextWithOptimize(AHEWidgetNode aHEWidgetNode, Object obj, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1304973932")) {
            iSurgeon.surgeon$dispatch("-1304973932", new Object[]{this, aHEWidgetNode, obj, Integer.valueOf(i12)});
            return;
        }
        aHEWidgetNode.getAHERuntimeContext().C0(obj);
        aHEWidgetNode.getAHERuntimeContext().D0(i12);
        HashMap map = new HashMap();
        aHEWidgetNode.getAHERuntimeContext().t0(map);
        map.put("i", s4.d.G(i12));
        map.put("listData", s4.d.B(getListData()));
        List<AHEWidgetNode> children = aHEWidgetNode.getChildren();
        if (children == null || children.size() == 0) {
            return;
        }
        Iterator<AHEWidgetNode> it = children.iterator();
        while (it.hasNext()) {
            bindContextWithOptimize(it.next(), obj, i12);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void changeVisibility() {
        int childrenCount;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2010935344")) {
            iSurgeon.surgeon$dispatch("2010935344", new Object[]{this});
            return;
        }
        super.changeVisibility();
        if (getNativeView() == null && (childrenCount = getChildrenCount()) > 0) {
            for (int i12 = 0; i12 < childrenCount; i12++) {
                getChildAt(i12).changeVisibility();
            }
        }
    }

    public boolean checkLayoutFlat() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1857318961")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1857318961", new Object[]{this})).booleanValue();
        }
        boolean z12 = getAHERuntimeContext().p().r() || isDisableFlatten() || hasCornerRadius() || getAccessibility() != -1 || getEnabled() == 0 || getAlpha() != 1.0f || getBackGroundColor() != 0 || getBackgroundGradient() != null || !TextUtils.isEmpty(getNodeBackgroundImageUrl()) || (getBorderWidth() > 0 && getBorderColor() != 0) || hasEvent(this);
        if (z12) {
            return false;
        }
        androidx.collection.e<o4.g> dataParsersExprNode = getDataParsersExprNode();
        if (dataParsersExprNode != null && dataParsersExprNode.size() > 0) {
            z12 = dataParsersExprNode.indexOfKey(AHEImageSpanWidgetNode.DXIMAGESPAN_CORNERRADIUS) >= 0 || dataParsersExprNode.indexOfKey(-7043958449911898942L) >= 0 || dataParsersExprNode.indexOfKey(8679583519247168310L) >= 0 || dataParsersExprNode.indexOfKey(-3738348576243028217L) >= 0 || dataParsersExprNode.indexOfKey(1691221861925381243L) >= 0 || dataParsersExprNode.indexOfKey(-2948204128591846670L) >= 0 || dataParsersExprNode.indexOfKey(2980284051752352695L) >= 0 || dataParsersExprNode.indexOfKey(-4103658299526665429L) >= 0 || dataParsersExprNode.indexOfKey(-3892911059157178372L) >= 0 || dataParsersExprNode.indexOfKey(6933379898717085552L) >= 0 || dataParsersExprNode.indexOfKey(16887479372907L) >= 0 || dataParsersExprNode.indexOfKey(5176775671435587840L) >= 0 || dataParsersExprNode.indexOfKey(-2819959685970048978L) >= 0 || dataParsersExprNode.indexOfKey(1220053796130205994L) >= 0 || dataParsersExprNode.indexOfKey(-8019934667170236535L) >= 0 || dataParsersExprNode.indexOfKey(-8020113231441560440L) >= 0 || dataParsersExprNode.indexOfKey(3436950829494956384L) >= 0 || dataParsersExprNode.indexOfKey(1247837402730393944L) >= 0 || dataParsersExprNode.indexOfKey(5802348655878590802L) >= 0;
        }
        return !z12;
    }

    public void cloneChildNode(AHERuntimeContext aHERuntimeContext) {
        List<AHEWidgetNode> children;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1837706141")) {
            iSurgeon.surgeon$dispatch("1837706141", new Object[]{this, aHERuntimeContext});
            return;
        }
        AHEWidgetNode originNode = getOriginNode();
        if (originNode == null || (children = originNode.getChildren()) == null) {
            return;
        }
        for (int i12 = 0; i12 < children.size(); i12++) {
            addChild(children.get(i12).shallowOptimizeClone(aHERuntimeContext), false);
        }
    }

    public void dispatchLayout(boolean z12, int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1356260230")) {
            iSurgeon.surgeon$dispatch("1356260230", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
        } else {
            onLayout(z12, i12, i13, i14, i15);
        }
    }

    public void dispatchMeasure(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-197577132")) {
            iSurgeon.surgeon$dispatch("-197577132", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            onMeasure(i12, i13);
        }
    }

    public ViewGroup.LayoutParams generateLayoutParams(@NonNull AHELayoutParamAttribute aHELayoutParamAttribute) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1806339414") ? (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("-1806339414", new Object[]{this, aHELayoutParamAttribute}) : new ViewGroup.LayoutParams(aHELayoutParamAttribute.widthAttr, aHELayoutParamAttribute.heightAttr);
    }

    public ViewGroup.LayoutParams generateLayoutParamsWithOptimize(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1424774375") ? (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("-1424774375", new Object[]{this, aHEWidgetNode}) : new ViewGroup.LayoutParams(aHEWidgetNode.getLayoutWidth(), aHEWidgetNode.getLayoutHeight());
    }

    public ArrayList<AHEWidgetNode> generateWidgetNodeByData(int i12, JSONArray jSONArray, List<AHEWidgetNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1059327264")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("1059327264", new Object[]{this, Integer.valueOf(i12), jSONArray, list});
        }
        ArrayList<AHEWidgetNode> arrayList = new ArrayList<>();
        for (int i13 = 0; i13 < jSONArray.size(); i13++) {
            Object obj = jSONArray.get(i13);
            int i14 = i13 + i12;
            if (i14 == 0) {
                Iterator<AHEWidgetNode> it = list.iterator();
                while (it.hasNext()) {
                    bindContext(it.next(), obj, i14);
                }
            } else {
                for (AHEWidgetNode aHEWidgetNode : list) {
                    AHERuntimeContext aHERuntimeContextB = aHEWidgetNode.getAHERuntimeContext().b(aHEWidgetNode);
                    aHERuntimeContextB.C0(obj);
                    aHERuntimeContextB.D0(i14);
                    HashMap map = new HashMap();
                    aHERuntimeContextB.t0(map);
                    map.put("i", s4.d.G(i14));
                    map.put("listData", s4.d.B(jSONArray));
                    AHEWidgetNode aHEWidgetNodeB = b.b(aHEWidgetNode, aHERuntimeContextB);
                    aHEWidgetNodeB.setParentWidget(this);
                    arrayList.add(aHEWidgetNodeB);
                }
            }
        }
        return arrayList;
    }

    public Map<String, WeakReference<AHEWidgetNode>> getAHEUserIdMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1311707457")) {
            return (Map) iSurgeon.surgeon$dispatch("-1311707457", new Object[]{this});
        }
        if (this.AHEUserIdMap == null) {
            this.AHEUserIdMap = new HashMap();
        }
        return this.AHEUserIdMap;
    }

    public AHEWidgetNode getCacheWidgetNode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-329820279") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-329820279", new Object[]{this, Integer.valueOf(i12)}) : this.recycledPool.a(i12);
    }

    public JSONArray getListData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1271345188") ? (JSONArray) iSurgeon.surgeon$dispatch("1271345188", new Object[]{this}) : this.listData;
    }

    public List<AHEWidgetNode> getOriginItems() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-804545415") ? (List) iSurgeon.surgeon$dispatch("-804545415", new Object[]{this}) : this.originItems;
    }

    public boolean hasEvent(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-966561048")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-966561048", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        return (aHEWidgetNode == null || aHEWidgetNode.getEventHandlersExprNode() == null || aHEWidgetNode.getEventHandlersExprNode().isEmpty()) ? false : true;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean isClipChildren() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1151381309")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1151381309", new Object[]{this})).booleanValue();
        }
        k kVar = this.nodeLowFrequencyProperty;
        if (kVar == null) {
            return true;
        }
        return kVar.f7922d;
    }

    public boolean isDisableFlatten() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-548896048") ? ((Boolean) iSurgeon.surgeon$dispatch("-548896048", new Object[]{this})).booleanValue() : this.disableFlatten;
    }

    @Override // com.ahe.android.hybridengine.widget.v
    public boolean isHandleListData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1451968356")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1451968356", new Object[]{this})).booleanValue();
        }
        return (this.propertyInitFlag & 2) != 0;
    }

    @Override // com.ahe.android.hybridengine.widget.v
    public boolean isLayoutFlat() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1922855721") ? ((Boolean) iSurgeon.surgeon$dispatch("1922855721", new Object[]{this})).booleanValue() : this.isLayoutFlat;
    }

    public boolean isLayoutRtl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "413220326")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("413220326", new Object[]{this})).booleanValue();
        }
        return getDirection() == 1;
    }

    public boolean isMarkContainer() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "893330") ? ((Boolean) iSurgeon.surgeon$dispatch("893330", new Object[]{this})).booleanValue() : this.markContainer;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void layoutWithOptimize(int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-109650907")) {
            iSurgeon.surgeon$dispatch("-109650907", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
        } else if (getNativeView() != null) {
            getNativeView().layout(i12, i13, i14, i15);
        } else {
            super.layoutWithOptimize(i12, i13, i14, i15);
        }
    }

    public void measureChildWithMargins(AHEWidgetNode aHEWidgetNode, int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-828922753")) {
            iSurgeon.surgeon$dispatch("-828922753", new Object[]{this, aHEWidgetNode, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
        } else {
            aHEWidgetNode.measure(getChildMeasureSpec(i12, aHEWidgetNode.getMarginRight() + aHEWidgetNode.getMarginLeft() + getPaddingRight() + getPaddingLeft() + i13, aHEWidgetNode.layoutWidth), getChildMeasureSpec(i14, aHEWidgetNode.getMarginBottom() + aHEWidgetNode.getMarginTop() + getPaddingBottom() + getPaddingTop() + i15, aHEWidgetNode.layoutHeight));
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void measureWithOptimize(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "431294519")) {
            iSurgeon.surgeon$dispatch("431294519", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else if (getNativeView() != null) {
            getNativeView().measure(i12, i13);
        } else {
            super.measureWithOptimize(i12, i13);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeforeBindChildData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1566304947")) {
            iSurgeon.surgeon$dispatch("-1566304947", new Object[]{this});
            return;
        }
        if ((this.propertyInitFlag & 2) == 0) {
            return;
        }
        if (getChildren() != null && this.originItems == null) {
            this.originItems = new ArrayList();
            Iterator<AHEWidgetNode> it = getChildren().iterator();
            while (it.hasNext()) {
                this.originItems.add(it.next().deepClone(getAHERuntimeContext()));
            }
        }
        JSONArray jSONArray = this.listData;
        if (jSONArray == null || jSONArray.isEmpty() || getChildren() == null) {
            removeAllChild();
            return;
        }
        new ArrayList();
        if (getAHERuntimeContext().h0()) {
            removeAllChild();
            Iterator<AHEWidgetNode> it2 = this.originItems.iterator();
            while (it2.hasNext()) {
                addChild(it2.next().deepClone(getAHERuntimeContext()));
            }
        }
        ArrayList<AHEWidgetNode> arrayListGenerateWidgetNodeByData = generateWidgetNodeByData(0, getListData(), getChildren());
        for (int i12 = 0; i12 < arrayListGenerateWidgetNodeByData.size(); i12++) {
            addChild(arrayListGenerateWidgetNodeByData.get(i12), false);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeforeBindChildDataWithOptimize() {
        AHEWidgetNode originNode;
        List<AHEWidgetNode> children;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "822250634")) {
            iSurgeon.surgeon$dispatch("822250634", new Object[]{this});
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
            for (int i12 = childrenCount - 1; i12 >= 0; i12--) {
                recycleView(i12);
            }
            return;
        }
        int size = listData.size() * this.templateSize;
        if (childrenCount > size) {
            for (int i13 = childrenCount - 1; i13 >= size; i13--) {
                recycleView(i13);
            }
        }
        for (int i14 = 0; i14 < listData.size(); i14++) {
            Object obj = listData.get(i14);
            int i15 = 0;
            while (true) {
                int i16 = this.templateSize;
                if (i15 < i16) {
                    int i17 = (i16 * i14) + i15;
                    if (i17 < getChildrenCount()) {
                        AHEWidgetNode childAt = getChildAt(i17);
                        if (childAt.getVisibility() == 2) {
                            childAt.setVisibility(0);
                        }
                        bindContextWithOptimize(childAt, obj, i14);
                    } else {
                        AHEWidgetNode cacheWidgetNode = getCacheWidgetNode(i15);
                        if (cacheWidgetNode == null) {
                            AHEWidgetNode aHEWidgetNode = children.get(i15);
                            AHERuntimeContext aHERuntimeContextB = getAHERuntimeContext().b(aHEWidgetNode);
                            aHERuntimeContextB.C0(obj);
                            aHERuntimeContextB.D0(i14);
                            AHEWidgetNode aHEWidgetNodeShallowOptimizeClone = aHEWidgetNode.shallowOptimizeClone(aHERuntimeContextB);
                            aHEWidgetNodeShallowOptimizeClone.setAutoId(b.d(aHEWidgetNode));
                            aHEWidgetNode.setLastAutoId(aHEWidgetNode.getAutoId() + 1);
                            cacheWidgetNode = aHEWidgetNodeShallowOptimizeClone;
                        } else {
                            if (cacheWidgetNode.getVisibility() == 2) {
                                cacheWidgetNode.setVisibility(0);
                            }
                            bindContextWithOptimize(cacheWidgetNode, obj, i14);
                        }
                        addChild(cacheWidgetNode, false);
                    }
                    i15++;
                }
            }
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeginSetConstAttribute(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1160025657")) {
            iSurgeon.surgeon$dispatch("-1160025657", new Object[]{this, context});
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1958150584")) {
            iSurgeon.surgeon$dispatch("1958150584", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z12)});
            return;
        }
        super.onClone(aHEWidgetNode, z12);
        if (aHEWidgetNode instanceof AHELayout) {
            AHELayout aHELayout = (AHELayout) aHEWidgetNode;
            this.disableFlatten = aHELayout.disableFlatten;
            this.listData = aHELayout.listData;
            this.originItems = aHELayout.originItems;
            this.markContainer = aHELayout.markContainer;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onEndSetConstAttribute(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-707830955")) {
            iSurgeon.surgeon$dispatch("-707830955", new Object[]{this, context});
            return;
        }
        boolean zCheckLayoutFlat = checkLayoutFlat();
        this.isLayoutFlat = zCheckLayoutFlat;
        if (zCheckLayoutFlat) {
            return;
        }
        createNativeView(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1084128766")) {
            iSurgeon.surgeon$dispatch("-1084128766", new Object[]{this, context, view});
            return;
        }
        if (view == null) {
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getClipChildren() != isClipChildren()) {
                viewGroup.setClipChildren(isClipChildren());
            }
        }
        super.onRenderView(context, view);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j12, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "35187687")) {
            iSurgeon.surgeon$dispatch("35187687", new Object[]{this, Long.valueOf(j12), Integer.valueOf(i12)});
            return;
        }
        if (j12 == -7485666501444237648L) {
            this.disableFlatten = i12 == 1;
        } else if (j12 == AHELAYOUT_MARKCONTAINER) {
            this.markContainer = i12 != 0;
        } else {
            super.onSetIntAttribute(j12, i12);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetListAttribute(long j12, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1945095179")) {
            iSurgeon.surgeon$dispatch("-1945095179", new Object[]{this, Long.valueOf(j12), jSONArray});
        } else if (AHEListDataDataParser.AHE_PARSER_LISTDATA != j12) {
            super.onSetListAttribute(j12, jSONArray);
        } else {
            this.listData = jSONArray;
            this.propertyInitFlag |= 2;
        }
    }

    public void recycleView(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2131591011")) {
            iSurgeon.surgeon$dispatch("2131591011", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        AHEWidgetNode childAt = getChildAt(i12);
        removeChildAt(i12);
        ViewGroup viewContainer = childAt.getViewContainer();
        if (viewContainer != null) {
            removeNativeView(viewContainer, childAt);
        }
        this.recycledPool.b(childAt, i12 % this.templateSize);
    }

    public void removeNativeView(ViewGroup viewGroup, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-481600987")) {
            iSurgeon.surgeon$dispatch("-481600987", new Object[]{this, viewGroup, aHEWidgetNode});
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
    public void setAccessibility(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-888452020")) {
            iSurgeon.surgeon$dispatch("-888452020", new Object[]{this, view});
            return;
        }
        int i12 = this.accessibility;
        if (i12 == -1) {
            return;
        }
        if (i12 == 3) {
            view.setImportantForAccessibility(1);
            view.setContentDescription(null);
            return;
        }
        String str = this.accessibilityText;
        if (str != null) {
            view.setContentDescription(str);
        }
        int i13 = this.accessibility;
        if (i13 == 1) {
            view.setImportantForAccessibility(1);
            view.setFocusable(true);
        } else if (i13 == 2) {
            view.setImportantForAccessibility(4);
        } else {
            view.setImportantForAccessibility(2);
        }
    }

    public void setClipChildren(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "254056269")) {
            iSurgeon.surgeon$dispatch("254056269", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        if (this.nodeLowFrequencyProperty == null) {
            this.nodeLowFrequencyProperty = new k();
        }
        this.nodeLowFrequencyProperty.f7922d = z12;
    }

    public void setDisableFlatten(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1736549990")) {
            iSurgeon.surgeon$dispatch("-1736549990", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.disableFlatten = z12;
        }
    }

    public void setListData(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-460119178")) {
            iSurgeon.surgeon$dispatch("-460119178", new Object[]{this, jSONArray});
        } else {
            this.listData = jSONArray;
            this.propertyInitFlag |= 2;
        }
    }

    public void setMarkContainer(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "936257716")) {
            iSurgeon.surgeon$dispatch("936257716", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.markContainer = z12;
        }
    }

    public boolean updateLayoutParamsWithOptimize(ViewGroup.LayoutParams layoutParams, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-226935661")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-226935661", new Object[]{this, layoutParams, aHEWidgetNode})).booleanValue();
        }
        if (layoutParams.width == aHEWidgetNode.getLayoutWidth() && layoutParams.height == aHEWidgetNode.getLayoutHeight()) {
            return false;
        }
        layoutParams.width = aHEWidgetNode.getLayoutWidth();
        layoutParams.height = aHEWidgetNode.getLayoutHeight();
        return true;
    }

    public ViewGroup.LayoutParams generateLayoutParams(@NonNull AHELayoutParamAttribute aHELayoutParamAttribute, @NonNull ViewGroup.LayoutParams layoutParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1342196397")) {
            return (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("1342196397", new Object[]{this, aHELayoutParamAttribute, layoutParams});
        }
        layoutParams.width = aHELayoutParamAttribute.widthAttr;
        layoutParams.height = aHELayoutParamAttribute.heightAttr;
        return layoutParams;
    }
}
