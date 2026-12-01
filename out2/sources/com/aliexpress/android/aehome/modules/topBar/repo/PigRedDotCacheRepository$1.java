package com.aliexpress.android.aehome.modules.topBar.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kv1.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class PigRedDotCacheRepository$1 extends FunctionReferenceImpl implements a<Long> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final PigRedDotCacheRepository$1 INSTANCE = new PigRedDotCacheRepository$1();

    public PigRedDotCacheRepository$1() {
        super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Long m247invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1312561460") ? (Long) iSurgeon.surgeon$dispatch("-1312561460", new Object[]{this}) : Long.valueOf(System.currentTimeMillis());
    }
}
