package aq;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.systemwebview.net.adapter.WebResponseFuture$1;
import com.taobao.mtop.SsrRequest;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sr.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends com.aliexpress.adc.bridge.systemwebview.net.adapter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final k a = new k();

    @Override // com.aliexpress.adc.bridge.systemwebview.net.adapter.a
    public final void a(@NotNull String str, @Nullable Map map, @NotNull zp.a aVar, @NotNull WebResponseFuture$1 webResponseFuture$1) {
        SsrRequest ssrRequestBuild;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1325755737")) {
            iSurgeon.surgeon$dispatch("-1325755737", new Object[]{this, str, map, aVar, webResponseFuture$1});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "246927114")) {
            ssrRequestBuild = (SsrRequest) iSurgeon2.surgeon$dispatch("246927114", new Object[]{this, str, map});
        } else {
            ssrRequestBuild = new SsrRequest.Builder().url(str).headers(map).build();
            i.e(ssrRequestBuild, "Builder().url(url).headers(headers).build()");
        }
        this.a.asyncSend(ssrRequestBuild, new d(aVar, webResponseFuture$1), j0.a.a());
    }
}
