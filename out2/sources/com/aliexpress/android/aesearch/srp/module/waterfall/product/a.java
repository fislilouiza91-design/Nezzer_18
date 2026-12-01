package com.aliexpress.android.aesearch.srp.module.waterfall.product;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.ahe.widget.player.d;
import com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$1;
import com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$10;
import com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$11;
import com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$2;
import com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$3;
import com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$4;
import com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$5;
import com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$6;
import com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$7;
import com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$8;
import com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$9;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends com.aliexpress.android.aesearch.common.floor.product.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final ItemListModule$registerDelegates$11 s;

    public a() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    @Nullable
    public final p<Integer, l<? super com.aliexpress.android.aesearch.srp.module.performance.a, kotlin.l>, kotlin.l> y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-249524079") ? (p) iSurgeon.surgeon$dispatch("-249524079", new Object[]{this}) : this.s;
    }

    public a(@Nullable ItemListModule$registerDelegates$1 itemListModule$registerDelegates$1, @Nullable ItemListModule$registerDelegates$2 itemListModule$registerDelegates$2, @Nullable ItemListModule$registerDelegates$3 itemListModule$registerDelegates$3, @Nullable ItemListModule$registerDelegates$4 itemListModule$registerDelegates$4, @Nullable ItemListModule$registerDelegates$5 itemListModule$registerDelegates$5, @Nullable ItemListModule$registerDelegates$6 itemListModule$registerDelegates$6, @Nullable ItemListModule$registerDelegates$7 itemListModule$registerDelegates$7, @Nullable ItemListModule$registerDelegates$8 itemListModule$registerDelegates$8, @Nullable ItemListModule$registerDelegates$9 itemListModule$registerDelegates$9, @Nullable ItemListModule$registerDelegates$10 itemListModule$registerDelegates$10, @Nullable d dVar, @Nullable ItemListModule$registerDelegates$11 itemListModule$registerDelegates$11) {
        super(itemListModule$registerDelegates$1, itemListModule$registerDelegates$2, itemListModule$registerDelegates$3, itemListModule$registerDelegates$4, itemListModule$registerDelegates$5, itemListModule$registerDelegates$6, itemListModule$registerDelegates$7, itemListModule$registerDelegates$8, itemListModule$registerDelegates$9, itemListModule$registerDelegates$10, null, dVar, 1024);
        this.s = itemListModule$registerDelegates$11;
    }
}
