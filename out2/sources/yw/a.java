package yw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.ahe.handler.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.aesearch.category.usecase.e x;

    public a(@NotNull com.aliexpress.android.aesearch.category.usecase.e eVar) {
        super(7, null);
        this.x = eVar;
    }

    @NotNull
    public final com.aliexpress.android.aesearch.category.usecase.e T() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1156383862") ? (com.aliexpress.android.aesearch.category.usecase.e) iSurgeon.surgeon$dispatch("1156383862", new Object[]{this}) : this.x;
    }
}
