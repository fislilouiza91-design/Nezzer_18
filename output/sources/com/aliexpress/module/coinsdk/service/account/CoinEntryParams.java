package com.aliexpress.module.coinsdk.service.account;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class CoinEntryParams {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final Integer backgroundColor;
    private final String bizCode;
    private final Integer pillHeightDp;
    private final CoinEntryViewType viewType;

    public CoinEntryParams(@NonNull String str, @NonNull CoinEntryViewType coinEntryViewType) {
        this(str, coinEntryViewType, null);
    }

    @Nullable
    @ColorInt
    public Integer getBackgroundColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1773931017") ? (Integer) iSurgeon.surgeon$dispatch("-1773931017", new Object[]{this}) : this.backgroundColor;
    }

    @NonNull
    public String getBizCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "838780699") ? (String) iSurgeon.surgeon$dispatch("838780699", new Object[]{this}) : this.bizCode;
    }

    @Nullable
    public Integer getPillHeightDp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1041514976") ? (Integer) iSurgeon.surgeon$dispatch("-1041514976", new Object[]{this}) : this.pillHeightDp;
    }

    @NonNull
    public CoinEntryViewType getViewType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1363480659") ? (CoinEntryViewType) iSurgeon.surgeon$dispatch("-1363480659", new Object[]{this}) : this.viewType;
    }

    public CoinEntryParams(@NonNull String str, @NonNull CoinEntryViewType coinEntryViewType, @Nullable @ColorInt Integer num) {
        this(str, coinEntryViewType, num, null);
    }

    public CoinEntryParams(@NonNull String str, @NonNull CoinEntryViewType coinEntryViewType, @Nullable @ColorInt Integer num, @Nullable Integer num2) {
        this.bizCode = str == null ? "" : str.trim();
        this.viewType = coinEntryViewType == null ? CoinEntryViewType.ICON_ONLY : coinEntryViewType;
        this.backgroundColor = num;
        this.pillHeightDp = (num2 == null || num2.intValue() <= 0) ? null : num2;
    }
}
