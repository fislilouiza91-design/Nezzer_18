package com.aliexpress.android.aeflash.config;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "<anonymous>", "()V"}, k = 3, mv = {1, 5, 1})
public final class AESreRuntimeConfigs$doSomethingAboutVersion$1 extends Lambda implements kv1.a<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AESreRuntimeConfigs$doSomethingAboutVersion$1 INSTANCE = new AESreRuntimeConfigs$doSomethingAboutVersion$1();

    public AESreRuntimeConfigs$doSomethingAboutVersion$1() {
        super(0);
    }

    @Override // kv1.a
    public /* bridge */ /* synthetic */ l invoke() {
        invoke2();
        return l.f58020a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1371714774")) {
            iSurgeon.surgeon$dispatch("-1371714774", new Object[]{this});
        } else {
            AESreRuntimeConfigs.a();
        }
    }
}
