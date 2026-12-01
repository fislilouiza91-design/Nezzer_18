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
    public androidx.viewpager.widget.a f11928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SparseArray<C0128a> f11929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11930e;

    /* JADX INFO: renamed from: com.alibaba.felin.core.pager.a$a, reason: collision with other inner class name */
    public static class C0128a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f11931a;
    }

    @Override // androidx.viewpager.widget.a
    public final void destroyItem(ViewGroup viewGroup, int i12, Object obj) {
        androidx.viewpager.widget.a aVar = this.f11928c;
        int count = aVar.getCount();
        int iF = ((aVar instanceof l0) || (aVar instanceof n0)) ? i12 : f(i12);
        if (!this.f11930e || (i12 != 1 && i12 != count)) {
            aVar.destroyItem(viewGroup, iF, obj);
            return;
        }
        SparseArray<C0128a> sparseArray = this.f11929d;
        C0128a c0128a = new C0128a();
        c0128a.f11931a = obj;
        sparseArray.put(i12, c0128a);
    }

    public final int f(int i12) {
        int count = this.f11928c.getCount();
        if (count <= 0) {
            return 0;
        }
        int i13 = (i12 - 1) % count;
        return i13 < 0 ? i13 + count : i13;
    }

    @Override // androidx.viewpager.widget.a
    public final void finishUpdate(ViewGroup viewGroup) {
        this.f11928c.finishUpdate(viewGroup);
    }

    @Override // com.alibaba.felin.core.adapter.b, androidx.viewpager.widget.a
    public final int getCount() {
        androidx.viewpager.widget.a aVar = this.f11928c;
        if (aVar.getCount() == 1) {
            return 1;
        }
        return aVar.getCount() + 2;
    }

    @Override // androidx.viewpager.widget.a
    public final Object instantiateItem(ViewGroup viewGroup, int i12) {
        C0128a c0128a;
        androidx.viewpager.widget.a aVar = this.f11928c;
        int iF = ((aVar instanceof l0) || (aVar instanceof n0)) ? i12 : f(i12);
        if (!this.f11930e || (c0128a = this.f11929d.get(i12)) == null) {
            return aVar.instantiateItem(viewGroup, iF);
        }
        this.f11929d.remove(i12);
        return c0128a.f11931a;
    }

    @Override // androidx.viewpager.widget.a
    public final boolean isViewFromObject(View view, Object obj) {
        return this.f11928c.isViewFromObject(view, obj);
    }

    @Override // androidx.viewpager.widget.a
    public final void notifyDataSetChanged() {
        this.f11929d = new SparseArray<>();
        super.notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.a
    public final void restoreState(Parcelable parcelable, ClassLoader classLoader) {
        this.f11928c.restoreState(parcelable, classLoader);
    }

    @Override // androidx.viewpager.widget.a
    public final Parcelable saveState() {
        return this.f11928c.saveState();
    }

    @Override // androidx.viewpager.widget.a
    public final void startUpdate(ViewGroup viewGroup) {
        this.f11928c.startUpdate(viewGroup);
    }
}
