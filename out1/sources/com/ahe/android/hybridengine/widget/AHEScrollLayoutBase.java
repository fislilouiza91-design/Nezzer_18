package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.k0;
import com.ahe.android.hybridengine.s0;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.jscore.sdk.util.UIThreadUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEScrollLayoutBase extends AHELinearLayoutWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_SCROLL_LAYOUT_BASE = -116275953006946184L;
    public static final long AHE_SCROLL_LAYOUT_BASE_EXPOSURE_MODE = -3637462821757768238L;
    public static final long AHE_SCROLL_LAYOUT_BASE_INDICATOR_ID = 7196296497982840181L;
    public static final long AHE_SCROLL_LAYOUT_BASE_ON_PAGE_APPEAR = -8975334121118753601L;
    public static final long AHE_SCROLL_LAYOUT_BASE_ON_PAGE_DISAPPEAR = -5201408949358043646L;
    public static final long AHE_SCROLL_LAYOUT_BASE_ON_SCROLL = 5288751146867425108L;
    public static final long AHE_SCROLL_LAYOUT_BASE_ON_SCROLL_BEGIN = 9144262755562405950L;
    public static final long AHE_SCROLL_LAYOUT_BASE_ON_SCROLL_END = 2691126191158604142L;
    public static final long AHE_SCROLL_LAYOUT_BASE_SCROLL_ENABLED = -8352681166307095225L;
    public static final long AHE_SCROLL_LAYOUT_BASE_SHOW_INDICATOR = -3765027987112450965L;
    private List<AHEWidgetNode> appearWidgets;
    protected int contentHorizontalLength;
    protected int contentVerticalLength;
    private boolean enableRealExposure;
    protected String indicatorId;
    protected AHEWidgetNode indicatorWidgetNode;
    protected ArrayList<AHEWidgetNode> itemWidgetNodes;
    protected k0 pipeline;
    protected boolean showIndicator = true;
    protected boolean scrollEnabled = true;

    public AHEScrollLayoutBase() {
        this.markContainer = true;
    }

    private void forceUniformHeight(List<AHEWidgetNode> list, int i10) {
        int i11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-119121202")) {
            iSurgeon.surgeon$dispatch("-119121202", new Object[]{this, list, Integer.valueOf(i10)});
            return;
        }
        int iC = AHEWidgetNode.AHEMeasureSpec.c(getMeasuredHeight(), 1073741824);
        for (AHEWidgetNode aHEWidgetNode : list) {
            if (aHEWidgetNode == null || aHEWidgetNode.getVisibility() == 2 || aHEWidgetNode.layoutHeight != -1) {
                i11 = i10;
            } else {
                int i12 = aHEWidgetNode.layoutWidth;
                aHEWidgetNode.layoutWidth = aHEWidgetNode.getMeasuredWidth();
                i11 = i10;
                measureChildWithMargins(aHEWidgetNode, i11, 0, iC, 0);
                aHEWidgetNode.layoutWidth = i12;
            }
            i10 = i11;
        }
    }

    private void forceUniformWidth(List<AHEWidgetNode> list, int i10) {
        int i11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "587042073")) {
            iSurgeon.surgeon$dispatch("587042073", new Object[]{this, list, Integer.valueOf(i10)});
            return;
        }
        int iC = AHEWidgetNode.AHEMeasureSpec.c(getMeasuredWidth(), 1073741824);
        for (AHEWidgetNode aHEWidgetNode : list) {
            if (aHEWidgetNode == null || aHEWidgetNode.getVisibility() == 2 || aHEWidgetNode.layoutWidth != -1) {
                i11 = i10;
            } else {
                int i12 = aHEWidgetNode.layoutHeight;
                aHEWidgetNode.layoutHeight = aHEWidgetNode.getMeasuredHeight();
                i11 = i10;
                measureChildWithMargins(aHEWidgetNode, iC, 0, i11, 0);
                aHEWidgetNode.layoutHeight = i12;
            }
            i10 = i11;
        }
    }

    private AHEWidgetNode queryIndicatorNodeByUserId(String str) {
        AHEWidgetNode parentWidget;
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1241071774")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("1241071774", new Object[]{this, str});
        }
        if (str == null || (parentWidget = getParentWidget()) == null) {
            return null;
        }
        AHEWidgetNode aHEWidgetNode = null;
        int i11 = -1;
        int i12 = -1;
        for (AHEWidgetNode aHEWidgetNode2 : parentWidget.getChildren()) {
            if (aHEWidgetNode2 == this) {
                i11 = i10;
            } else if (str.equals(aHEWidgetNode2.getUserId())) {
                i12 = i10;
                aHEWidgetNode = aHEWidgetNode2;
            }
            if (i11 != -1 && i12 != -1) {
                return aHEWidgetNode;
            }
            i10++;
        }
        return null;
    }

    private void sendBroadcastEventAsync(p4.c cVar) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1134613204")) {
            iSurgeon.surgeon$dispatch("1134613204", new Object[]{this, cVar});
            return;
        }
        if (cVar == null) {
            return;
        }
        if (5288671110273408574L == cVar.b()) {
            postEvent(cVar);
            List<AHEWidgetNode> list = this.appearWidgets;
            if (list == null || list.isEmpty()) {
                return;
            }
            int size = this.appearWidgets.size();
            while (i10 < size) {
                if (i10 < this.appearWidgets.size()) {
                    AHEWidgetNode aHEWidgetNode = this.appearWidgets.get(i10);
                    p4.q qVar = new p4.q(AHE_SCROLL_LAYOUT_BASE_ON_PAGE_APPEAR);
                    qVar.e(cVar.c());
                    qVar.f(aHEWidgetNode.getAHERuntimeContext().Y());
                    aHEWidgetNode.sendBroadcastEvent(qVar);
                }
                i10++;
            }
            return;
        }
        if (5388973340095122049L != cVar.b()) {
            postEvent(cVar);
            List<AHEWidgetNode> list2 = this.appearWidgets;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            int size2 = this.appearWidgets.size();
            while (i10 < size2) {
                if (i10 < this.appearWidgets.size()) {
                    this.appearWidgets.get(i10).sendBroadcastEvent(cVar);
                }
                i10++;
            }
            return;
        }
        postEvent(cVar);
        List<AHEWidgetNode> list3 = this.appearWidgets;
        if (list3 == null || list3.isEmpty()) {
            return;
        }
        int size3 = this.appearWidgets.size();
        while (i10 < size3) {
            if (i10 < this.appearWidgets.size()) {
                AHEWidgetNode aHEWidgetNode2 = this.appearWidgets.get(i10);
                p4.q qVar2 = new p4.q(AHE_SCROLL_LAYOUT_BASE_ON_PAGE_DISAPPEAR);
                qVar2.f(aHEWidgetNode2.getAHERuntimeContext().Y());
                aHEWidgetNode2.sendBroadcastEvent(qVar2);
            }
            i10++;
        }
    }

    public void addAppearWidget(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-319628550")) {
            iSurgeon.surgeon$dispatch("-319628550", new Object[]{this, aHEWidgetNode});
        } else {
            if (aHEWidgetNode == null) {
                return;
            }
            if (this.appearWidgets == null) {
                this.appearWidgets = new ArrayList();
            }
            this.appearWidgets.add(aHEWidgetNode);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void bindRuntimeContext(AHERuntimeContext aHERuntimeContext, boolean z10) {
        ArrayList<AHEWidgetNode> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "333226600")) {
            iSurgeon.surgeon$dispatch("333226600", new Object[]{this, aHERuntimeContext, Boolean.valueOf(z10)});
            return;
        }
        super.bindRuntimeContext(aHERuntimeContext, z10);
        if (aHERuntimeContext == null || (arrayList = this.itemWidgetNodes) == null) {
            return;
        }
        Iterator<AHEWidgetNode> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().bindRuntimeContext(aHERuntimeContext, z10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean changed(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1642509896")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1642509896", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        return !(aHEWidgetNode instanceof AHEScrollLayoutBase) || basePropertyChanged(aHEWidgetNode);
    }

    public boolean checkOnScreen(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1041630935")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1041630935", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if (this.enableRealExposure) {
            if (aHEWidgetNode.getAHERuntimeContext() != null && getAHERuntimeContext() != null) {
                try {
                    View viewK = aHEWidgetNode.getAHERuntimeContext().K();
                    RecyclerView recyclerView = (RecyclerView) getAHERuntimeContext().K();
                    if (viewK == null || recyclerView == null || viewK.getParent() == null) {
                        return false;
                    }
                    View view = (View) viewK.getParent();
                    Rect rect = new Rect();
                    view.getGlobalVisibleRect(rect);
                    Rect rect2 = new Rect();
                    recyclerView.getGlobalVisibleRect(rect2);
                    return rect2.contains(rect);
                } catch (Throwable unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "423351262")) {
            return ((Integer) iSurgeon.surgeon$dispatch("423351262", new Object[]{this, Long.valueOf(j10)})).intValue();
        }
        if (j10 == -8352681166307095225L || j10 == -3765027987112450965L) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j10);
    }

    public List<AHEWidgetNode> getItemWidgets() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "341617401") ? (List) iSurgeon.surgeon$dispatch("341617401", new Object[]{this}) : this.itemWidgetNodes;
    }

    public boolean isPipelineDefaultCreateRootView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1356517950")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1356517950", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode
    public void measureHorizontal(int i10, int i11) {
        int iMax;
        boolean z10;
        ArrayList<AHEWidgetNode> arrayList;
        boolean z11;
        boolean z12 = true;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1026207828")) {
            iSurgeon.surgeon$dispatch("1026207828", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        this.mTotalLength = 0;
        int iA = AHEWidgetNode.AHEMeasureSpec.a(i11);
        ArrayList<AHEWidgetNode> arrayList2 = this.itemWidgetNodes;
        if (arrayList2 != null) {
            iMax = 0;
            int iMax2 = 0;
            boolean z13 = true;
            z10 = false;
            for (AHEWidgetNode aHEWidgetNode : arrayList2) {
                if (aHEWidgetNode != null && aHEWidgetNode.visibility != 2) {
                    measureChildWithMargins(aHEWidgetNode, measureSpecForChild(aHEWidgetNode.layoutWidth, i10), 0, i11, 0);
                    if (iA == 1073741824 || aHEWidgetNode.getLayoutHeight() != -1) {
                        z11 = false;
                    } else {
                        z11 = true;
                        z10 = true;
                    }
                    int marginBottom = aHEWidgetNode.getMarginBottom() + aHEWidgetNode.getMarginTop();
                    int measuredHeight = aHEWidgetNode.getMeasuredHeight() + marginBottom;
                    iMax = Math.max(iMax, measuredHeight);
                    z13 = z13 && aHEWidgetNode.layoutHeight == -1;
                    if (!z11) {
                        marginBottom = measuredHeight;
                    }
                    iMax2 = Math.max(iMax2, marginBottom);
                    this.contentHorizontalLength = aHEWidgetNode.getMarginRight() + aHEWidgetNode.getMarginLeft() + aHEWidgetNode.getMeasuredWidth() + this.contentHorizontalLength;
                }
            }
            i12 = iMax2;
            z12 = z13;
        } else {
            iMax = 0;
            z10 = false;
        }
        int iResolveSize = AHEWidgetNode.resolveSize(Math.max(getLayoutWidth(), getMinWidth()), i10);
        if (z12 || iA == 1073741824) {
            i12 = iMax;
        }
        setMeasuredDimension(iResolveSize, AHEWidgetNode.resolveSize(Math.max(getPaddingBottom() + getPaddingTop() + i12, getMinHeight()), i11));
        if (!z10 || (arrayList = this.itemWidgetNodes) == null) {
            return;
        }
        forceUniformHeight(arrayList, i10);
    }

    public int measureSpecForChild(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1231124285")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1231124285", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)})).intValue();
        }
        return i10 == -2 ? AHEWidgetNode.AHEMeasureSpec.c(8388607, 0) : i11;
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode
    public void measureVertical(int i10, int i11) {
        int iMax;
        boolean z10;
        ArrayList<AHEWidgetNode> arrayList;
        boolean z11;
        boolean z12 = true;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1445620478")) {
            iSurgeon.surgeon$dispatch("-1445620478", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        this.mTotalLength = 0;
        int iA = AHEWidgetNode.AHEMeasureSpec.a(i10);
        ArrayList<AHEWidgetNode> arrayList2 = this.itemWidgetNodes;
        if (arrayList2 != null) {
            iMax = 0;
            int iMax2 = 0;
            boolean z13 = true;
            z10 = false;
            for (AHEWidgetNode aHEWidgetNode : arrayList2) {
                if (aHEWidgetNode != null && aHEWidgetNode.visibility != 2) {
                    measureChildWithMargins(aHEWidgetNode, i10, 0, measureSpecForChild(aHEWidgetNode.layoutHeight, i11), 0);
                    if (iA == 1073741824 || aHEWidgetNode.getLayoutWidth() != -1) {
                        z11 = false;
                    } else {
                        z11 = true;
                        z10 = true;
                    }
                    int marginRight = aHEWidgetNode.getMarginRight() + aHEWidgetNode.getMarginLeft();
                    int measuredWidth = aHEWidgetNode.getMeasuredWidth() + marginRight;
                    iMax = Math.max(iMax, measuredWidth);
                    z13 = z13 && aHEWidgetNode.layoutWidth == -1;
                    if (!z11) {
                        marginRight = measuredWidth;
                    }
                    iMax2 = Math.max(iMax2, marginRight);
                    this.contentVerticalLength = aHEWidgetNode.getMarginBottom() + aHEWidgetNode.getMarginTop() + aHEWidgetNode.getMeasuredHeight() + this.contentVerticalLength;
                }
            }
            i12 = iMax2;
            z12 = z13;
        } else {
            iMax = 0;
            z10 = false;
        }
        int iResolveSize = AHEWidgetNode.resolveSize(Math.max(getLayoutHeight(), getMinHeight()), i11);
        if (z12 || iA == 1073741824) {
            i12 = iMax;
        }
        setMeasuredDimension(AHEWidgetNode.resolveSize(Math.max(getPaddingRight() + getPaddingLeft() + i12, getMinWidth()), i10), iResolveSize);
        if (!z10 || (arrayList = this.itemWidgetNodes) == null) {
            return;
        }
        forceUniformWidth(arrayList, i11);
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeforeBindChildData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "969565803")) {
            iSurgeon.surgeon$dispatch("969565803", new Object[]{this});
            return;
        }
        super.onBeforeBindChildData();
        AHEWidgetNode aHEWidgetNodeQueryIndicatorNodeByUserId = queryIndicatorNodeByUserId(this.indicatorId);
        if (aHEWidgetNodeQueryIndicatorNodeByUserId != null) {
            s0.a(aHEWidgetNodeQueryIndicatorNodeByUserId);
            if (this.showIndicator) {
                aHEWidgetNodeQueryIndicatorNodeByUserId.setVisibility(0);
                this.indicatorWidgetNode = aHEWidgetNodeQueryIndicatorNodeByUserId;
            } else {
                aHEWidgetNodeQueryIndicatorNodeByUserId.setVisibility(2);
            }
        }
        ArrayList<AHEWidgetNode> arrayList = new ArrayList<>();
        Iterator<AHEWidgetNode> it = getChildren().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        this.itemWidgetNodes = arrayList;
        setDisableFlatten(true);
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1538624598")) {
            iSurgeon.surgeon$dispatch("1538624598", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        if (aHEWidgetNode instanceof AHEScrollLayoutBase) {
            AHEScrollLayoutBase aHEScrollLayoutBase = (AHEScrollLayoutBase) aHEWidgetNode;
            this.indicatorId = aHEScrollLayoutBase.indicatorId;
            this.scrollEnabled = aHEScrollLayoutBase.scrollEnabled;
            this.showIndicator = aHEScrollLayoutBase.showIndicator;
            this.itemWidgetNodes = aHEScrollLayoutBase.itemWidgetNodes;
            this.indicatorWidgetNode = aHEScrollLayoutBase.indicatorWidgetNode;
            this.pipeline = aHEScrollLayoutBase.pipeline;
            this.contentHorizontalLength = aHEScrollLayoutBase.contentHorizontalLength;
            this.contentVerticalLength = aHEScrollLayoutBase.contentVerticalLength;
            this.appearWidgets = aHEScrollLayoutBase.appearWidgets;
            this.enableRealExposure = aHEScrollLayoutBase.enableRealExposure;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "660544791")) {
            iSurgeon.surgeon$dispatch("660544791", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        if (this.pipeline == null) {
            UUID uuidRandomUUID = UUID.randomUUID();
            com.ahe.android.hybridengine.g gVarV = getAHERuntimeContext().v();
            uuidRandomUUID.toString();
            this.pipeline = new k0(gVarV, isPipelineDefaultCreateRootView());
        }
        ArrayList arrayList = new ArrayList();
        if (this.listData == null) {
            arrayList.addAll(this.children);
        }
        removeAllChild();
        super.onMeasure(i10, i11);
        if (this.listData == null) {
            this.children.addAll(arrayList);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        AHEWidgetNode aHEWidgetNodeB0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-960877532")) {
            iSurgeon.surgeon$dispatch("-960877532", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (getChildrenCount() <= 0 || (aHEWidgetNodeB0 = getAHERuntimeContext().b0()) == null) {
            return;
        }
        aHEWidgetNodeB0.removeAllChild();
        removeAllChild();
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "305982597")) {
            iSurgeon.surgeon$dispatch("305982597", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == -3765027987112450965L) {
            this.showIndicator = i10 != 0;
            return;
        }
        if (j10 == -8352681166307095225L) {
            this.scrollEnabled = i10 != 0;
        } else if (j10 == AHE_SCROLL_LAYOUT_BASE_EXPOSURE_MODE) {
            this.enableRealExposure = i10 != 0;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-146450654")) {
            iSurgeon.surgeon$dispatch("-146450654", new Object[]{this, Long.valueOf(j10), str});
        } else if (j10 == AHE_SCROLL_LAYOUT_BASE_INDICATOR_ID) {
            this.indicatorId = str;
        } else {
            super.onSetStringAttribute(j10, str);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public AHEWidgetNode queryWTByAutoId(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1829172647")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1829172647", new Object[]{this, Integer.valueOf(i10)});
        }
        AHEWidgetNode aHEWidgetNodeQueryWTByAutoId = super.queryWTByAutoId(i10);
        if (aHEWidgetNodeQueryWTByAutoId == null) {
            ArrayList<AHEWidgetNode> arrayList = this.itemWidgetNodes;
            if (arrayList == null) {
                return null;
            }
            Iterator<AHEWidgetNode> it = arrayList.iterator();
            while (it.hasNext() && (aHEWidgetNodeQueryWTByAutoId = it.next().queryWTByAutoId(i10)) == null) {
            }
        }
        return aHEWidgetNodeQueryWTByAutoId;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public AHEWidgetNode queryWTByUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1744512988")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1744512988", new Object[]{this, str});
        }
        AHEWidgetNode aHEWidgetNodeQueryWTByUserId = super.queryWTByUserId(str);
        if (aHEWidgetNodeQueryWTByUserId == null) {
            ArrayList<AHEWidgetNode> arrayList = this.itemWidgetNodes;
            if (arrayList == null) {
                return null;
            }
            Iterator<AHEWidgetNode> it = arrayList.iterator();
            while (it.hasNext() && (aHEWidgetNodeQueryWTByUserId = it.next().queryWTByUserId(str)) == null) {
            }
        }
        return aHEWidgetNodeQueryWTByUserId;
    }

    public boolean removeAppearWidget(AHEWidgetNode aHEWidgetNode) {
        List<AHEWidgetNode> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "510594883")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("510594883", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if (aHEWidgetNode == null || (list = this.appearWidgets) == null) {
            return false;
        }
        return list.remove(aHEWidgetNode);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void sendBroadcastEvent(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-583315668")) {
            iSurgeon.surgeon$dispatch("-583315668", new Object[]{this, cVar});
            return;
        }
        if (cVar == null) {
            return;
        }
        if (!UIThreadUtil.isOnMainThread()) {
            sendBroadcastEventAsync(cVar);
            return;
        }
        if (5288671110273408574L == cVar.b()) {
            postEvent(cVar);
            List<AHEWidgetNode> list = this.appearWidgets;
            if (list == null || list.size() == 0) {
                return;
            }
            for (AHEWidgetNode aHEWidgetNode : this.appearWidgets) {
                if (checkOnScreen(aHEWidgetNode)) {
                    p4.q qVar = new p4.q(AHE_SCROLL_LAYOUT_BASE_ON_PAGE_APPEAR);
                    qVar.e(cVar.c());
                    qVar.f(aHEWidgetNode.getAHERuntimeContext().Y());
                    aHEWidgetNode.sendBroadcastEvent(qVar);
                }
            }
            return;
        }
        if (5388973340095122049L != cVar.b()) {
            postEvent(cVar);
            List<AHEWidgetNode> list2 = this.appearWidgets;
            if (list2 == null || list2.size() <= 0) {
                return;
            }
            Iterator<AHEWidgetNode> it = this.appearWidgets.iterator();
            while (it.hasNext()) {
                it.next().sendBroadcastEvent(cVar);
            }
            return;
        }
        postEvent(cVar);
        List<AHEWidgetNode> list3 = this.appearWidgets;
        if (list3 == null || list3.size() == 0) {
            return;
        }
        for (AHEWidgetNode aHEWidgetNode2 : this.appearWidgets) {
            p4.q qVar2 = new p4.q(AHE_SCROLL_LAYOUT_BASE_ON_PAGE_DISAPPEAR);
            qVar2.f(aHEWidgetNode2.getAHERuntimeContext().Y());
            aHEWidgetNode2.sendBroadcastEvent(qVar2);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void setBackground(View view) {
        View view2;
        com.ahe.android.hybridengine.view.i cLipRadiusHandler;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-189041812")) {
            iSurgeon.surgeon$dispatch("-189041812", new Object[]{this, view});
            return;
        }
        if (hasCornerRadius()) {
            AHENativeRecyclerView aHENativeRecyclerView = (AHENativeRecyclerView) view;
            com.ahe.android.hybridengine.view.i iVar = new com.ahe.android.hybridengine.view.i();
            if (getCornerRadius() > 0) {
                iVar.e(view, getCornerRadius());
                view2 = view;
            } else {
                view2 = view;
                iVar.f(view2, getCornerRadiusLeftTop(), getCornerRadiusRightTop(), getCornerRadiusLeftBottom(), getCornerRadiusRightBottom());
            }
            aHENativeRecyclerView.setClipRadiusHandler(iVar);
        } else {
            view2 = view;
            if ((view2 instanceof AHENativeRecyclerView) && (cLipRadiusHandler = ((AHENativeRecyclerView) view2).getCLipRadiusHandler()) != null) {
                cLipRadiusHandler.e(view2, 0.0f);
            }
        }
        super.setBackground(view2);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void updateRefreshType(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-689584231")) {
            iSurgeon.surgeon$dispatch("-689584231", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        AHERuntimeContext aHERuntimeContext = this.AHERuntimeContext;
        if (aHERuntimeContext != null) {
            aHERuntimeContext.B0(i10);
        }
        ArrayList<AHEWidgetNode> arrayList = this.itemWidgetNodes;
        if (arrayList == null) {
            return;
        }
        Iterator<AHEWidgetNode> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().updateRefreshType(i10);
        }
    }
}
