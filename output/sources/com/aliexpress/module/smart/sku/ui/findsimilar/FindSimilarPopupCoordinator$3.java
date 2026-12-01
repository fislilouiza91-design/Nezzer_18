package com.aliexpress.module.smart.sku.ui.findsimilar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", AbilitySpanImpl.INVOKE}, k = 3, mv = {1, 4, 1})
public final class FindSimilarPopupCoordinator$3 extends Lambda implements a<Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final FindSimilarPopupCoordinator$3 INSTANCE = new FindSimilarPopupCoordinator$3();

    public FindSimilarPopupCoordinator$3() {
        super(0);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final boolean invoke2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1073794344")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1073794344", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // kv1.a
    public /* bridge */ /* synthetic */ Boolean invoke() {
        return Boolean.valueOf(invoke2());
    }
}
