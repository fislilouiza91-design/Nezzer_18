package com.aliexpress.android.aesearch.category.module.content;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicFragment;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends FragmentStateAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull AEBasicFragment aEBasicFragment, boolean z) {
        super(aEBasicFragment);
        kotlin.jvm.internal.i.f(aEBasicFragment, "fragment");
        this.j = z;
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1289546693") ? ((Integer) iSurgeon.surgeon$dispatch("1289546693", new Object[]{this})).intValue() : this.k;
    }

    public final long getItemId(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1157807991") ? ((Long) iSurgeon.surgeon$dispatch("-1157807991", new Object[]{this, Integer.valueOf(i)})).longValue() : i;
    }

    public final boolean q(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-498355710")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-498355710", new Object[]{this, Long.valueOf(j)})).booleanValue();
        }
        return 0 <= j && j < ((long) this.k);
    }

    @NotNull
    public final Fragment s(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1952511081") ? (Fragment) iSurgeon.surgeon$dispatch("-1952511081", new Object[]{this, Integer.valueOf(i)}) : CategoryFeedFragment.p.a(i, this.j);
    }

    public final void x(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1551576041")) {
            iSurgeon.surgeon$dispatch("1551576041", new Object[]{this, Integer.valueOf(i)});
        } else {
            if (i == this.k) {
                return;
            }
            this.k = i;
            notifyDataSetChanged();
        }
    }
}
