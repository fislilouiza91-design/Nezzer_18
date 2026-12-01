package com.alibaba.felin.core.list;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CollectionView extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f9674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f9676c;
    e mRowComputeResult;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList<b> f9677a;
    }

    public static class b implements Cloneable {
    }

    public static class c implements AbsListView.OnScrollListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashSet f9678a = new HashSet();

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i10, int i11, int i12) {
            Iterator it = this.f9678a.iterator();
            while (it.hasNext()) {
                ((AbsListView.OnScrollListener) it.next()).onScroll(absListView, i10, i11, i12);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i10) {
            Iterator it = this.f9678a.iterator();
            while (it.hasNext()) {
                ((AbsListView.OnScrollListener) it.next()).onScrollStateChanged(absListView, i10);
            }
        }
    }

    public class d extends BaseAdapter {
        public d() {
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            Iterator<b> it = CollectionView.this.f9674a.f9677a.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                it.next().getClass();
                i10 += (0 / 0) + (0 % 0 > 0 ? 1 : 0);
            }
            return i10;
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i10) {
            return Integer.valueOf(i10);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public final int getItemViewType(int i10) {
            return CollectionView.access$700(CollectionView.this, i10);
        }

        @Override // android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            return CollectionView.access$600(CollectionView.this, i10, view, viewGroup);
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public final int getViewTypeCount() {
            return CollectionView.this.f9674a.f9677a.size() + 1;
        }
    }

    public class e {
    }

    public CollectionView(Context context) {
        this(context, null);
    }

    public static View access$600(CollectionView collectionView, int i10, View view, ViewGroup viewGroup) {
        e eVar = collectionView.mRowComputeResult;
        Iterator<b> it = collectionView.f9674a.f9677a.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        return view != null ? view : new View(collectionView.getContext());
    }

    public static int access$700(CollectionView collectionView, int i10) {
        Iterator<b> it = collectionView.f9674a.f9677a.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        return 0;
    }

    public static <E> SparseArray<E> cloneSparseArray(SparseArray<E> sparseArray) {
        SparseArray<E> sparseArray2 = new SparseArray<>();
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            sparseArray2.put(sparseArray.keyAt(i10), sparseArray.valueAt(i10));
        }
        return sparseArray2;
    }

    public final void a(a aVar, boolean z10) {
        a aVar2 = new a();
        aVar2.f9677a = new ArrayList<>();
        Iterator<b> it = aVar.f9677a.iterator();
        while (it.hasNext()) {
            aVar2.f9677a.add(it.next());
        }
        this.f9674a = aVar2;
        setAdapter((ListAdapter) new d());
        if (z10) {
            startLayoutAnimation();
        }
    }

    public void setCollectionAdapter(com.alibaba.felin.core.list.a aVar) {
    }

    public void setContentTopClearance(int i10) {
        if (this.f9675b != i10) {
            this.f9675b = i10;
            setPadding(getPaddingLeft(), this.f9675b, getPaddingRight(), getPaddingBottom());
            setAdapter((ListAdapter) new d());
        }
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        if (this.f9676c == null) {
            c cVar = new c();
            this.f9676c = cVar;
            super.setOnScrollListener(cVar);
        }
        this.f9676c.f9678a.add(onScrollListener);
    }

    public void updateInventory(a aVar) {
        updateInventory(aVar, true);
    }

    public CollectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void updateInventory(a aVar, boolean z10) {
        if (!z10) {
            a(aVar, z10);
            return;
        }
        setAlpha(0.0f);
        a(aVar, z10);
        setAlpha(0.0f);
        animate().setDuration(250L).alpha(1.0f);
    }

    public CollectionView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a aVar = new a();
        aVar.f9677a = new ArrayList<>();
        this.f9674a = aVar;
        this.f9675b = 0;
        this.mRowComputeResult = new e();
        setAdapter((ListAdapter) new d());
        setDivider(null);
        setDividerHeight(0);
        setItemsCanFocus(false);
        setChoiceMode(0);
        setSelector(R.color.transparent);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.b0, i10, 0);
            typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
            this.f9675b = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        }
    }
}
