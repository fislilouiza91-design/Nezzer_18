package com.aliexpress.module.coinsdk.service.account;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface CoinAccountDataHandle {
    void dispose();

    @Nullable
    CoinModel getCoinModel();

    void notifyCoinChannelReturn();

    void refreshFromHost();

    void syncOnPageEnter();
}
