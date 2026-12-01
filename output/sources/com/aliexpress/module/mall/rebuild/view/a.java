package com.aliexpress.module.mall.rebuild.view;

import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class a extends androidx.viewpager.widget.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.viewpager.widget.a f32290a;

    /* JADX INFO: renamed from: com.aliexpress.module.mall.rebuild.view.a$a, reason: collision with other inner class name */
    public static class C0276a extends DataSetObserver {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f32291a;

        public C0276a(a aVar) {
            this.f32291a = aVar;
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "295019244")) {
                iSurgeon.surgeon$dispatch("295019244", new Object[]{this});
                return;
            }
            a aVar = this.f32291a;
            if (aVar != null) {
                a.e(aVar);
            }
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1980910217")) {
                iSurgeon.surgeon$dispatch("-1980910217", new Object[]{this});
            } else {
                onChanged();
            }
        }
    }

    public a(@NonNull androidx.viewpager.widget.a aVar) {
        this.f32290a = aVar;
        aVar.registerDataSetObserver(new C0276a(this));
    }

    public static void e(a aVar) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1876638051")) {
            iSurgeon.surgeon$dispatch("1876638051", new Object[]{aVar});
        } else {
            super.notifyDataSetChanged();
        }
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(@NonNull ViewGroup viewGroup, int i12, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "629875754")) {
            iSurgeon.surgeon$dispatch("629875754", new Object[]{this, viewGroup, Integer.valueOf(i12), obj});
        } else {
            this.f32290a.destroyItem(viewGroup, i12, obj);
        }
    }

    public final androidx.viewpager.widget.a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-938800803") ? (androidx.viewpager.widget.a) iSurgeon.surgeon$dispatch("-938800803", new Object[]{this}) : this.f32290a;
    }

    @Override // androidx.viewpager.widget.a
    public final void finishUpdate(@NonNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1234446922")) {
            iSurgeon.surgeon$dispatch("1234446922", new Object[]{this, viewGroup});
        } else {
            this.f32290a.finishUpdate(viewGroup);
        }
    }

    @Override // androidx.viewpager.widget.a
    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1334449857") ? ((Integer) iSurgeon.surgeon$dispatch("1334449857", new Object[]{this})).intValue() : this.f32290a.getCount();
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(@NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "513772128") ? ((Integer) iSurgeon.surgeon$dispatch("513772128", new Object[]{this, obj})).intValue() : this.f32290a.getItemPosition(obj);
    }

    @Override // androidx.viewpager.widget.a
    public CharSequence getPageTitle(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "589135339") ? (CharSequence) iSurgeon.surgeon$dispatch("589135339", new Object[]{this, Integer.valueOf(i12)}) : this.f32290a.getPageTitle(i12);
    }

    @Override // androidx.viewpager.widget.a
    public float getPageWidth(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1255329459") ? ((Float) iSurgeon.surgeon$dispatch("-1255329459", new Object[]{this, Integer.valueOf(i12)})).floatValue() : this.f32290a.getPageWidth(i12);
    }

    @Override // androidx.viewpager.widget.a
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup viewGroup, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-131885772") ? iSurgeon.surgeon$dispatch("-131885772", new Object[]{this, viewGroup, Integer.valueOf(i12)}) : this.f32290a.instantiateItem(viewGroup, i12);
    }

    @Override // androidx.viewpager.widget.a
    public final boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1142697379") ? ((Boolean) iSurgeon.surgeon$dispatch("1142697379", new Object[]{this, view, obj})).booleanValue() : this.f32290a.isViewFromObject(view, obj);
    }

    @Override // androidx.viewpager.widget.a
    public final void notifyDataSetChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-883536702")) {
            iSurgeon.surgeon$dispatch("-883536702", new Object[]{this});
        } else {
            this.f32290a.notifyDataSetChanged();
        }
    }

    @Override // androidx.viewpager.widget.a
    public final void registerDataSetObserver(@NonNull DataSetObserver dataSetObserver) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1596480435")) {
            iSurgeon.surgeon$dispatch("-1596480435", new Object[]{this, dataSetObserver});
        } else {
            this.f32290a.registerDataSetObserver(dataSetObserver);
        }
    }

    @Override // androidx.viewpager.widget.a
    public final void restoreState(Parcelable parcelable, ClassLoader classLoader) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "938773115")) {
            iSurgeon.surgeon$dispatch("938773115", new Object[]{this, parcelable, classLoader});
        } else {
            this.f32290a.restoreState(parcelable, classLoader);
        }
    }

    @Override // androidx.viewpager.widget.a
    public final Parcelable saveState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1932731538") ? (Parcelable) iSurgeon.surgeon$dispatch("1932731538", new Object[]{this}) : this.f32290a.saveState();
    }

    @Override // androidx.viewpager.widget.a
    public void setPrimaryItem(@NonNull ViewGroup viewGroup, int i12, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1165879028")) {
            iSurgeon.surgeon$dispatch("-1165879028", new Object[]{this, viewGroup, Integer.valueOf(i12), obj});
        } else {
            this.f32290a.setPrimaryItem(viewGroup, i12, obj);
        }
    }

    @Override // androidx.viewpager.widget.a
    public final void startUpdate(@NonNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1135819127")) {
            iSurgeon.surgeon$dispatch("1135819127", new Object[]{this, viewGroup});
        } else {
            this.f32290a.startUpdate(viewGroup);
        }
    }

    @Override // androidx.viewpager.widget.a
    public final void unregisterDataSetObserver(@NonNull DataSetObserver dataSetObserver) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-252634138")) {
            iSurgeon.surgeon$dispatch("-252634138", new Object[]{this, dataSetObserver});
        } else {
            this.f32290a.unregisterDataSetObserver(dataSetObserver);
        }
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public void destroyItem(@NonNull View view, int i12, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-121167581")) {
            iSurgeon.surgeon$dispatch("-121167581", new Object[]{this, view, Integer.valueOf(i12), obj});
        } else {
            this.f32290a.destroyItem(view, i12, obj);
        }
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public final void finishUpdate(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-819896345")) {
            iSurgeon.surgeon$dispatch("-819896345", new Object[]{this, view});
        } else {
            this.f32290a.finishUpdate(view);
        }
    }

    @Override // androidx.viewpager.widget.a
    @NonNull
    @Deprecated
    public Object instantiateItem(@NonNull View view, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1882088187") ? iSurgeon.surgeon$dispatch("1882088187", new Object[]{this, view, Integer.valueOf(i12)}) : this.f32290a.instantiateItem(view, i12);
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public void setPrimaryItem(@NonNull View view, int i12, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-706795775")) {
            iSurgeon.surgeon$dispatch("-706795775", new Object[]{this, view, Integer.valueOf(i12), obj});
        } else {
            this.f32290a.setPrimaryItem(view, i12, obj);
        }
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public final void startUpdate(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140588186")) {
            iSurgeon.surgeon$dispatch("2140588186", new Object[]{this, view});
        } else {
            this.f32290a.startUpdate(view);
        }
    }
}
