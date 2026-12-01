package com.aliexpress.module.smart.sku.ui.findsimilar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.a;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0001\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", AbilitySpanImpl.INVOKE}, k = 3, mv = {1, 4, 1})
public final class HeaderFindSimilarChipBinder$bind$1 extends Lambda implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final HeaderFindSimilarChipBinder$bind$1 INSTANCE = new HeaderFindSimilarChipBinder$bind$1();

    public HeaderFindSimilarChipBinder$bind$1() {
        super(0);
    }

    @Override // kv1.a
    @Nullable
    public final Void invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-899016559")) {
            return (Void) iSurgeon.surgeon$dispatch("-899016559", new Object[]{this});
        }
        return null;
    }
}
