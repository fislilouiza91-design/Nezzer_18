package com.aliexpress.android.aeaicart.viewmodel.floor;

import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/os/Bundle;", AbilitySpanImpl.INVOKE}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class ProductAHEFloorViewModel$bundleFactory$1 extends Lambda implements kv1.a<Bundle> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final ProductAHEFloorViewModel$bundleFactory$1 INSTANCE = new ProductAHEFloorViewModel$bundleFactory$1();

    public ProductAHEFloorViewModel$bundleFactory$1() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kv1.a
    @NotNull
    public final Bundle invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1136364168") ? (Bundle) iSurgeon.surgeon$dispatch("-1136364168", new Object[]{this}) : new Bundle();
    }
}
