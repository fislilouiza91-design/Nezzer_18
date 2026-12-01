package kd1;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.l0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bonus.bean.BonusType;
import com.aliexpress.w.library.page.bonus.fragment.BonusContainerFragment$initData$1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends l0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final BonusContainerFragment$initData$1 f;

    @NotNull
    public final ArrayList g;

    public d(@NotNull FragmentManager fragmentManager, @NotNull BonusContainerFragment$initData$1 bonusContainerFragment$initData$1) {
        super(fragmentManager, 0);
        this.f = bonusContainerFragment$initData$1;
        this.g = new ArrayList();
    }

    @NotNull
    public final Fragment e(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1696304232") ? (Fragment) iSurgeon.surgeon$dispatch("-1696304232", new Object[]{this, Integer.valueOf(i)}) : (Fragment) this.f.invoke(this.g.get(i));
    }

    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1020310510") ? ((Integer) iSurgeon.surgeon$dispatch("1020310510", new Object[]{this})).intValue() : this.g.size();
    }

    public final void setData(@NotNull List<? extends BonusType> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1369518245")) {
            iSurgeon.surgeon$dispatch("-1369518245", new Object[]{this, list});
            return;
        }
        i.f(list, "data");
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.g;
        arrayList.clear();
        arrayList.addAll(list);
        notifyDataSetChanged();
    }
}
