package com.aliexpress.android.aesearch.recommend.module.waterfall;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", AbilitySpanImpl.INVOKE, "()Ljava/lang/Float;"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class RcmdItemAHEFloorDelegate$1 extends Lambda implements kv1.a<Float> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final RcmdItemAHEFloorDelegate$1 INSTANCE = new RcmdItemAHEFloorDelegate$1();

    public RcmdItemAHEFloorDelegate$1() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kv1.a
    @NotNull
    public final Float invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-741498814") ? (Float) iSurgeon.surgeon$dispatch("-741498814", new Object[]{this}) : Float.valueOf(0.0f);
    }
}
