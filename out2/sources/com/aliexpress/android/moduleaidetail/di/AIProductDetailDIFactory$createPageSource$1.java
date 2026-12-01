package com.aliexpress.android.moduleaidetail.di;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.a;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0001\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class AIProductDetailDIFactory$createPageSource$1 extends Lambda implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AIProductDetailDIFactory$createPageSource$1 INSTANCE = new AIProductDetailDIFactory$createPageSource$1();

    public AIProductDetailDIFactory$createPageSource$1() {
        super(0);
    }

    @Nullable
    public final Void invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1098010163")) {
            return (Void) iSurgeon.surgeon$dispatch("-1098010163", new Object[]{this});
        }
        return null;
    }
}
