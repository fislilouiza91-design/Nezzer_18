package com.aliexpress.android.aeaicart.ui.floor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.coinsdk.service.account.CoinAccountDataListener;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements CoinAccountDataListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.module.coinsdk.service.account.CoinAccountDataListener
    public final void onCoinAmountChanged(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-962040687")) {
            iSurgeon.surgeon$dispatch("-962040687", new Object[]{this, str});
        }
    }
}
