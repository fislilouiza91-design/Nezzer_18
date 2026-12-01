package od1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bonus.fragment.BonusContainerFragment;
import com.google.android.material.tabs.TabLayout;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements TabLayout.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ BonusContainerFragment a;

    public c(BonusContainerFragment bonusContainerFragment) {
        this.a = bonusContainerFragment;
    }

    @Override // com.google.android.material.tabs.TabLayout.c
    public final void onTabReselected(@Nullable TabLayout.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2094828601")) {
            iSurgeon.surgeon$dispatch("-2094828601", new Object[]{this, hVar});
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.c
    public final void onTabSelected(@Nullable TabLayout.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1695174182")) {
            iSurgeon.surgeon$dispatch("-1695174182", new Object[]{this, hVar});
        } else {
            this.a.M2(hVar.f, true);
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.c
    public final void onTabUnselected(@Nullable TabLayout.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-391742559")) {
            iSurgeon.surgeon$dispatch("-391742559", new Object[]{this, hVar});
        } else {
            this.a.M2(hVar != null ? hVar.f : null, false);
        }
    }
}
