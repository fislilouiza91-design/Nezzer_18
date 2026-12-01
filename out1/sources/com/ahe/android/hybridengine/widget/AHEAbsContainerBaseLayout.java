package com.ahe.android.hybridengine.widget;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERecyclerEmptyLayout;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.s0;
import com.ahe.android.hybridengine.widget.recycler.WaterfallLayout;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.FalcoContainerSpan;
import com.taobao.analysis.v3.FalcoSpan;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class AHEAbsContainerBaseLayout extends AHELinearLayoutWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEABSCONTAINERBASELAYOUT_POSTEVENTSAMPLING = 6334795214712177940L;
    public static final long AHEAHEABSCONTAINERBASELAYOUT_DATASOURCE = -5948810534719014123L;
    public static final long AHEAHEABSCONTAINERBASELAYOUT_ONCREATE = 5288680013941347641L;
    public static final long AHEAHEABSCONTAINERBASELAYOUT_ONSCROLL = 5288751146867425108L;
    public static final long AHEAHEABSCONTAINERBASELAYOUT_ONSCROLLBEGIN = 9144262755562405950L;
    public static final long AHEAHEABSCONTAINERBASELAYOUT_ONSCROLLEND = 2691126191158604142L;
    public static final int AHERECYCLERLAYOUT_ISOPENLOADMORE_TRUE = 1;
    public static final int AHERECYCLERLAYOUT_ISOPENPULLTOREFRESH_TRUE = 1;
    public static final long AHERECYCLERLAYOUT_ONENDREACHED = -2277119638481222228L;
    public static final long AHERECYCLERLAYOUT_ORIENTATION = -7199229155167727177L;
    public static final int LOAD_MORE_EMPTY_INT = 6;
    public static final int LOAD_MORE_END = 4;
    public static final int LOAD_MORE_FAIL = 3;
    public static final int LOAD_MORE_IDLE = 1;
    public static final int LOAD_MORE_LOADING = 2;
    public static final int LOAD_MORE_NO_DATA = 5;
    public static final String TAG = "AHEAbsContainerBaseLayout";
    protected List<WeakReference<AHEWidgetNode>> appearWidgets;
    JSONArray dataSource;
    private JSONArray exportMethods;
    protected ArrayList<AHEWidgetNode> itemWidgetNodes;
    protected ArrayList<AHEWidgetNode> originWidgetNodes;
    protected WaterfallLayout waterfallLayout;
    protected s0 widgetNodeParser;
    String orientation = Constants.ViewPager.SCROLL_DIRECTION_VERTICAL;
    private int postEventSampling = 1;
    private int samplingCount = 1;
    int scrollPosition = -1;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "722154371") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("722154371", new Object[]{this, obj}) : new AHELayout();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface LoadMoreStatus {
    }

    public AHEAbsContainerBaseLayout() {
        this.markContainer = true;
    }

    private void broadcastChildrenEvent(p4.c cVar) {
        Iterator<WeakReference<AHEWidgetNode>> it;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-180558063")) {
            iSurgeon.surgeon$dispatch("-180558063", new Object[]{this, cVar});
            return;
        }
        try {
            List<WeakReference<AHEWidgetNode>> list = this.appearWidgets;
            if (list != null && list.size() != 0 && (it = this.appearWidgets.iterator()) != null) {
                while (it.hasNext()) {
                    WeakReference<AHEWidgetNode> next = it.next();
                    AHEWidgetNode aHEWidgetNode = next.get();
                    if (next.get() == null) {
                        it.remove();
                    } else if (cVar instanceof p4.q) {
                        ((p4.q) cVar).f(aHEWidgetNode.getAHERuntimeContext().Y());
                    } else {
                        aHEWidgetNode.sendBroadcastEvent(cVar);
                    }
                }
            }
        } catch (Exception e10) {
            n4.a.b(e10);
        }
    }

    private void parseTemplateWidgetNode(AHETemplateWidgetNode aHETemplateWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "279111575")) {
            iSurgeon.surgeon$dispatch("279111575", new Object[]{this, aHETemplateWidgetNode});
            return;
        }
        if (this.widgetNodeParser == null) {
            this.widgetNodeParser = new s0();
        }
        this.widgetNodeParser.f(aHETemplateWidgetNode);
        if (TextUtils.isEmpty(aHETemplateWidgetNode.getSlotId())) {
            return;
        }
        aHETemplateWidgetNode.processContainsSlotIdTemplate();
    }

    private void postOnLoadMoreEvent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "872325528")) {
            iSurgeon.surgeon$dispatch("872325528", new Object[]{this});
        } else {
            postEvent(new p4.c(AHERECYCLERLAYOUT_ONENDREACHED));
        }
    }

    private void processNameVersion(AHETemplateWidgetNode aHETemplateWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "813626312")) {
            iSurgeon.surgeon$dispatch("813626312", new Object[]{this, aHETemplateWidgetNode});
            return;
        }
        if (!TextUtils.isEmpty(aHETemplateWidgetNode.getSlotId())) {
            aHETemplateWidgetNode.processContainsSlotIdTemplate();
            return;
        }
        if (aHETemplateWidgetNode.getDataParsersExprNode() == null) {
            return;
        }
        if (aHETemplateWidgetNode.getDataParsersExprNode().get(AHETemplateWidgetNode.AHETEMPLATE_NAME) != null) {
            try {
                Object objB = aHETemplateWidgetNode.getDataParsersExprNode().get(AHETemplateWidgetNode.AHETEMPLATE_NAME).b(null, aHETemplateWidgetNode.getAHERuntimeContext());
                if (objB instanceof String) {
                    aHETemplateWidgetNode.onSetStringAttribute(AHETemplateWidgetNode.AHETEMPLATE_NAME, String.valueOf(objB));
                }
            } catch (Exception unused) {
            }
        }
        if (aHETemplateWidgetNode.getDataParsersExprNode().get(AHETemplateWidgetNode.AHETEMPLATE_VERSION) != null) {
            try {
                Object objB2 = aHETemplateWidgetNode.getDataParsersExprNode().get(AHETemplateWidgetNode.AHETEMPLATE_VERSION).b(null, aHETemplateWidgetNode.getAHERuntimeContext());
                if (objB2 != null) {
                    aHETemplateWidgetNode.onSetStringAttribute(AHETemplateWidgetNode.AHETEMPLATE_VERSION, String.valueOf(objB2));
                }
            } catch (Exception unused2) {
            }
        }
    }

    public void addAppearWidget(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1046099864")) {
            iSurgeon.surgeon$dispatch("1046099864", new Object[]{this, aHEWidgetNode});
        } else {
            if (aHEWidgetNode == null) {
                return;
            }
            if (this.appearWidgets == null) {
                this.appearWidgets = new ArrayList();
            }
            this.appearWidgets.add(new WeakReference<>(aHEWidgetNode));
        }
    }

    public abstract boolean appendItem(@NonNull AHEWidgetNode aHEWidgetNode);

    public void bindContext(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-490980528")) {
            iSurgeon.surgeon$dispatch("-490980528", new Object[]{this, aHEWidgetNode});
            return;
        }
        if (aHEWidgetNode.getSourceWidget() == null) {
            aHEWidgetNode.setSourceWidget(aHEWidgetNode);
        }
        List<AHEWidgetNode> children = aHEWidgetNode.getChildren();
        if (children == null || children.size() == 0) {
            return;
        }
        Iterator<AHEWidgetNode> it = children.iterator();
        while (it.hasNext()) {
            bindContext(it.next());
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void bindRuntimeContext(AHERuntimeContext aHERuntimeContext, boolean z10) {
        Object objX;
        int iY;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-278865526")) {
            iSurgeon.surgeon$dispatch("-278865526", new Object[]{this, aHERuntimeContext, Boolean.valueOf(z10)});
            return;
        }
        if (aHERuntimeContext == null) {
            return;
        }
        if (z10) {
            objX = this.AHERuntimeContext.X();
            iY = this.AHERuntimeContext.Y();
        } else {
            objX = null;
            iY = 0;
        }
        if (this.AHERuntimeContext != aHERuntimeContext) {
            AHERuntimeContext aHERuntimeContextB = aHERuntimeContext.b(this);
            this.AHERuntimeContext = aHERuntimeContextB;
            if (z10) {
                aHERuntimeContextB.C0(objX);
                this.AHERuntimeContext.D0(iY);
            }
        }
        ArrayList<AHEWidgetNode> arrayList = this.itemWidgetNodes;
        if (arrayList != null) {
            Iterator<AHEWidgetNode> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().bindRuntimeContext(aHERuntimeContext, z10);
            }
        }
    }

    public void bindSourceWidget(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "218292640")) {
            iSurgeon.surgeon$dispatch("218292640", new Object[]{this, aHEWidgetNode});
            return;
        }
        if (aHEWidgetNode.getSourceWidget() == null) {
            aHEWidgetNode.setSourceWidget(aHEWidgetNode);
        }
        List<AHEWidgetNode> children = aHEWidgetNode.getChildren();
        if (children == null || children.size() == 0) {
            return;
        }
        Iterator<AHEWidgetNode> it = children.iterator();
        while (it.hasNext()) {
            bindSourceWidget(it.next());
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1412412692") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1412412692", new Object[]{this, obj}) : new AHELayout();
    }

    public AHETemplateWidgetNode deepCopyChildForTemplate(AHEWidgetNode aHEWidgetNode, Object obj, int i10, FalcoSpan falcoSpan) {
        FalcoContainerSpan falcoContainerSpanE;
        AHEWidgetNode aHEWidgetNodeQueryRootWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-102498527")) {
            return (AHETemplateWidgetNode) iSurgeon.surgeon$dispatch("-102498527", new Object[]{this, aHEWidgetNode, obj, Integer.valueOf(i10), falcoSpan});
        }
        if (aHEWidgetNode instanceof AHETemplateWidgetNode) {
            Map<String, String> mapJ = c5.a.j(falcoSpan);
            if (mapJ == null && (aHEWidgetNodeQueryRootWidgetNode = aHEWidgetNode.queryRootWidgetNode()) != null && (aHEWidgetNodeQueryRootWidgetNode.getParentWidget() instanceof AHETemplateWidgetNode)) {
                mapJ = c5.a.j(((AHETemplateWidgetNode) aHEWidgetNodeQueryRootWidgetNode.getParentWidget()).getSpan());
            }
            AHERuntimeContext aHERuntimeContextB = aHEWidgetNode.getAHERuntimeContext().b(aHEWidgetNode);
            if (mapJ != null) {
                try {
                    falcoContainerSpanE = c5.a.e("renderTemplateTime", mapJ);
                    try {
                        c5.a.p(falcoContainerSpanE, "deepCopyChildForTemplate", ((AHETemplateWidgetNode) aHEWidgetNode).getName() + "_" + ((AHETemplateWidgetNode) aHEWidgetNode).getVersion() + "_index_" + i10);
                        aHERuntimeContextB.y0(falcoContainerSpanE);
                    } catch (Throwable th2) {
                        th = th2;
                        th.getStackTrace();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    falcoContainerSpanE = null;
                }
            } else {
                falcoContainerSpanE = null;
            }
            aHERuntimeContextB.C0(obj);
            aHERuntimeContextB.D0(i10);
            HashMap map = new HashMap();
            aHERuntimeContextB.t0(map);
            map.put("i", s4.d.G(i10));
            map.put("dataSource", s4.d.B(this.dataSource));
            if (getIfValue(aHEWidgetNode, aHERuntimeContextB)) {
                AHEWidgetNode aHEWidgetNodeDeepCopyChildNode = ((AHETemplateWidgetNode) aHEWidgetNode).deepCopyChildNode(aHERuntimeContextB);
                ((AHETemplateWidgetNode) aHEWidgetNodeDeepCopyChildNode).setSpan(falcoContainerSpanE);
                aHEWidgetNodeDeepCopyChildNode.setParentWidget(this);
                if (aHEWidgetNodeDeepCopyChildNode.getDataParsersExprNode() != null && (aHEWidgetNodeDeepCopyChildNode.parentWidget instanceof AHERecyclerLayout) && aHEWidgetNodeDeepCopyChildNode.getDataParsersExprNode().get(10297924263834610L) != null) {
                    try {
                        Object objB = aHEWidgetNodeDeepCopyChildNode.getDataParsersExprNode().get(10297924263834610L).b(null, aHEWidgetNodeDeepCopyChildNode.getAHERuntimeContext());
                        if (objB instanceof String) {
                            aHEWidgetNodeDeepCopyChildNode.onSetStringAttribute(10297924263834610L, String.valueOf(objB));
                        }
                        if (!TextUtils.isEmpty(aHEWidgetNodeDeepCopyChildNode.getUserId())) {
                            ((AHERecyclerLayout) aHEWidgetNodeDeepCopyChildNode.parentWidget).cellUserId2PositionMap.put(aHEWidgetNodeDeepCopyChildNode.getUserId(), Integer.valueOf(i10));
                        }
                    } catch (Exception unused) {
                    }
                }
                AHETemplateWidgetNode aHETemplateWidgetNode = (AHETemplateWidgetNode) aHEWidgetNodeDeepCopyChildNode;
                aHETemplateWidgetNode.dataIndex = i10;
                parseTemplateWidgetNode(aHETemplateWidgetNode);
                return aHETemplateWidgetNode;
            }
        }
        return null;
    }

    public abstract boolean deleteItem(int i10, @Nullable Object... objArr);

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public JSONArray exportMethods() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "998112164")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("998112164", new Object[]{this});
        }
        if (this.exportMethods == null) {
            this.exportMethods = new JSONArray() { // from class: com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout.1
            };
            this.exportMethods.addAll(super.exportMethods());
        }
        return this.exportMethods;
    }

    public AHEWidgetNode generateItemWithData(@NonNull JSONObject jSONObject, List<AHEWidgetNode> list, int i10, FalcoSpan falcoSpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2053570788")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-2053570788", new Object[]{this, jSONObject, list, Integer.valueOf(i10), falcoSpan});
        }
        AHETemplateWidgetNode aHETemplateWidgetNodeDeepCopyChildForTemplate = null;
        for (int i11 = 0; i11 < list.size() && (aHETemplateWidgetNodeDeepCopyChildForTemplate = deepCopyChildForTemplate(list.get(i11), jSONObject, i10, falcoSpan)) == null; i11++) {
        }
        if (aHETemplateWidgetNodeDeepCopyChildForTemplate != null) {
            return aHETemplateWidgetNodeDeepCopyChildForTemplate;
        }
        AHERecyclerEmptyLayout aHERecyclerEmptyLayout = new AHERecyclerEmptyLayout();
        aHERecyclerEmptyLayout.setAHERuntimeContext(getAHERuntimeContext().b(this));
        aHERecyclerEmptyLayout.setVisibility(2);
        return aHERecyclerEmptyLayout;
    }

    public ArrayList<AHEWidgetNode> generateWidgetNodeByData(JSONArray jSONArray, List<AHEWidgetNode> list, int i10, int i11, FalcoSpan falcoSpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1588147203")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("1588147203", new Object[]{this, jSONArray, list, Integer.valueOf(i10), Integer.valueOf(i11), falcoSpan});
        }
        ArrayList<AHEWidgetNode> arrayList = new ArrayList<>();
        if (list != null && !list.isEmpty() && jSONArray != null && !jSONArray.isEmpty()) {
            while (i10 < i11) {
                Object obj = jSONArray.get(i10);
                AHEWidgetNode aHERecyclerEmptyLayout = null;
                for (int i12 = 0; i12 < list.size() && (aHERecyclerEmptyLayout = deepCopyChildForTemplate(list.get(i12), obj, i10, falcoSpan)) == null; i12++) {
                }
                if (aHERecyclerEmptyLayout == null) {
                    aHERecyclerEmptyLayout = new AHERecyclerEmptyLayout();
                    aHERecyclerEmptyLayout.setAHERuntimeContext(getAHERuntimeContext().b(aHERecyclerEmptyLayout));
                    aHERecyclerEmptyLayout.setVisibility(2);
                }
                arrayList.add(aHERecyclerEmptyLayout);
                i10++;
            }
        }
        return arrayList;
    }

    public JSONArray getDataSource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-579136671") ? (JSONArray) iSurgeon.surgeon$dispatch("-579136671", new Object[]{this}) : this.dataSource;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public String getDefaultValueForStringAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-988080311")) {
            return (String) iSurgeon.surgeon$dispatch("-988080311", new Object[]{this, Long.valueOf(j10)});
        }
        return j10 == -7199229155167727177L ? Constants.ViewPager.SCROLL_DIRECTION_VERTICAL : super.getDefaultValueForStringAttr(j10);
    }

    public boolean getIfValue(@NonNull AHEWidgetNode aHEWidgetNode, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2049665678")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2049665678", new Object[]{this, aHEWidgetNode, aHERuntimeContext})).booleanValue();
        }
        if (aHEWidgetNode.getDataParsersExprNode() == null || aHEWidgetNode.getDataParsersExprNode().get(AHETemplateWidgetNode.AHETEMPLATE_IF) == null) {
            return true;
        }
        Object objB = null;
        try {
            objB = aHEWidgetNode.getDataParsersExprNode().get(AHETemplateWidgetNode.AHETEMPLATE_IF).b(null, aHERuntimeContext);
        } catch (Exception unused) {
        }
        if (objB instanceof String) {
            return "true".equalsIgnoreCase((String) objB);
        }
        if (objB instanceof Boolean) {
            return ((Boolean) objB).booleanValue();
        }
        return false;
    }

    public int getScrollPosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1781021791") ? ((Integer) iSurgeon.surgeon$dispatch("1781021791", new Object[]{this})).intValue() : this.scrollPosition;
    }

    public abstract boolean insertItem(@NonNull AHEWidgetNode aHEWidgetNode, int i10);

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeforeBindChildData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "299231501")) {
            iSurgeon.surgeon$dispatch("299231501", new Object[]{this});
            return;
        }
        if (this.originWidgetNodes == null) {
            ArrayList<AHEWidgetNode> arrayList = new ArrayList<>();
            this.originWidgetNodes = arrayList;
            arrayList.addAll(getChildren());
        }
        if (this.dataSource == null) {
            b5.b.a(getUserId() + " datasource 是空重新构建一个");
            this.dataSource = new JSONArray();
        }
        Iterator<AHEWidgetNode> it = this.originWidgetNodes.iterator();
        while (it.hasNext()) {
            bindContext(it.next());
        }
        JSONArray jSONArray = this.dataSource;
        this.itemWidgetNodes = generateWidgetNodeByData(jSONArray, this.originWidgetNodes, 0, jSONArray.size(), null);
        removeAllChild();
        setDisableFlatten(true);
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2085878408")) {
            iSurgeon.surgeon$dispatch("-2085878408", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        if (aHEWidgetNode instanceof AHEAbsContainerBaseLayout) {
            super.onClone(aHEWidgetNode, z10);
            AHEAbsContainerBaseLayout aHEAbsContainerBaseLayout = (AHEAbsContainerBaseLayout) aHEWidgetNode;
            this.dataSource = aHEAbsContainerBaseLayout.dataSource;
            this.orientation = aHEAbsContainerBaseLayout.orientation;
            this.itemWidgetNodes = aHEAbsContainerBaseLayout.itemWidgetNodes;
            this.appearWidgets = aHEAbsContainerBaseLayout.appearWidgets;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean onEvent(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1861621754") ? ((Boolean) iSurgeon.surgeon$dispatch("1861621754", new Object[]{this, cVar})).booleanValue() : super.onEvent(cVar);
    }

    public void onLoadMore() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-920105544")) {
            iSurgeon.surgeon$dispatch("-920105544", new Object[]{this});
            return;
        }
        b5.a.i(TAG, "收到loadMore1");
        updateLoadMoreStatus(2);
        postOnLoadMoreEvent();
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "51192377")) {
            iSurgeon.surgeon$dispatch("51192377", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            removeAllChild();
            super.onMeasure(i10, i11);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1730981799")) {
            iSurgeon.surgeon$dispatch("1730981799", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
        } else {
            if (j10 != AHEABSCONTAINERBASELAYOUT_POSTEVENTSAMPLING) {
                super.onSetIntAttribute(j10, i10);
                return;
            }
            if (i10 <= 0) {
                i10 = 1;
            }
            this.postEventSampling = i10;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetListAttribute(long j10, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1692076107")) {
            iSurgeon.surgeon$dispatch("-1692076107", new Object[]{this, Long.valueOf(j10), jSONArray});
        } else if (j10 != -5948810534719014123L) {
            super.onSetListAttribute(j10, jSONArray);
        } else {
            this.dataSource = jSONArray;
            this.propertyInitFlag |= 2;
        }
    }

    public final boolean postEventWithSampling(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2012875410")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2012875410", new Object[]{this, cVar})).booleanValue();
        }
        int i10 = this.samplingCount;
        if (i10 % this.postEventSampling != 0) {
            this.samplingCount = i10 + 1;
            return false;
        }
        this.samplingCount = 1;
        return !this.isFlatten ? onEvent(cVar) : getReferenceNode().onEvent(cVar);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public AHEWidgetNode queryWTByAutoId(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-463444233")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-463444233", new Object[]{this, Integer.valueOf(i10)});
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
        if (InstrumentAPI.support(iSurgeon, "550144838")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("550144838", new Object[]{this, str});
        }
        AHEWidgetNode aHEWidgetNodeQueryWTByUserId = super.queryWTByUserId(str);
        if (aHEWidgetNodeQueryWTByUserId == null) {
            ArrayList<AHEWidgetNode> arrayList = this.itemWidgetNodes;
            if (arrayList == null) {
                return null;
            }
            Iterator<AHEWidgetNode> it = arrayList.iterator();
            while (it.hasNext()) {
                AHEWidgetNode aHEWidgetNodeQueryWTByUserId2 = it.next().queryWTByUserId(str);
                if (aHEWidgetNodeQueryWTByUserId2 != null) {
                    return aHEWidgetNodeQueryWTByUserId2;
                }
            }
        }
        return aHEWidgetNodeQueryWTByUserId;
    }

    public abstract boolean refreshAllItems();

    public boolean removeAppearWidget(AHEWidgetNode aHEWidgetNode) {
        Iterator<WeakReference<AHEWidgetNode>> it;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "700581349")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("700581349", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if (aHEWidgetNode != null) {
            try {
                List<WeakReference<AHEWidgetNode>> list = this.appearWidgets;
                if (list == null || (it = list.iterator()) == null) {
                    return false;
                }
                while (it.hasNext()) {
                    WeakReference<AHEWidgetNode> next = it.next();
                    if (next == null || next.get() == null) {
                        it.remove();
                    } else if (next.get() == aHEWidgetNode) {
                        it.remove();
                        return true;
                    }
                }
                return false;
            } catch (Exception e10) {
                n4.a.b(e10);
            }
        }
        return false;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void sendBroadcastEvent(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-238866998")) {
            iSurgeon.surgeon$dispatch("-238866998", new Object[]{this, cVar});
            return;
        }
        if (cVar == null) {
            return;
        }
        if (5288671110273408574L == cVar.b()) {
            postEvent(cVar);
            broadcastChildrenEvent(new p4.q(AHEScrollLayoutBase.AHE_SCROLL_LAYOUT_BASE_ON_PAGE_APPEAR));
        } else if (5388973340095122049L == cVar.b()) {
            postEvent(cVar);
            broadcastChildrenEvent(new p4.q(AHEScrollLayoutBase.AHE_SCROLL_LAYOUT_BASE_ON_PAGE_DISAPPEAR));
        } else {
            postEvent(cVar);
            broadcastChildrenEvent(cVar);
        }
    }

    public void setScrollPosition(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1913341475")) {
            iSurgeon.surgeon$dispatch("1913341475", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.scrollPosition = i10;
        }
    }

    public void trackError(int i10, String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-114874036")) {
            iSurgeon.surgeon$dispatch("-114874036", new Object[]{this, Integer.valueOf(i10), str, str2, str3});
        } else {
            AHEAppMonitor.k(getAHERuntimeContext().m(), getAHERuntimeContext().k(), "AHE_RECYCLER", "AHE_RECYCLER_ERROR", i10, str);
        }
    }

    public abstract boolean updateItem(int i10, @Nullable org.json.JSONObject jSONObject);

    public boolean updateLoadMoreStatus(int i10) {
        RecyclerView recyclerViewF;
        com.ahe.android.hybridengine.widget.recycler.h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1434615669")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1434615669", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        WaterfallLayout waterfallLayout = this.waterfallLayout;
        if (waterfallLayout == null || (recyclerViewF = waterfallLayout.f()) == null || (hVar = (com.ahe.android.hybridengine.widget.recycler.h) recyclerViewF.getAdapter()) == null) {
            return false;
        }
        hVar.K(i10);
        b5.a.i(TAG, "更新状态" + i10);
        return true;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void updateRefreshType(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1296046135")) {
            iSurgeon.surgeon$dispatch("1296046135", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        AHERuntimeContext aHERuntimeContext = this.AHERuntimeContext;
        if (aHERuntimeContext != null) {
            aHERuntimeContext.B0(i10);
        }
        ArrayList<AHEWidgetNode> arrayList = this.itemWidgetNodes;
        if (arrayList != null) {
            Iterator<AHEWidgetNode> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().updateRefreshType(i10);
            }
        }
    }
}
