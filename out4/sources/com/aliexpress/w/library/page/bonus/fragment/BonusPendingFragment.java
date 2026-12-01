package com.aliexpress.w.library.page.bonus.fragment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/bonus/fragment/BonusPendingFragment;", "Lcom/aliexpress/w/library/page/bonus/fragment/BaseBonusListFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BonusPendingFragment extends BaseBonusListFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.w.library.page.bonus.fragment.BaseBonusListFragment
    @NotNull
    public final String Q2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1357917127") ? (String) iSurgeon.surgeon$dispatch("-1357917127", new Object[]{this}) : "pending";
    }
}
