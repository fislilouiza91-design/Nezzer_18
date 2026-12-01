package com.aliexpress.android.moduleaisku.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kv1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class AISkuPageSource$1 extends Lambda implements a<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AISkuPageSource$1 INSTANCE = new AISkuPageSource$1();

    public AISkuPageSource$1() {
        super(0);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m780invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1415185943")) {
            iSurgeon.surgeon$dispatch("-1415185943", new Object[]{this});
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m780invoke();
        return l.a;
    }
}
