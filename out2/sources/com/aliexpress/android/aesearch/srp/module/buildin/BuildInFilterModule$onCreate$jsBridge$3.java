package com.aliexpress.android.aesearch.srp.module.buildin;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.buildin.types.BuildInFilterRefreshType;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class BuildInFilterModule$onCreate$jsBridge$3 extends FunctionReferenceImpl implements l<BuildInFilterRefreshType, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public BuildInFilterModule$onCreate$jsBridge$3(Object obj) {
        super(1, obj, BuildInFilterModule.class, "handleClose", "handleClose(Lcom/aliexpress/android/aesearch/srp/module/buildin/types/BuildInFilterRefreshType;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((BuildInFilterRefreshType) obj);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull BuildInFilterRefreshType buildInFilterRefreshType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1395256249")) {
            iSurgeon.surgeon$dispatch("1395256249", new Object[]{this, buildInFilterRefreshType});
        } else {
            kotlin.jvm.internal.i.f(buildInFilterRefreshType, "p0");
            ((BuildInFilterModule) ((CallableReference) this).receiver).u(buildInFilterRefreshType);
        }
    }
}
