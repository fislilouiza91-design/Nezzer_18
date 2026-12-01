package com.aliexpress.module.home.kr.anc.tab;

import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class m extends androidx.viewpager.widget.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.viewpager.widget.a f31565a;

    public static class a extends DataSetObserver {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f31566a;

        public a(m mVar) {
            this.f31566a = mVar;
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2076012007")) {
                iSurgeon.surgeon$dispatch("-2076012007", new Object[]{this});
                return;
            }
            m mVar = this.f31566a;
            if (mVar != null) {
                m.e(mVar);
            }
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-251312604")) {
                iSurgeon.surgeon$dispatch("-251312604", new Object[]{this});
            } else {
                onChanged();
            }
        }
    }

    public m(@NonNull androidx.viewpager.widget.a aVar) {
        this.f31565a = aVar;
        aVar.registerDataSetObserver(new a(this));
    }

    public static void e(m mVar) {
        mVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "560205776")) {
            iSurgeon.surgeon$dispatch("560205776", new Object[]{mVar});
        } else {
            super.notifyDataSetChanged();
        }
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(@NonNull ViewGroup viewGroup, int i12, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-503373603")) {
            iSurgeon.surgeon$dispatch("-503373603", new Object[]{this, viewGroup, Integer.valueOf(i12), obj});
        } else {
            this.f31565a.destroyItem(viewGroup, i12, obj);
        }
    }

    public final androidx.viewpager.widget.a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-729327728") ? (androidx.viewpager.widget.a) iSurgeon.surgeon$dispatch("-729327728", new Object[]{this}) : this.f31565a;
    }

    @Override // androidx.viewpager.widget.a
    public final void finishUpdate(@NonNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1712521795")) {
            iSurgeon.surgeon$dispatch("-1712521795", new Object[]{this, viewGroup});
        } else {
            this.f31565a.finishUpdate(viewGroup);
        }
    }

    @Override // androidx.viewpager.widget.a
    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-389905228") ? ((Integer) iSurgeon.surgeon$dispatch("-389905228", new Object[]{this})).intValue() : this.f31565a.getCount();
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(@NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "504734669") ? ((Integer) iSurgeon.surgeon$dispatch("504734669", new Object[]{this, obj})).intValue() : this.f31565a.getItemPosition(obj);
    }

    @Override // androidx.viewpager.widget.a
    public CharSequence getPageTitle(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1937133918") ? (CharSequence) iSurgeon.surgeon$dispatch("1937133918", new Object[]{this, Integer.valueOf(i12)}) : this.f31565a.getPageTitle(i12);
    }

    @Override // androidx.viewpager.widget.a
    public float getPageWidth(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1109753030") ? ((Float) iSurgeon.surgeon$dispatch("-1109753030", new Object[]{this, Integer.valueOf(i12)})).floatValue() : this.f31565a.getPageWidth(i12);
    }

    @Override // androidx.viewpager.widget.a
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup viewGroup, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1974433697") ? iSurgeon.surgeon$dispatch("1974433697", new Object[]{this, viewGroup, Integer.valueOf(i12)}) : this.f31565a.instantiateItem(viewGroup, i12);
    }

    @Override // androidx.viewpager.widget.a
    public final boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "967593616") ? ((Boolean) iSurgeon.surgeon$dispatch("967593616", new Object[]{this, view, obj})).booleanValue() : this.f31565a.isViewFromObject(view, obj);
    }

    @Override // androidx.viewpager.widget.a
    public final void notifyDataSetChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2135792075")) {
            iSurgeon.surgeon$dispatch("-2135792075", new Object[]{this});
        } else {
            this.f31565a.notifyDataSetChanged();
        }
    }

    @Override // androidx.viewpager.widget.a
    public final void registerDataSetObserver(@NonNull DataSetObserver dataSetObserver) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "509839034")) {
            iSurgeon.surgeon$dispatch("509839034", new Object[]{this, dataSetObserver});
        } else {
            this.f31565a.registerDataSetObserver(dataSetObserver);
        }
    }

    @Override // androidx.viewpager.widget.a
    public final void restoreState(Parcelable parcelable, ClassLoader classLoader) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1810167214")) {
            iSurgeon.surgeon$dispatch("1810167214", new Object[]{this, parcelable, classLoader});
        } else {
            this.f31565a.restoreState(parcelable, classLoader);
        }
    }

    @Override // androidx.viewpager.widget.a
    public final Parcelable saveState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-632638145") ? (Parcelable) iSurgeon.surgeon$dispatch("-632638145", new Object[]{this}) : this.f31565a.saveState();
    }

    @Override // androidx.viewpager.widget.a
    public void setPrimaryItem(@NonNull ViewGroup viewGroup, int i12, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "940440441")) {
            iSurgeon.surgeon$dispatch("940440441", new Object[]{this, viewGroup, Integer.valueOf(i12), obj});
        } else {
            this.f31565a.setPrimaryItem(viewGroup, i12, obj);
        }
    }

    @Override // androidx.viewpager.widget.a
    public final void startUpdate(@NonNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1040755620")) {
            iSurgeon.surgeon$dispatch("1040755620", new Object[]{this, viewGroup});
        } else {
            this.f31565a.startUpdate(viewGroup);
        }
    }

    @Override // androidx.viewpager.widget.a
    public final void unregisterDataSetObserver(@NonNull DataSetObserver dataSetObserver) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "990779155")) {
            iSurgeon.surgeon$dispatch("990779155", new Object[]{this, dataSetObserver});
        } else {
            this.f31565a.unregisterDataSetObserver(dataSetObserver);
        }
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public void destroyItem(@NonNull View view, int i12, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "993968272")) {
            iSurgeon.surgeon$dispatch("993968272", new Object[]{this, view, Integer.valueOf(i12), obj});
        } else {
            this.f31565a.destroyItem(view, i12, obj);
        }
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public final void finishUpdate(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "909701268")) {
            iSurgeon.surgeon$dispatch("909701268", new Object[]{this, view});
        } else {
            this.f31565a.finishUpdate(view);
        }
    }

    @Override // androidx.viewpager.widget.a
    @NonNull
    @Deprecated
    public Object instantiateItem(@NonNull View view, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1322250350") ? iSurgeon.surgeon$dispatch("1322250350", new Object[]{this, view, Integer.valueOf(i12)}) : this.f31565a.instantiateItem(view, i12);
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public void setPrimaryItem(@NonNull View view, int i12, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1266633612")) {
            iSurgeon.surgeon$dispatch("-1266633612", new Object[]{this, view, Integer.valueOf(i12), obj});
        } else {
            this.f31565a.setPrimaryItem(view, i12, obj);
        }
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public final void startUpdate(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1780739661")) {
            iSurgeon.surgeon$dispatch("1780739661", new Object[]{this, view});
        } else {
            this.f31565a.startUpdate(view);
        }
    }
}
