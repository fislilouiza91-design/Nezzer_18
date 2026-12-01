package com.aliexpress.android.aesearch.common.searchbar.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class ShadingRepository$2 extends FunctionReferenceImpl implements kv1.l<kv1.a<? extends kotlin.l>, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final ShadingRepository$2 INSTANCE = new ShadingRepository$2();

    public ShadingRepository$2() {
        super(1, ShadingRepositoryKt.class, "submitToThreadPool", "submitToThreadPool(Lkotlin/jvm/functions/Function0;)V", 1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((kv1.a<kotlin.l>) obj);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull kv1.a<kotlin.l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-524113317")) {
            iSurgeon.surgeon$dispatch("-524113317", new Object[]{this, aVar});
        } else {
            kotlin.jvm.internal.i.f(aVar, "p0");
            ShadingRepositoryKt.d(aVar);
        }
    }
}
