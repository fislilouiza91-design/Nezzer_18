package com.aliexpress.android.aesearch.recommend.module.pager;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends FragmentStateAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final x0 j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull FragmentManager fragmentManager, @NotNull Lifecycle lifecycle, @NotNull x0 x0Var) {
        super(fragmentManager, lifecycle);
        i.f(x0Var, "aheEngineRouter");
        this.j = x0Var;
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1035902392") ? ((Integer) iSurgeon.surgeon$dispatch("1035902392", new Object[]{this})).intValue() : this.k;
    }

    public final long getItemId(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "477680444") ? ((Long) iSurgeon.surgeon$dispatch("477680444", new Object[]{this, Integer.valueOf(i)})).longValue() : i;
    }

    public final boolean q(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "228605551")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("228605551", new Object[]{this, Long.valueOf(j)})).booleanValue();
        }
        int i = (int) (j & 4294967295L);
        return (j >>> 32) == 0 && i >= 0 && i < this.k;
    }

    @NotNull
    public final Fragment s(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2137882422")) {
            return (Fragment) iSurgeon.surgeon$dispatch("-2137882422", new Object[]{this, Integer.valueOf(i)});
        }
        RcmdTabPageFragment rcmdTabPageFragmentB = RcmdTabPageFragment.l.b(i);
        rcmdTabPageFragmentB.e3(this.j);
        return rcmdTabPageFragmentB;
    }

    public final void x(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "949570399")) {
            iSurgeon.surgeon$dispatch("949570399", new Object[]{this, Integer.valueOf(i)});
        } else if (this.k != i) {
            this.k = i;
            notifyDataSetChanged();
        }
    }
}
