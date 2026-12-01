package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.videoc.AHEVideoControlConfig;
import com.ahe.android.hybridengine.widget.recycler.WaterfallLayout;
import com.ahe.android.hybridengine.widget.recycler.a.C0058a;
import com.ahe.android.hybridengine.widget.recycler.nested.AHENestedScrollerView;
import com.ahe.android.hybridengine.widget.recycler.view.AHERecyclerView;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.sticky.StickyScrollableLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.FalcoAbilitySpan;
import com.taobao.analysis.v3.FalcoSpan;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHERecyclerLayout extends AHEAbsContainerBaseLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String ABILITY_SPAN = "ability_span";
    public static final long AHERECYCLERLAYOUT_COLUMNCOUNT = 4480460401770252962L;
    public static final long AHERECYCLERLAYOUT_COLUMNGAP = 7523322875951878575L;
    public static final long AHERECYCLERLAYOUT_DATASOURCE = -5948810534719014123L;
    public static final long AHERECYCLERLAYOUT_DEFAULTLOADMORESTATUS = 4192478880209527953L;
    public static final long AHERECYCLERLAYOUT_DISABLEBOUNCES = -7721339152929171023L;
    public static final long AHERECYCLERLAYOUT_ENABLELEFTGAPWHENSINGLECOLUMN = 3569509988477778057L;
    public static final int AHERECYCLERLAYOUT_ENABLELEFTGAPWHENSINGLECOLUMN_FALSE = 0;
    public static final int AHERECYCLERLAYOUT_ENABLELEFTGAPWHENSINGLECOLUMN_TRUE = 1;
    public static final long AHERECYCLERLAYOUT_ENABLETRACKSTAYTIME = 1118607339767866271L;
    public static final int AHERECYCLERLAYOUT_ENABLETRACKSTAYTIME_FALSE = 0;
    public static final int AHERECYCLERLAYOUT_ENABLETRACKSTAYTIME_TRUE = 1;
    public static final long AHERECYCLERLAYOUT_ENDREACHEDTHRESHOLD = 5205069215281796771L;
    public static final long AHERECYCLERLAYOUT_EXPOSURESPACEFACTOR = -277183941220263719L;
    public static final long AHERECYCLERLAYOUT_EXPOSURETIMEFACTOR = -2576277436099050373L;
    public static final long AHERECYCLERLAYOUT_FIXVERTICALSCROLLCONFLICT = 8809657122981937979L;
    public static final long AHERECYCLERLAYOUT_ISOPENLOADMORE = 2380170249149374095L;
    public static final int AHERECYCLERLAYOUT_ISOPENLOADMORE_TRUE = 1;
    public static final long AHERECYCLERLAYOUT_ISOPENPULLTOREFRESH = 1110502637440832944L;
    public static final int AHERECYCLERLAYOUT_ISOPENPULLTOREFRESH_TRUE = 1;
    public static final long AHERECYCLERLAYOUT_LEFTGAP = 5063678658862152906L;
    public static final long AHERECYCLERLAYOUT_LOADMOREFAILTEXT = 7321446999712924516L;
    public static final long AHERECYCLERLAYOUT_LOADMORELOADINGTEXT = -3963239569560963927L;
    public static final long AHERECYCLERLAYOUT_LOADMORENOMOREDATATEXT = -7969714938924101192L;
    public static final long AHERECYCLERLAYOUT_LOADMORETEXTCOLOR = 3416394884019274728L;
    public static final long AHERECYCLERLAYOUT_LOADMORETEXTSIZE = 8369659249760268163L;
    public static final long AHERECYCLERLAYOUT_NEEDITEMANIMATION = -3924891868525265444L;
    public static final int AHERECYCLERLAYOUT_NEEDITEMANIMATION_FALSE = 0;
    public static final int AHERECYCLERLAYOUT_NEEDITEMANIMATION_TRUE = 1;
    public static final long AHERECYCLERLAYOUT_ONEXPOSURE = 6278152710403332930L;
    public static final long AHERECYCLERLAYOUT_ONSTARTREACHED = -1945209666977474139L;
    public static final long AHERECYCLERLAYOUT_ONSTAY = 9859236201376900L;
    public static final long AHERECYCLERLAYOUT_ONSTICKYCHANGE = 2228800223520853672L;
    public static final long AHERECYCLERLAYOUT_OPENPREFETCH = 149121233077571055L;
    public static final int AHERECYCLERLAYOUT_OPENPREFETCH_FALSE = 0;
    public static final int AHERECYCLERLAYOUT_OPENPREFETCH_TRUE = 1;
    public static final long AHERECYCLERLAYOUT_ORIENTATION = -7199229155167727177L;
    public static final long AHERECYCLERLAYOUT_PREFETCHBATCHSIZE = 2756224129729260223L;
    public static final long AHERECYCLERLAYOUT_RECYCLERLAYOUT = -1365643441053437243L;
    public static final long AHERECYCLERLAYOUT_REFRESHLOADINGTEXT = 4423553470726895972L;
    public static final long AHERECYCLERLAYOUT_REFRESHPULLTEXT = 4728312954970318656L;
    public static final long AHERECYCLERLAYOUT_REFRESHRELEASETEXT = -5282950348472280217L;
    public static final long AHERECYCLERLAYOUT_RIGHTGAP = 6166552115852018494L;
    public static final long AHERECYCLERLAYOUT_STARTREACHEDTHRESHOLD = -6236604739320595556L;
    public static final long AHERECYCLERLAYOUT_VIDEOCONTROLCONFIG = -7801350391660369312L;
    private static final String DELIMITER = " .[]";
    protected static final String ITEM_DATA = "item_data";
    public static final String LOAD_MORE_EMPTY = "empty";
    public static final String LOAD_MORE_FAIL_STRING = "failed";
    public static final String LOAD_MORE_LOADING_STRING = "loading";
    public static final String LOAD_MORE_NO_DATA_STRING = "noMore";
    public static final String LOAD_MORE_STOPED = "stopped";
    public static final String MSG_METHOD_APPEND_ITEMS = "AHERecyclerLayout#appendItems";
    public static final String MSG_METHOD_DELETE_ITEMS = "AHERecyclerLayout#deleteItems";
    public static final String MSG_METHOD_INSERT_ITEMS = "AHERecyclerLayout#insertItems";
    public static final String MSG_METHOD_INSERT_ITEMS_BY_OFFSET = "AHERecyclerLayout#insertItemsByOffset";
    public static final String MSG_METHOD_LOAD_MORE = "AHERecyclerLayout#loadMore";
    public static final String MSG_METHOD_MODIFY_CURRENT_ITEM_DATA = "AHERecyclerLayout#modifyCurrentItemData";
    public static final String MSG_METHOD_PULL_TO_REFRESH = "AHERecyclerLayout#refresh";
    public static final String MSG_METHOD_REFRESH_DATA = "AHERecyclerLayout#refreshData";
    public static final String MSG_METHOD_UPDATE_ALL = "AHERecyclerLayout#updateAll";
    public static final String MSG_METHOD_UPDATE_CURRENT = "AHERecyclerLayout#updateCurrent";
    public static final String MSG_METHOD_UPDATE_ITEMS = "AHERecyclerLayout#updateItems";
    public static final String MSG_METHOD_UPDATE_STYLE = "AHERecyclerLayout#updateStyle";
    private static final String OPERATOR_ACTION_MERGE = "merge";
    private static final String OPERATOR_ACTION_MODIFY = "modify";
    private static final String OPERATOR_ACTION_REMOVE = "remove";
    protected static final String PATH_ACTIONS = "actions";
    private static final String PATH_KEY = "key";
    private static final String PATH_OPERATOR = "operator";
    private static final String PATH_VALUE = "value";
    private static final String REFRESH_TYPE = "refreshType";
    private static final String REFRESH_TYPE_ALL = "all";
    private static final String REFRESH_TYPE_PART = "part";
    public static final String TAG = "AHERecyclerLayout";
    protected int columnGap;
    protected int disableBounces;
    protected int endReachedThreshold;
    private JSONArray exportMethods;
    private boolean fixVerticalScrollConflict;
    private com.ahe.android.hybridengine.widget.recycler.c iAHERecyclerOnScrollToPos;
    protected int isOpenLoadMore;
    protected int isOpenPullToRefresh;
    protected int leftGap;
    protected String loadMoreFailText;
    protected String loadMoreLoadingText;
    protected String loadMoreNoMoreDataText;
    private int loadMoreTextColor;
    private int loadMoreTextSize;
    private l6.c mExposeHelper;
    private boolean mShouldScroll;
    private int mToPosition;
    private com.ahe.android.hybridengine.widget.recycler.a onTouchListener;
    private int openPrefetch;
    private int preFetchBatchSize;
    private com.ahe.android.hybridengine.widget.recycler.g pullRefreshListener;
    protected int rightGap;
    private com.ahe.android.hybridengine.widget.recycler.i scrollListener;
    private Object videoControlConfig;
    protected int columnCount = 1;
    protected String refreshLoadingText = "加载中...";
    protected String refreshPullText = "下拉即可刷新...";
    protected String refreshReleaseText = "释放即可刷新...";
    private boolean enableTrackStayTime = true;
    private double exposureSpaceFactor = 0.5d;
    private long exposureTimeFactor = 300;
    private boolean enableLeftGapWhenSingleColumn = true;
    private int defaultLoadMoreStatus = 1;
    private boolean needItemAnimation = false;
    private int startReachedThreshold = -1;
    Map<String, Integer> cellUserId2PositionMap = new HashMap();

    @WidgetNode(id = AHERecyclerLayout.AHERECYCLERLAYOUT_RECYCLERLAYOUT)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-858796126") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-858796126", new Object[]{this, obj}) : new AHERecyclerLayout();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface LoadMoreStatus {
    }

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1819924359")) {
                iSurgeon.surgeon$dispatch("-1819924359", new Object[]{this});
            } else {
                AHERecyclerLayout.this.resumeStayTime();
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f5557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.ahe.android.hybridengine.widget.recycler.h f5558b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f5559c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f5560d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f5561e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f5562f;

        public b(boolean z10, com.ahe.android.hybridengine.widget.recycler.h hVar, String str, int i10, int i11, String str2) {
            this.f5557a = z10;
            this.f5558b = hVar;
            this.f5559c = str;
            this.f5560d = i10;
            this.f5561e = i11;
            this.f5562f = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "667588474")) {
                iSurgeon.surgeon$dispatch("667588474", new Object[]{this});
                return;
            }
            boolean z10 = this.f5557a;
            AHERecyclerLayout aHERecyclerLayout = AHERecyclerLayout.this;
            if (z10) {
                this.f5558b.B(aHERecyclerLayout.itemWidgetNodes);
            }
            aHERecyclerLayout.notifyData(this.f5558b, this.f5559c, this.f5560d, this.f5561e, this.f5562f);
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1139865989")) {
                iSurgeon.surgeon$dispatch("-1139865989", new Object[]{this});
            } else {
                AHERecyclerLayout.this.addVisibleStayTag();
            }
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f5565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.Adapter f5566b;

        public d(boolean z10, RecyclerView.Adapter adapter) {
            this.f5565a = z10;
            this.f5566b = adapter;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1347646844")) {
                iSurgeon.surgeon$dispatch("1347646844", new Object[]{this});
            } else if (this.f5565a) {
                ((com.ahe.android.hybridengine.widget.recycler.h) this.f5566b).B(AHERecyclerLayout.this.itemWidgetNodes);
            }
        }
    }

    public class e implements m6.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // m6.c
        public final boolean a(int i10) {
            RecyclerView.Adapter adapter;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "693878302")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("693878302", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
            }
            AHERecyclerLayout aHERecyclerLayout = AHERecyclerLayout.this;
            return (aHERecyclerLayout.getRecyclerView() == null || (adapter = aHERecyclerLayout.getRecyclerView().getAdapter()) == null || adapter.getItemViewType(i10) != -1) ? false : true;
        }
    }

    public class f implements m6.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    public class g implements m6.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView f5569a;

        public class a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f5571a;

            public a(int i10) {
                this.f5571a = i10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1826065357")) {
                    iSurgeon.surgeon$dispatch("1826065357", new Object[]{this});
                    return;
                }
                g gVar = g.this;
                if (gVar.f5569a == null || AHERecyclerLayout.this.mExposeHelper == null) {
                    return;
                }
                JSONArray jSONArrayF = AHERecyclerLayout.this.mExposeHelper.f();
                int i10 = this.f5571a;
                if (jSONArrayF != null && i10 >= 0 && i10 < jSONArrayF.size()) {
                    Object obj = jSONArrayF.get(i10);
                    if (obj instanceof JSONObject) {
                        AHERecyclerLayout.this.postEvent(new k6.b(AHERecyclerLayout.AHERECYCLERLAYOUT_ONEXPOSURE, this.f5571a, (JSONObject) obj, -1L));
                        return;
                    }
                    return;
                }
                AHERecyclerLayout aHERecyclerLayout = AHERecyclerLayout.this;
                StringBuilder sb2 = new StringBuilder("发送曝光条件异常 ds: ");
                sb2.append(jSONArrayF == null ? "null" : Integer.valueOf(jSONArrayF.size()));
                sb2.append(" pos ");
                sb2.append(i10);
                aHERecyclerLayout.trackError(230006, sb2.toString());
            }
        }

        public g(RecyclerView recyclerView) {
            this.f5569a = recyclerView;
        }

        @Override // m6.a
        public final void a(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1884097896")) {
                iSurgeon.surgeon$dispatch("1884097896", new Object[]{this, Integer.valueOf(i10)});
            } else {
                s5.c.m(new a(i10));
            }
        }
    }

    public class h implements m6.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView f5573a;

        public h(RecyclerView recyclerView) {
            this.f5573a = recyclerView;
        }

        @Override // m6.d
        public final void a(int i10, long j10) {
            JSONArray jSONArrayF;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2019905886")) {
                iSurgeon.surgeon$dispatch("-2019905886", new Object[]{this, Integer.valueOf(i10), Long.valueOf(j10)});
                return;
            }
            if (this.f5573a != null) {
                AHERecyclerLayout aHERecyclerLayout = AHERecyclerLayout.this;
                if (aHERecyclerLayout.mExposeHelper == null || (jSONArrayF = aHERecyclerLayout.mExposeHelper.f()) == null || i10 < 0 || i10 >= jSONArrayF.size()) {
                    return;
                }
                Object obj = jSONArrayF.get(i10);
                if (obj instanceof JSONObject) {
                    aHERecyclerLayout.postEvent(new k6.c(AHERecyclerLayout.AHERECYCLERLAYOUT_ONSTAY, i10, (JSONObject) obj, j10));
                }
            }
        }
    }

    private boolean appendItems(@NonNull JSONObject jSONObject, FalcoSpan falcoSpan) {
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1648579555")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1648579555", new Object[]{this, jSONObject, falcoSpan})).booleanValue();
        }
        try {
            jSONArray = jSONObject.getJSONArray(AHEScrollableLayout.MSG_PROPERTY_data);
        } catch (Exception e10) {
            e10.printStackTrace();
            jSONArray = null;
        }
        if (jSONArray == null || jSONArray.isEmpty()) {
            return false;
        }
        appendItemsWithData(jSONArray, this.originWidgetNodes, falcoSpan, jSONObject.getString(REFRESH_TYPE));
        return true;
    }

    private void appendItemsByRef(JSONArray jSONArray) {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-670512027")) {
            iSurgeon.surgeon$dispatch("-670512027", new Object[]{this, jSONArray});
            return;
        }
        if (jSONArray != null && jSONArray.size() > 0) {
            Object obj = jSONArray.get(0);
            if (obj instanceof JSONArray) {
                JSONArray jSONArray2 = this.dataSource;
                if (jSONArray2 != null) {
                    int size = jSONArray2.size();
                    this.dataSource.addAll((JSONArray) obj);
                    i10 = size;
                } else {
                    i10 = 0;
                }
                JSONArray jSONArray3 = this.dataSource;
                ArrayList<AHEWidgetNode> arrayListGenerateWidgetNodeByData = generateWidgetNodeByData(jSONArray3, this.originWidgetNodes, i10, jSONArray3.size(), null);
                if (arrayListGenerateWidgetNodeByData == null || arrayListGenerateWidgetNodeByData.isEmpty()) {
                    return;
                }
                this.itemWidgetNodes.addAll(arrayListGenerateWidgetNodeByData);
                refresh();
            }
        }
    }

    private void appendItemsWithData(JSONArray jSONArray, List<AHEWidgetNode> list, FalcoSpan falcoSpan, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "630058910")) {
            iSurgeon.surgeon$dispatch("630058910", new Object[]{this, jSONArray, list, falcoSpan, str});
            return;
        }
        int size = -1;
        int i10 = 0;
        for (int i11 = 0; i11 < jSONArray.size(); i11++) {
            Object obj = jSONArray.get(i11);
            if (!(obj instanceof JSONObject)) {
                b5.a.f(TAG, "no setData for append!!!");
            } else if (this.itemWidgetNodes != null) {
                JSONArray jSONArray2 = this.dataSource;
                if (jSONArray2 != null) {
                    if (size < 0) {
                        size = jSONArray2.size();
                    }
                    this.dataSource.add(obj);
                    i10++;
                }
                this.itemWidgetNodes.add(generateItemWithData((JSONObject) obj, list, size + i11, falcoSpan));
            }
        }
        if (size < 0 || i10 <= 0) {
            return;
        }
        refresh(REFRESH_TYPE_PART, size, i10, MSG_METHOD_APPEND_ITEMS, false);
    }

    private void bindSpanCtx(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "9734111")) {
            iSurgeon.surgeon$dispatch("9734111", new Object[]{this, aHEWidgetNode});
            return;
        }
        if (!(aHEWidgetNode instanceof AHETemplateWidgetNode) || getAHERuntimeContext().L() == null) {
            return;
        }
        Map mapI = c5.a.i(getAHERuntimeContext().L());
        AHETemplateWidgetNode aHETemplateWidgetNode = (AHETemplateWidgetNode) aHEWidgetNode;
        if (aHETemplateWidgetNode.getSpan() == null) {
            aHETemplateWidgetNode.setSpan(c5.a.e(TAG, mapI));
        }
    }

    private boolean deleteItems(@NonNull JSONObject jSONObject) {
        JSONArray jSONArray;
        ArrayList<AHEWidgetNode> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1348487534")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1348487534", new Object[]{this, jSONObject})).booleanValue();
        }
        try {
            jSONArray = jSONObject.getJSONArray(AHEScrollableLayout.MSG_PROPERTY_data);
        } catch (Exception e10) {
            e10.printStackTrace();
            jSONArray = null;
        }
        if (jSONArray == null || jSONArray.isEmpty() || (arrayList = this.itemWidgetNodes) == null || arrayList.isEmpty()) {
            return false;
        }
        return deleteItemsWithData(jSONArray, jSONObject.get("current"), jSONObject.getString(REFRESH_TYPE));
    }

    private boolean deleteItemsWithData(JSONArray jSONArray, Object obj, String str) {
        boolean zBooleanValue;
        int iIndexOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1601157436")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1601157436", new Object[]{this, jSONArray, obj, str})).booleanValue();
        }
        for (int i10 = 0; i10 < jSONArray.size(); i10++) {
            Object obj2 = jSONArray.get(i10);
            if (obj2 instanceof JSONObject) {
                try {
                    zBooleanValue = ((JSONObject) obj2).getBoolean("isRelative").booleanValue();
                    try {
                        iIndexOf = ((JSONObject) obj2).getIntValue("offset");
                    } catch (Exception e10) {
                        e = e10;
                        e.printStackTrace();
                        iIndexOf = -1;
                    }
                } catch (Exception e11) {
                    e = e11;
                    zBooleanValue = false;
                }
                if (iIndexOf == -1) {
                    continue;
                } else {
                    if (zBooleanValue && (obj instanceof AHEWidgetNode)) {
                        AHETemplateWidgetNode parentTemplateWidgetNode = getParentTemplateWidgetNode((AHEWidgetNode) obj);
                        if (parentTemplateWidgetNode == null) {
                            trackError(230003, CodeInputView.EMPTY_TEXT);
                            return false;
                        }
                        iIndexOf += this.itemWidgetNodes.indexOf(parentTemplateWidgetNode);
                    }
                    if (iIndexOf >= 0 && iIndexOf < this.itemWidgetNodes.size()) {
                        this.itemWidgetNodes.remove(iIndexOf);
                    }
                    if (iIndexOf >= 0 && iIndexOf < this.dataSource.size()) {
                        this.dataSource.remove(iIndexOf);
                    }
                    if (REFRESH_TYPE_PART.equals(str)) {
                        refresh(REFRESH_TYPE_PART, iIndexOf, 1, MSG_METHOD_DELETE_ITEMS);
                    }
                }
            }
        }
        if (TextUtils.isEmpty(str) || REFRESH_TYPE_ALL.equals(str)) {
            refresh();
        }
        return true;
    }

    private l6.c getExposeHelper() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "274998000")) {
            return (l6.c) iSurgeon.surgeon$dispatch("274998000", new Object[]{this});
        }
        if (this.mExposeHelper == null) {
            WaterfallLayout waterfallLayout = this.waterfallLayout;
            if (waterfallLayout == null || waterfallLayout.f() == null || !(this.waterfallLayout.f() instanceof AHERecyclerView)) {
                return null;
            }
            l6.c exposeHelper = ((AHERecyclerView) this.waterfallLayout.f()).getExposeHelper();
            this.mExposeHelper = exposeHelper;
            if (exposeHelper == null) {
                initExpose(this.waterfallLayout.f());
            }
            l6.c cVar = this.mExposeHelper;
            if (cVar != null && cVar.f() == null) {
                this.mExposeHelper.i(this.dataSource);
            }
        }
        return this.mExposeHelper;
    }

    private AHETemplateWidgetNode getParentTemplateWidgetNode(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930499637")) {
            return (AHETemplateWidgetNode) iSurgeon.surgeon$dispatch("-930499637", new Object[]{this, aHEWidgetNode});
        }
        if (aHEWidgetNode == null) {
            return null;
        }
        while (aHEWidgetNode.getParentWidget() != null) {
            AHEWidgetNode parentWidget = aHEWidgetNode.getParentWidget();
            if ((aHEWidgetNode instanceof AHETemplateWidgetNode) && (parentWidget instanceof AHERecyclerLayout)) {
                return (AHETemplateWidgetNode) aHEWidgetNode;
            }
            aHEWidgetNode = parentWidget;
        }
        return null;
    }

    private int getRealIndex(boolean z10, int i10, int i11, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1283456402")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1283456402", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), obj})).intValue();
        }
        if (!z10) {
            return i11;
        }
        if (i10 > 0) {
            return i10 + i11;
        }
        if (obj instanceof AHEWidgetNode) {
            return this.itemWidgetNodes.indexOf(getParentTemplateWidgetNode((AHEWidgetNode) obj)) + i11;
        }
        return -1;
    }

    private void initExpose(RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1933874312")) {
            iSurgeon.surgeon$dispatch("-1933874312", new Object[]{this, recyclerView});
            return;
        }
        if (getEventHandlersExprNode() != null) {
            if (getEventHandlersExprNode().get(AHERECYCLERLAYOUT_ONEXPOSURE) == null && getEventHandlersExprNode().get(AHERECYCLERLAYOUT_ONSTAY) == null) {
                return;
            }
            l6.c cVarA = new l6.d(recyclerView, new g(recyclerView)).b(new f()).d(new e()).l(this.exposureTimeFactor).k((float) this.exposureSpaceFactor).c(getEventHandlersExprNode().get(AHERECYCLERLAYOUT_ONSTAY) != null && this.enableTrackStayTime ? new h(recyclerView) : null).a();
            this.mExposeHelper = cVarA;
            if (recyclerView instanceof AHERecyclerView) {
                ((AHERecyclerView) recyclerView).setExposeHelper(cVarA);
            }
        }
    }

    private void initOnTouchListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2039851731")) {
            iSurgeon.surgeon$dispatch("2039851731", new Object[]{this});
            return;
        }
        if (getEventHandlersExprNode() == null) {
            return;
        }
        if (getEventHandlersExprNode().get(18903999933159L) == null && getEventHandlersExprNode().get(-6544685697300501093L) == null) {
            return;
        }
        WaterfallLayout waterfallLayout = this.waterfallLayout;
        if (waterfallLayout != null && waterfallLayout.e() != null) {
            com.ahe.android.hybridengine.widget.recycler.a aVarE = this.waterfallLayout.e();
            this.onTouchListener = aVarE;
            aVarE.a(this);
        } else {
            com.ahe.android.hybridengine.widget.recycler.a aVar = new com.ahe.android.hybridengine.widget.recycler.a();
            aVar.f5884b = new GestureDetector(AHEngine.p(), aVar.new C0058a());
            aVar.f5883a = this;
            this.onTouchListener = aVar;
            this.waterfallLayout.o(aVar);
        }
    }

    private void initScrollListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-856066654")) {
            iSurgeon.surgeon$dispatch("-856066654", new Object[]{this});
            return;
        }
        WaterfallLayout waterfallLayout = this.waterfallLayout;
        if (waterfallLayout != null && (waterfallLayout.d() instanceof com.ahe.android.hybridengine.widget.recycler.i)) {
            com.ahe.android.hybridengine.widget.recycler.i iVar = (com.ahe.android.hybridengine.widget.recycler.i) this.waterfallLayout.d();
            this.scrollListener = iVar;
            iVar.c();
            return;
        }
        com.ahe.android.hybridengine.c cVarA = getAHERuntimeContext().v().d().a();
        com.ahe.android.hybridengine.widget.recycler.i iVar2 = new com.ahe.android.hybridengine.widget.recycler.i(this);
        this.scrollListener = iVar2;
        if (cVarA != null) {
            iVar2.b(cVarA.b(getUserId()));
            this.pullRefreshListener.c(cVarA.a(getUserId()));
        }
        this.waterfallLayout.n(this.scrollListener);
    }

    private void initVideoPlayControl(RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1775255614")) {
            iSurgeon.surgeon$dispatch("-1775255614", new Object[]{this, recyclerView});
            return;
        }
        if (recyclerView == null) {
            return;
        }
        try {
            AHERuntimeContext aHERuntimeContext = getAHERuntimeContext();
            v5.b bVarO = aHERuntimeContext.v().e().o();
            if (bVarO != null && isEnableVideoControl() && bVarO.c()) {
                String str = (TextUtils.isEmpty(aHERuntimeContext.m()) ? CodeInputView.EMPTY_TEXT : aHERuntimeContext.m()) + "_" + (TextUtils.isEmpty(this.userId) ? TAG : this.userId);
                bVarO.d(recyclerView, (AHEVideoControlConfig) this.videoControlConfig, str);
                bVarO.e(recyclerView, str);
            }
        } catch (Exception e10) {
            n4.a.b(e10);
        }
    }

    private boolean insertItems(@NonNull JSONObject jSONObject, FalcoSpan falcoSpan) {
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "533202718")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("533202718", new Object[]{this, jSONObject, falcoSpan})).booleanValue();
        }
        try {
            jSONArray = jSONObject.getJSONArray(AHEScrollableLayout.MSG_PROPERTY_data);
        } catch (Exception e10) {
            e10.printStackTrace();
            jSONArray = null;
        }
        if (jSONArray == null || jSONArray.isEmpty() || this.itemWidgetNodes == null) {
            return false;
        }
        return insertItemsWithData(jSONArray, jSONObject.get("current"), falcoSpan, (String) u5.i.b(jSONObject, REFRESH_TYPE, REFRESH_TYPE_ALL));
    }

    private boolean insertItemsByOffset(@NonNull JSONObject jSONObject, FalcoSpan falcoSpan) {
        JSONArray jSONArrayE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1275474296")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1275474296", new Object[]{this, jSONObject, falcoSpan})).booleanValue();
        }
        ArrayList<AHEWidgetNode> arrayList = this.itemWidgetNodes;
        if (arrayList == null || arrayList.isEmpty() || (jSONArrayE = u5.i.e(jSONObject)) == null || jSONArrayE.isEmpty()) {
            return false;
        }
        return insertItemsWithDataByOffset(jSONArrayE, (AHEWidgetNode) u5.i.b(jSONObject, "current", null), u5.i.d(-1, "offset", jSONObject), u5.i.c(jSONObject).booleanValue(), falcoSpan);
    }

    private void insertItemsByRef(JSONArray jSONArray) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2097983270")) {
            iSurgeon.surgeon$dispatch("2097983270", new Object[]{this, jSONArray});
            return;
        }
        if ((jSONArray != null || jSONArray.size() > 0) && (obj = jSONArray.get(0)) != null) {
            int size = this.itemWidgetNodes.size();
            if (jSONArray.size() > 1) {
                try {
                    Integer integer = jSONArray.getInteger(1);
                    if (integer != null) {
                        if (integer.intValue() > this.itemWidgetNodes.size()) {
                            integer = Integer.valueOf(this.itemWidgetNodes.size());
                        } else if (integer.intValue() < 0) {
                            integer = 0;
                        }
                        size = integer.intValue();
                    }
                } catch (Exception unused) {
                }
            }
            int i10 = size;
            if (jSONArray.size() > 2) {
                try {
                    jSONArray.getBooleanValue(2);
                } catch (Exception unused2) {
                }
            }
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                if (i10 >= 0 && i10 <= this.itemWidgetNodes.size()) {
                    JSONArray jSONArray2 = this.dataSource;
                    if (jSONArray2 != null && i10 >= 0 && i10 <= jSONArray2.size()) {
                        this.dataSource.add(i10, jSONObject);
                    }
                    this.itemWidgetNodes.add(i10, generateItemWithData(jSONObject, this.originWidgetNodes, i10, null));
                    refresh();
                }
            } else if ((obj instanceof JSONArray) && i10 >= 0 && i10 <= this.itemWidgetNodes.size()) {
                JSONArray jSONArray3 = this.dataSource;
                if (jSONArray3 != null && i10 >= 0 && i10 <= jSONArray3.size()) {
                    this.dataSource.addAll(i10, (JSONArray) obj);
                }
                ArrayList<AHEWidgetNode> arrayListGenerateWidgetNodeByData = generateWidgetNodeByData(this.dataSource, this.originWidgetNodes, i10, ((JSONArray) obj).size() + i10, null);
                if (arrayListGenerateWidgetNodeByData == null || arrayListGenerateWidgetNodeByData.isEmpty()) {
                    return;
                }
                this.itemWidgetNodes.addAll(i10, arrayListGenerateWidgetNodeByData);
                refresh();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:59:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9 A[SYNTHETIC] */
    private boolean insertItemsWithData(JSONArray jSONArray, Object obj, FalcoSpan falcoSpan, String str) {
        boolean zBooleanValue;
        int iIndexOf;
        JSONObject jSONObject;
        int i10;
        JSONArray jSONArray2;
        AHEWidgetNode aHEWidgetNodeGenerateItemWithData;
        AHETemplateWidgetNode parentTemplateWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1248498476")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1248498476", new Object[]{this, jSONArray, obj, falcoSpan, str})).booleanValue();
        }
        for (int i11 = 0; i11 < jSONArray.size(); i11++) {
            Object obj2 = jSONArray.get(i11);
            if (obj2 instanceof JSONObject) {
                try {
                    zBooleanValue = ((JSONObject) obj2).getBoolean("isRelative").booleanValue();
                    try {
                        iIndexOf = ((JSONObject) obj2).getIntValue("offset");
                        try {
                            jSONObject = ((JSONObject) obj2).getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data);
                        } catch (Exception e10) {
                            e = e10;
                            e.printStackTrace();
                            jSONObject = null;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        iIndexOf = -1;
                        e.printStackTrace();
                        jSONObject = null;
                        if (jSONObject == null) {
                            return false;
                        }
                        if (iIndexOf != -1) {
                            if (zBooleanValue) {
                                parentTemplateWidgetNode = getParentTemplateWidgetNode((AHEWidgetNode) obj);
                                if (parentTemplateWidgetNode == null) {
                                    return false;
                                }
                                iIndexOf += this.itemWidgetNodes.indexOf(parentTemplateWidgetNode);
                            }
                            i10 = iIndexOf;
                            jSONArray2 = this.dataSource;
                            if (jSONArray2 != null) {
                                this.dataSource.add(i10, jSONObject);
                            }
                            aHEWidgetNodeGenerateItemWithData = generateItemWithData(jSONObject, this.originWidgetNodes, i10, falcoSpan);
                            if (i10 >= 0) {
                                this.itemWidgetNodes.add(i10, aHEWidgetNodeGenerateItemWithData);
                            }
                            if (REFRESH_TYPE_PART.equals(str)) {
                                refresh(str, i10, 1, MSG_METHOD_INSERT_ITEMS, false);
                            }
                        } else {
                            continue;
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    zBooleanValue = false;
                }
                if (jSONObject == null) {
                    return false;
                }
                if (iIndexOf != -1) {
                    continue;
                } else {
                    if (zBooleanValue && (obj instanceof AHEWidgetNode)) {
                        parentTemplateWidgetNode = getParentTemplateWidgetNode((AHEWidgetNode) obj);
                        if (parentTemplateWidgetNode == null) {
                            return false;
                        }
                        iIndexOf += this.itemWidgetNodes.indexOf(parentTemplateWidgetNode);
                    }
                    i10 = iIndexOf;
                    jSONArray2 = this.dataSource;
                    if (jSONArray2 != null && i10 >= 0 && i10 <= jSONArray2.size()) {
                        this.dataSource.add(i10, jSONObject);
                    }
                    aHEWidgetNodeGenerateItemWithData = generateItemWithData(jSONObject, this.originWidgetNodes, i10, falcoSpan);
                    if (i10 >= 0 && i10 <= this.itemWidgetNodes.size()) {
                        this.itemWidgetNodes.add(i10, aHEWidgetNodeGenerateItemWithData);
                    }
                    if (REFRESH_TYPE_PART.equals(str)) {
                        refresh(str, i10, 1, MSG_METHOD_INSERT_ITEMS, false);
                    }
                }
            }
        }
        if (REFRESH_TYPE_ALL.equals(str)) {
            refresh();
        }
        return true;
    }

    private boolean insertItemsWithDataByOffset(JSONArray jSONArray, AHEWidgetNode aHEWidgetNode, int i10, boolean z10, FalcoSpan falcoSpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "446584167")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("446584167", new Object[]{this, jSONArray, aHEWidgetNode, Integer.valueOf(i10), Boolean.valueOf(z10), falcoSpan})).booleanValue();
        }
        if (jSONArray != null && aHEWidgetNode != null) {
            for (int i11 = 0; i11 < jSONArray.size(); i11++) {
                JSONObject jSONObject = (JSONObject) u5.i.a(jSONArray, i11);
                if (jSONObject != null) {
                    int iIndexOf = i10 + i11;
                    if (z10) {
                        AHETemplateWidgetNode parentTemplateWidgetNode = getParentTemplateWidgetNode(aHEWidgetNode);
                        if (parentTemplateWidgetNode != null) {
                            iIndexOf = this.itemWidgetNodes.indexOf(parentTemplateWidgetNode) + i10;
                        }
                    }
                    JSONArray jSONArray2 = this.dataSource;
                    if (jSONArray2 != null && iIndexOf >= 0 && iIndexOf < jSONArray2.size()) {
                        this.dataSource.add(iIndexOf, jSONObject);
                    }
                    AHEWidgetNode aHEWidgetNodeGenerateItemWithData = generateItemWithData(jSONObject, this.originWidgetNodes, iIndexOf, falcoSpan);
                    if (iIndexOf >= 0 && iIndexOf < this.itemWidgetNodes.size()) {
                        this.itemWidgetNodes.add(iIndexOf, aHEWidgetNodeGenerateItemWithData);
                    }
                }
            }
            refresh();
            return true;
        }
        return false;
    }

    private boolean isOpenPrefetch() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1096056436")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1096056436", new Object[]{this})).booleanValue();
        }
        return this.openPrefetch == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x0080  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void notifyData(RecyclerView.Adapter adapter, String str, int i10, int i11, String str2) {
        byte b10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1217022816")) {
            iSurgeon.surgeon$dispatch("1217022816", new Object[]{this, adapter, str, Integer.valueOf(i10), Integer.valueOf(i11), str2});
            return;
        }
        if (adapter == null) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(str) && !REFRESH_TYPE_ALL.equals(str) && i10 >= 0 && !TextUtils.isEmpty(str2)) {
                if (!str.equals(REFRESH_TYPE_PART)) {
                    adapter.notifyDataSetChanged();
                    return;
                }
                switch (str2.hashCode()) {
                    case -1480617174:
                        if (!str2.equals(MSG_METHOD_APPEND_ITEMS)) {
                            b10 = -1;
                        } else {
                            b10 = 2;
                        }
                        break;
                    case -716288199:
                        if (!str2.equals(MSG_METHOD_DELETE_ITEMS)) {
                            b10 = -1;
                        }
                        break;
                    case 302385899:
                        if (!str2.equals(MSG_METHOD_INSERT_ITEMS)) {
                            b10 = -1;
                        } else {
                            b10 = 3;
                        }
                        break;
                    case 856316372:
                        if (!str2.equals(MSG_METHOD_UPDATE_CURRENT)) {
                            b10 = -1;
                        } else {
                            b10 = 1;
                        }
                        break;
                    default:
                        b10 = -1;
                        break;
                }
                if (b10 == 0) {
                    ((com.ahe.android.hybridengine.widget.recycler.h) adapter).s();
                    adapter.notifyItemRangeRemoved(i10, i11);
                    return;
                } else {
                    if (b10 == 1) {
                        adapter.notifyItemRangeChanged(i10, i11);
                        return;
                    }
                    if (b10 == 2) {
                        adapter.notifyItemRangeInserted(i10, i11);
                        return;
                    } else if (b10 != 3) {
                        adapter.notifyDataSetChanged();
                        return;
                    } else {
                        adapter.notifyItemInserted(i10);
                        return;
                    }
                }
            }
            ((com.ahe.android.hybridengine.widget.recycler.h) adapter).s();
            adapter.notifyDataSetChanged();
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }

    private boolean onRefresh(@NonNull JSONObject jSONObject) {
        WaterfallLayout waterfallLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1967346247")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1967346247", new Object[]{this, jSONObject})).booleanValue();
        }
        String string = jSONObject.getString(AHEScrollableLayout.MSG_PROPERTY_status);
        string.getClass();
        if (string.equals(LOAD_MORE_STOPED)) {
            WaterfallLayout waterfallLayout2 = this.waterfallLayout;
            if (waterfallLayout2 != null) {
                waterfallLayout2.s();
                return true;
            }
        } else if (string.equals("triggered") && (waterfallLayout = this.waterfallLayout) != null) {
            waterfallLayout.r();
            return true;
        }
        return false;
    }

    private void parseFieldNamePathQueue(String str, Queue<String> queue) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1060297289")) {
            iSurgeon.surgeon$dispatch("1060297289", new Object[]{this, str, queue});
            return;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, DELIMITER, false);
        while (stringTokenizer.hasMoreTokens()) {
            queue.offer(stringTokenizer.nextToken());
        }
    }

    private void postOnLoadMoreEvent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-448845321")) {
            iSurgeon.surgeon$dispatch("-448845321", new Object[]{this});
        } else {
            postEvent(new p4.c(AHEAbsContainerBaseLayout.AHERECYCLERLAYOUT_ONENDREACHED));
        }
    }

    private void reInitAdapter(com.ahe.android.hybridengine.widget.recycler.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "160402113")) {
            iSurgeon.surgeon$dispatch("160402113", new Object[]{this, hVar});
            return;
        }
        hVar.setHasStableIds(true);
        hVar.B(this.itemWidgetNodes);
        hVar.q();
        hVar.J(this);
        hVar.C(this.loadMoreFailText);
        hVar.D(this.loadMoreLoadingText);
        hVar.E(this.loadMoreNoMoreDataText);
        hVar.F(this.loadMoreTextColor);
        hVar.H(this.loadMoreTextSize);
        int i10 = this.defaultLoadMoreStatus;
        if (i10 != 1) {
            hVar.K(i10);
        }
        this.waterfallLayout.k(hVar);
    }

    private void rebuildMapping(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "302192084")) {
            iSurgeon.surgeon$dispatch("302192084", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        this.cellUserId2PositionMap.clear();
        ArrayList<AHEWidgetNode> arrayList = this.itemWidgetNodes;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        int size = this.itemWidgetNodes.size();
        for (int i10 = 0; i10 < size; i10++) {
            AHEWidgetNode aHEWidgetNode = this.itemWidgetNodes.get(i10);
            if (aHEWidgetNode instanceof AHETemplateWidgetNode) {
                if (!TextUtils.isEmpty(aHEWidgetNode.getUserId())) {
                    this.cellUserId2PositionMap.put(aHEWidgetNode.getUserId(), Integer.valueOf(i10));
                }
                if (z10) {
                    ((AHETemplateWidgetNode) aHEWidgetNode).dataIndex = i10;
                }
            }
        }
    }

    private void refresh() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2058179108")) {
            iSurgeon.surgeon$dispatch("-2058179108", new Object[]{this});
        } else {
            refresh(false, REFRESH_TYPE_ALL, -1, 0, null, true);
        }
    }

    private boolean refreshData(JSONObject jSONObject) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "813144802")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("813144802", new Object[]{this, jSONObject})).booleanValue();
        }
        FalcoAbilitySpan abilitySpanFromParams = getAbilitySpanFromParams(jSONObject);
        JSONArray jSONArray = null;
        try {
            jSONArray = jSONObject.getJSONArray(AHEScrollableLayout.MSG_PROPERTY_data);
            if (jSONArray == null || jSONArray.size() <= 0) {
                c5.a.p(abilitySpanFromParams, MSG_METHOD_REFRESH_DATA, " dataSize null or 0");
            } else {
                if (getExposeHelper() != null) {
                    this.mExposeHelper.i(jSONArray);
                }
                triggerStayTime();
                clearExposureCache();
                c5.a.p(abilitySpanFromParams, MSG_METHOD_REFRESH_DATA, "dataSize:" + jSONArray.size());
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        resetLoadMoreStatus();
        reloadRecycler(jSONArray, abilitySpanFromParams);
        if (this.itemWidgetNodes == null) {
            str = "null";
        } else {
            str = " itemSize " + this.itemWidgetNodes.size() + CodeInputView.EMPTY_TEXT;
        }
        c5.a.p(abilitySpanFromParams, MSG_METHOD_REFRESH_DATA, str);
        s5.c.l(300L, new a());
        return true;
    }

    private void refreshWithRange(boolean z10) {
        RecyclerView recyclerViewF;
        RecyclerView.Adapter adapter;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1177324515")) {
            iSurgeon.surgeon$dispatch("-1177324515", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        try {
            WaterfallLayout waterfallLayout = this.waterfallLayout;
            if (waterfallLayout != null && (recyclerViewF = waterfallLayout.f()) != null && (adapter = recyclerViewF.getAdapter()) != null && (adapter instanceof com.ahe.android.hybridengine.widget.recycler.h)) {
                if (recyclerViewF.getScrollState() != 0 || recyclerViewF.isComputingLayout()) {
                    s5.c.m(new d(z10, adapter));
                } else if (z10) {
                    ((com.ahe.android.hybridengine.widget.recycler.h) adapter).B(this.itemWidgetNodes);
                }
            }
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }

    private void reloadRecycler(JSONArray jSONArray, FalcoAbilitySpan falcoAbilitySpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-585768779")) {
            iSurgeon.surgeon$dispatch("-585768779", new Object[]{this, jSONArray, falcoAbilitySpan});
            return;
        }
        this.dataSource = jSONArray;
        this.itemWidgetNodes = generateWidgetNodeByData(jSONArray, this.originWidgetNodes, 0, jSONArray.size(), falcoAbilitySpan);
        refresh(true, REFRESH_TYPE_ALL, -1, 0, null, false);
    }

    private boolean removeItemByIndex(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "955495636")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("955495636", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        JSONArray jSONArray = this.dataSource;
        if (jSONArray != null && i10 >= 0 && i10 < jSONArray.size()) {
            this.dataSource.remove(i10);
        }
        ArrayList<AHEWidgetNode> arrayList = this.itemWidgetNodes;
        if (arrayList == null || i10 < 0 || i10 >= arrayList.size()) {
            return false;
        }
        this.itemWidgetNodes.remove(i10);
        return true;
    }

    private void removeItemsByRef(JSONArray jSONArray) {
        Object obj;
        boolean z10 = true;
        boolean z11 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1701714117")) {
            iSurgeon.surgeon$dispatch("-1701714117", new Object[]{this, jSONArray});
            return;
        }
        if (jSONArray == null || jSONArray.size() < 1 || (obj = jSONArray.get(0)) == null) {
            return;
        }
        if (obj instanceof JSONArray) {
            for (Object obj2 : (JSONArray) obj) {
                if (obj2 != null && (obj2 instanceof Integer) && removeItemByIndex(((Integer) obj2).intValue())) {
                    z11 = true;
                }
            }
            z10 = z11;
        } else if (!(obj instanceof Integer) || !removeItemByIndex(((Integer) obj).intValue())) {
            z10 = false;
        }
        if (z10) {
            refresh();
        }
    }

    private void resetLoadMoreStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "63672763")) {
            iSurgeon.surgeon$dispatch("63672763", new Object[]{this});
        } else {
            updateLoadMoreStatus(4);
        }
    }

    private void scrollTo(JSONArray jSONArray) {
        boolean booleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "886837907")) {
            iSurgeon.surgeon$dispatch("886837907", new Object[]{this, jSONArray});
            return;
        }
        WaterfallLayout waterfallLayout = this.waterfallLayout;
        if (waterfallLayout == null || waterfallLayout.f() == null || jSONArray == null || jSONArray.size() <= 0 || !(jSONArray.get(0) instanceof Integer)) {
            return;
        }
        int iIntValue = ((Integer) jSONArray.get(0)).intValue();
        if (jSONArray.size() > 1 && (jSONArray.get(1) instanceof Boolean)) {
            booleanValue = jSONArray.getBooleanValue(1);
        }
        if (booleanValue) {
            smoothMoveToPosition(this.waterfallLayout.f(), iIntValue);
            return;
        }
        this.waterfallLayout.f().scrollToPosition(iIntValue);
        if (this.waterfallLayout.f().getLayoutManager() instanceof StaggeredGridLayoutManager) {
            ((StaggeredGridLayoutManager) this.waterfallLayout.f().getLayoutManager()).scrollToPositionWithOffset(iIntValue, 0);
        }
    }

    private void smoothMoveToPosition(RecyclerView recyclerView, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-638532260")) {
            iSurgeon.surgeon$dispatch("-638532260", new Object[]{this, recyclerView, Integer.valueOf(i10)});
            return;
        }
        if (recyclerView == null) {
            return;
        }
        int childLayoutPosition = recyclerView.getChildLayoutPosition(recyclerView.getChildAt(0));
        int childLayoutPosition2 = recyclerView.getChildLayoutPosition(recyclerView.getChildAt(recyclerView.getChildCount() - 1));
        if (i10 < childLayoutPosition) {
            recyclerView.smoothScrollToPosition(i10);
            return;
        }
        if (i10 > childLayoutPosition2) {
            recyclerView.smoothScrollToPosition(i10);
            this.mToPosition = i10;
            this.mShouldScroll = true;
        } else {
            int i11 = i10 - childLayoutPosition;
            if (i11 < 0 || i11 >= recyclerView.getChildCount()) {
                return;
            }
            recyclerView.smoothScrollBy(0, recyclerView.getChildAt(i11).getTop());
        }
    }

    private boolean updateAll(JSONObject jSONObject, FalcoSpan falcoSpan) {
        JSONArray jSONArray;
        ArrayList<AHEWidgetNode> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1643936401")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1643936401", new Object[]{this, jSONObject, falcoSpan})).booleanValue();
        }
        try {
            jSONArray = jSONObject.getJSONArray(PATH_ACTIONS);
        } catch (Exception e10) {
            e10.printStackTrace();
            jSONArray = null;
        }
        if (jSONArray != null && !jSONArray.isEmpty() && (arrayList = this.itemWidgetNodes) != null && !arrayList.isEmpty()) {
            boolean z10 = false;
            for (int i10 = 0; i10 < this.dataSource.size(); i10++) {
                if (updateWithActions(jSONArray, i10, falcoSpan)) {
                    z10 = true;
                }
            }
            if (z10) {
                refresh();
                return true;
            }
        }
        return false;
    }

    private boolean updateCurrent(JSONObject jSONObject, boolean z10, FalcoSpan falcoSpan) {
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1183871465")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1183871465", new Object[]{this, jSONObject, Boolean.valueOf(z10), falcoSpan})).booleanValue();
        }
        Object obj = jSONObject.get("current");
        if (obj == null) {
            return false;
        }
        try {
            jSONArray = jSONObject.getJSONArray(PATH_ACTIONS);
        } catch (Exception e10) {
            e10.printStackTrace();
            jSONArray = null;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(ITEM_DATA);
        if (jSONArray == null || jSONArray.isEmpty()) {
            if (jSONObject2 != null && (obj instanceof AHEWidgetNode)) {
                return updateCurrent((AHEWidgetNode) obj, jSONObject2);
            }
        } else if (obj instanceof AHEWidgetNode) {
            AHETemplateWidgetNode parentTemplateWidgetNode = getParentTemplateWidgetNode((AHEWidgetNode) obj);
            if (parentTemplateWidgetNode == null) {
                return false;
            }
            int iIndexOf = this.itemWidgetNodes.indexOf(parentTemplateWidgetNode);
            boolean zUpdateWithActions = updateWithActions(jSONArray, iIndexOf, z10, falcoSpan);
            if (z10) {
                return zUpdateWithActions;
            }
            if (zUpdateWithActions) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("params");
                if (jSONObject3 != null ? jSONObject3.getBooleanValue("refreshPart") : false) {
                    refresh(REFRESH_TYPE_PART, iIndexOf, 1, MSG_METHOD_UPDATE_CURRENT, false);
                } else {
                    refresh();
                }
                return true;
            }
        }
        return false;
    }

    private void updateItemWithData(JSONObject jSONObject, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "431092410")) {
            iSurgeon.surgeon$dispatch("431092410", new Object[]{this, jSONObject, Integer.valueOf(i10)});
        } else {
            updateItemWithData(jSONObject, i10, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0087  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b7  */
    private boolean updateItems(JSONObject jSONObject) {
        JSONArray jSONArray;
        Integer integer;
        JSONArray jSONArray2;
        boolean zBooleanValue;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1809343180")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1809343180", new Object[]{this, jSONObject})).booleanValue();
        }
        Object obj = jSONObject.get("current");
        try {
            jSONArray = jSONObject.getJSONArray(AHEScrollableLayout.MSG_PROPERTY_data);
        } catch (Exception e10) {
            e10.printStackTrace();
            jSONArray = null;
        }
        if (jSONArray != null && !jSONArray.isEmpty()) {
            boolean z10 = false;
            for (int i10 = 0; i10 < jSONArray.size(); i10++) {
                Object obj2 = jSONArray.get(i10);
                if (obj2 instanceof JSONObject) {
                    try {
                        integer = ((JSONObject) obj2).getInteger("offset");
                        try {
                            jSONArray2 = ((JSONObject) obj2).getJSONArray(PATH_ACTIONS);
                            try {
                                zBooleanValue = ((JSONObject) obj2).getBoolean("isRelative").booleanValue();
                                try {
                                    jSONObject2 = ((JSONObject) obj2).getJSONObject(ITEM_DATA);
                                } catch (Exception e11) {
                                    e = e11;
                                    e.printStackTrace();
                                    jSONObject2 = null;
                                }
                            } catch (Exception e12) {
                                e = e12;
                                zBooleanValue = false;
                                e.printStackTrace();
                                jSONObject2 = null;
                                if (jSONObject2 == null) {
                                    if (integer == null) {
                                    }
                                } else if (integer == null) {
                                }
                            }
                        } catch (Exception e13) {
                            e = e13;
                            jSONArray2 = null;
                        }
                    } catch (Exception e14) {
                        e = e14;
                        integer = null;
                        jSONArray2 = null;
                    }
                    if (jSONObject2 == null) {
                        if (integer == null && jSONArray2 != null && !jSONArray2.isEmpty() && updateWithActions(jSONArray2, getRealIndex(zBooleanValue, -1, integer.intValue(), obj), null)) {
                            z10 = true;
                        }
                    } else if (integer == null && !jSONObject2.isEmpty()) {
                        int realIndex = getRealIndex(zBooleanValue, -1, integer.intValue(), obj);
                        updateItemWithData(jSONObject2, realIndex);
                        if (realIndex >= 0) {
                            z10 = true;
                        }
                    }
                }
            }
            if (z10) {
                refresh();
                return true;
            }
        }
        return false;
    }

    private void updateItemsByRef(JSONArray jSONArray) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1214393578")) {
            iSurgeon.surgeon$dispatch("-1214393578", new Object[]{this, jSONArray});
            return;
        }
        if (jSONArray == null || jSONArray.size() <= 1 || (obj = jSONArray.get(0)) == null) {
            return;
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            int iIntValue = -1;
            try {
                Integer integer = jSONArray.getInteger(1);
                if (integer != null) {
                    iIntValue = integer.intValue();
                }
            } catch (Exception unused) {
            }
            updateItemWithData(jSONObject, iIntValue);
        } else if (obj instanceof JSONArray) {
            Object obj2 = jSONArray.get(2);
            if (obj2 instanceof JSONArray) {
                for (int i10 = 0; i10 < ((JSONArray) obj2).size(); i10++) {
                    try {
                        updateItemWithData(((JSONArray) obj).getJSONObject(i10), ((JSONArray) obj2).getInteger(i10).intValue());
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        refresh();
    }

    private boolean updateStyle(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1375497893")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1375497893", new Object[]{this, jSONObject})).booleanValue();
        }
        int iD = u5.i.d(getLeftGap(), "leftGap", jSONObject);
        int iD2 = u5.i.d(getRightGap(), "rightGap", jSONObject);
        int iD3 = u5.i.d(getColumnGap(), "columnGap", jSONObject);
        if (iD == getLeftGap() && iD2 == getRightGap() && iD3 == getColumnGap()) {
            return false;
        }
        setNeedRender(getAHERuntimeContext().q());
        return true;
    }

    private boolean updateWithActions(JSONArray jSONArray, int i10, FalcoSpan falcoSpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1467204816") ? ((Boolean) iSurgeon.surgeon$dispatch("1467204816", new Object[]{this, jSONArray, Integer.valueOf(i10), falcoSpan})).booleanValue() : updateWithActions(jSONArray, i10, false, falcoSpan);
    }

    public void addVisibleStayTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "9650535")) {
            iSurgeon.surgeon$dispatch("9650535", new Object[]{this});
            return;
        }
        if (getExposeHelper() != null) {
            getExposeHelper().a();
        }
        try {
            AHERecyclerLayout currentChildRecyclerLayout = getCurrentChildRecyclerLayout();
            if (currentChildRecyclerLayout == null) {
                return;
            }
            currentChildRecyclerLayout.addVisibleStayTag();
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout
    public boolean appendItem(@NonNull AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1300123892")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1300123892", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        return false;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void bindRuntimeContext(AHERuntimeContext aHERuntimeContext, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "243369961")) {
            iSurgeon.surgeon$dispatch("243369961", new Object[]{this, aHERuntimeContext, Boolean.valueOf(z10)});
        } else {
            super.bindRuntimeContext(aHERuntimeContext, z10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "279344651") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("279344651", new Object[]{this, obj}) : new AHERecyclerLayout();
    }

    public void clearExposureCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1012429083")) {
            iSurgeon.surgeon$dispatch("-1012429083", new Object[]{this});
            return;
        }
        if (getExposeHelper() != null) {
            getExposeHelper().g();
        }
        try {
            AHERecyclerLayout currentChildRecyclerLayout = getCurrentChildRecyclerLayout();
            if (currentChildRecyclerLayout == null) {
                return;
            }
            currentChildRecyclerLayout.clearExposureCache();
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout
    public boolean deleteItem(int i10, @Nullable Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "525089735")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("525089735", new Object[]{this, Integer.valueOf(i10), objArr})).booleanValue();
        }
        return false;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public JSONArray exportMethods() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1777578971")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("-1777578971", new Object[]{this});
        }
        if (this.exportMethods == null) {
            this.exportMethods = new JSONArray() { // from class: com.ahe.android.hybridengine.widget.AHERecyclerLayout.5
                {
                    add("insert");
                    add(AHERecyclerLayout.OPERATOR_ACTION_REMOVE);
                    add("append");
                    add("update");
                    add("reload");
                    add("stopLoading");
                    add("finishedLoading");
                    add("beginUpdates");
                    add("endUpdates");
                    add("scrollTo");
                }
            };
            this.exportMethods.addAll(super.exportMethods());
        }
        return this.exportMethods;
    }

    public FalcoAbilitySpan getAbilitySpanFromParams(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "289045331")) {
            return (FalcoAbilitySpan) iSurgeon.surgeon$dispatch("289045331", new Object[]{this, jSONObject});
        }
        if (jSONObject == null) {
            return null;
        }
        Object obj = jSONObject.get(ABILITY_SPAN);
        if (obj instanceof FalcoAbilitySpan) {
            return (FalcoAbilitySpan) obj;
        }
        return null;
    }

    public int getCellIndexByTemplateUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1076414561")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1076414561", new Object[]{this, str})).intValue();
        }
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (this.cellUserId2PositionMap.containsKey(str)) {
            return this.cellUserId2PositionMap.get(str).intValue();
        }
        return -2;
    }

    public int getColumnCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "660834563") ? ((Integer) iSurgeon.surgeon$dispatch("660834563", new Object[]{this})).intValue() : this.columnCount;
    }

    public int getColumnGap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1223842908") ? ((Integer) iSurgeon.surgeon$dispatch("1223842908", new Object[]{this})).intValue() : this.columnGap;
    }

    public AHERecyclerLayout getCurrentChildRecyclerLayout() {
        AHERecyclerLayout aHERecyclerLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2126367640")) {
            return (AHERecyclerLayout) iSurgeon.surgeon$dispatch("2126367640", new Object[]{this});
        }
        AHERecyclerView aHERecyclerView = (AHERecyclerView) getAHERuntimeContext().T().getAHENestedScrollerView().getmChildList();
        if (aHERecyclerView == null || (aHERecyclerLayout = (AHERecyclerLayout) aHERecyclerView.getTag(AHEWidgetNode.TAG_WIDGET_NODE)) == this) {
            return null;
        }
        return aHERecyclerLayout;
    }

    public int getDataIndex(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1656848920")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1656848920", new Object[]{this, aHEWidgetNode})).intValue();
        }
        AHETemplateWidgetNode parentTemplateWidgetNode = getParentTemplateWidgetNode(aHEWidgetNode);
        if (parentTemplateWidgetNode == null || parentTemplateWidgetNode.getAHERuntimeContext() == null) {
            return -1;
        }
        return parentTemplateWidgetNode.dataIndex;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "229164349")) {
            return ((Integer) iSurgeon.surgeon$dispatch("229164349", new Object[]{this, Long.valueOf(j10)})).intValue();
        }
        if (j10 == 4480460401770252962L || j10 == AHERECYCLERLAYOUT_ENABLETRACKSTAYTIME) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j10);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public String getDefaultValueForStringAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1252570230")) {
            return (String) iSurgeon.surgeon$dispatch("-1252570230", new Object[]{this, Long.valueOf(j10)});
        }
        return j10 == -7199229155167727177L ? Constants.ViewPager.SCROLL_DIRECTION_VERTICAL : super.getDefaultValueForStringAttr(j10);
    }

    public int getEndReachedThreshold() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "895513672") ? ((Integer) iSurgeon.surgeon$dispatch("895513672", new Object[]{this})).intValue() : this.endReachedThreshold;
    }

    public com.ahe.android.hybridengine.widget.recycler.c getIAHERecyclerOnScrollToPos() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1353991629") ? (com.ahe.android.hybridengine.widget.recycler.c) iSurgeon.surgeon$dispatch("-1353991629", new Object[]{this}) : this.iAHERecyclerOnScrollToPos;
    }

    public int getLeftGap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-19712691") ? ((Integer) iSurgeon.surgeon$dispatch("-19712691", new Object[]{this})).intValue() : this.leftGap;
    }

    public RecyclerView getRecyclerView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1623528892")) {
            return (RecyclerView) iSurgeon.surgeon$dispatch("-1623528892", new Object[]{this});
        }
        WaterfallLayout waterfallLayout = this.waterfallLayout;
        if (waterfallLayout != null) {
            return waterfallLayout.f();
        }
        return null;
    }

    public int getRightGap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-13403398") ? ((Integer) iSurgeon.surgeon$dispatch("-13403398", new Object[]{this})).intValue() : this.rightGap;
    }

    public com.ahe.android.hybridengine.widget.recycler.i getScrollListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-277508295") ? (com.ahe.android.hybridengine.widget.recycler.i) iSurgeon.surgeon$dispatch("-277508295", new Object[]{this}) : this.scrollListener;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout
    public int getScrollPosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-732082050") ? ((Integer) iSurgeon.surgeon$dispatch("-732082050", new Object[]{this})).intValue() : this.scrollPosition;
    }

    public int getStartReachedThreshold() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1322790815") ? ((Integer) iSurgeon.surgeon$dispatch("-1322790815", new Object[]{this})).intValue() : this.startReachedThreshold;
    }

    public WaterfallLayout getWaterfallLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1973956307") ? (WaterfallLayout) iSurgeon.surgeon$dispatch("1973956307", new Object[]{this}) : this.waterfallLayout;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout
    public boolean insertItem(@NonNull AHEWidgetNode aHEWidgetNode, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-129516264")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-129516264", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10)})).booleanValue();
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:8:0x002b  */
    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public JSONObject invokeRefMethod(String str, JSONArray jSONArray) {
        byte b10 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "43323053")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("43323053", new Object[]{this, str, jSONArray});
        }
        str.getClass();
        switch (str.hashCode()) {
            case -1411068134:
                if (!str.equals("append")) {
                    b10 = -1;
                } else {
                    b10 = 0;
                }
                break;
            case -1183792455:
                if (!str.equals("insert")) {
                    b10 = -1;
                } else {
                    b10 = 1;
                }
                break;
            case -1067535254:
                if (!str.equals("finishedLoading")) {
                    b10 = -1;
                }
                break;
            case -1042636831:
                if (!str.equals("beginUpdates")) {
                    b10 = -1;
                } else {
                    b10 = 3;
                }
                break;
            case -948122918:
                if (!str.equals("stopLoading")) {
                    b10 = -1;
                } else {
                    b10 = 4;
                }
                break;
            case -934641255:
                if (!str.equals("reload")) {
                    b10 = -1;
                } else {
                    b10 = 5;
                }
                break;
            case -934610812:
                if (!str.equals(OPERATOR_ACTION_REMOVE)) {
                    b10 = -1;
                } else {
                    b10 = 6;
                }
                break;
            case -838846263:
                if (!str.equals("update")) {
                    b10 = -1;
                } else {
                    b10 = 7;
                }
                break;
            case -402165208:
                if (!str.equals("scrollTo")) {
                    b10 = -1;
                } else {
                    b10 = 8;
                }
                break;
            case -6925457:
                if (!str.equals("endUpdates")) {
                    b10 = -1;
                } else {
                    b10 = 9;
                }
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                appendItemsByRef(jSONArray);
                return null;
            case 1:
                insertItemsByRef(jSONArray);
                return null;
            case 2:
                updateLoadMoreStatus(5);
                return null;
            case 3:
            case 9:
                return null;
            case 4:
                updateLoadMoreStatus(4);
                WaterfallLayout waterfallLayout = this.waterfallLayout;
                if (waterfallLayout != null) {
                    waterfallLayout.s();
                }
                return null;
            case 5:
                if (jSONArray != null && jSONArray.size() > 0) {
                    Object obj = jSONArray.get(0);
                    if (obj == null) {
                        reloadRecycler(null, null);
                    } else if (obj instanceof JSONArray) {
                        reloadRecycler((JSONArray) obj, null);
                    }
                }
                return null;
            case 6:
                removeItemsByRef(jSONArray);
                return null;
            case 7:
                updateItemsByRef(jSONArray);
                return null;
            case 8:
                scrollTo(jSONArray);
                return null;
            default:
                return super.invokeRefMethod(str, jSONArray);
        }
    }

    public boolean isEnableLeftGapWhenSingleColumn() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1736152801") ? ((Boolean) iSurgeon.surgeon$dispatch("1736152801", new Object[]{this})).booleanValue() : this.enableLeftGapWhenSingleColumn;
    }

    public boolean isEnableVideoControl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1517255912") ? ((Boolean) iSurgeon.surgeon$dispatch("1517255912", new Object[]{this})).booleanValue() : this.videoControlConfig instanceof AHEVideoControlConfig;
    }

    public boolean isReachTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1875958635")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1875958635", new Object[]{this})).booleanValue();
        }
        WaterfallLayout waterfallLayout = this.waterfallLayout;
        if (waterfallLayout != null) {
            return waterfallLayout.f5866w;
        }
        return false;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeforeBindChildData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1964365228")) {
            iSurgeon.surgeon$dispatch("1964365228", new Object[]{this});
            return;
        }
        setOrientation(1);
        JSONArray jSONArray = this.dataSource;
        if (jSONArray == null || jSONArray.size() == 0) {
            b5.b.a("this.dataSource == null || this.dataSource.size() == 0");
        }
        super.onBeforeBindChildData();
        ArrayList<AHEWidgetNode> arrayList = this.itemWidgetNodes;
        if (arrayList != null && arrayList.size() != 0) {
            Iterator<AHEWidgetNode> it = this.itemWidgetNodes.iterator();
            while (it.hasNext()) {
                bindSpanCtx(it.next());
            }
            return;
        }
        JSONArray jSONArray2 = this.dataSource;
        if (jSONArray2 == null || jSONArray2.size() <= 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("生成的子节点为空，或者数量为 0 。 dataSource: ");
        JSONArray jSONArray3 = this.dataSource;
        sb2.append(jSONArray3 == null ? " null " : Integer.valueOf(jSONArray3.size()));
        trackError(230001, sb2.toString());
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBindEvent(Context context, View view, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1482928895")) {
            iSurgeon.surgeon$dispatch("-1482928895", new Object[]{this, context, view, Long.valueOf(j10)});
        } else {
            super.onBindEvent(context, view, j10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "993297111")) {
            iSurgeon.surgeon$dispatch("993297111", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        if (aHEWidgetNode instanceof AHERecyclerLayout) {
            super.onClone(aHEWidgetNode, z10);
            AHERecyclerLayout aHERecyclerLayout = (AHERecyclerLayout) aHEWidgetNode;
            this.columnCount = aHERecyclerLayout.columnCount;
            this.columnGap = aHERecyclerLayout.columnGap;
            this.disableBounces = aHERecyclerLayout.disableBounces;
            this.isOpenLoadMore = aHERecyclerLayout.isOpenLoadMore;
            this.loadMoreFailText = aHERecyclerLayout.loadMoreFailText;
            this.loadMoreLoadingText = aHERecyclerLayout.loadMoreLoadingText;
            this.loadMoreNoMoreDataText = aHERecyclerLayout.loadMoreNoMoreDataText;
            JSONArray jSONArray = aHERecyclerLayout.dataSource;
            this.dataSource = jSONArray;
            this.orientation = aHERecyclerLayout.orientation;
            this.itemWidgetNodes = aHERecyclerLayout.itemWidgetNodes;
            this.appearWidgets = aHERecyclerLayout.appearWidgets;
            this.disableBounces = aHERecyclerLayout.disableBounces;
            this.endReachedThreshold = aHERecyclerLayout.endReachedThreshold;
            this.isOpenLoadMore = aHERecyclerLayout.isOpenLoadMore;
            this.isOpenPullToRefresh = aHERecyclerLayout.isOpenPullToRefresh;
            this.leftGap = aHERecyclerLayout.leftGap;
            this.loadMoreTextColor = aHERecyclerLayout.loadMoreTextColor;
            this.loadMoreTextSize = aHERecyclerLayout.loadMoreTextSize;
            this.refreshLoadingText = aHERecyclerLayout.refreshLoadingText;
            this.refreshPullText = aHERecyclerLayout.refreshPullText;
            this.refreshReleaseText = aHERecyclerLayout.refreshReleaseText;
            this.rightGap = aHERecyclerLayout.rightGap;
            this.scrollListener = aHERecyclerLayout.scrollListener;
            this.exposureTimeFactor = aHERecyclerLayout.exposureTimeFactor;
            this.exposureSpaceFactor = aHERecyclerLayout.exposureSpaceFactor;
            l6.c cVar = aHERecyclerLayout.mExposeHelper;
            this.mExposeHelper = cVar;
            this.enableLeftGapWhenSingleColumn = aHERecyclerLayout.enableLeftGapWhenSingleColumn;
            this.defaultLoadMoreStatus = aHERecyclerLayout.defaultLoadMoreStatus;
            this.iAHERecyclerOnScrollToPos = aHERecyclerLayout.iAHERecyclerOnScrollToPos;
            this.enableTrackStayTime = aHERecyclerLayout.enableTrackStayTime;
            if (cVar != null) {
                cVar.i(jSONArray);
            }
            this.openPrefetch = aHERecyclerLayout.openPrefetch;
            this.preFetchBatchSize = aHERecyclerLayout.preFetchBatchSize;
            this.startReachedThreshold = aHERecyclerLayout.startReachedThreshold;
            this.needItemAnimation = aHERecyclerLayout.needItemAnimation;
            this.fixVerticalScrollConflict = aHERecyclerLayout.fixVerticalScrollConflict;
            this.videoControlConfig = aHERecyclerLayout.videoControlConfig;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1572254825")) {
            return (View) iSurgeon.surgeon$dispatch("-1572254825", new Object[]{this, context});
        }
        postEvent(new p4.c(5288680013941347641L));
        com.ahe.android.hybridengine.c cVarA = getAHERuntimeContext().v().d().a();
        WaterfallLayout.a aVar = new WaterfallLayout.a();
        AHENestedScrollerView aHENestedScrollerView = getAHERuntimeContext().T().getAHENestedScrollerView();
        if (aHENestedScrollerView != null) {
            aHENestedScrollerView.setFixVerticalScrollConflict(this.fixVerticalScrollConflict);
        }
        WaterfallLayout waterfallLayoutB = aVar.c(this.columnCount).d(this.columnGap).i(getMarginLeft()).j(getMarginRight()).h(this.leftGap).m(this.rightGap).e(this.disableBounces == 1).g(this.isOpenPullToRefresh == 1).l(new String[]{this.refreshPullText, this.refreshReleaseText, this.refreshLoadingText, "刷新完成"}).n(cVarA == null ? null : cVarA.d(getUserId())).a(aHENestedScrollerView).f(this.enableLeftGapWhenSingleColumn).k(this.needItemAnimation).b();
        this.waterfallLayout = waterfallLayoutB;
        View viewB = waterfallLayoutB.b(context);
        viewB.setTag(2131362109, this.waterfallLayout);
        com.ahe.android.hybridengine.widget.recycler.g gVar = new com.ahe.android.hybridengine.widget.recycler.g();
        gVar.f5900a = new p4.c(3436304507723682587L);
        gVar.f5901b = this;
        this.pullRefreshListener = gVar;
        com.ahe.android.hybridengine.widget.recycler.i iVar = new com.ahe.android.hybridengine.widget.recycler.i(this);
        this.scrollListener = iVar;
        if (cVarA != null) {
            iVar.b(cVarA.b(getUserId()));
            this.pullRefreshListener.c(cVarA.a(getUserId()));
        }
        this.waterfallLayout.m(this.pullRefreshListener);
        this.waterfallLayout.n(this.scrollListener);
        initExpose(this.waterfallLayout.f());
        initVideoPlayControl(this.waterfallLayout.f());
        return viewB;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:15:0x0053  */
    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean onEvent(p4.c cVar) {
        byte b10 = 2;
        boolean zUpdateAll = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "154324441")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("154324441", new Object[]{this, cVar})).booleanValue();
        }
        if (cVar instanceof p4.f) {
            p4.f fVar = (p4.f) cVar;
            if (fVar.h().equalsIgnoreCase("General")) {
                String strF = fVar.f();
                JSONObject jSONObjectG = fVar.g();
                if (jSONObjectG == null) {
                    return false;
                }
                FalcoAbilitySpan abilitySpanFromParams = getAbilitySpanFromParams(jSONObjectG);
                c5.a.p(abilitySpanFromParams, MSG_METHOD_UPDATE_CURRENT, "start");
                strF.getClass();
                switch (strF.hashCode()) {
                    case -1707443332:
                        if (!strF.equals(MSG_METHOD_UPDATE_ALL)) {
                            b10 = -1;
                        } else {
                            b10 = 0;
                        }
                        break;
                    case -1480617174:
                        if (!strF.equals(MSG_METHOD_APPEND_ITEMS)) {
                            b10 = -1;
                        } else {
                            b10 = 1;
                        }
                        break;
                    case -961930359:
                        if (!strF.equals(MSG_METHOD_REFRESH_DATA)) {
                            b10 = -1;
                        }
                        break;
                    case -928394283:
                        if (!strF.equals(MSG_METHOD_INSERT_ITEMS_BY_OFFSET)) {
                            b10 = -1;
                        } else {
                            b10 = 3;
                        }
                        break;
                    case -716288199:
                        if (!strF.equals(MSG_METHOD_DELETE_ITEMS)) {
                            b10 = -1;
                        } else {
                            b10 = 4;
                        }
                        break;
                    case -167911717:
                        if (!strF.equals(MSG_METHOD_UPDATE_ITEMS)) {
                            b10 = -1;
                        } else {
                            b10 = 5;
                        }
                        break;
                    case -158657332:
                        if (!strF.equals(MSG_METHOD_UPDATE_STYLE)) {
                            b10 = -1;
                        } else {
                            b10 = 6;
                        }
                        break;
                    case 302385899:
                        if (!strF.equals(MSG_METHOD_INSERT_ITEMS)) {
                            b10 = -1;
                        } else {
                            b10 = 7;
                        }
                        break;
                    case 856316372:
                        if (!strF.equals(MSG_METHOD_UPDATE_CURRENT)) {
                            b10 = -1;
                        } else {
                            b10 = 8;
                        }
                        break;
                    case 1063350079:
                        if (!strF.equals(MSG_METHOD_PULL_TO_REFRESH)) {
                            b10 = -1;
                        } else {
                            b10 = 9;
                        }
                        break;
                    case 1160462711:
                        if (!strF.equals(MSG_METHOD_LOAD_MORE)) {
                            b10 = -1;
                        } else {
                            b10 = 10;
                        }
                        break;
                    case 1955628864:
                        if (!strF.equals(MSG_METHOD_MODIFY_CURRENT_ITEM_DATA)) {
                            b10 = -1;
                        } else {
                            b10 = 11;
                        }
                        break;
                    default:
                        b10 = -1;
                        break;
                }
                switch (b10) {
                    case 0:
                        zUpdateAll = updateAll(jSONObjectG, abilitySpanFromParams);
                        break;
                    case 1:
                        zUpdateAll = appendItems(jSONObjectG, abilitySpanFromParams);
                        break;
                    case 2:
                        zUpdateAll = refreshData(jSONObjectG);
                        break;
                    case 3:
                        zUpdateAll = insertItemsByOffset(jSONObjectG, abilitySpanFromParams);
                        break;
                    case 4:
                        zUpdateAll = deleteItems(jSONObjectG);
                        break;
                    case 5:
                        zUpdateAll = updateItems(jSONObjectG);
                        break;
                    case 6:
                        zUpdateAll = updateStyle(jSONObjectG);
                        break;
                    case 7:
                        zUpdateAll = insertItems(jSONObjectG, abilitySpanFromParams);
                        break;
                    case 8:
                        zUpdateAll = updateCurrent(jSONObjectG, (FalcoSpan) abilitySpanFromParams);
                        break;
                    case 9:
                        zUpdateAll = onRefresh(jSONObjectG);
                        break;
                    case 10:
                        zUpdateAll = onLoadMore(jSONObjectG);
                        break;
                    case 11:
                        zUpdateAll = updateCurrent(jSONObjectG, true, (FalcoSpan) abilitySpanFromParams);
                        break;
                }
                c5.a.p(abilitySpanFromParams, strF, "end " + zUpdateAll);
                c5.a.k(abilitySpanFromParams);
                return zUpdateAll;
            }
        }
        return super.onEvent(cVar);
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "659121610")) {
            iSurgeon.surgeon$dispatch("659121610", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            super.onLayout(z10, i10, i11, i12, i13);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout
    public void onLoadMore() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-272757127")) {
            iSurgeon.surgeon$dispatch("-272757127", new Object[]{this});
        } else {
            updateLoadMoreStatus(2);
            postOnLoadMoreEvent();
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1355843176")) {
            iSurgeon.surgeon$dispatch("-1355843176", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            removeAllChild();
            super.onMeasure(i10, i11);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        RecyclerView recyclerViewF;
        com.ahe.android.hybridengine.widget.recycler.h hVar;
        boolean z10;
        com.ahe.android.hybridengine.widget.recycler.h hVar2;
        com.ahe.android.hybridengine.widget.recycler.h hVar3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "487435587")) {
            iSurgeon.surgeon$dispatch("487435587", new Object[]{this, context, view});
            return;
        }
        getAHERuntimeContext().v().e().c();
        super.onRenderView(context, view);
        if (view == null) {
            return;
        }
        if (getChildrenCount() > 0) {
            AHEWidgetNode aHEWidgetNodeB0 = getAHERuntimeContext().b0();
            if (aHEWidgetNodeB0 == null) {
                return;
            }
            aHEWidgetNodeB0.removeAllChild();
            removeAllChild();
        }
        if (this.waterfallLayout == null) {
            Object tag = view.getTag(2131362109);
            if (tag instanceof WaterfallLayout) {
                this.waterfallLayout = (WaterfallLayout) tag;
            }
        }
        if (this.scrollListener == null) {
            initScrollListener();
        }
        WaterfallLayout waterfallLayout = this.waterfallLayout;
        if (waterfallLayout != null && (recyclerViewF = waterfallLayout.f()) != null) {
            com.ahe.android.hybridengine.widget.recycler.h hVar4 = (com.ahe.android.hybridengine.widget.recycler.h) recyclerViewF.getAdapter();
            if (hVar4 == null) {
                if (isOpenPrefetch()) {
                    com.ahe.android.hybridengine.widget.recycler.f fVar = new com.ahe.android.hybridengine.widget.recycler.f(context, this.isOpenLoadMore == 1);
                    fVar.R(this.preFetchBatchSize);
                    hVar3 = fVar;
                } else {
                    hVar3 = new com.ahe.android.hybridengine.widget.recycler.h(context, this.isOpenLoadMore == 1);
                }
                reInitAdapter(hVar3);
            } else {
                this.waterfallLayout.j(this.columnCount, this.columnGap, this.leftGap, this.rightGap, getPaddingLeft(), getPaddingRight(), getPaddingTop(), getPaddingBottom(), getMarginLeft(), getMarginRight(), this.isOpenPullToRefresh == 1, new String[]{this.refreshPullText, this.refreshReleaseText, this.refreshLoadingText, "刷新完成"}, this.disableBounces == 1, this.enableLeftGapWhenSingleColumn);
                if (hVar4 instanceof com.ahe.android.hybridengine.widget.recycler.f) {
                    if (isOpenPrefetch()) {
                        ((com.ahe.android.hybridengine.widget.recycler.f) hVar4).R(this.preFetchBatchSize);
                        z10 = true;
                        hVar2 = hVar4;
                    } else {
                        hVar = new com.ahe.android.hybridengine.widget.recycler.h(context, this.isOpenLoadMore == 1);
                        z10 = false;
                        hVar2 = hVar;
                    }
                } else if (isOpenPrefetch()) {
                    com.ahe.android.hybridengine.widget.recycler.f fVar2 = new com.ahe.android.hybridengine.widget.recycler.f(context, this.isOpenLoadMore == 1);
                    fVar2.R(this.preFetchBatchSize);
                    hVar = fVar2;
                    z10 = false;
                    hVar2 = hVar;
                } else {
                    z10 = true;
                    hVar2 = hVar4;
                }
                if (z10) {
                    hVar2.B(this.itemWidgetNodes);
                    hVar2.J(this);
                    hVar2.C(this.loadMoreFailText);
                    hVar2.D(this.loadMoreLoadingText);
                    hVar2.E(this.loadMoreNoMoreDataText);
                    hVar2.F(this.loadMoreTextColor);
                    hVar2.H(this.loadMoreTextSize);
                    hVar2.I(this.isOpenLoadMore == 1);
                    hVar2.notifyDataSetChanged();
                } else {
                    this.waterfallLayout.i(recyclerViewF, context);
                    reInitAdapter(hVar2);
                }
            }
            recyclerViewF.setTag(AHEWidgetNode.TAG_WIDGET_NODE, this);
        }
        if (getExposeHelper() != null) {
            this.mExposeHelper.i(this.dataSource);
        }
        com.ahe.android.hybridengine.widget.recycler.i iVar = this.scrollListener;
        if (iVar != null) {
            iVar.c();
        }
        initOnTouchListener();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetDoubleAttribute(long j10, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1605794949")) {
            iSurgeon.surgeon$dispatch("1605794949", new Object[]{this, Long.valueOf(j10), Double.valueOf(d10)});
        } else if (j10 == AHERECYCLERLAYOUT_EXPOSURESPACEFACTOR) {
            this.exposureSpaceFactor = d10;
        } else {
            super.onSetDoubleAttribute(j10, d10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "409810950")) {
            iSurgeon.surgeon$dispatch("409810950", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == 4480460401770252962L) {
            this.columnCount = i10;
            return;
        }
        if (j10 == AHERECYCLERLAYOUT_COLUMNGAP) {
            this.columnGap = i10;
            return;
        }
        if (j10 == AHERECYCLERLAYOUT_DISABLEBOUNCES) {
            this.disableBounces = i10;
            return;
        }
        if (j10 == AHERECYCLERLAYOUT_ENDREACHEDTHRESHOLD) {
            this.endReachedThreshold = i10;
            return;
        }
        if (j10 == 2380170249149374095L) {
            this.isOpenLoadMore = i10;
            return;
        }
        if (j10 == AHERECYCLERLAYOUT_ISOPENPULLTOREFRESH) {
            this.isOpenPullToRefresh = i10;
            return;
        }
        if (j10 == AHERECYCLERLAYOUT_LEFTGAP) {
            this.leftGap = i10;
            return;
        }
        if (j10 == AHERECYCLERLAYOUT_LOADMORETEXTCOLOR) {
            this.loadMoreTextColor = i10;
            return;
        }
        if (j10 == AHERECYCLERLAYOUT_LOADMORETEXTSIZE) {
            this.loadMoreTextSize = i10;
            return;
        }
        if (j10 == AHERECYCLERLAYOUT_RIGHTGAP) {
            this.rightGap = i10;
            return;
        }
        if (j10 == AHERECYCLERLAYOUT_ENABLELEFTGAPWHENSINGLECOLUMN) {
            this.enableLeftGapWhenSingleColumn = i10 != 0;
            return;
        }
        if (j10 == AHERECYCLERLAYOUT_DEFAULTLOADMORESTATUS) {
            this.defaultLoadMoreStatus = i10;
            return;
        }
        if (j10 == AHERECYCLERLAYOUT_ENABLETRACKSTAYTIME) {
            this.enableTrackStayTime = i10 == 1;
            return;
        }
        if (j10 == AHERECYCLERLAYOUT_OPENPREFETCH) {
            this.openPrefetch = i10;
            return;
        }
        if (j10 == AHERECYCLERLAYOUT_PREFETCHBATCHSIZE) {
            this.preFetchBatchSize = i10;
            return;
        }
        if (j10 == AHERECYCLERLAYOUT_STARTREACHEDTHRESHOLD) {
            this.startReachedThreshold = i10;
            return;
        }
        if (j10 == AHERECYCLERLAYOUT_NEEDITEMANIMATION) {
            this.needItemAnimation = i10 == 1;
        } else if (j10 == AHERECYCLERLAYOUT_FIXVERTICALSCROLLCONFLICT) {
            this.fixVerticalScrollConflict = i10 == 1;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetListAttribute(long j10, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1688976364")) {
            iSurgeon.surgeon$dispatch("-1688976364", new Object[]{this, Long.valueOf(j10), jSONArray});
        } else if (j10 != -5948810534719014123L) {
            super.onSetListAttribute(j10, jSONArray);
        } else {
            this.dataSource = jSONArray;
            this.propertyInitFlag |= 2;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetLongAttribute(long j10, long j11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2122042698")) {
            iSurgeon.surgeon$dispatch("-2122042698", new Object[]{this, Long.valueOf(j10), Long.valueOf(j11)});
        } else if (j10 == AHERECYCLERLAYOUT_EXPOSURETIMEFACTOR) {
            this.exposureTimeFactor = j11;
        } else {
            super.onSetLongAttribute(j10, j11);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetObjAttribute(long j10, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1238285105")) {
            iSurgeon.surgeon$dispatch("1238285105", new Object[]{this, Long.valueOf(j10), obj});
        } else if (j10 == -7801350391660369312L) {
            this.videoControlConfig = obj;
        } else {
            super.onSetObjAttribute(j10, obj);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "779474979")) {
            iSurgeon.surgeon$dispatch("779474979", new Object[]{this, Long.valueOf(j10), str});
            return;
        }
        if (j10 == 7321446999712924516L) {
            this.loadMoreFailText = str;
            return;
        }
        if (j10 == -3963239569560963927L) {
            this.loadMoreLoadingText = str;
            return;
        }
        if (j10 == -7969714938924101192L) {
            this.loadMoreNoMoreDataText = str;
            return;
        }
        if (j10 == -7199229155167727177L) {
            this.orientation = str;
            return;
        }
        if (j10 == AHERECYCLERLAYOUT_REFRESHLOADINGTEXT) {
            this.refreshLoadingText = str;
            return;
        }
        if (j10 == AHERECYCLERLAYOUT_REFRESHPULLTEXT) {
            this.refreshPullText = str;
        } else if (j10 == AHERECYCLERLAYOUT_REFRESHRELEASETEXT) {
            this.refreshReleaseText = str;
        } else {
            super.onSetStringAttribute(j10, str);
        }
    }

    public void postOnStartReachedEvent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1466887764")) {
            iSurgeon.surgeon$dispatch("-1466887764", new Object[]{this});
        } else {
            postEvent(new p4.c(AHERECYCLERLAYOUT_ONSTARTREACHED));
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public AHEWidgetNode queryWTByAutoId(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1554976584") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1554976584", new Object[]{this, Integer.valueOf(i10)}) : super.queryWTByAutoId(i10);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public AHEWidgetNode queryWTByUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1675140005") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1675140005", new Object[]{this, str}) : super.queryWTByUserId(str);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout
    public boolean refreshAllItems() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1051438017")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1051438017", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public boolean refreshCurrentNode(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2001050969")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2001050969", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if (!(aHEWidgetNode instanceof AHETemplateWidgetNode) || aHEWidgetNode.getAHERuntimeContext().X() == null) {
            aHEWidgetNode.getAHERuntimeContext().t();
        }
        AHETemplateWidgetNode parentTemplateWidgetNode = getParentTemplateWidgetNode(aHEWidgetNode);
        if (parentTemplateWidgetNode == null) {
            return false;
        }
        int iIndexOf = this.itemWidgetNodes.indexOf(parentTemplateWidgetNode);
        if (iIndexOf < 0) {
            trackError(230007, "index: " + iIndexOf);
            return false;
        }
        b5.b.e(" updateCurrent 获取到的index 为" + iIndexOf);
        refresh(REFRESH_TYPE_PART, iIndexOf, 1, MSG_METHOD_UPDATE_CURRENT);
        return true;
    }

    public void resumeStayTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-267037408")) {
            iSurgeon.surgeon$dispatch("-267037408", new Object[]{this});
            return;
        }
        if (getExposeHelper() != null) {
            getExposeHelper().h();
        }
        try {
            AHERecyclerLayout currentChildRecyclerLayout = getCurrentChildRecyclerLayout();
            if (currentChildRecyclerLayout == null) {
                return;
            }
            currentChildRecyclerLayout.resumeStayTime();
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }

    public void scrollToPosForAbility(boolean z10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-429590567")) {
            iSurgeon.surgeon$dispatch("-429590567", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10)});
            return;
        }
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView == null) {
            return;
        }
        ((StaggeredGridLayoutManager) recyclerView.getLayoutManager()).scrollToPositionWithOffset(i10, 0);
        com.ahe.android.hybridengine.widget.recycler.c cVar = this.iAHERecyclerOnScrollToPos;
        if (cVar != null) {
            cVar.a();
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void sendBroadcastEvent(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "666003083")) {
            iSurgeon.surgeon$dispatch("666003083", new Object[]{this, cVar});
        } else {
            super.sendBroadcastEvent(cVar);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void setBackground(View view) {
        View view2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1197449611")) {
            iSurgeon.surgeon$dispatch("1197449611", new Object[]{this, view});
            return;
        }
        if (this.waterfallLayout == null && view != null) {
            Object tag = view.getTag(2131362109);
            if (tag instanceof WaterfallLayout) {
                this.waterfallLayout = (WaterfallLayout) tag;
            }
        }
        if (this.waterfallLayout == null) {
            view2 = view;
        } else if (hasCornerRadius()) {
            WaterfallLayout.b bVar = new WaterfallLayout.b();
            if (getCornerRadius() > 0) {
                bVar.e(view, getCornerRadius());
                view2 = view;
            } else {
                view2 = view;
                bVar.f(view2, getCornerRadiusLeftTop(), getCornerRadiusRightTop(), getCornerRadiusLeftBottom(), getCornerRadiusRightBottom());
            }
            this.waterfallLayout.l(bVar);
        } else {
            view2 = view;
            com.ahe.android.hybridengine.view.i iVarC = this.waterfallLayout.c();
            if (iVarC != null) {
                iVarC.e(view2, 0.0f);
            }
        }
        super.setBackground(view2);
    }

    public void setIAHERecyclerOnScrollToPos(com.ahe.android.hybridengine.widget.recycler.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1118882121")) {
            iSurgeon.surgeon$dispatch("1118882121", new Object[]{this, cVar});
        } else {
            this.iAHERecyclerOnScrollToPos = cVar;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout
    public void setScrollPosition(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1316533732")) {
            iSurgeon.surgeon$dispatch("1316533732", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.scrollPosition = i10;
        }
    }

    public void setStartReachedThreshold(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1113650999")) {
            iSurgeon.surgeon$dispatch("-1113650999", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.startReachedThreshold = i10;
        }
    }

    public void trackError(int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-902132265")) {
            iSurgeon.surgeon$dispatch("-902132265", new Object[]{this, Integer.valueOf(i10), str});
            return;
        }
        StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(str, " rlId: ");
        sbB.append(getUserId());
        trackError(i10, sbB.toString(), "AHE_RECYCLER", "AHE_RECYCLER_ERROR");
    }

    public void triggerExposure() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "409162072")) {
            iSurgeon.surgeon$dispatch("409162072", new Object[]{this});
            return;
        }
        if (getExposeHelper() != null) {
            getExposeHelper().d();
        }
        try {
            AHERecyclerLayout currentChildRecyclerLayout = getCurrentChildRecyclerLayout();
            if (currentChildRecyclerLayout != null && currentChildRecyclerLayout != this) {
                currentChildRecyclerLayout.triggerExposure();
            }
        } catch (Throwable th2) {
            b5.a.d(TAG, "triggerExposure ", th2);
        }
    }

    public void triggerOnStickyChange(int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1091613384")) {
            iSurgeon.surgeon$dispatch("-1091613384", new Object[]{this, Integer.valueOf(i10), Boolean.valueOf(z10)});
            return;
        }
        p4.c cVar = new p4.c(2228800223520853672L);
        HashMap map = new HashMap();
        map.put("index", s4.d.G(i10));
        map.put(StickyScrollableLayout.STICKY_TAG, s4.d.C(z10));
        cVar.d(map);
        postEvent(cVar);
    }

    public void triggerScrollToWhenScrollByFinish(RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1413763569")) {
            iSurgeon.surgeon$dispatch("1413763569", new Object[]{this, recyclerView});
        } else if (this.mShouldScroll) {
            this.mShouldScroll = false;
            smoothMoveToPosition(recyclerView, this.mToPosition);
        }
    }

    public void triggerStayTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1306970425")) {
            iSurgeon.surgeon$dispatch("1306970425", new Object[]{this});
            return;
        }
        if (getExposeHelper() != null) {
            getExposeHelper().e();
        }
        try {
            AHERecyclerLayout currentChildRecyclerLayout = getCurrentChildRecyclerLayout();
            if (currentChildRecyclerLayout == null) {
                return;
            }
            currentChildRecyclerLayout.triggerStayTime();
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout
    public boolean updateItem(int i10, @Nullable org.json.JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641388406")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("641388406", new Object[]{this, Integer.valueOf(i10), jSONObject})).booleanValue();
        }
        return false;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout
    public boolean updateLoadMoreStatus(int i10) {
        RecyclerView recyclerViewF;
        com.ahe.android.hybridengine.widget.recycler.h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "230518058")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("230518058", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        WaterfallLayout waterfallLayout = this.waterfallLayout;
        if (waterfallLayout == null || (recyclerViewF = waterfallLayout.f()) == null || (hVar = (com.ahe.android.hybridengine.widget.recycler.h) recyclerViewF.getAdapter()) == null) {
            return false;
        }
        hVar.K(i10);
        return true;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void updateRefreshType(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "699238392")) {
            iSurgeon.surgeon$dispatch("699238392", new Object[]{this, Integer.valueOf(i10)});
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

    private void refresh(String str, int i10, int i11, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "434502608")) {
            iSurgeon.surgeon$dispatch("434502608", new Object[]{this, str, Integer.valueOf(i10), Integer.valueOf(i11), str2});
        } else {
            refresh(false, str, i10, i11, str2, true);
        }
    }

    private void updateItemWithData(JSONObject jSONObject, int i10, FalcoSpan falcoSpan) {
        AHEWidgetNode aHEWidgetNodeGenerateItemWithData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1077798380")) {
            iSurgeon.surgeon$dispatch("-1077798380", new Object[]{this, jSONObject, Integer.valueOf(i10), falcoSpan});
            return;
        }
        JSONArray jSONArray = this.dataSource;
        if (jSONArray != null && i10 >= 0 && i10 < jSONArray.size()) {
            this.dataSource.set(i10, jSONObject);
        }
        ArrayList<AHEWidgetNode> arrayList = this.itemWidgetNodes;
        if (arrayList == null || i10 < 0 || i10 >= arrayList.size() || (aHEWidgetNodeGenerateItemWithData = generateItemWithData(jSONObject, this.originWidgetNodes, i10, falcoSpan)) == null) {
            return;
        }
        this.itemWidgetNodes.set(i10, aHEWidgetNodeGenerateItemWithData);
    }

    private boolean updateWithActions(JSONArray jSONArray, int i10, boolean z10, FalcoSpan falcoSpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1825555200")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1825555200", new Object[]{this, jSONArray, Integer.valueOf(i10), Boolean.valueOf(z10), falcoSpan})).booleanValue();
        }
        if (i10 < 0 || i10 >= this.dataSource.size()) {
            StringBuilder sbA = androidx.core.app.q.a(i10, "index: ", " dataSource.size() ");
            sbA.append(this.dataSource.size());
            trackError(230004, sbA.toString());
            return false;
        }
        ArrayList<AHEWidgetNode> arrayList = this.itemWidgetNodes;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Object obj = this.dataSource.get(i10);
        for (Object obj2 : jSONArray) {
            if (!(obj2 instanceof JSONObject)) {
                return false;
            }
            JSONObject jSONObject = (JSONObject) obj2;
            String string = jSONObject.getString(PATH_OPERATOR);
            if (TextUtils.isEmpty(string)) {
                return false;
            }
            String string2 = jSONObject.getString(PATH_KEY);
            if (TextUtils.isEmpty(string2)) {
                return false;
            }
            Object obj3 = jSONObject.get(PATH_VALUE);
            ArrayDeque arrayDeque = new ArrayDeque();
            parseFieldNamePathQueue(string2, arrayDeque);
            Object obj4 = obj;
            while (!arrayDeque.isEmpty()) {
                String str = (String) arrayDeque.poll();
                if (arrayDeque.isEmpty()) {
                    if (!(obj4 instanceof JSONObject)) {
                        return false;
                    }
                    string.getClass();
                    switch (string) {
                        case "modify":
                            ((JSONObject) obj4).put(str, obj3);
                            if (!z10) {
                                updateItemWithData((JSONObject) obj, i10, falcoSpan);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "remove":
                            ((JSONObject) obj4).remove(str);
                            if (!z10) {
                                updateItemWithData((JSONObject) obj, i10, falcoSpan);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "merge":
                            Object obj5 = ((JSONObject) obj4).get(str);
                            if (!(obj5 instanceof JSONObject) || !(obj3 instanceof JSONObject)) {
                                return false;
                            }
                            ((JSONObject) obj5).putAll((JSONObject) obj3);
                            if (!z10) {
                                updateItemWithData((JSONObject) obj, i10, falcoSpan);
                            }
                            break;
                            break;
                        default:
                            return false;
                    }
                } else {
                    if (!(obj4 instanceof JSONObject)) {
                        return false;
                    }
                    obj4 = ((JSONObject) obj4).get(str);
                }
            }
        }
        return true;
    }

    public void resetLoadMoreStatus(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1973885096")) {
            iSurgeon.surgeon$dispatch("1973885096", new Object[]{this, Integer.valueOf(i10)});
        } else {
            updateLoadMoreStatus(i10);
        }
    }

    public void updateItem(AHETemplateWidgetNode aHETemplateWidgetNode) {
        ArrayList<AHEWidgetNode> arrayList;
        int iIndexOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1726947707")) {
            iSurgeon.surgeon$dispatch("-1726947707", new Object[]{this, aHETemplateWidgetNode});
            return;
        }
        if (aHETemplateWidgetNode == null || (arrayList = this.itemWidgetNodes) == null || (iIndexOf = arrayList.indexOf(aHETemplateWidgetNode)) < 0 || aHETemplateWidgetNode.getAHERuntimeContext() == null || !(aHETemplateWidgetNode.getAHERuntimeContext().X() instanceof JSONObject)) {
            return;
        }
        updateItemWithData((JSONObject) aHETemplateWidgetNode.getAHERuntimeContext().X(), iIndexOf, null);
        refresh();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:8:0x0032  */
    private boolean onLoadMore(@NonNull JSONObject jSONObject) {
        byte b10 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1888641125")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1888641125", new Object[]{this, jSONObject})).booleanValue();
        }
        String string = jSONObject.getString(AHEScrollableLayout.MSG_PROPERTY_status);
        string.getClass();
        switch (string.hashCode()) {
            case -1884319283:
                if (!string.equals(LOAD_MORE_STOPED)) {
                    b10 = -1;
                } else {
                    b10 = 0;
                }
                break;
            case -1281977283:
                if (!string.equals(LOAD_MORE_FAIL_STRING)) {
                    b10 = -1;
                }
                break;
            case -1040845642:
                if (!string.equals(LOAD_MORE_NO_DATA_STRING)) {
                    b10 = -1;
                } else {
                    b10 = 2;
                }
                break;
            case 96634189:
                if (!string.equals(LOAD_MORE_EMPTY)) {
                    b10 = -1;
                } else {
                    b10 = 3;
                }
                break;
            case 336650556:
                if (!string.equals(LOAD_MORE_LOADING_STRING)) {
                    b10 = -1;
                } else {
                    b10 = 4;
                }
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return updateLoadMoreStatus(4);
            case 1:
                return updateLoadMoreStatus(3);
            case 2:
                return updateLoadMoreStatus(5);
            case 3:
                return updateLoadMoreStatus(6);
            case 4:
                return updateLoadMoreStatus(2);
            default:
                return false;
        }
    }

    private void refresh(String str, int i10, int i11, String str2, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "584724740")) {
            iSurgeon.surgeon$dispatch("584724740", new Object[]{this, str, Integer.valueOf(i10), Integer.valueOf(i11), str2, Boolean.valueOf(z10)});
        } else {
            refresh(false, str, i10, i11, str2, z10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    private void refresh(boolean z10, String str, int i10, int i11, String str2, boolean z11) {
        Throwable th2;
        AHERecyclerLayout aHERecyclerLayout;
        int i12;
        int i13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1597482728")) {
            iSurgeon.surgeon$dispatch("1597482728", new Object[]{this, Boolean.valueOf(z10), str, Integer.valueOf(i10), Integer.valueOf(i11), str2, Boolean.valueOf(z11)});
            return;
        }
        try {
            if (this.waterfallLayout != null) {
                triggerExposure();
                this.waterfallLayout.p(false);
                RecyclerView recyclerViewF = this.waterfallLayout.f();
                if (recyclerViewF != null) {
                    RecyclerView.Adapter adapter = recyclerViewF.getAdapter();
                    if (adapter instanceof com.ahe.android.hybridengine.widget.recycler.h) {
                        if (recyclerViewF.getScrollState() == 0) {
                            try {
                                if (!recyclerViewF.isComputingLayout()) {
                                    if (z10) {
                                        ((com.ahe.android.hybridengine.widget.recycler.h) adapter).B(this.itemWidgetNodes);
                                    }
                                    i12 = i10;
                                    i13 = i11;
                                    notifyData(adapter, str, i12, i13, str2);
                                    aHERecyclerLayout = this;
                                } else {
                                    aHERecyclerLayout = this;
                                    try {
                                        i12 = i10;
                                        i13 = i11;
                                        s5.c.m(aHERecyclerLayout.new b(z10, (com.ahe.android.hybridengine.widget.recycler.h) adapter, str, i10, i11, str2));
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                }
                                s5.c.l(100L, new c());
                            } catch (Throwable th4) {
                                th2 = th4;
                            }
                        } else {
                            aHERecyclerLayout = this;
                            i12 = i10;
                            i13 = i11;
                            s5.c.m(aHERecyclerLayout.new b(z10, (com.ahe.android.hybridengine.widget.recycler.h) adapter, str, i10, i11, str2));
                            s5.c.l(100L, new c());
                        }
                    }
                    th2 = th;
                    n4.a.b(th2);
                    return;
                }
                return;
            }
            aHERecyclerLayout = this;
            i12 = i10;
            i13 = i11;
            if (getExposeHelper() != null) {
                aHERecyclerLayout.mExposeHelper.i(aHERecyclerLayout.dataSource);
            }
            if (z11) {
                rebuildMapping(true, i12, i13);
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    private void rebuildMapping(boolean z10, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1650241228")) {
            iSurgeon.surgeon$dispatch("-1650241228", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        b5.a.f("shandian", androidx.emoji2.text.flatbuffer.d.a(i10, i11, "rebuildMapping startIndex ", "  count "));
        if (i10 < 0) {
            rebuildMapping(z10);
        } else {
            ArrayList<AHEWidgetNode> arrayList = this.itemWidgetNodes;
            if (arrayList == null || arrayList.size() <= 0 || this.itemWidgetNodes.size() <= i10) {
                return;
            }
            int size = this.itemWidgetNodes.size();
            while (i10 < size) {
                AHEWidgetNode aHEWidgetNode = this.itemWidgetNodes.get(i10);
                if (aHEWidgetNode instanceof AHETemplateWidgetNode) {
                    if (!TextUtils.isEmpty(aHEWidgetNode.getUserId())) {
                        this.cellUserId2PositionMap.put(aHEWidgetNode.getUserId(), Integer.valueOf(i10));
                    }
                    if (z10) {
                        ((AHETemplateWidgetNode) aHEWidgetNode).dataIndex = i10;
                    }
                }
                i10++;
            }
        }
        this.cellUserId2PositionMap.clear();
        ArrayList<AHEWidgetNode> arrayList2 = this.itemWidgetNodes;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        int size2 = this.itemWidgetNodes.size();
        for (int i12 = 0; i12 < size2; i12++) {
            AHEWidgetNode aHEWidgetNode2 = this.itemWidgetNodes.get(i12);
            if (aHEWidgetNode2 instanceof AHETemplateWidgetNode) {
                if (!TextUtils.isEmpty(aHEWidgetNode2.getUserId())) {
                    this.cellUserId2PositionMap.put(aHEWidgetNode2.getUserId(), Integer.valueOf(i12));
                }
                if (z10) {
                    ((AHETemplateWidgetNode) aHEWidgetNode2).dataIndex = i12;
                }
            }
        }
    }

    private boolean updateCurrent(JSONObject jSONObject, FalcoSpan falcoSpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-354609977") ? ((Boolean) iSurgeon.surgeon$dispatch("-354609977", new Object[]{this, jSONObject, falcoSpan})).booleanValue() : updateCurrent(jSONObject, false, falcoSpan);
    }

    public boolean updateCurrent(AHEWidgetNode aHEWidgetNode) {
        JSONObject jSONObjectT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1105830227")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1105830227", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if ((aHEWidgetNode instanceof AHETemplateWidgetNode) && aHEWidgetNode.getAHERuntimeContext().X() != null) {
            jSONObjectT = (JSONObject) aHEWidgetNode.getAHERuntimeContext().X();
        } else {
            jSONObjectT = aHEWidgetNode.getAHERuntimeContext().t();
        }
        return updateCurrent(aHEWidgetNode, jSONObjectT);
    }

    public boolean updateCurrent(AHEWidgetNode aHEWidgetNode, JSONObject jSONObject, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-63020169")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-63020169", new Object[]{this, aHEWidgetNode, jSONObject, Boolean.valueOf(z10)})).booleanValue();
        }
        AHETemplateWidgetNode parentTemplateWidgetNode = getParentTemplateWidgetNode(aHEWidgetNode);
        if (parentTemplateWidgetNode == null) {
            return false;
        }
        int iIndexOf = this.itemWidgetNodes.indexOf(parentTemplateWidgetNode);
        if (iIndexOf < 0) {
            trackError(230005, "index: " + iIndexOf);
            return false;
        }
        b5.b.e(" updateCurrent 获取到的index 为" + iIndexOf);
        updateItemWithData(jSONObject, iIndexOf);
        if (!z10) {
            refresh(REFRESH_TYPE_PART, iIndexOf, 1, MSG_METHOD_UPDATE_CURRENT, false);
        }
        return true;
    }

    public boolean updateCurrent(AHEWidgetNode aHEWidgetNode, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1526055035") ? ((Boolean) iSurgeon.surgeon$dispatch("-1526055035", new Object[]{this, aHEWidgetNode, jSONObject})).booleanValue() : updateCurrent(aHEWidgetNode, jSONObject, false);
    }
}
