package com.aliexpress.module.global.payment.front;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "error", "Lkotlin/l;", AbilitySpanImpl.INVOKE, "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class AEFrontPaymentEngine$collectValidateSdkResult$errorAction$1 extends Lambda implements l<Object, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AEFrontPaymentEngine$collectValidateSdkResult$errorAction$1 INSTANCE = new AEFrontPaymentEngine$collectValidateSdkResult$errorAction$1();

    public AEFrontPaymentEngine$collectValidateSdkResult$errorAction$1() {
        super(1);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-421584370")) {
            iSurgeon.surgeon$dispatch("-421584370", new Object[]{this, obj});
        }
    }

    @Override // kv1.l
    public /* bridge */ /* synthetic */ kotlin.l invoke(Object obj) {
        invoke2(obj);
        return kotlin.l.f58020a;
    }
}
