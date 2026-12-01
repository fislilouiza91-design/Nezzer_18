package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.view.AHEGridLayoutManager;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEScrollableLayout extends AHEScrollerLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHESCROLLABLELAYOUT_COLUMNCOUNT = 4480460401770252962L;
    public static final long AHESCROLLABLELAYOUT_ISOPENLOADMORE = 2380170249149374095L;
    public static final long AHESCROLLABLELAYOUT_LOADMOREFAILTEXT = 7321446999712924516L;
    public static final long AHESCROLLABLELAYOUT_LOADMORELOADINGTEXT = -3963239569560963927L;
    public static final long AHESCROLLABLELAYOUT_LOADMORENOMOREDATATEXT = -7969714938924101192L;
    public static final long AHESCROLLABLELAYOUT_PRELOADITEMCOUNT = -7119500793674581393L;
    public static final long AHESCROLLABLELAYOUT_SCROLLABLELAYOUT = -211546880150949743L;
    private static final int DEFAULT_COLUMN_COUNT = 1;
    private static final int DEFAULT_PRELOAD_COUNT = 3;
    public static final int LOAD_MORE_END = 4;
    public static final String LOAD_MORE_END_STRING = "LOAD_MORE_END";
    public static final int LOAD_MORE_FAIL = 3;
    public static final String LOAD_MORE_FAIL_STRING = "LOAD_MORE_FAIL";
    public static final int LOAD_MORE_IDLE = 1;
    public static final String LOAD_MORE_IDLE_STRING = "LOAD_MORE_IDLE";
    public static final int LOAD_MORE_LOADING = 2;
    public static final String LOAD_MORE_LOADING_STRING = "LOAD_MORE_LOADING";
    public static final int LOAD_MORE_NO_DATA = 5;
    public static final String LOAD_MORE_NO_DATA_STRING = "LOAD_MORE_NO_DATA";
    public static final String MSG_METHOD_appendData = "AHEScrollableLayout#appendData";
    public static final String MSG_METHOD_updateLoadMoreStatus = "AHEScrollableLayout#updateLoadMoreStatus";
    public static final String MSG_PROPERTY_data = "data";
    public static final String MSG_PROPERTY_status = "status";
    private List<AHEWidgetNode> originChildren;
    private String loadMoreFailText = "太火爆啦，点我再尝试下吧";
    private String loadMoreLoadingText = CodeInputView.EMPTY_TEXT;
    private String loadMoreNoMoreDataText = "亲，已经到底了哦";
    private int columnCount = 1;
    private boolean isOpenLoadMore = true;
    private int preLoadItemCount = 3;

    @WidgetNode(id = AHEScrollableLayout.AHESCROLLABLELAYOUT_SCROLLABLELAYOUT)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "813528842") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("813528842", new Object[]{this, obj}) : new AHEScrollableLayout();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface LoadMoreStatus {
    }

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHENativeRecyclerView f5575a;

        public a(AHENativeRecyclerView aHENativeRecyclerView) {
            this.f5575a = aHENativeRecyclerView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-34280479")) {
                iSurgeon.surgeon$dispatch("-34280479", new Object[]{this});
            } else {
                this.f5575a.getAdapter().notifyDataSetChanged();
            }
        }
    }

    public static class b extends AHEScrollerLayout.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f5576i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public RelativeLayout f5577j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final TextView f5578k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final ProgressBar f5579l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f5580m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f5581n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public String f5582o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f5583p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f5584q;

        public class a extends GridLayoutManager.SpanSizeLookup {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AHEGridLayoutManager f5585a;

            public a(AHEGridLayoutManager aHEGridLayoutManager) {
                this.f5585a = aHEGridLayoutManager;
            }

            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i10) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "932410194")) {
                    return ((Integer) iSurgeon.surgeon$dispatch("932410194", new Object[]{this, Integer.valueOf(i10)})).intValue();
                }
                if (b.this.B(i10)) {
                    return this.f5585a.getSpanCount();
                }
                return 1;
            }
        }

        /* JADX INFO: renamed from: com.ahe.android.hybridengine.widget.AHEScrollableLayout$b$b, reason: collision with other inner class name */
        public class ViewOnClickListenerC0056b implements View.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public ViewOnClickListenerC0056b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1276564245")) {
                    iSurgeon.surgeon$dispatch("1276564245", new Object[]{this, view});
                } else {
                    b.y(b.this, view);
                }
            }
        }

        public b(Context context, AHEScrollerLayout aHEScrollerLayout) {
            super(context, aHEScrollerLayout);
            this.f5576i = true;
            this.f5580m = "太火爆啦，点我再尝试下吧";
            this.f5581n = CodeInputView.EMPTY_TEXT;
            this.f5582o = "亲，已经到底了哦";
            this.f5583p = 1;
            this.f5584q = 3;
            View viewA = n6.b.a(2131558665, context);
            this.f5578k = (TextView) viewA.findViewById(2131366219);
            this.f5579l = (ProgressBar) viewA.findViewById(2131366218);
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1940972389")) {
                iSurgeon.surgeon$dispatch("-1940972389", new Object[]{this, viewA});
                return;
            }
            if (this.f5577j == null) {
                this.f5577j = new RelativeLayout(this.f5602b);
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1563210194")) {
                iSurgeon2.surgeon$dispatch("-1563210194", new Object[]{this});
            } else {
                this.f5577j.removeAllViews();
            }
            this.f5577j.addView(viewA, new ViewGroup.LayoutParams(-1, -2));
        }

        public static void y(b bVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1012408054")) {
                iSurgeon.surgeon$dispatch("-1012408054", new Object[]{bVar, view});
            } else if (3 == bVar.f5583p) {
                bVar.C(-1);
            }
        }

        public final boolean A() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-805667522")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-805667522", new Object[]{this})).booleanValue();
            }
            ArrayList<AHEWidgetNode> arrayList = this.f5603c;
            return arrayList == null || arrayList.isEmpty();
        }

        public final boolean B(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "637357631")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("637357631", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
            }
            return this.f5576i && i10 >= getItemCount() - 1;
        }

        public final void C(int i10) {
            int i11;
            AHEScrollerLayout aHEScrollerLayout;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1927476309")) {
                iSurgeon.surgeon$dispatch("-1927476309", new Object[]{this, Integer.valueOf(i10)});
                return;
            }
            if (!this.f5576i || (i11 = this.f5583p) == 2 || i11 == 5 || A()) {
                return;
            }
            if (i10 < 0) {
                AHEScrollerLayout aHEScrollerLayout2 = this.f5604d;
                if (aHEScrollerLayout2 == null || !(aHEScrollerLayout2 instanceof AHEScrollableLayout)) {
                    return;
                }
                I(2);
                ((AHEScrollableLayout) this.f5604d).onLoadMore();
                return;
            }
            if (i10 <= 0 || (this.f5603c.size() - 1) - (i10 - z()) > this.f5584q || (aHEScrollerLayout = this.f5604d) == null || !(aHEScrollerLayout instanceof AHEScrollableLayout)) {
                return;
            }
            I(2);
            ((AHEScrollableLayout) this.f5604d).onLoadMore();
        }

        public final void D(AHEGridLayoutManager aHEGridLayoutManager) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-886962897")) {
                iSurgeon.surgeon$dispatch("-886962897", new Object[]{this, aHEGridLayoutManager});
            } else {
                aHEGridLayoutManager.setSpanSizeLookup(new a(aHEGridLayoutManager));
            }
        }

        public final void E(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1002052870")) {
                iSurgeon.surgeon$dispatch("-1002052870", new Object[]{this, str});
            } else {
                this.f5580m = str;
            }
        }

        public final void F(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "677010896")) {
                iSurgeon.surgeon$dispatch("677010896", new Object[]{this, str});
            } else {
                this.f5581n = str;
            }
        }

        public final void H(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "923107928")) {
                iSurgeon.surgeon$dispatch("923107928", new Object[]{this, str});
            } else {
                this.f5582o = str;
            }
        }

        public final void I(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1479281708")) {
                iSurgeon.surgeon$dispatch("1479281708", new Object[]{this, Integer.valueOf(i10)});
                return;
            }
            this.f5583p = i10;
            ProgressBar progressBar = this.f5579l;
            TextView textView = this.f5578k;
            if (i10 == 2) {
                progressBar.setVisibility(0);
                textView.setVisibility(0);
                textView.setText(this.f5581n);
                return;
            }
            if (i10 == 3) {
                progressBar.setVisibility(8);
                textView.setVisibility(0);
                textView.setText(this.f5580m);
            } else if (i10 == 4) {
                progressBar.setVisibility(8);
                textView.setVisibility(8);
                textView.setText(CodeInputView.EMPTY_TEXT);
            } else {
                if (i10 != 5) {
                    return;
                }
                progressBar.setVisibility(8);
                textView.setVisibility(0);
                textView.setText(this.f5582o);
            }
        }

        @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout.b, androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1499651873")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1499651873", new Object[]{this})).intValue();
            }
            ArrayList<AHEWidgetNode> arrayList = this.f5603c;
            return (arrayList == null || arrayList.isEmpty()) ? super.getItemCount() : z() + this.f5603c.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "561026054")) {
                return ((Integer) iSurgeon.surgeon$dispatch("561026054", new Object[]{this, Integer.valueOf(i10)})).intValue();
            }
            A();
            return B(i10) ? 2 : 1;
        }

        @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout.b, androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-236344134")) {
                iSurgeon.surgeon$dispatch("-236344134", new Object[]{this, viewHolder, Integer.valueOf(i10)});
                return;
            }
            if (getItemViewType(i10) == 1) {
                super.onBindViewHolder(viewHolder, i10);
            }
            C(i10);
        }

        @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout.b, androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1019464580")) {
                return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-1019464580", new Object[]{this, viewGroup, Integer.valueOf(i10)});
            }
            if (i10 != 2) {
                return super.onCreateViewHolder(viewGroup, i10);
            }
            if (this.f5577j == null) {
                this.f5577j = new RelativeLayout(this.f5602b);
            }
            n6.c cVarS = n6.c.S(this.f5577j);
            this.f5577j.setOnClickListener(new ViewOnClickListenerC0056b());
            return cVarS;
        }

        public final int z() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1447564652")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1447564652", new Object[]{this})).intValue();
            }
            return (!this.f5576i || A()) ? 0 : 1;
        }
    }

    private void postOnLoadMoreEvent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "440391519")) {
            iSurgeon.surgeon$dispatch("440391519", new Object[]{this});
        } else {
            postEvent(new n6.a(-4005623008116801286L));
        }
    }

    private void refresh() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "253638468")) {
            iSurgeon.surgeon$dispatch("253638468", new Object[]{this});
            return;
        }
        try {
            AHENativeRecyclerView aHENativeRecyclerView = (AHENativeRecyclerView) getAHERuntimeContext().K();
            if (aHENativeRecyclerView.getScrollState() != 0 || aHENativeRecyclerView.isComputingLayout()) {
                aHENativeRecyclerView.post(new a(aHENativeRecyclerView));
            } else {
                aHENativeRecyclerView.getAdapter().notifyDataSetChanged();
            }
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }

    public boolean appendData(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1465916557")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1465916557", new Object[]{this, jSONArray})).booleanValue();
        }
        if (jSONArray == null) {
            return false;
        }
        this.itemWidgetNodes.addAll(generateItemsNode(jSONArray));
        getListData().addAll(jSONArray);
        refresh();
        return true;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1300628851") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1300628851", new Object[]{this, obj}) : new AHEScrollableLayout();
    }

    public ArrayList<AHEWidgetNode> generateItemsNode(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-546615180") ? (ArrayList) iSurgeon.surgeon$dispatch("-546615180", new Object[]{this, jSONArray}) : generateWidgetNodeByData(getListData().size(), jSONArray, this.originChildren);
    }

    public String getLoadMoreFailText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1354165539") ? (String) iSurgeon.surgeon$dispatch("-1354165539", new Object[]{this}) : this.loadMoreFailText;
    }

    public String getLoadMoreLoadingText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "182703949") ? (String) iSurgeon.surgeon$dispatch("182703949", new Object[]{this}) : this.loadMoreLoadingText;
    }

    public String getLoadMoreNoMoreDataText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-32601601") ? (String) iSurgeon.surgeon$dispatch("-32601601", new Object[]{this}) : this.loadMoreNoMoreDataText;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollLayoutBase, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeforeBindChildData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1822476564")) {
            iSurgeon.surgeon$dispatch("1822476564", new Object[]{this});
            return;
        }
        this.originChildren = new ArrayList();
        if (getChildren() != null && getChildren().size() > 0) {
            for (int i10 = 0; i10 < getChildren().size(); i10++) {
                this.originChildren.add(getChildAt(i10).deepClone(getAHERuntimeContext()));
            }
        }
        super.onBeforeBindChildData();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout, com.ahe.android.hybridengine.widget.AHEScrollLayoutBase, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-833247169")) {
            iSurgeon.surgeon$dispatch("-833247169", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEScrollableLayout)) {
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        AHEScrollableLayout aHEScrollableLayout = (AHEScrollableLayout) aHEWidgetNode;
        this.originChildren = aHEScrollableLayout.originChildren;
        this.loadMoreFailText = aHEScrollableLayout.loadMoreFailText;
        this.loadMoreLoadingText = aHEScrollableLayout.loadMoreLoadingText;
        this.loadMoreNoMoreDataText = aHEScrollableLayout.loadMoreNoMoreDataText;
        this.preLoadItemCount = aHEScrollableLayout.preLoadItemCount;
        this.columnCount = aHEScrollableLayout.columnCount;
        this.isOpenLoadMore = aHEScrollableLayout.isOpenLoadMore;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1117428481") ? (View) iSurgeon.surgeon$dispatch("-1117428481", new Object[]{this, context}) : super.onCreateView(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean onEvent(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "854785857")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("854785857", new Object[]{this, cVar})).booleanValue();
        }
        if (cVar instanceof p4.f) {
            p4.f fVar = (p4.f) cVar;
            if (fVar.h().equalsIgnoreCase("General")) {
                JSONObject jSONObjectG = fVar.g();
                String strF = fVar.f();
                if (MSG_METHOD_updateLoadMoreStatus.equalsIgnoreCase(strF)) {
                    String string = jSONObjectG.getString(MSG_PROPERTY_status);
                    string.getClass();
                    switch (string) {
                        case "LOAD_MORE_NO_DATA":
                            return updateLoadMoreStatus(5);
                        case "LOAD_MORE_FAIL":
                            return updateLoadMoreStatus(3);
                        case "LOAD_MORE_IDLE":
                            return updateLoadMoreStatus(1);
                        case "LOAD_MORE_END":
                            return updateLoadMoreStatus(4);
                        case "LOAD_MORE_LOADING":
                            return updateLoadMoreStatus(2);
                        default:
                            return false;
                    }
                }
                if (MSG_METHOD_appendData.equalsIgnoreCase(strF)) {
                    return appendData(jSONObjectG.getJSONArray(MSG_PROPERTY_data));
                }
            }
        }
        return super.onEvent(cVar);
    }

    public void onLoadMore() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1284058129")) {
            iSurgeon.surgeon$dispatch("1284058129", new Object[]{this});
            return;
        }
        b5.a.i("收到loadMore", new String[0]);
        updateLoadMoreStatus(2);
        postOnLoadMoreEvent();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout, com.ahe.android.hybridengine.widget.AHEScrollLayoutBase, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1299047790")) {
            iSurgeon.surgeon$dispatch("1299047790", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == 4480460401770252962L) {
            if (i10 <= 0) {
                i10 = 1;
            }
            this.columnCount = i10;
        } else if (j10 == 2380170249149374095L) {
            this.isOpenLoadMore = i10 != 0;
        } else {
            if (j10 != AHESCROLLABLELAYOUT_PRELOADITEMCOUNT) {
                super.onSetIntAttribute(j10, i10);
                return;
            }
            if (i10 < 0) {
                i10 = 3;
            }
            this.preLoadItemCount = i10;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollLayoutBase, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1602339211")) {
            iSurgeon.surgeon$dispatch("1602339211", new Object[]{this, Long.valueOf(j10), str});
            return;
        }
        if (j10 == 7321446999712924516L) {
            this.loadMoreFailText = str;
            return;
        }
        if (j10 == -3963239569560963927L) {
            this.loadMoreLoadingText = str;
        } else if (j10 == -7969714938924101192L) {
            this.loadMoreNoMoreDataText = str;
        } else {
            super.onSetStringAttribute(j10, str);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout
    public void setAdapter(AHEScrollerLayout aHEScrollerLayout, RecyclerView recyclerView, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-972095381")) {
            iSurgeon.surgeon$dispatch("-972095381", new Object[]{this, aHEScrollerLayout, recyclerView, context});
            return;
        }
        b bVar = (b) recyclerView.getAdapter();
        if (bVar == null) {
            bVar = new b(context, aHEScrollerLayout);
            bVar.setHasStableIds(true);
            bVar.u(aHEScrollerLayout.itemWidgetNodes);
            recyclerView.setAdapter(bVar);
            bVar.D((AHEGridLayoutManager) recyclerView.getLayoutManager());
        } else {
            bVar.u(aHEScrollerLayout.itemWidgetNodes);
            bVar.x(aHEScrollerLayout);
            if (this.contentOffset <= -1) {
                ((AHENativeRecyclerView) recyclerView).needScrollAfterLayout(0, 0, aHEScrollerLayout.contentHorizontalLength, aHEScrollerLayout.contentVerticalLength);
            }
            bVar.notifyDataSetChanged();
        }
        bVar.E(this.loadMoreFailText);
        bVar.F(this.loadMoreLoadingText);
        bVar.H(this.loadMoreNoMoreDataText);
        bVar.f5584q = this.preLoadItemCount;
        bVar.f5576i = this.isOpenLoadMore;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout
    public void setLayoutManager(Context context, AHEScrollerLayout aHEScrollerLayout, RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-765639843")) {
            iSurgeon.surgeon$dispatch("-765639843", new Object[]{this, context, aHEScrollerLayout, recyclerView});
            return;
        }
        AHEGridLayoutManager aHEGridLayoutManager = (AHEGridLayoutManager) recyclerView.getLayoutManager();
        if (aHEGridLayoutManager == null) {
            aHEGridLayoutManager = new AHEGridLayoutManager(context, this.columnCount);
            recyclerView.setLayoutManager(aHEGridLayoutManager);
        }
        if (getOrientation() == 1) {
            aHEGridLayoutManager.setOrientation(1);
        } else {
            aHEGridLayoutManager.setOrientation(0);
        }
        aHEGridLayoutManager.setItemPrefetchEnabled(aHEScrollerLayout.isItemPrefetch());
    }

    public void setLoadMoreFailText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-201253471")) {
            iSurgeon.surgeon$dispatch("-201253471", new Object[]{this, str});
        } else {
            this.loadMoreFailText = str;
        }
    }

    public void setLoadMoreLoadingText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1251422775")) {
            iSurgeon.surgeon$dispatch("-1251422775", new Object[]{this, str});
        } else {
            this.loadMoreLoadingText = str;
        }
    }

    public void setLoadMoreNoMoreDataText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "438166463")) {
            iSurgeon.surgeon$dispatch("438166463", new Object[]{this, str});
        } else {
            this.loadMoreNoMoreDataText = str;
        }
    }

    public boolean updateLoadMoreStatus(int i10) {
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "88629394")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("88629394", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        View viewK = getAHERuntimeContext().K();
        if (viewK == null || !(viewK instanceof AHENativeRecyclerView) || (bVar = (b) ((AHENativeRecyclerView) viewK).getAdapter()) == null) {
            return false;
        }
        bVar.I(i10);
        b5.a.i("更新状态" + i10, new String[0]);
        return true;
    }
}
