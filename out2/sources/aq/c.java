package aq;

import anetwork.channel.g;
import anetwork.channel.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.systemwebview.net.adapter.WebResponseFuture$1;
import com.aliexpress.adc.config.AdcConfigManager;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements g0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final zp.a a;

    @NotNull
    public final WebResponseFuture$1 b;

    @Nullable
    public zp.b c;

    public c(@NotNull zp.a aVar, @NotNull WebResponseFuture$1 webResponseFuture$1) {
        this.a = aVar;
        this.b = webResponseFuture$1;
    }

    public final void onDataReceived(@Nullable h hVar, @Nullable Object obj) {
        byte[] bytedata;
        zp.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-949496506")) {
            iSurgeon.surgeon$dispatch("-949496506", new Object[]{this, hVar, obj});
        } else {
            if (hVar == null || (bytedata = hVar.getBytedata()) == null || (bVar = this.c) == null) {
                return;
            }
            bVar.g(hVar.getSize(), bytedata);
        }
    }

    public final void onFinished(@Nullable g gVar, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1647795123")) {
            iSurgeon.surgeon$dispatch("1647795123", new Object[]{this, gVar, obj});
            return;
        }
        zp.b bVar = this.c;
        if (bVar != null) {
            bVar.a();
        }
    }

    public final boolean onResponseCode(int i, @Nullable Map<String, List<String>> map, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2134217165")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2134217165", new Object[]{this, Integer.valueOf(i), map, obj})).booleanValue();
        }
        if (this.c != null) {
            return false;
        }
        zp.b bVar = new zp.b(i);
        this.c = bVar;
        if (i == 200) {
            boolean zD = AdcConfigManager.a.d();
            zp.a aVar = this.a;
            bVar.e(zD ? new yp.c(aVar) : new yp.b(aVar));
        }
        bVar.d(map);
        invoke(bVar.b());
        return true;
    }
}
