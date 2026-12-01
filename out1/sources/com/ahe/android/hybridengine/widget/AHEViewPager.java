package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.view.AHENativeViewPagerView;
import com.ahe.android.hybridengine.widget.recycler.WaterfallLayout;
import com.ahe.android.hybridengine.widget.recycler.nested.AHENestedScrollerView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEViewPager extends AHEAbsContainerBaseLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEVIEWPAGER_DATASOURCE = -5948810534719014123L;
    public static final long AHEVIEWPAGER_ENABLELAZYLOAD = 4265396554456303765L;
    public static final int AHEVIEWPAGER_ENABLELAZYLOAD_TRUE = 1;
    public static final long AHEVIEWPAGER_ONCREATE = 5288680013941347641L;
    public static final long AHEVIEWPAGER_ONTABCHANGED = -7836695228328867158L;
    public static final long AHEVIEWPAGER_SCROLLENABLED = -8352681166307095225L;
    public static final int AHEVIEWPAGER_SCROLLENABLED_TRUE = 1;
    public static final long AHEVIEWPAGER_SELECTED = 6456471229575806289L;
    public static final long AHEVIEWPAGER_VIEWPAGER = -4553855868367056749L;
    private AHETabHeaderLayoutWidgetNode AHETabHeaderLayoutWidgetNode;
    private int currentSelect;
    private int currentState;
    private JSONArray dataSource;
    private JSONArray exportMethods;
    private int selected;
    private WeakReference<ViewPager> viewPagerRef;
    private int scrollEnabled = 1;
    private boolean enableLazyLoad = false;
    private int preSelect = -1;
    private int samplingRate = 3;
    private int samplingCount = 0;
    private SparseBooleanArray hasSelectedMap = new SparseBooleanArray();

    @WidgetNode(id = AHEViewPager.AHEVIEWPAGER_VIEWPAGER)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-630907673") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-630907673", new Object[]{this, obj}) : new AHEViewPager();
        }
    }

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ JSONArray f5656a;

        public a(JSONArray jSONArray) {
            this.f5656a = jSONArray;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean booleanValue = true;
            JSONArray jSONArray = this.f5656a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1709040322")) {
                iSurgeon.surgeon$dispatch("-1709040322", new Object[]{this});
                return;
            }
            int intValue = -1;
            try {
                intValue = jSONArray.getIntValue(0);
                if (jSONArray.size() > 1) {
                    booleanValue = jSONArray.getBooleanValue(1);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            if (intValue >= 0) {
                AHEViewPager aHEViewPager = AHEViewPager.this;
                if (aHEViewPager.viewPagerRef == null || aHEViewPager.viewPagerRef.get() == null) {
                    return;
                }
                ((ViewPager) aHEViewPager.viewPagerRef.get()).setCurrentItem(intValue, booleanValue);
            }
        }
    }

    public class b implements ViewPager.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f5658a;

        public b(int i10) {
            this.f5658a = i10;
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2010896340")) {
                iSurgeon.surgeon$dispatch("-2010896340", new Object[]{this});
                return;
            }
            AHEViewPager aHEViewPager = AHEViewPager.this;
            JSONObject jSONObject = (aHEViewPager.dataSource == null || aHEViewPager.currentSelect >= aHEViewPager.dataSource.size()) ? null : aHEViewPager.dataSource.getJSONObject(aHEViewPager.currentSelect);
            boolean z10 = aHEViewPager.hasSelectedMap.get(aHEViewPager.currentSelect);
            if (!z10) {
                aHEViewPager.hasSelectedMap.put(aHEViewPager.currentSelect, true);
            }
            aHEViewPager.postEvent(new r4.c(AHEViewPager.AHEVIEWPAGER_ONTABCHANGED, aHEViewPager.currentSelect, aHEViewPager.preSelect, jSONObject, !z10, false));
            aHEViewPager.preSelect = aHEViewPager.currentSelect;
            aHEViewPager.samplingCount = 0;
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrollStateChanged(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1516204383")) {
                iSurgeon.surgeon$dispatch("-1516204383", new Object[]{this, Integer.valueOf(i10)});
                return;
            }
            AHEViewPager aHEViewPager = AHEViewPager.this;
            if (i10 == 0 && aHEViewPager.currentSelect != aHEViewPager.preSelect) {
                a();
            }
            aHEViewPager.currentState = i10;
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i10, float f10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1740878784")) {
                iSurgeon.surgeon$dispatch("-1740878784", new Object[]{this, Integer.valueOf(i10), Float.valueOf(f10), Integer.valueOf(i11)});
                return;
            }
            if (f10 > 0.0f) {
                AHEViewPager aHEViewPager = AHEViewPager.this;
                if (AHEViewPager.access$108(aHEViewPager) % aHEViewPager.samplingRate == 0) {
                    float f11 = (f10 + i10) / this.f5658a;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-412573451")) {
                        iSurgeon2.surgeon$dispatch("-412573451", new Object[]{this, Float.valueOf(f11)});
                        return;
                    }
                    p4.c cVar = new p4.c(5288751146867425108L);
                    HashMap map = new HashMap();
                    map.put("percent", s4.d.E(f11));
                    cVar.d(map);
                    aHEViewPager.postEvent(cVar);
                }
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i10) {
            AHERecyclerLayout aHERecyclerLayout;
            WaterfallLayout waterfallLayout;
            RecyclerView recyclerViewF;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2116227884")) {
                iSurgeon.surgeon$dispatch("2116227884", new Object[]{this, Integer.valueOf(i10)});
                return;
            }
            AHEViewPager aHEViewPager = AHEViewPager.this;
            if (i10 >= aHEViewPager.itemWidgetNodes.size()) {
                return;
            }
            aHEViewPager.processExpos(aHEViewPager.currentSelect, i10);
            aHEViewPager.currentSelect = i10;
            if (aHEViewPager.currentSelect != aHEViewPager.preSelect) {
                a();
            } else if (aHEViewPager.currentState == 0 && aHEViewPager.currentSelect != aHEViewPager.preSelect) {
                a();
            }
            AHENestedScrollerView aHENestedScrollerView = aHEViewPager.AHERuntimeContext.T().getAHENestedScrollerView();
            if (aHENestedScrollerView == null || (aHERecyclerLayout = (AHERecyclerLayout) aHEViewPager.itemWidgetNodes.get(i10)) == null || (waterfallLayout = aHERecyclerLayout.getWaterfallLayout()) == null || (recyclerViewF = waterfallLayout.f()) == null) {
                return;
            }
            aHENestedScrollerView.setCurrentChild(recyclerViewF);
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AHEViewPager aHEViewPager = AHEViewPager.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1028981952")) {
                iSurgeon.surgeon$dispatch("-1028981952", new Object[]{this});
                return;
            }
            try {
                AHEWidgetNode aHEWidgetNode = aHEViewPager.getItemWidgetNodes().get(aHEViewPager.currentSelect);
                if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHERecyclerLayout)) {
                    return;
                }
                RecyclerView recyclerView = ((AHERecyclerLayout) aHEWidgetNode).getRecyclerView();
                AHENestedScrollerView aHENestedScrollerView = aHEViewPager.getAHERuntimeContext().T().getAHENestedScrollerView();
                if (aHENestedScrollerView == null || aHENestedScrollerView.getmChildList() == recyclerView) {
                    return;
                }
                aHENestedScrollerView.setCurrentChild(recyclerView);
            } catch (Throwable th2) {
                n4.a.b(th2);
            }
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHERecyclerLayout f5661a;

        public d(AHERecyclerLayout aHERecyclerLayout) {
            this.f5661a = aHERecyclerLayout;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1458530881")) {
                iSurgeon.surgeon$dispatch("1458530881", new Object[]{this});
                return;
            }
            AHERecyclerLayout aHERecyclerLayout = this.f5661a;
            if (aHERecyclerLayout == null) {
                return;
            }
            aHERecyclerLayout.resumeStayTime();
        }
    }

    public static /* synthetic */ int access$108(AHEViewPager aHEViewPager) {
        int i10 = aHEViewPager.samplingCount;
        aHEViewPager.samplingCount = i10 + 1;
        return i10;
    }

    private p6.b createAdapter(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "727604779")) {
            return (p6.b) iSurgeon.surgeon$dispatch("727604779", new Object[]{this, context});
        }
        if (!this.enableLazyLoad) {
            return new p6.b(this, this.itemWidgetNodes, context);
        }
        p6.a aVar = new p6.a(this, this.itemWidgetNodes, context);
        aVar.f15281f = new SparseArray<>();
        return aVar;
    }

    private void prepareViewPager(ViewPager viewPager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "230757728")) {
            iSurgeon.surgeon$dispatch("230757728", new Object[]{this, viewPager});
        } else {
            viewPager.setOffscreenPageLimit(99);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processExpos(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1246522948")) {
            iSurgeon.surgeon$dispatch("-1246522948", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        ArrayList<AHEWidgetNode> arrayList = this.itemWidgetNodes;
        if (arrayList == null) {
            return;
        }
        AHEWidgetNode aHEWidgetNode = arrayList.get(i10);
        if (aHEWidgetNode instanceof AHERecyclerLayout) {
            ((AHERecyclerLayout) aHEWidgetNode).triggerStayTime();
        }
        AHEWidgetNode aHEWidgetNode2 = this.itemWidgetNodes.get(i11);
        if (aHEWidgetNode2 instanceof AHERecyclerLayout) {
            ((AHERecyclerLayout) aHEWidgetNode2).triggerExposure();
            s5.c.l(300L, new d((AHERecyclerLayout) aHEWidgetNode2));
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout
    public boolean appendItem(@NonNull AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-895929671")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-895929671", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        return false;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1783355472") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1783355472", new Object[]{this, obj}) : new AHEViewPager();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout
    public boolean deleteItem(int i10, @Nullable Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1131954526")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1131954526", new Object[]{this, Integer.valueOf(i10), objArr})).booleanValue();
        }
        return false;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public JSONArray exportMethods() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "984626112")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("984626112", new Object[]{this});
        }
        if (this.exportMethods == null) {
            this.exportMethods = new JSONArray() { // from class: com.ahe.android.hybridengine.widget.AHEViewPager.5
                {
                    add("changeTo");
                }
            };
            this.exportMethods.addAll(super.exportMethods());
        }
        return this.exportMethods;
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout
    public ArrayList<AHEWidgetNode> generateWidgetNodeByData(int i10, JSONArray jSONArray, List<AHEWidgetNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-610593724")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("-610593724", new Object[]{this, Integer.valueOf(i10), jSONArray, list});
        }
        Iterator<AHEWidgetNode> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() instanceof AHETemplateWidgetNode) {
                ArrayList<AHEWidgetNode> arrayList = new ArrayList<>();
                if (!list.isEmpty() && jSONArray != null && !jSONArray.isEmpty()) {
                    for (int i11 = 0; i11 < jSONArray.size(); i11++) {
                        Object obj = jSONArray.get(i11);
                        AHEWidgetNode aHEWidgetNode = null;
                        for (int i12 = 0; i12 < list.size() && (aHEWidgetNode = deepCopyChildForTemplate(list.get(i12), obj, i11, null)) == null; i12++) {
                        }
                        if (aHEWidgetNode == null) {
                            aHEWidgetNode = new AHEWidgetNode();
                            aHEWidgetNode.setAHERuntimeContext(getAHERuntimeContext().b(this));
                            aHEWidgetNode.setVisibility(2);
                        }
                        arrayList.add(aHEWidgetNode);
                    }
                }
                return arrayList;
            }
        }
        ArrayList<AHEWidgetNode> arrayList2 = new ArrayList<>();
        for (int i13 = 0; i13 < jSONArray.size(); i13++) {
            Object obj2 = jSONArray.get(i13);
            for (AHEWidgetNode aHEWidgetNode2 : list) {
                AHERuntimeContext aHERuntimeContextB = aHEWidgetNode2.getAHERuntimeContext().b(aHEWidgetNode2);
                aHERuntimeContextB.C0(obj2);
                aHERuntimeContextB.D0(i13);
                HashMap map = new HashMap();
                aHERuntimeContextB.t0(map);
                map.put("i", s4.d.G(i13));
                map.put("dataSource", s4.d.B(this.dataSource));
                AHEWidgetNode aHEWidgetNodeC = com.ahe.android.hybridengine.widget.b.c(aHEWidgetNode2, aHERuntimeContextB);
                aHEWidgetNodeC.setParentWidget(this);
                arrayList2.add(aHEWidgetNodeC);
            }
        }
        return arrayList2;
    }

    public List<AHEWidgetNode> getItemWidgetNodes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1433499805") ? (List) iSurgeon.surgeon$dispatch("1433499805", new Object[]{this}) : this.itemWidgetNodes;
    }

    public ViewPager getViewPager() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2113015635")) {
            return (ViewPager) iSurgeon.surgeon$dispatch("-2113015635", new Object[]{this});
        }
        WeakReference<ViewPager> weakReference = this.viewPagerRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout
    public boolean insertItem(@NonNull AHEWidgetNode aHEWidgetNode, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "512300019")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("512300019", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10)})).booleanValue();
        }
        return false;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public JSONObject invokeRefMethod(String str, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "465121778")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("465121778", new Object[]{this, str, jSONArray});
        }
        str.getClass();
        if (!str.equals("changeTo")) {
            return super.invokeRefMethod(str, jSONArray);
        }
        if (jSONArray != null && !jSONArray.isEmpty()) {
            s5.c.m(new a(jSONArray));
        }
        return null;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeforeBindChildData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-536764303")) {
            iSurgeon.surgeon$dispatch("-536764303", new Object[]{this});
            return;
        }
        b5.a.f("shandian", "VP onBeforeBindChildData");
        if (this.originWidgetNodes == null) {
            ArrayList<AHEWidgetNode> arrayList = new ArrayList<>();
            this.originWidgetNodes = arrayList;
            arrayList.addAll(getChildren());
        }
        if (this.dataSource == null) {
            this.dataSource = new JSONArray();
        }
        Iterator<AHEWidgetNode> it = this.originWidgetNodes.iterator();
        while (it.hasNext()) {
            bindContext(it.next());
        }
        this.itemWidgetNodes = generateWidgetNodeByData(0, this.dataSource, this.originWidgetNodes);
        removeAllChild();
        Iterator<AHEWidgetNode> it2 = this.itemWidgetNodes.iterator();
        while (it2.hasNext()) {
            addChild(it2.next(), false);
        }
        setDisableFlatten(true);
        ArrayList<AHEWidgetNode> arrayList2 = this.itemWidgetNodes;
        if (arrayList2 == null || arrayList2.size() == 0) {
            trackError(231001, "生成的子节点为空，或者数量为 0");
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1900604964")) {
            iSurgeon.surgeon$dispatch("-1900604964", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEViewPager)) {
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        AHEViewPager aHEViewPager = (AHEViewPager) aHEWidgetNode;
        this.dataSource = aHEViewPager.dataSource;
        this.selected = aHEViewPager.selected;
        this.hasSelectedMap = aHEViewPager.hasSelectedMap;
        this.AHETabHeaderLayoutWidgetNode = aHEViewPager.AHETabHeaderLayoutWidgetNode;
        this.exportMethods = aHEViewPager.exportMethods;
        this.viewPagerRef = aHEViewPager.viewPagerRef;
        this.currentSelect = aHEViewPager.currentSelect;
        this.preSelect = aHEViewPager.preSelect;
        this.currentState = aHEViewPager.currentState;
        this.samplingRate = aHEViewPager.samplingRate;
        this.samplingCount = aHEViewPager.samplingCount;
        this.scrollEnabled = aHEViewPager.scrollEnabled;
        this.enableLazyLoad = aHEViewPager.enableLazyLoad;
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1097980644")) {
            return (View) iSurgeon.surgeon$dispatch("-1097980644", new Object[]{this, context});
        }
        postEvent(new p4.c(5288680013941347641L));
        AHENativeViewPagerView aHENativeViewPagerView = new AHENativeViewPagerView(context);
        prepareViewPager(aHENativeViewPagerView);
        this.viewPagerRef = new WeakReference<>(aHENativeViewPagerView);
        if (getAHERuntimeContext().T().getAHENestedScrollerView() != null) {
            getAHERuntimeContext().T().getAHENestedScrollerView().clearChildList();
        }
        return aHENativeViewPagerView;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "993003165")) {
            iSurgeon.surgeon$dispatch("993003165", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else if (AHEWidgetNode.AHEMeasureSpec.a(i11) != 1073741824) {
            super.onMeasure(i10, AHEWidgetNode.AHEMeasureSpec.c(getAHERuntimeContext().Q().getMeasuredHeight(), 1073741824));
        } else {
            super.onMeasure(i10, i11);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1989933986")) {
            iSurgeon.surgeon$dispatch("-1989933986", new Object[]{this, context, view});
            return;
        }
        if (view instanceof ViewPager) {
            ViewPager viewPager = (ViewPager) view;
            if (viewPager instanceof AHENativeViewPagerView) {
                ((AHENativeViewPagerView) viewPager).setScrollable(this.scrollEnabled == 1);
            }
            this.viewPagerRef = new WeakReference<>(viewPager);
            androidx.viewpager.widget.a adapter = viewPager.getAdapter();
            if (adapter == null || adapter.getCount() != this.itemWidgetNodes.size()) {
                viewPager.setAdapter(createAdapter(context));
            } else if (adapter instanceof p6.b) {
                p6.b bVar = (p6.b) adapter;
                bVar.g(this.itemWidgetNodes);
                adapter.notifyDataSetChanged();
                bVar.f(this);
            }
            if (this.currentSelect == 0) {
                this.hasSelectedMap.put(0, true);
            }
            this.preSelect = this.currentSelect;
            ArrayList<AHEWidgetNode> arrayList = this.itemWidgetNodes;
            int size = arrayList != null ? arrayList.size() : 0;
            viewPager.clearOnPageChangeListeners();
            viewPager.addOnPageChangeListener(new b(size - 1));
            AHETabHeaderLayoutWidgetNode aHETabHeaderLayoutWidgetNode = this.AHETabHeaderLayoutWidgetNode;
            if (aHETabHeaderLayoutWidgetNode != null) {
                aHETabHeaderLayoutWidgetNode.bindViewPager(this);
            }
            s5.c.l(100L, new c());
            viewPager.setCurrentItem(this.currentSelect, false);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "988213259")) {
            iSurgeon.surgeon$dispatch("988213259", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == 6456471229575806289L) {
            this.selected = i10;
            this.currentSelect = i10;
        } else if (j10 == -8352681166307095225L) {
            this.scrollEnabled = i10;
        } else if (j10 == AHEVIEWPAGER_ENABLELAZYLOAD) {
            this.enableLazyLoad = i10 == 1;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetListAttribute(long j10, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "505718809")) {
            iSurgeon.surgeon$dispatch("505718809", new Object[]{this, Long.valueOf(j10), jSONArray});
        } else if (j10 != -5948810534719014123L) {
            super.onSetListAttribute(j10, jSONArray);
        } else {
            this.dataSource = jSONArray;
            this.propertyInitFlag |= 2;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout
    public boolean refreshAllItems() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1914425786")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1914425786", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public void resetHasSelectedMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "235251430")) {
            iSurgeon.surgeon$dispatch("235251430", new Object[]{this});
            return;
        }
        SparseBooleanArray sparseBooleanArray = this.hasSelectedMap;
        if (sparseBooleanArray == null) {
            return;
        }
        sparseBooleanArray.clear();
        this.hasSelectedMap.put(this.currentSelect, true);
    }

    public void setCurrentItem(int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-440107147")) {
            iSurgeon.surgeon$dispatch("-440107147", new Object[]{this, Integer.valueOf(i10), Boolean.valueOf(z10)});
            return;
        }
        View viewK = getAHERuntimeContext().K();
        if (viewK instanceof ViewPager) {
            ((ViewPager) viewK).setCurrentItem(i10, z10);
        }
    }

    public void setScrollable(boolean z10) {
        WeakReference<View> wRView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "333329569")) {
            iSurgeon.surgeon$dispatch("333329569", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        KeyEvent.Callback viewPager = getViewPager();
        if (viewPager == null && (wRView = getWRView()) != null) {
            viewPager = (View) wRView.get();
        }
        if (viewPager instanceof AHENativeViewPagerView) {
            ((AHENativeViewPagerView) viewPager).setScrollable(z10);
        }
    }

    public void setTabLayoutWidget(AHETabHeaderLayoutWidgetNode aHETabHeaderLayoutWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1041173647")) {
            iSurgeon.surgeon$dispatch("1041173647", new Object[]{this, aHETabHeaderLayoutWidgetNode});
        } else {
            this.AHETabHeaderLayoutWidgetNode = aHETabHeaderLayoutWidgetNode;
        }
    }

    public void trackError(int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "845530012")) {
            iSurgeon.surgeon$dispatch("845530012", new Object[]{this, Integer.valueOf(i10), str});
        } else {
            trackError(i10, str, "AHE_VIEWPAGER", "AHE_VIEWPAGER_ERROR");
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout
    public boolean updateItem(int i10, @Nullable org.json.JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1654720401")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1654720401", new Object[]{this, Integer.valueOf(i10), jSONObject})).booleanValue();
        }
        return false;
    }
}
