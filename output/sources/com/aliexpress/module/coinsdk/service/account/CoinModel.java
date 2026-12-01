package com.aliexpress.module.coinsdk.service.account;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class CoinModel {

    @Nullable
    public final String amountText;

    @Nullable
    public final Long coinBalance;

    @Nullable
    public final Long coinNum;

    @Nullable
    public final Boolean showRedDot;

    public CoinModel(@Nullable Long l12, @Nullable Long l13, @Nullable String str) {
        this(l12, l13, str, null);
    }

    public CoinModel(@Nullable Long l12, @Nullable Long l13, @Nullable String str, @Nullable Boolean bool) {
        this.coinBalance = l12;
        this.coinNum = l13;
        this.amountText = str;
        this.showRedDot = bool;
    }
}
