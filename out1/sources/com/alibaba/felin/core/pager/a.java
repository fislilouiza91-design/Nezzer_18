package com.alibaba.felin.core.pager;

import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.l0;
import androidx.fragment.app.n0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends com.alibaba.felin.core.adapter.b<String> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.viewpager.widget.a f9819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SparseArray<C0088a> f9820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9821e;

    /* JADX INFO: renamed from: com.alibaba.felin.core.pager.a$a, reason: collision with other inner class name */
    public static class C0088a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9822a;
    }

    @Override // androidx.viewpager.widget.a
    public final void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        androidx.viewpager.widget.a aVar = this.f9819c;
        int count = aVar.getCount();
        int iF = ((aVar instanceof l0) || (aVar instanceof n0)) ? i10 : f(i10);
        if (!this.f9821e || (i10 != 1 && i10 != count)) {
            aVar.destroyItem(viewGroup, iF, obj);
            return;
        }
        SparseArray<C0088a> sparseArray = this.f9820d;
        C0088a c0088a = new C0088a();
        c0088a.f9822a = obj;
        sparseArray.put(i10, c0088a);
    }

    public final int f(int i10) {
        int count = this.f9819c.getCount();
        if (count <= 0) {
            return 0;
        }
        int i11 = (i10 - 1) % count;
        return i11 < 0 ? i11 + count : i11;
    }

    @Override // androidx.viewpager.widget.a
    public final void finishUpdate(ViewGroup viewGroup) {
        this.f9819c.finishUpdate(viewGroup);
    }

    @Override // com.alibaba.felin.core.adapter.b, androidx.viewpager.widget.a
    public final int getCount() {
        androidx.viewpager.widget.a aVar = this.f9819c;
        if (aVar.getCount() == 1) {
            return 1;
        }
        return aVar.getCount() + 2;
    }

    @Override // androidx.viewpager.widget.a
    public final Object instantiateItem(ViewGroup viewGroup, int i10) {
        C0088a c0088a;
        androidx.viewpager.widget.a aVar = this.f9819c;
        int iF = ((aVar instanceof l0) || (aVar instanceof n0)) ? i10 : f(i10);
        if (!this.f9821e || (c0088a = this.f9820d.get(i10)) == null) {
            return aVar.instantiateItem(viewGroup, iF);
        }
        this.f9820d.remove(i10);
        return c0088a.f9822a;
    }

    @Override // androidx.viewpager.widget.a
    public final boolean isViewFromObject(View view, Object obj) {
        return this.f9819c.isViewFromObject(view, obj);
    }

    @Override // androidx.viewpager.widget.a
    public final void notifyDataSetChanged() {
        this.f9820d = new SparseArray<>();
        super.notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.a
    public final void restoreState(Parcelable parcelable, ClassLoader classLoader) {
        this.f9819c.restoreState(parcelable, classLoader);
    }

    @Override // androidx.viewpager.widget.a
    public final Parcelable saveState() {
        return this.f9819c.saveState();
    }

    @Override // androidx.viewpager.widget.a
    public final void startUpdate(ViewGroup viewGroup) {
        this.f9819c.startUpdate(viewGroup);
    }
}
