package com.aliexpress.w.library.page.rebind.fragment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.fragment.OpenWalletResultFragment;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/rebind/fragment/RebindResultFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletResultFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RebindResultFragment extends OpenWalletResultFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletResultFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-431192601") ? (String) iSurgeon.surgeon$dispatch("-431192601", new Object[]{this}) : "refund_check_page";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletResultFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String g3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1226005254") ? (String) iSurgeon.surgeon$dispatch("1226005254", new Object[]{this}) : "";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "303918971") ? (Map) iSurgeon.surgeon$dispatch("303918971", new Object[]{this}) : h3(Z2());
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletResultFragment
    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1189895356") ? (String) iSurgeon.surgeon$dispatch("1189895356", new Object[]{this}) : "Instant_Refund_Result";
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2001410584")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2001410584", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
