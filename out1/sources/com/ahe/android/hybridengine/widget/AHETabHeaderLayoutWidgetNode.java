package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.expression.parser.AHEListDataDataParser;
import com.ahe.android.hybridengine.k0;
import com.ahe.android.hybridengine.widget.viewpager.tab.AHETabItemWidgetNode;
import com.ahe.android.hybridengine.widget.viewpager.tab.view.AHETabItem;
import com.ahe.android.hybridengine.widget.viewpager.tab.view.AHETabLayout;
import com.ahe.android.hybridengine.widget.viewpager.tab.view.TabLayout;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHETabHeaderLayoutWidgetNode extends AHELinearLayoutWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHETABHEADERLAYOUT_DATASOURCE = -5948810534719014123L;
    public static final long AHETABHEADERLAYOUT_ENABLESCROLL = -8426770838617723422L;
    public static final long AHETABHEADERLAYOUT_INDICATORBOTTOMGAP = 1170909693104794716L;
    public static final long AHETABHEADERLAYOUT_INDICATORCOLOR = -5151416374116397110L;
    public static final long AHETABHEADERLAYOUT_INDICATORCOLORMAP = -9087820153495724821L;
    public static final long AHETABHEADERLAYOUT_INDICATORHEIGHT = -3761529437537503451L;
    public static final long AHETABHEADERLAYOUT_INDICATORIMAGEURL = 5400402516109499876L;
    public static final long AHETABHEADERLAYOUT_INDICATORRADIUS = -3394712782565958860L;
    public static final long AHETABHEADERLAYOUT_INDICATORWIDTH = -5149988469975039285L;
    public static final long AHETABHEADERLAYOUT_INDICATORZINDEX = -3104225124614969570L;
    public static final long AHETABHEADERLAYOUT_ITEMWIDTH = -5480582194049152328L;
    public static final long AHETABHEADERLAYOUT_ONCHANGE = 5288679823228297259L;
    public static final long AHETABHEADERLAYOUT_ONTABCLICK = 5327268914103406564L;
    public static final long AHETABHEADERLAYOUT_RELATEDCOMPONENTID = -4472384284971071661L;
    public static final long AHETABHEADERLAYOUT_SELECTEDINDEX = 4437946449641611086L;
    public static final long AHETABHEADERLAYOUT_SHOWINDICATOR = -3765027987112450965L;
    public static final int AHETABHEADERLAYOUT_SHOWINDICATOR_FALSE = 1;
    public static final int AHETABHEADERLAYOUT_SHOWINDICATOR_TRUE = 0;
    public static final long AHETABHEADERLAYOUT_TABHEADERLAYOUT = 5297988424120091629L;
    private static final String TAG = "AHETabHeaderLayoutWidgetNode";
    private List<View> AHESelectedView;
    private AHEViewPager AHEViewPager;
    private int currentIndex;
    private int indicatorBottomGap;
    private int indicatorColor;
    private JSONObject indicatorColorMap;
    private JSONObject indicatorColorMapOrigin;
    private int indicatorHeight;
    private String indicatorImageUrl;
    private int indicatorRadius;
    private int indicatorWidth;
    private ArrayList<AHEWidgetNode> itemNodes;
    private int itemWidth;
    private TabLayout.c onTabClickListener;
    private TabLayout.d onTabSelectedListener;
    private String relatedComponentId;
    private int selectedIndex;
    private boolean showIndicator;
    private k0 simpleRenderPipeline;
    private List<AHETabItem> tabItemList;
    private List<View> unSelectedView;
    private boolean enableScroll = false;
    private int indicatorZIndex = 1;
    private Map<Integer, Boolean> hasSelectedMap = new HashMap();

    @WidgetNode(id = AHETabHeaderLayoutWidgetNode.AHETABHEADERLAYOUT_TABHEADERLAYOUT)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2044860827") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("2044860827", new Object[]{this, obj}) : new AHETabHeaderLayoutWidgetNode();
        }
    }

    public class a implements TabLayout.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHETabLayout f5631a;

        public a(AHETabLayout aHETabLayout) {
            this.f5631a = aHETabLayout;
        }

        @Override // com.ahe.android.hybridengine.widget.viewpager.tab.view.TabLayout.d
        public final void a(TabLayout.f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-145899458")) {
                iSurgeon.surgeon$dispatch("-145899458", new Object[]{this, fVar});
                return;
            }
            int iD = fVar.d();
            if (fVar.b() == null) {
                return;
            }
            AHETabHeaderLayoutWidgetNode aHETabHeaderLayoutWidgetNode = AHETabHeaderLayoutWidgetNode.this;
            if (aHETabHeaderLayoutWidgetNode.AHEViewPager != null) {
                aHETabHeaderLayoutWidgetNode.AHEViewPager.setCurrentItem(iD, false);
            }
        }

        @Override // com.ahe.android.hybridengine.widget.viewpager.tab.view.TabLayout.d
        public final void b(TabLayout.f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2054506863")) {
                iSurgeon.surgeon$dispatch("-2054506863", new Object[]{this, fVar});
                return;
            }
            AHETabHeaderLayoutWidgetNode aHETabHeaderLayoutWidgetNode = AHETabHeaderLayoutWidgetNode.this;
            int i10 = aHETabHeaderLayoutWidgetNode.currentIndex;
            int iD = fVar.d();
            if (fVar.b() == null) {
                return;
            }
            ((AHETabItem) fVar.b()).setSelected(true);
            aHETabHeaderLayoutWidgetNode.currentIndex = iD;
            if (aHETabHeaderLayoutWidgetNode.indicatorColorMap != null) {
                aHETabHeaderLayoutWidgetNode.renderIndicatorColor(this.f5631a);
            }
            JSONArray listData = aHETabHeaderLayoutWidgetNode.getListData();
            boolean zBooleanValue = aHETabHeaderLayoutWidgetNode.hasSelectedMap.containsKey(Integer.valueOf(iD)) ? ((Boolean) aHETabHeaderLayoutWidgetNode.hasSelectedMap.get(Integer.valueOf(iD))).booleanValue() : false;
            if (!zBooleanValue) {
                aHETabHeaderLayoutWidgetNode.hasSelectedMap.put(Integer.valueOf(iD), Boolean.valueOf(!zBooleanValue));
            }
            aHETabHeaderLayoutWidgetNode.postEvent(new r4.a(5288679823228297259L, iD, i10, (listData == null || listData.size() <= iD) ? null : listData.getJSONObject(iD), !zBooleanValue, fVar.g()));
        }

        @Override // com.ahe.android.hybridengine.widget.viewpager.tab.view.TabLayout.d
        public final void c(TabLayout.f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1845622632")) {
                iSurgeon.surgeon$dispatch("-1845622632", new Object[]{this, fVar});
            } else {
                if (fVar.b() == null) {
                    return;
                }
                ((AHETabItem) fVar.b()).setSelected(false);
            }
        }
    }

    public class b implements TabLayout.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // com.ahe.android.hybridengine.widget.viewpager.tab.view.TabLayout.c
        public final void a(TabLayout.f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2036721281")) {
                iSurgeon.surgeon$dispatch("-2036721281", new Object[]{this, fVar});
                return;
            }
            int iD = fVar.d();
            AHETabHeaderLayoutWidgetNode aHETabHeaderLayoutWidgetNode = AHETabHeaderLayoutWidgetNode.this;
            if (aHETabHeaderLayoutWidgetNode != null) {
                JSONArray listData = aHETabHeaderLayoutWidgetNode.getListData();
                aHETabHeaderLayoutWidgetNode.postEvent(new r4.b(AHETabHeaderLayoutWidgetNode.AHETABHEADERLAYOUT_ONTABCLICK, iD, -1, listData == null ? null : listData.getJSONObject(iD), false, true));
            }
        }
    }

    private AHETabItemWidgetNode getFirstSelectedTabItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-278523692")) {
            return (AHETabItemWidgetNode) iSurgeon.surgeon$dispatch("-278523692", new Object[]{this});
        }
        if (this.itemNodes == null) {
            return null;
        }
        for (int i10 = 0; i10 < this.itemNodes.size(); i10++) {
            AHETabItemWidgetNode aHETabItemWidgetNode = (AHETabItemWidgetNode) this.itemNodes.get(i10);
            if (aHETabItemWidgetNode.isSelected()) {
                return aHETabItemWidgetNode;
            }
        }
        return null;
    }

    private void parserIndicatorColorMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2076067481")) {
            iSurgeon.surgeon$dispatch("-2076067481", new Object[]{this});
            return;
        }
        if (this.indicatorColorMapOrigin == null || this.itemNodes == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Object> entry : this.indicatorColorMapOrigin.entrySet()) {
            try {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    for (int i10 = 0; i10 < this.itemNodes.size(); i10++) {
                        if (key.equals(this.itemNodes.get(i10).getUserId())) {
                            jSONObject.put(String.valueOf(i10 / 2), (Object) Integer.valueOf(Color.parseColor(String.valueOf(entry.getValue()))));
                            break;
                        }
                    }
                }
            } catch (Exception e10) {
                n4.a.b(e10);
            }
        }
        this.indicatorColorMap = jSONObject;
    }

    private void renderIndicator(AHETabLayout aHETabLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "870882499")) {
            iSurgeon.surgeon$dispatch("870882499", new Object[]{this, aHETabLayout});
            return;
        }
        parserIndicatorColorMap();
        if (!this.showIndicator) {
            renderIndicatorColor(aHETabLayout);
            aHETabLayout.setSelectedTabIndicatorHeight(this.indicatorHeight);
            return;
        }
        renderIndicatorColor(aHETabLayout);
        aHETabLayout.setSelectedTabIndicatorHeight(this.indicatorHeight);
        aHETabLayout.setSelectedTabIndicatorWidth(this.indicatorWidth);
        aHETabLayout.setSelectedTabIndicatorRadius(this.indicatorRadius);
        aHETabLayout.setSelectedTabIndicatorBottomGap(this.indicatorBottomGap);
        aHETabLayout.setSelectedTabIndicatorZIndex(this.indicatorZIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void renderIndicatorColor(AHETabLayout aHETabLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "216558730")) {
            iSurgeon.surgeon$dispatch("216558730", new Object[]{this, aHETabLayout});
            return;
        }
        if (!this.showIndicator) {
            aHETabLayout.setSelectedTabIndicatorColor(0);
            return;
        }
        if (this.indicatorColorMap == null) {
            aHETabLayout.setSelectedTabIndicatorColor(this.indicatorColor);
            return;
        }
        String strValueOf = String.valueOf(this.currentIndex);
        if (this.indicatorColorMap.containsKey(strValueOf)) {
            aHETabLayout.setSelectedTabIndicatorColor(this.indicatorColorMap.getInteger(strValueOf).intValue());
        } else {
            aHETabLayout.setSelectedTabIndicatorColor(this.indicatorColor);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007d  */
    private void renderTabItems(AHETabLayout aHETabLayout) {
        boolean z10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2052810527")) {
            iSurgeon.surgeon$dispatch("-2052810527", new Object[]{this, aHETabLayout});
            return;
        }
        b5.a.b(TAG, "重新调用 renderTabItems  ");
        this.AHESelectedView = new ArrayList();
        this.unSelectedView = new ArrayList();
        this.tabItemList = new ArrayList();
        if (aHETabLayout != null) {
            aHETabLayout.removeAllTabs();
        }
        int size = this.itemNodes.size();
        if (size <= 0) {
            return;
        }
        int measuredWidth = this.itemWidth;
        if (measuredWidth <= 0) {
            measuredWidth = getMeasuredWidth() / this.listData.size();
        }
        if (!isEnableScroll() || aHETabLayout == null) {
            z10 = false;
        } else {
            AHETabItemWidgetNode firstSelectedTabItem = getFirstSelectedTabItem();
            if (this.itemWidth > 0 || (firstSelectedTabItem != null && (firstSelectedTabItem.getLayoutWidth() == -2 || firstSelectedTabItem.getLayoutWidth() > 0))) {
                aHETabLayout.setTabMode(0);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        for (int i10 = 0; i10 < size; i10++) {
            AHETabItemWidgetNode aHETabItemWidgetNode = (AHETabItemWidgetNode) this.itemNodes.get(i10);
            int iC = AHEWidgetNode.AHEMeasureSpec.c(measuredWidth, z10 ? this.itemWidth > 0 ? 1073741824 : 0 : Integer.MIN_VALUE);
            int iC2 = AHEWidgetNode.AHEMeasureSpec.c(getMeasuredHeight(), Integer.MIN_VALUE);
            if (z10) {
                if (this.itemWidth > 0) {
                    aHETabItemWidgetNode.setLayoutWidth(-1);
                } else if (aHETabItemWidgetNode.getLayoutWidth() < 0) {
                    aHETabItemWidgetNode.setLayoutWidth(-2);
                }
            }
            View viewG = this.simpleRenderPipeline.g(aHETabItemWidgetNode, null, null, aHETabItemWidgetNode.getAHERuntimeContext(), iC, iC2, -1);
            if (z10 && this.itemWidth < 0) {
                ViewGroup.LayoutParams layoutParams = viewG.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = layoutParams != null ? new FrameLayout.LayoutParams(layoutParams.width, layoutParams.height) : new FrameLayout.LayoutParams(aHETabItemWidgetNode.getMeasuredWidth(), aHETabItemWidgetNode.getMeasuredHeight());
                layoutParams2.gravity = o6.e.a(AHEWidgetNode.getAbsoluteGravity(aHETabItemWidgetNode.getLayoutGravity(), aHETabItemWidgetNode.getDirection()));
                viewG.setLayoutParams(layoutParams2);
            }
            if (!aHETabItemWidgetNode.isSelected()) {
                this.unSelectedView.add(viewG);
            } else if (aHETabItemWidgetNode.isSelected()) {
                this.AHESelectedView.add(viewG);
            }
        }
        for (int i11 = 0; i11 < this.listData.size(); i11++) {
            AHETabItem aHETabItem = new AHETabItem(getAHERuntimeContext().q());
            if (i11 < this.AHESelectedView.size()) {
                aHETabItem.setSelectView(this.AHESelectedView.get(i11));
            }
            if (i11 < this.unSelectedView.size()) {
                aHETabItem.setUnSelectView(this.unSelectedView.get(i11));
            }
            if (i11 == this.currentIndex) {
                aHETabItem.setSelected(true);
            } else {
                aHETabItem.setSelected(false);
            }
            this.tabItemList.add(aHETabItem);
            aHETabLayout.addTab(aHETabLayout.newTab().l(aHETabItem));
        }
        TabLayout.f tabAt = aHETabLayout.getTabAt(this.currentIndex);
        if (tabAt != null) {
            tabAt.p(false);
        }
        aHETabLayout.selectTab(tabAt);
    }

    public void bindViewPager(AHEViewPager aHEViewPager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1078993787")) {
            iSurgeon.surgeon$dispatch("-1078993787", new Object[]{this, aHEViewPager});
            return;
        }
        AHETabLayout aHETabLayout = (AHETabLayout) getAHERuntimeContext().K();
        if (aHEViewPager != null) {
            aHETabLayout.setupWithViewPager((ViewPager) aHEViewPager.getAHERuntimeContext().K());
        }
        if (aHEViewPager == null || aHEViewPager.getItemWidgetNodes() == null) {
            return;
        }
        int size = aHEViewPager.getItemWidgetNodes().size();
        for (int i10 = 0; i10 < size; i10++) {
            TabLayout.f tabAt = aHETabLayout.getTabAt(i10);
            if (i10 == this.currentIndex) {
                if (i10 >= this.tabItemList.size()) {
                    break;
                }
                AHETabItem aHETabItem = this.tabItemList.get(i10);
                aHETabItem.setSelected(true);
                tabAt.l(aHETabItem);
                StringBuilder sbA = androidx.core.app.q.a(i10, "bindViewPager set ", " view ");
                sbA.append(tabAt.b());
                b5.a.b(TAG, sbA.toString());
            } else {
                if (i10 >= this.tabItemList.size()) {
                    break;
                }
                AHETabItem aHETabItem2 = this.tabItemList.get(i10);
                aHETabItem2.setSelected(false);
                tabAt.l(aHETabItem2);
                StringBuilder sbA2 = androidx.core.app.q.a(i10, "bindViewPager set ", " view ");
                sbA2.append(tabAt.b());
                b5.a.b(TAG, sbA2.toString());
            }
        }
        int i11 = this.currentIndex;
        if (i11 != 0) {
            this.AHEViewPager.setCurrentItem(i11, false);
        } else {
            this.hasSelectedMap.put(0, Boolean.TRUE);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-811939580") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-811939580", new Object[]{this, obj}) : new AHETabHeaderLayoutWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "286022500")) {
            return ((Integer) iSurgeon.surgeon$dispatch("286022500", new Object[]{this, Long.valueOf(j10)})).intValue();
        }
        if (j10 == AHETABHEADERLAYOUT_ENABLESCROLL) {
            return 0;
        }
        if (j10 == AHETABHEADERLAYOUT_INDICATORZINDEX) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j10);
    }

    public boolean isEnableScroll() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1026239492") ? ((Boolean) iSurgeon.surgeon$dispatch("1026239492", new Object[]{this})).booleanValue() : this.enableScroll;
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeforeBindChildData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1777910565")) {
            iSurgeon.surgeon$dispatch("1777910565", new Object[]{this});
            return;
        }
        if (getChildren() != null && this.originItems == null) {
            ArrayList arrayList = new ArrayList();
            this.originItems = arrayList;
            arrayList.addAll(getChildren());
        }
        if ((this.propertyInitFlag & 2) == 0) {
            return;
        }
        JSONArray jSONArray = this.listData;
        if (jSONArray == null || jSONArray.isEmpty() || getChildren() == null) {
            removeAllChild();
            return;
        }
        new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < this.originItems.size(); i10++) {
            arrayList2.add(this.originItems.get(i10).deepClone(getAHERuntimeContext()));
        }
        ArrayList<AHEWidgetNode> arrayListGenerateWidgetNodeByData = generateWidgetNodeByData(0, getListData(), arrayList2);
        this.itemNodes = new ArrayList<>();
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            this.itemNodes.add((AHEWidgetNode) arrayList2.get(i11));
        }
        for (int i12 = 0; i12 < arrayListGenerateWidgetNodeByData.size(); i12++) {
            this.itemNodes.add(arrayListGenerateWidgetNodeByData.get(i12));
        }
        removeAllChild();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBindEvent(Context context, View view, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1888216296")) {
            iSurgeon.surgeon$dispatch("1888216296", new Object[]{this, context, view, Long.valueOf(j10)});
        } else {
            super.onBindEvent(context, view, j10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559399824")) {
            iSurgeon.surgeon$dispatch("1559399824", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHETabHeaderLayoutWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        AHETabHeaderLayoutWidgetNode aHETabHeaderLayoutWidgetNode = (AHETabHeaderLayoutWidgetNode) aHEWidgetNode;
        this.indicatorBottomGap = aHETabHeaderLayoutWidgetNode.indicatorBottomGap;
        this.indicatorColor = aHETabHeaderLayoutWidgetNode.indicatorColor;
        this.indicatorHeight = aHETabHeaderLayoutWidgetNode.indicatorHeight;
        this.indicatorImageUrl = aHETabHeaderLayoutWidgetNode.indicatorImageUrl;
        this.indicatorRadius = aHETabHeaderLayoutWidgetNode.indicatorRadius;
        this.indicatorWidth = aHETabHeaderLayoutWidgetNode.indicatorWidth;
        this.indicatorZIndex = aHETabHeaderLayoutWidgetNode.indicatorZIndex;
        this.itemWidth = aHETabHeaderLayoutWidgetNode.itemWidth;
        this.relatedComponentId = aHETabHeaderLayoutWidgetNode.relatedComponentId;
        this.selectedIndex = aHETabHeaderLayoutWidgetNode.selectedIndex;
        this.showIndicator = aHETabHeaderLayoutWidgetNode.showIndicator;
        this.simpleRenderPipeline = aHETabHeaderLayoutWidgetNode.simpleRenderPipeline;
        this.AHESelectedView = aHETabHeaderLayoutWidgetNode.AHESelectedView;
        this.unSelectedView = aHETabHeaderLayoutWidgetNode.unSelectedView;
        this.tabItemList = aHETabHeaderLayoutWidgetNode.tabItemList;
        this.currentIndex = aHETabHeaderLayoutWidgetNode.currentIndex;
        this.hasSelectedMap = aHETabHeaderLayoutWidgetNode.hasSelectedMap;
        this.itemNodes = aHETabHeaderLayoutWidgetNode.itemNodes;
        this.onTabClickListener = aHETabHeaderLayoutWidgetNode.onTabClickListener;
        this.onTabSelectedListener = aHETabHeaderLayoutWidgetNode.onTabSelectedListener;
        this.AHEViewPager = aHETabHeaderLayoutWidgetNode.AHEViewPager;
        this.indicatorColorMap = aHETabHeaderLayoutWidgetNode.indicatorColorMap;
        this.indicatorColorMapOrigin = aHETabHeaderLayoutWidgetNode.indicatorColorMapOrigin;
        this.enableScroll = aHETabHeaderLayoutWidgetNode.enableScroll;
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "614701776") ? (View) iSurgeon.surgeon$dispatch("614701776", new Object[]{this, context}) : new AHETabLayout(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onEndParser() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "884315829")) {
            iSurgeon.surgeon$dispatch("884315829", new Object[]{this});
        } else {
            super.onEndParser();
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-592847805")) {
            iSurgeon.surgeon$dispatch("-592847805", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            super.onLayout(z10, i10, i11, i12, i13);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1594017199")) {
            iSurgeon.surgeon$dispatch("-1594017199", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        if (this.simpleRenderPipeline == null) {
            UUID uuidRandomUUID = UUID.randomUUID();
            com.ahe.android.hybridengine.g gVarV = getAHERuntimeContext().v();
            uuidRandomUUID.toString();
            this.simpleRenderPipeline = new k0(gVarV, false);
        }
        super.onMeasure(i10, i11);
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        AHEWidgetNode aHEWidgetNodeQ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-436386518")) {
            iSurgeon.surgeon$dispatch("-436386518", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if ((view instanceof AHETabLayout) && (aHEWidgetNodeQ = getAHERuntimeContext().Q()) != null) {
            AHETabLayout aHETabLayout = (AHETabLayout) view;
            aHETabLayout.clearOnTabClickListeners();
            aHETabLayout.clearOnTabSelectedListeners();
            renderTabItems(aHETabLayout);
            renderIndicator(aHETabLayout);
            a aVar = new a(aHETabLayout);
            this.onTabSelectedListener = aVar;
            aHETabLayout.addOnTabSelectedListener(aVar);
            TabLayout.c cVar = this.onTabClickListener;
            if (cVar != null) {
                aHETabLayout.removeOnTabClickListener(cVar);
            }
            b bVar = new b();
            this.onTabClickListener = bVar;
            aHETabLayout.addOnTabClickListener(bVar);
            AHEViewPager aHEViewPager = (AHEViewPager) aHEWidgetNodeQ.queryWidgetNodeByUserId(this.relatedComponentId);
            this.AHEViewPager = aHEViewPager;
            if (aHEViewPager != null) {
                aHEViewPager.setTabLayoutWidget(this);
                if (this.AHEViewPager.getAHERuntimeContext().K() != null) {
                    b5.a.b(TAG, "触发重新绑定");
                    bindViewPager(this.AHEViewPager);
                }
            }
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1710174143")) {
            iSurgeon.surgeon$dispatch("1710174143", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == AHETABHEADERLAYOUT_INDICATORBOTTOMGAP) {
            if (i10 <= 0) {
                this.indicatorBottomGap = 0;
                return;
            } else {
                this.indicatorBottomGap = i10;
                return;
            }
        }
        if (j10 == -5151416374116397110L) {
            this.indicatorColor = i10;
            return;
        }
        if (j10 == AHETABHEADERLAYOUT_INDICATORHEIGHT) {
            if (i10 <= 0) {
                this.indicatorHeight = 0;
                return;
            } else {
                this.indicatorHeight = i10;
                return;
            }
        }
        if (j10 == AHETABHEADERLAYOUT_INDICATORRADIUS) {
            if (i10 <= 0) {
                this.indicatorRadius = 0;
                return;
            } else {
                this.indicatorRadius = i10;
                return;
            }
        }
        if (j10 == AHETABHEADERLAYOUT_INDICATORWIDTH) {
            if (i10 <= 0) {
                this.indicatorWidth = 0;
                return;
            } else {
                this.indicatorWidth = i10;
                return;
            }
        }
        if (j10 == -5480582194049152328L) {
            if (i10 <= 0) {
                this.itemWidth = 0;
                return;
            } else {
                this.itemWidth = i10;
                return;
            }
        }
        if (j10 == AHETABHEADERLAYOUT_SELECTEDINDEX) {
            if (i10 <= 0) {
                this.selectedIndex = 0;
            } else {
                this.selectedIndex = i10;
            }
            this.currentIndex = this.selectedIndex;
            return;
        }
        if (j10 == -3765027987112450965L) {
            this.showIndicator = i10 == 1;
            return;
        }
        if (j10 == AHETABHEADERLAYOUT_ENABLESCROLL) {
            this.enableScroll = i10 != 0;
        } else if (j10 == AHETABHEADERLAYOUT_INDICATORZINDEX) {
            this.indicatorZIndex = i10;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetListAttribute(long j10, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1138681907")) {
            iSurgeon.surgeon$dispatch("-1138681907", new Object[]{this, Long.valueOf(j10), jSONArray});
            return;
        }
        if (AHEListDataDataParser.AHE_PARSER_LISTDATA == j10) {
            setListData(jSONArray);
            setStatFlag(2);
        }
        super.onSetListAttribute(j10, jSONArray);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetMapAttribute(long j10, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1374773671")) {
            iSurgeon.surgeon$dispatch("-1374773671", new Object[]{this, Long.valueOf(j10), jSONObject});
        } else if (j10 != AHETABHEADERLAYOUT_INDICATORCOLORMAP) {
            super.onSetMapAttribute(j10, jSONObject);
        } else {
            if (jSONObject == null) {
                return;
            }
            this.indicatorColorMapOrigin = jSONObject;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1625274716")) {
            iSurgeon.surgeon$dispatch("1625274716", new Object[]{this, Long.valueOf(j10), str});
            return;
        }
        if (j10 == AHETABHEADERLAYOUT_INDICATORIMAGEURL) {
            this.indicatorImageUrl = str;
        } else if (j10 == AHETABHEADERLAYOUT_RELATEDCOMPONENTID) {
            this.relatedComponentId = str;
        } else {
            super.onSetStringAttribute(j10, str);
        }
    }

    public void resetHasSelectedMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "957212314")) {
            iSurgeon.surgeon$dispatch("957212314", new Object[]{this});
            return;
        }
        Map<Integer, Boolean> map = this.hasSelectedMap;
        if (map == null) {
            this.hasSelectedMap = new HashMap();
        } else {
            map.clear();
            this.hasSelectedMap.put(Integer.valueOf(this.currentIndex), Boolean.TRUE);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void sendBroadcastEvent(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1195930290")) {
            iSurgeon.surgeon$dispatch("1195930290", new Object[]{this, cVar});
            return;
        }
        if (cVar == null) {
            return;
        }
        if (getReferenceNode() != null && isSelfResponseEvent()) {
            postEvent(cVar);
        }
        ArrayList<AHEWidgetNode> arrayList = this.itemNodes;
        if (arrayList != null) {
            for (AHEWidgetNode aHEWidgetNode : arrayList) {
                if (isChildResponseEvent()) {
                    aHEWidgetNode.sendBroadcastEvent(cVar);
                }
            }
        }
    }

    public void setSelectTab(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-943730304")) {
            iSurgeon.surgeon$dispatch("-943730304", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        AHETabLayout aHETabLayout = (AHETabLayout) getAHERuntimeContext().K();
        if (aHETabLayout == null) {
            return;
        }
        aHETabLayout.setScrollPosition(i10, 0.0f, true);
    }
}
