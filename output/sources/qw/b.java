package qw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vv.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public volatile wv.b f66882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public volatile com.aliexpress.android.aehome.modules.recommend.b f66883b;

    @Override // qw.a
    @Nullable
    public final c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2119963488") ? (c) iSurgeon.surgeon$dispatch("-2119963488", new Object[]{this}) : this.f66883b;
    }

    public final void b(@NotNull com.aliexpress.android.aehome.modules.recommend.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-804440607")) {
            iSurgeon.surgeon$dispatch("-804440607", new Object[]{this, bVar});
        } else {
            this.f66883b = bVar;
        }
    }

    public final void c(@NotNull wv.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1566050119")) {
            iSurgeon.surgeon$dispatch("-1566050119", new Object[]{this, bVar});
        } else {
            this.f66882a = bVar;
        }
    }

    @Nullable
    public final d d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-165860090") ? (d) iSurgeon.surgeon$dispatch("-165860090", new Object[]{this}) : this.f66882a;
    }
}
