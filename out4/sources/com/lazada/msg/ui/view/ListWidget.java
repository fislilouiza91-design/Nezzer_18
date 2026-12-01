package com.lazada.msg.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.view.refresh.SwipyRefreshLayout;
import com.lazada.msg.ui.view.refresh.SwipyRefreshLayoutDirection;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.opensdk.component.list.ConversationListView;
import com.taobao.message.opensdk.widget.WrapContentLinearLayoutManager;
import com.taobao.message.opensdk.widget.shimmer.ShimmerLoadingAdapter;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ListWidget<T> extends FrameLayout implements ConversationListView<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public e a;
    public boolean b;
    public boolean c;
    protected RecyclerView conversationRecycleView;
    public boolean d;
    public final a e;
    protected androidx.databinding.k<T> elements;

    @Deprecated
    public final b f;
    public final c g;
    protected LinearLayoutManager layoutManager;
    protected RecyclerView.Adapter<? extends RecyclerView.ViewHolder> listAdapter;
    protected SwipyRefreshLayout refreshLayout;
    protected ShimmerLoadingAdapter shimmerAdapter;

    public class a extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public long a = System.currentTimeMillis();

        public a() {
        }

        public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            RecyclerView.Adapter adapter;
            boolean zBooleanValue;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-969672274")) {
                iSurgeon.surgeon$dispatch("-969672274", new Object[]{this, recyclerView, Integer.valueOf(i)});
                return;
            }
            super.onScrollStateChanged(recyclerView, i);
            if (i != 0 || (adapter = recyclerView.getAdapter()) == null) {
                return;
            }
            ListWidget listWidget = ListWidget.this;
            if (listWidget.layoutManager.findLastVisibleItemPosition() >= adapter.getItemCount() - 2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-180724135")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-180724135", new Object[]{this})).booleanValue();
                } else {
                    zBooleanValue = System.currentTimeMillis() - this.a > 100;
                }
                if (!zBooleanValue || listWidget.refreshLayout.isRefreshing()) {
                    return;
                }
                listWidget.refreshLayout.setRefreshing(true);
                this.a = System.currentTimeMillis();
                if (listWidget.a != null) {
                    listWidget.conversationRecycleView.setVisibility(0);
                    ((com.lazada.msg.ui.fragment.b) listWidget.a).P2(false);
                }
            }
        }
    }

    public class b extends pp1.h<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void onItemRangeChanged(androidx.databinding.k<T> kVar, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1868929247")) {
                iSurgeon.surgeon$dispatch("1868929247", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            ListWidget listWidget = ListWidget.this;
            int headerViewsCount = listWidget.conversationRecycleView.getHeaderViewsCount();
            listWidget.setDataAdapter();
            if (listWidget.listAdapter != null) {
                StringBuilder sbB = androidx.recyclerview.widget.b.b(i, "onItemRangeChanged, positionStart = ", i2, ", itemCount = ", ", offset = ");
                sbB.append(headerViewsCount);
                sbB.append(", real startPosition:");
                int i3 = i + headerViewsCount;
                sbB.append(i3);
                ListWidget.access$100(listWidget, sbB.toString());
                listWidget.listAdapter.notifyItemRangeChanged(i3, i2);
            }
        }

        public final void onItemRangeInserted(androidx.databinding.k<T> kVar, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-984689009")) {
                iSurgeon.surgeon$dispatch("-984689009", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            ListWidget listWidget = ListWidget.this;
            int headerViewsCount = listWidget.conversationRecycleView.getHeaderViewsCount();
            listWidget.setDataAdapter();
            if (listWidget.listAdapter != null) {
                StringBuilder sbB = androidx.recyclerview.widget.b.b(i, "onItemRangeInserted, positionStart = ", i2, ", itemCount = ", ", offset = ");
                sbB.append(headerViewsCount);
                sbB.append(",position:");
                int i3 = i + headerViewsCount;
                sbB.append(i3);
                ListWidget.access$100(listWidget, sbB.toString());
                listWidget.listAdapter.notifyItemInserted(i3);
                ListWidget.access$100(listWidget, "notifyItemRangeChanged, positionStart = " + i3 + ", itemCount = " + ((listWidget.listAdapter.getItemCount() - i) - headerViewsCount));
                RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter = listWidget.listAdapter;
                adapter.notifyItemRangeChanged(i3, (adapter.getItemCount() - i) - headerViewsCount);
            }
        }

        public final void onItemRangeRemoved(androidx.databinding.k<T> kVar, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "95582091")) {
                iSurgeon.surgeon$dispatch("95582091", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            ListWidget listWidget = ListWidget.this;
            int headerViewsCount = listWidget.conversationRecycleView.getHeaderViewsCount();
            listWidget.setDataAdapter();
            ListWidget.access$100(listWidget, "onItemRangeRemoved, positionStart = " + i + ", itemCount = " + i2 + ", offset = " + headerViewsCount);
            RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter = listWidget.listAdapter;
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
    }

    public class c extends pp1.h<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void onItemRangeChanged(androidx.databinding.k<T> kVar, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1660230944")) {
                iSurgeon.surgeon$dispatch("1660230944", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            ListWidget listWidget = ListWidget.this;
            int headerViewsCount = listWidget.conversationRecycleView.getHeaderViewsCount();
            listWidget.setDataAdapter();
            if (listWidget.listAdapter != null) {
                StringBuilder sbB = androidx.recyclerview.widget.b.b(i, "onItemRangeChanged, positionStart = ", i2, ", itemCount = ", ", offset = ");
                sbB.append(headerViewsCount);
                sbB.append(", real startPosition:");
                int i3 = i + headerViewsCount;
                sbB.append(i3);
                ListWidget.access$100(listWidget, sbB.toString());
                listWidget.listAdapter.notifyItemRangeChanged(i3, i2);
            }
        }

        public final void onItemRangeInserted(androidx.databinding.k<T> kVar, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1135598190")) {
                iSurgeon.surgeon$dispatch("1135598190", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            ListWidget listWidget = ListWidget.this;
            int headerViewsCount = listWidget.conversationRecycleView.getHeaderViewsCount();
            listWidget.setDataAdapter();
            if (listWidget.listAdapter != null) {
                StringBuilder sbB = androidx.recyclerview.widget.b.b(i, "onItemRangeInserted, positionStart = ", i2, ", itemCount = ", ", offset = ");
                sbB.append(headerViewsCount);
                sbB.append(",position:");
                int i3 = i + headerViewsCount;
                sbB.append(i3);
                ListWidget.access$100(listWidget, sbB.toString());
                listWidget.listAdapter.notifyItemRangeInserted(i3, i2);
                int i4 = i3 + i2;
                if (i4 < listWidget.listAdapter.getItemCount()) {
                    RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter = listWidget.listAdapter;
                    adapter.notifyItemRangeChanged(i4, adapter.getItemCount() - i4);
                }
            }
        }

        public final void onItemRangeRemoved(androidx.databinding.k<T> kVar, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-113116212")) {
                iSurgeon.surgeon$dispatch("-113116212", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            ListWidget listWidget = ListWidget.this;
            int headerViewsCount = listWidget.conversationRecycleView.getHeaderViewsCount();
            listWidget.setDataAdapter();
            if (listWidget.listAdapter != null) {
                StringBuilder sbB = androidx.recyclerview.widget.b.b(i, "onItemRangeRemoved, positionStart = ", i2, ", itemCount = ", ", offset = ");
                sbB.append(headerViewsCount);
                ListWidget.access$100(listWidget, sbB.toString());
                if (i2 > 1) {
                    listWidget.listAdapter.notifyDataSetChanged();
                    return;
                }
                int i3 = i + headerViewsCount;
                listWidget.listAdapter.notifyItemRangeRemoved(i3, i2);
                int i4 = i3 + i2;
                if (i4 < listWidget.listAdapter.getItemCount()) {
                    RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter = listWidget.listAdapter;
                    adapter.notifyItemRangeChanged(i4, adapter.getItemCount() - i4);
                }
            }
        }
    }

    public class d implements SwipyRefreshLayout.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // com.lazada.msg.ui.view.refresh.SwipyRefreshLayout.h
        public final void a(SwipyRefreshLayoutDirection swipyRefreshLayoutDirection) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-398490528")) {
                iSurgeon.surgeon$dispatch("-398490528", new Object[]{this, swipyRefreshLayoutDirection});
                return;
            }
            ListWidget listWidget = ListWidget.this;
            listWidget.refreshLayout.setRefreshing(true);
            if (listWidget.a != null) {
                listWidget.conversationRecycleView.setVisibility(0);
                if (swipyRefreshLayoutDirection == SwipyRefreshLayoutDirection.TOP) {
                    ((com.lazada.msg.ui.fragment.b) listWidget.a).onRefresh();
                } else {
                    ((com.lazada.msg.ui.fragment.b) listWidget.a).P2(true);
                }
            }
        }
    }

    public interface e {
    }

    public ListWidget(Context context) {
        this(context, null);
    }

    public static void access$100(ListWidget listWidget, String str) {
        listWidget.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "127473970")) {
            iSurgeon.surgeon$dispatch("127473970", new Object[]{listWidget, str});
        } else {
            MessageLog.d("BaseListWidget", str);
        }
    }

    public RecyclerView getConversationRecycleView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1206199750") ? (RecyclerView) iSurgeon.surgeon$dispatch("1206199750", new Object[]{this}) : this.conversationRecycleView;
    }

    public void initData(RecyclerView.Adapter<?> adapter, androidx.databinding.k<T> kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708922530")) {
            iSurgeon.surgeon$dispatch("-1708922530", new Object[]{this, adapter, kVar});
            return;
        }
        this.listAdapter = adapter;
        if (adapter == 0) {
            if (Env.isDebug()) {
                MessageLog.d("BaseListWidget", "initData: list adapter is null");
                return;
            }
            return;
        }
        this.c = false;
        this.elements = kVar;
        if (kVar.isEmpty()) {
            shimmering();
        } else {
            setDataAdapter();
        }
        boolean z = this.d;
        c cVar = this.g;
        b bVar = this.f;
        if (z) {
            this.elements.removeOnListChangedCallback(bVar);
            this.elements.addOnListChangedCallback(cVar);
        } else {
            this.elements.removeOnListChangedCallback(cVar);
            this.elements.addOnListChangedCallback(bVar);
        }
    }

    public void initView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1836562903")) {
            iSurgeon.surgeon$dispatch("-1836562903", new Object[]{this});
            return;
        }
        this.shimmerAdapter = new ShimmerLoadingAdapter();
        View viewInflate = LayoutInflater.from(getContext()).inflate(2131560144, (ViewGroup) null, false);
        removeAllViews();
        addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
        SwipyRefreshLayout swipyRefreshLayout = (SwipyRefreshLayout) findViewById(2131362964);
        this.refreshLayout = swipyRefreshLayout;
        swipyRefreshLayout.setColorSchemeResources(2131099748, 2131099650);
        this.refreshLayout.setOnRefreshListener(new d());
        this.conversationRecycleView = findViewById(2131362960);
        this.layoutManager = new WrapContentLinearLayoutManager(getContext(), 1, false);
        this.conversationRecycleView.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.conversationRecycleView.setLayoutManager(this.layoutManager);
        this.conversationRecycleView.setHasFixedSize(true);
        this.conversationRecycleView.setItemViewCacheSize(0);
        this.conversationRecycleView.addOnScrollListener(this.e);
    }

    public boolean isLoadingMore() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "924141033") ? ((Boolean) iSurgeon.surgeon$dispatch("924141033", new Object[]{this})).booleanValue() : this.b;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public void notifyDataSetChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1151834215")) {
            iSurgeon.surgeon$dispatch("-1151834215", new Object[]{this});
            return;
        }
        RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter = this.listAdapter;
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "240399089")) {
            iSurgeon.surgeon$dispatch("240399089", new Object[]{this});
            return;
        }
        androidx.databinding.k<T> kVar = this.elements;
        if (kVar != null) {
            kVar.removeOnListChangedCallback(this.f);
            this.elements.removeOnListChangedCallback(this.g);
        }
    }

    public void onLoadMoreFailed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-204079993")) {
            iSurgeon.surgeon$dispatch("-204079993", new Object[]{this});
        } else {
            this.b = false;
            this.refreshLayout.setRefreshing(false);
        }
    }

    public void onLoadMoreStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-58024060")) {
            iSurgeon.surgeon$dispatch("-58024060", new Object[]{this});
        } else {
            this.b = true;
        }
    }

    public void onLoadMoreSuc(List<T> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972600714")) {
            iSurgeon.surgeon$dispatch("-1972600714", new Object[]{this, list});
        } else {
            this.b = false;
            this.refreshLayout.setRefreshing(false);
        }
    }

    public void onRefreshFailed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1063790259")) {
            iSurgeon.surgeon$dispatch("1063790259", new Object[]{this});
        } else {
            this.refreshLayout.setRefreshing(false);
            this.conversationRecycleView.setVisibility(0);
        }
    }

    public void onRefreshStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-432767016")) {
            iSurgeon.surgeon$dispatch("-432767016", new Object[]{this});
        } else {
            this.refreshLayout.setRefreshing(true);
        }
    }

    public void onRefreshSuc(List<T> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1364016586")) {
            iSurgeon.surgeon$dispatch("1364016586", new Object[]{this, list});
        } else {
            this.refreshLayout.setRefreshing(false);
            this.conversationRecycleView.setVisibility(0);
        }
    }

    public boolean setDataAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "311121407")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("311121407", new Object[]{this})).booleanValue();
        }
        RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter = this.listAdapter;
        if (adapter == null || this.c) {
            return false;
        }
        this.c = true;
        this.conversationRecycleView.setAdapter(adapter);
        return true;
    }

    public void setOnRefreshListener(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1377164222")) {
            iSurgeon.surgeon$dispatch("1377164222", new Object[]{this, eVar});
        } else {
            this.a = eVar;
        }
    }

    public void setPullRefreshDrection(SwipyRefreshLayoutDirection swipyRefreshLayoutDirection) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-288668214")) {
            iSurgeon.surgeon$dispatch("-288668214", new Object[]{this, swipyRefreshLayoutDirection});
        } else {
            this.refreshLayout.setDirection(swipyRefreshLayoutDirection);
        }
    }

    public void setShimmeLayoutReference(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1278303789")) {
            iSurgeon.surgeon$dispatch("-1278303789", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        ShimmerLoadingAdapter shimmerLoadingAdapter = this.shimmerAdapter;
        if (shimmerLoadingAdapter != null) {
            shimmerLoadingAdapter.setLayoutReference(i);
        }
    }

    public void setUseNew(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1066139267")) {
            iSurgeon.surgeon$dispatch("1066139267", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.d = z;
        }
    }

    public void shimmering() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-723120899")) {
            iSurgeon.surgeon$dispatch("-723120899", new Object[]{this});
        } else if (this.conversationRecycleView.getRawAdapter() == null || !((this.conversationRecycleView.getRawAdapter() instanceof ShimmerLoadingAdapter) || this.c)) {
            this.c = false;
            this.conversationRecycleView.setAdapter(this.shimmerAdapter);
        }
    }

    public void stopShimmering() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-996054117")) {
            iSurgeon.surgeon$dispatch("-996054117", new Object[]{this});
        } else if (this.conversationRecycleView.getRawAdapter() == null || (this.conversationRecycleView.getRawAdapter() instanceof ShimmerLoadingAdapter)) {
            setDataAdapter();
        }
    }

    public ListWidget(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ListWidget(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = false;
        this.d = false;
        this.e = new a();
        this.f = new b();
        this.g = new c();
        initView();
    }
}
