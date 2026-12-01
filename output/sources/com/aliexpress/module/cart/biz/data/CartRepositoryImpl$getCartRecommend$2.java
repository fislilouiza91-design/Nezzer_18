package com.aliexpress.module.cart.biz.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/l;", AbilitySpanImpl.INVOKE, "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class CartRepositoryImpl$getCartRecommend$2 extends Lambda implements kv1.l<Throwable, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final CartRepositoryImpl$getCartRecommend$2 INSTANCE = new CartRepositoryImpl$getCartRecommend$2();

    public CartRepositoryImpl$getCartRecommend$2() {
        super(1);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2089022199")) {
            iSurgeon.surgeon$dispatch("-2089022199", new Object[]{this, th2});
        }
    }

    @Override // kv1.l
    public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th2) {
        invoke2(th2);
        return kotlin.l.f58020a;
    }
}
