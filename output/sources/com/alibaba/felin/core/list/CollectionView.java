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
    public a f11783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f11785c;
    e mRowComputeResult;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList<b> f11786a;
    }

    public static class b implements Cloneable {
    }

    public static class c implements AbsListView.OnScrollListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashSet f11787a = new HashSet();

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i12, int i13, int i14) {
            Iterator it = this.f11787a.iterator();
            while (it.hasNext()) {
                ((AbsListView.OnScrollListener) it.next()).onScroll(absListView, i12, i13, i14);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i12) {
            Iterator it = this.f11787a.iterator();
            while (it.hasNext()) {
                ((AbsListView.OnScrollListener) it.next()).onScrollStateChanged(absListView, i12);
            }
        }
    }

    public class d extends BaseAdapter {
        public d() {
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            Iterator<b> it = CollectionView.this.f11783a.f11786a.iterator();
            int i12 = 0;
            while (it.hasNext()) {
                it.next().getClass();
                i12 += (0 / 0) + (0 % 0 > 0 ? 1 : 0);
            }
            return i12;
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i12) {
            return Integer.valueOf(i12);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i12) {
            return i12;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public final int getItemViewType(int i12) {
            return CollectionView.access$700(CollectionView.this, i12);
        }

        @Override // android.widget.Adapter
        public final View getView(int i12, View view, ViewGroup viewGroup) {
            return CollectionView.access$600(CollectionView.this, i12, view, viewGroup);
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public final int getViewTypeCount() {
            return CollectionView.this.f11783a.f11786a.size() + 1;
        }
    }

    public class e {
    }

    public CollectionView(Context context) {
        this(context, null);
    }

    public static View access$600(CollectionView collectionView, int i12, View view, ViewGroup viewGroup) {
        e eVar = collectionView.mRowComputeResult;
        Iterator<b> it = collectionView.f11783a.f11786a.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        return view != null ? view : new View(collectionView.getContext());
    }

    public static int access$700(CollectionView collectionView, int i12) {
        Iterator<b> it = collectionView.f11783a.f11786a.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        return 0;
    }

    public static <E> SparseArray<E> cloneSparseArray(SparseArray<E> sparseArray) {
        SparseArray<E> sparseArray2 = new SparseArray<>();
        for (int i12 = 0; i12 < sparseArray.size(); i12++) {
            sparseArray2.put(sparseArray.keyAt(i12), sparseArray.valueAt(i12));
        }
        return sparseArray2;
    }

    public final void a(a aVar, boolean z12) {
        a aVar2 = new a();
        aVar2.f11786a = new ArrayList<>();
        Iterator<b> it = aVar.f11786a.iterator();
        while (it.hasNext()) {
            aVar2.f11786a.add(it.next());
        }
        this.f11783a = aVar2;
        setAdapter((ListAdapter) new d());
        if (z12) {
            startLayoutAnimation();
        }
    }

    public void setCollectionAdapter(com.alibaba.felin.core.list.a aVar) {
    }

    public void setContentTopClearance(int i12) {
        if (this.f11784b != i12) {
            this.f11784b = i12;
            setPadding(getPaddingLeft(), this.f11784b, getPaddingRight(), getPaddingBottom());
            setAdapter((ListAdapter) new d());
        }
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        if (this.f11785c == null) {
            c cVar = new c();
            this.f11785c = cVar;
            super.setOnScrollListener(cVar);
        }
        this.f11785c.f11787a.add(onScrollListener);
    }

    public void updateInventory(a aVar) {
        updateInventory(aVar, true);
    }

    public CollectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void updateInventory(a aVar, boolean z12) {
        if (!z12) {
            a(aVar, z12);
            return;
        }
        setAlpha(0.0f);
        a(aVar, z12);
        setAlpha(0.0f);
        animate().setDuration(250L).alpha(1.0f);
    }

    public CollectionView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        a aVar = new a();
        aVar.f11786a = new ArrayList<>();
        this.f11783a = aVar;
        this.f11784b = 0;
        this.mRowComputeResult = new e();
        setAdapter((ListAdapter) new d());
        setDivider(null);
        setDividerHeight(0);
        setItemsCanFocus(false);
        setChoiceMode(0);
        setSelector(R.color.transparent);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f24991b0, i12, 0);
            typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
            this.f11784b = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        }
    }
}
