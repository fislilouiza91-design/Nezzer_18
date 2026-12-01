package com.aliexpress.android.aesearch.srp.module.appbar.smartnav;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class SmartNavAdapter$createItemView$1 extends FunctionReferenceImpl implements l<Integer, Integer> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ float $density;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartNavAdapter$createItemView$1(float f) {
        super(1, i.a.class, "dp", "createItemView$dp(FI)I", 0);
        this.$density = f;
    }

    @NotNull
    public final Integer invoke(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2048073577") ? (Integer) iSurgeon.surgeon$dispatch("-2048073577", new Object[]{this, Integer.valueOf(i)}) : Integer.valueOf(b.p(this.$density, i));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }
}
