package com.aliexpress.android.aesearch.srp.module.buildin;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class BuildInFilterModule$onCreate$jsBridge$4 extends FunctionReferenceImpl implements l<l<? super n00.b, ? extends kotlin.l>, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public BuildInFilterModule$onCreate$jsBridge$4(Object obj) {
        super(1, obj, BuildInFilterModule.class, "addFilterDataCallback", "addFilterDataCallback(Lkotlin/jvm/functions/Function1;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((l<? super n00.b, kotlin.l>) obj);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull l<? super n00.b, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1701252032")) {
            iSurgeon.surgeon$dispatch("1701252032", new Object[]{this, lVar});
        } else {
            kotlin.jvm.internal.i.f(lVar, "p0");
            BuildInFilterModule.q((BuildInFilterModule) ((CallableReference) this).receiver, lVar);
        }
    }
}
