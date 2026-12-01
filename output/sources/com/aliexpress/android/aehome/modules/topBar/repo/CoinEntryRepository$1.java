package com.aliexpress.android.aehome.modules.topBar.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kv1.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CoinEntryRepository$1 extends FunctionReferenceImpl implements a<kw.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final CoinEntryRepository$1 INSTANCE = new CoinEntryRepository$1();

    public CoinEntryRepository$1() {
        super(0, kw.a.class, "<init>", "<init>()V", 0);
    }

    @Override // kv1.a
    @NotNull
    public final kw.a invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "338374422") ? (kw.a) iSurgeon.surgeon$dispatch("338374422", new Object[]{this}) : new kw.a();
    }
}
