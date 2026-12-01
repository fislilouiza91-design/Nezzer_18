package com.alibaba.global.payment.ui.pager;

import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.l0;
import androidx.fragment.app.n0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends jk.d<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.viewpager.widget.a f11328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SparseArray<C0095a> f11329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11330c;

    /* JADX INFO: renamed from: com.alibaba.global.payment.ui.pager.a$a, reason: collision with other inner class name */
    public static class C0095a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f11331a;
    }

    @Override // androidx.viewpager.widget.a
    public final void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        int iF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-387194151")) {
            iSurgeon.surgeon$dispatch("-387194151", new Object[]{this, viewGroup, Integer.valueOf(i10), obj});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        int iIntValue = InstrumentAPI.support(iSurgeon2, "2111551428") ? ((Integer) iSurgeon2.surgeon$dispatch("2111551428", new Object[]{this})).intValue() : 1;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1799398292")) {
            iF = ((Integer) iSurgeon3.surgeon$dispatch("1799398292", new Object[]{this})).intValue();
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            iF = (f() + (InstrumentAPI.support(iSurgeon4, "2111551428") ? ((Integer) iSurgeon4.surgeon$dispatch("2111551428", new Object[]{this})).intValue() : 1)) - 1;
        }
        androidx.viewpager.widget.a aVar = this.f11328a;
        int i11 = ((aVar instanceof l0) || (aVar instanceof n0)) ? i10 : i(i10);
        if (!this.f11330c || (i10 != iIntValue && i10 != iF)) {
            aVar.destroyItem(viewGroup, i11, obj);
            return;
        }
        SparseArray<C0095a> sparseArray = this.f11329b;
        C0095a c0095a = new C0095a();
        c0095a.f11331a = obj;
        sparseArray.put(i10, c0095a);
    }

    public final androidx.viewpager.widget.a e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1887099274") ? (androidx.viewpager.widget.a) iSurgeon.surgeon$dispatch("1887099274", new Object[]{this}) : this.f11328a;
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1046195182") ? ((Integer) iSurgeon.surgeon$dispatch("1046195182", new Object[]{this})).intValue() : this.f11328a.getCount();
    }

    @Override // androidx.viewpager.widget.a
    public final void finishUpdate(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "246646457")) {
            iSurgeon.surgeon$dispatch("246646457", new Object[]{this, viewGroup});
        } else {
            this.f11328a.finishUpdate(viewGroup);
        }
    }

    public final void g(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1808586513")) {
            iSurgeon.surgeon$dispatch("1808586513", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f11330c = z10;
        }
    }

    @Override // androidx.viewpager.widget.a
    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "493821872")) {
            return ((Integer) iSurgeon.surgeon$dispatch("493821872", new Object[]{this})).intValue();
        }
        androidx.viewpager.widget.a aVar = this.f11328a;
        if (aVar.getCount() == 1) {
            return 1;
        }
        return aVar.getCount() + 2;
    }

    public final int h(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "332341318") ? ((Integer) iSurgeon.surgeon$dispatch("332341318", new Object[]{this, Integer.valueOf(i10)})).intValue() : i10 + 1;
    }

    public final int i(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2111467838")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2111467838", new Object[]{this, Integer.valueOf(i10)})).intValue();
        }
        int iF = f();
        if (iF <= 0) {
            return 0;
        }
        int i11 = (i10 - 1) % iF;
        return i11 < 0 ? i11 + iF : i11;
    }

    @Override // androidx.viewpager.widget.a
    public final Object instantiateItem(ViewGroup viewGroup, int i10) {
        C0095a c0095a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1332847653")) {
            return iSurgeon.surgeon$dispatch("1332847653", new Object[]{this, viewGroup, Integer.valueOf(i10)});
        }
        androidx.viewpager.widget.a aVar = this.f11328a;
        int i11 = ((aVar instanceof l0) || (aVar instanceof n0)) ? i10 : i(i10);
        if (!this.f11330c || (c0095a = this.f11329b.get(i10)) == null) {
            return aVar.instantiateItem(viewGroup, i11);
        }
        this.f11329b.remove(i10);
        return c0095a.f11331a;
    }

    @Override // androidx.viewpager.widget.a
    public final boolean isViewFromObject(View view, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "694246676") ? ((Boolean) iSurgeon.surgeon$dispatch("694246676", new Object[]{this, view, obj})).booleanValue() : this.f11328a.isViewFromObject(view, obj);
    }

    @Override // androidx.viewpager.widget.a
    public final void notifyDataSetChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1371379919")) {
            iSurgeon.surgeon$dispatch("-1371379919", new Object[]{this});
        } else {
            this.f11329b = new SparseArray<>();
            super.notifyDataSetChanged();
        }
    }

    @Override // androidx.viewpager.widget.a
    public final void restoreState(Parcelable parcelable, ClassLoader classLoader) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-899130966")) {
            iSurgeon.surgeon$dispatch("-899130966", new Object[]{this, parcelable, classLoader});
        } else {
            this.f11328a.restoreState(parcelable, classLoader);
        }
    }

    @Override // androidx.viewpager.widget.a
    public final Parcelable saveState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "630816451") ? (Parcelable) iSurgeon.surgeon$dispatch("630816451", new Object[]{this}) : this.f11328a.saveState();
    }

    @Override // androidx.viewpager.widget.a
    public final void startUpdate(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1242501928")) {
            iSurgeon.surgeon$dispatch("1242501928", new Object[]{this, viewGroup});
        } else {
            this.f11328a.startUpdate(viewGroup);
        }
    }
}
