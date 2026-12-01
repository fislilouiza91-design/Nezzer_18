package com.alibaba.felin.core.list;

import android.content.Context;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListAdapter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinLinearListView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f11789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListAdapter f11790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f11792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11793e;

    public class a extends DataSetObserver {
        public a() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            FelinLinearListView.this.a();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            FelinLinearListView.this.a();
        }
    }

    public class b implements View.OnClickListener {
        public b(int i12) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FelinLinearListView.access$100(FelinLinearListView.this);
        }
    }

    public interface c {
    }

    public FelinLinearListView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ c access$100(FelinLinearListView felinLinearListView) {
        felinLinearListView.getClass();
        return null;
    }

    public final void a() {
        if (this.f11793e) {
            removeAllViews();
        }
        ListAdapter listAdapter = this.f11790b;
        if (listAdapter == null || listAdapter.isEmpty()) {
            View view = this.f11789a;
            if (view != null) {
                view.setVisibility(0);
                setVisibility(8);
            }
        } else {
            View view2 = this.f11789a;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        if (this.f11790b == null) {
            return;
        }
        for (int i12 = 0; i12 < this.f11790b.getCount(); i12++) {
            View view3 = this.f11790b.getView(i12, null, this);
            if (this.f11791c || this.f11790b.isEnabled(i12)) {
                view3.setOnClickListener(new b(i12));
            }
            if (view3.getLayoutParams() != null) {
                addViewInLayout(view3, -1, view3.getLayoutParams(), true);
            } else {
                addView(view3);
            }
        }
    }

    public ListAdapter getAdapter() {
        return this.f11790b;
    }

    public View getEmptyView() {
        return this.f11789a;
    }

    public final c getOnItemClickListener() {
        return null;
    }

    public boolean performItemClick(View view, int i12, long j12) {
        return false;
    }

    public void setAdapter(ListAdapter listAdapter) {
        ListAdapter listAdapter2 = this.f11790b;
        a aVar = this.f11792d;
        if (listAdapter2 != null) {
            listAdapter2.unregisterDataSetObserver(aVar);
        }
        this.f11790b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(aVar);
            this.f11791c = this.f11790b.areAllItemsEnabled();
        }
        a();
    }

    public void setAllAdapterChild(boolean z12) {
        this.f11793e = z12;
    }

    public void setEmptyView(View view) {
        this.f11789a = view;
        ListAdapter adapter = getAdapter();
        if (!(adapter == null || adapter.isEmpty())) {
            View view2 = this.f11789a;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        View view3 = this.f11789a;
        if (view3 != null) {
            view3.setVisibility(0);
            setVisibility(8);
        }
    }

    public void setOnItemClickListener(c cVar) {
    }

    public FelinLinearListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11792d = new a();
        this.f11793e = true;
    }
}
