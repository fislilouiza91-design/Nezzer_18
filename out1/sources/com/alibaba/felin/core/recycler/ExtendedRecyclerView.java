package com.alibaba.felin.core.recycler;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.LinearLayout;
import androidx.fragment.app.g0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ExtendedRecyclerView extends RecyclerView {
    public static final int ITEM_POSITION_MASK = 32767;
    public static final int ITEM_VIEW_TYPE_MASK = 32768;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f9970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f9971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f9972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9977h;

    public static class a extends RecyclerView.ViewHolder {
    }

    public static class b extends RecyclerView.Adapter implements Filterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RecyclerView.Adapter f9978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ExtendedRecyclerView f9979b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final LinearLayout f9980c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final LinearLayout f9981d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f9982e;

        public b(LinearLayout linearLayout, LinearLayout linearLayout2, RecyclerView.Adapter adapter, ExtendedRecyclerView extendedRecyclerView) {
            this.f9978a = adapter;
            this.f9979b = extendedRecyclerView;
            this.f9982e = adapter instanceof Filterable;
            this.f9980c = linearLayout;
            this.f9981d = linearLayout2;
        }

        @Override // android.widget.Filterable
        public final Filter getFilter() {
            if (this.f9982e) {
                return ((Filterable) this.f9978a).getFilter();
            }
            return null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            int itemCount;
            int itemCount2;
            int i10 = this.f9980c.getChildCount() > 0 ? 1 : 0;
            int i11 = this.f9981d.getChildCount() > 0 ? 1 : 0;
            RecyclerView.Adapter adapter = this.f9978a;
            if (adapter != null) {
                itemCount = adapter.getItemCount() + i11 + i10;
                itemCount2 = adapter.getItemCount();
            } else {
                itemCount = i10 + i11;
                itemCount2 = 0;
            }
            ExtendedRecyclerView extendedRecyclerView = this.f9979b;
            if (g0.b(extendedRecyclerView)) {
                boolean z10 = itemCount2 == 0;
                if (extendedRecyclerView.f9972c != null) {
                    extendedRecyclerView.f9972c.setVisibility(z10 ? 0 : 8);
                }
                if (z10) {
                    return 0;
                }
            }
            return itemCount;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final long getItemId(int i10) {
            RecyclerView.Adapter adapter = this.f9978a;
            if (adapter == null) {
                return -1L;
            }
            if (i10 >= (this.f9980c.getChildCount() > 0 ? 1 : 0) && !p(i10)) {
                return adapter.getItemId(i10 - (this.f9980c.getChildCount() <= 0 ? 0 : 1));
            }
            return -1L;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i10) {
            int i11;
            int i12 = this.f9980c.getChildCount() > 0 ? 1 : 0;
            RecyclerView.Adapter adapter = this.f9978a;
            return (adapter == null || i10 < i12 || (i11 = i10 - i12) >= adapter.getItemCount()) ? i10 | 32768 : adapter.getItemViewType(i11);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
            super.onAttachedToRecyclerView(recyclerView);
            RecyclerView.Adapter adapter = this.f9978a;
            if (adapter != null) {
                adapter.onAttachedToRecyclerView(recyclerView);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
            if (i10 >= (this.f9980c.getChildCount() > 0 ? 1 : 0) && !p(i10)) {
                RecyclerView.Adapter adapter = this.f9978a;
                if (adapter != null) {
                    adapter.onBindViewHolder(viewHolder, i10 - (this.f9980c.getChildCount() > 0 ? 1 : 0));
                    return;
                }
                return;
            }
            ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = this.f9979b.getLayoutManager().generateDefaultLayoutParams();
                viewHolder.itemView.setLayoutParams(layoutParams);
            }
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
            } else if (layoutParams instanceof RecyclerView.LayoutParams) {
                layoutParams.width = -1;
                layoutParams.height = -2;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
            if ((32768 & i10) == 0) {
                RecyclerView.Adapter adapter = this.f9978a;
                if (adapter != null) {
                    return adapter.onCreateViewHolder(viewGroup, i10);
                }
                return null;
            }
            int i11 = i10 & ExtendedRecyclerView.ITEM_POSITION_MASK;
            if (i11 < (this.f9980c.getChildCount() > 0 ? 1 : 0)) {
                return new a(this.f9980c);
            }
            if (p(i11)) {
                return new a(this.f9981d);
            }
            return null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
            super.onDetachedFromRecyclerView(recyclerView);
            RecyclerView.Adapter adapter = this.f9978a;
            if (adapter != null) {
                adapter.onDetachedFromRecyclerView(recyclerView);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder instanceof a) {
                super.onViewAttachedToWindow(viewHolder);
                return;
            }
            RecyclerView.Adapter adapter = this.f9978a;
            if (adapter != null) {
                adapter.onViewAttachedToWindow(viewHolder);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder instanceof a) {
                super.onViewDetachedFromWindow(viewHolder);
                return;
            }
            RecyclerView.Adapter adapter = this.f9978a;
            if (adapter != null) {
                adapter.onViewDetachedFromWindow(viewHolder);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder instanceof a) {
                super.onViewRecycled(viewHolder);
                return;
            }
            RecyclerView.Adapter adapter = this.f9978a;
            if (adapter != null) {
                adapter.onViewRecycled(viewHolder);
            }
        }

        public final boolean p(int i10) {
            return i10 >= ((getItemCount() - (this.f9980c.getChildCount() > 0 ? 1 : 0)) - (this.f9981d.getChildCount() > 0 ? 1 : 0)) + (this.f9980c.getChildCount() > 0 ? 1 : 0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void registerAdapterDataObserver(RecyclerView.AdapterDataObserver adapterDataObserver) {
            RecyclerView.Adapter adapter = this.f9978a;
            if (adapter != null) {
                adapter.registerAdapterDataObserver(adapterDataObserver);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void unregisterAdapterDataObserver(RecyclerView.AdapterDataObserver adapterDataObserver) {
            RecyclerView.Adapter adapter = this.f9978a;
            if (adapter != null) {
                adapter.unregisterAdapterDataObserver(adapterDataObserver);
            }
        }
    }

    public ExtendedRecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f9977h = false;
        this.f9970a = new LinearLayout(context);
        this.f9971b = new LinearLayout(context);
        this.f9970a.setOrientation(1);
        this.f9971b.setOrientation(1);
    }

    public final void addFooterView(View view) {
        if (view == null) {
            return;
        }
        this.f9971b.addView(view, new LinearLayout.LayoutParams(-1, -2));
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter != null) {
            if (adapter instanceof b) {
                adapter.notifyDataSetChanged();
            } else {
                setAdapter(new b(this.f9970a, this.f9971b, adapter, this));
            }
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager != null) {
            setLayoutManager(layoutManager);
        }
    }

    public final void addHeaderView(View view) {
        if (view == null) {
            return;
        }
        this.f9970a.addView(view, new LinearLayout.LayoutParams(-1, -2));
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter != null) {
            if (adapter instanceof b) {
                adapter.notifyDataSetChanged();
            } else {
                setAdapter(new b(this.f9970a, this.f9971b, adapter, this));
            }
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager != null) {
            setLayoutManager(layoutManager);
        }
    }

    @Override // android.view.ViewGroup
    public void attachViewToParent(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        try {
            super.attachViewToParent(view, i10, layoutParams);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i10) {
        try {
            return super.focusSearch(view, i10);
        } catch (Exception unused) {
            return null;
        }
    }

    public int getFooterViewsCount() {
        return this.f9971b.getChildCount();
    }

    public int getHeaderViewsCount() {
        return this.f9970a.getChildCount();
    }

    public int getRealItemCount() {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null) {
            return 0;
        }
        b bVar = (b) adapter;
        return (bVar.getItemCount() - (bVar.f9980c.getChildCount() > 0 ? 1 : 0)) - (bVar.f9981d.getChildCount() > 0 ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean hasNestedScrollingParent(int i10) {
        return super.hasNestedScrollingParent(i10);
    }

    public void notifyExtendedRecyclerViewDownTouch() {
        this.f9977h = true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getScrollState() == 2) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        boolean zCanScrollVertically = layoutManager != null ? layoutManager.canScrollVertically() : false;
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f9974e = 0.0f;
            this.f9973d = 0.0f;
            this.f9975f = motionEvent.getX();
            this.f9976g = motionEvent.getY();
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
                if (parent instanceof ExtendedRecyclerView) {
                    ((ExtendedRecyclerView) parent).notifyExtendedRecyclerViewDownTouch();
                    break;
                }
            }
        } else if (action == 1) {
            this.f9977h = false;
        } else if (action == 2) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f9973d = Math.abs(x10 - this.f9975f) + this.f9973d;
            this.f9974e = Math.abs(y10 - this.f9976g) + this.f9974e;
            this.f9975f = x10;
            this.f9976g = y10;
        } else if (action == 3) {
            this.f9977h = false;
        }
        if (!zCanScrollVertically || !zOnInterceptTouchEvent || !this.f9977h) {
            return zOnInterceptTouchEvent;
        }
        if (this.f9974e <= this.f9973d) {
            stopScroll();
        }
        return this.f9974e > this.f9973d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        try {
            super.onLayout(z10, i10, i11, i12, i13);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public final boolean removeFooterView(View view) {
        if (this.f9971b.getChildCount() > 0) {
            RecyclerView.Adapter adapter = getAdapter();
            this.f9971b.removeView(view);
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
        return false;
    }

    public final boolean removeHeaderView(View view) {
        if (this.f9970a.getChildCount() > 0) {
            RecyclerView.Adapter adapter = getAdapter();
            this.f9970a.removeView(view);
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        if (adapter == null || (adapter instanceof b) || (this.f9970a.getChildCount() <= 0 && this.f9971b.getChildCount() <= 0)) {
            super.setAdapter(adapter);
        } else {
            super.setAdapter(new b(this.f9970a, this.f9971b, adapter, this));
        }
    }

    public void setEmptyView(View view) {
        this.f9972c = view;
        view.setVisibility(getRealItemCount() == 0 ? 0 : 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void swapAdapter(RecyclerView.Adapter adapter, boolean z10) {
        if (adapter == null || (adapter instanceof b) || (this.f9970a.getChildCount() <= 0 && this.f9971b.getChildCount() <= 0)) {
            super.swapAdapter(adapter, z10);
        } else {
            super.swapAdapter(new b(this.f9970a, this.f9971b, adapter, this), z10);
        }
    }

    public ExtendedRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ExtendedRecyclerView(Context context) {
        this(context, null);
    }
}
