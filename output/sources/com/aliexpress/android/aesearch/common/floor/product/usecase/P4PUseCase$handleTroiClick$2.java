package com.aliexpress.android.aesearch.common.floor.product.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/l;", AbilitySpanImpl.INVOKE, "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class P4PUseCase$handleTroiClick$2 extends Lambda implements l<String, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final P4PUseCase$handleTroiClick$2 INSTANCE = new P4PUseCase$handleTroiClick$2();

    public P4PUseCase$handleTroiClick$2() {
        super(1);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1639305966")) {
            iSurgeon.surgeon$dispatch("-1639305966", new Object[]{this, str});
        }
    }

    @Override // kv1.l
    public /* bridge */ /* synthetic */ kotlin.l invoke(String str) {
        invoke2(str);
        return kotlin.l.f58020a;
    }
}
