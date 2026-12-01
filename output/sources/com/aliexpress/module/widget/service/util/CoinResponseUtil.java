package com.aliexpress.module.widget.service.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.widget.service.bean.CoinResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/module/widget/service/util/CoinResponseUtil;", "", "()V", "coinResponse", "Lcom/aliexpress/module/widget/service/bean/CoinResponse;", "getCoinResponse", "()Lcom/aliexpress/module/widget/service/bean/CoinResponse;", "setCoinResponse", "(Lcom/aliexpress/module/widget/service/bean/CoinResponse;)V", "widget-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CoinResponseUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final CoinResponseUtil INSTANCE = new CoinResponseUtil();

    @Nullable
    private static CoinResponse coinResponse;

    private CoinResponseUtil() {
    }

    @Nullable
    public final CoinResponse getCoinResponse() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1156865303") ? (CoinResponse) iSurgeon.surgeon$dispatch("1156865303", new Object[]{this}) : coinResponse;
    }

    public final void setCoinResponse(@Nullable CoinResponse coinResponse2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "729736785")) {
            iSurgeon.surgeon$dispatch("729736785", new Object[]{this, coinResponse2});
        } else {
            coinResponse = coinResponse2;
        }
    }
}
