package kw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.repo.PigRedDotCacheRepository$1;
import jw.e;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e a;

    @NotNull
    public final kv1.a<Long> b;

    public d(e eVar) {
        PigRedDotCacheRepository$1 pigRedDotCacheRepository$1 = PigRedDotCacheRepository$1.INSTANCE;
        i.f(pigRedDotCacheRepository$1, "now");
        this.a = eVar;
        this.b = pigRedDotCacheRepository$1;
    }

    public final void a(@NotNull l<? super lw.e, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-728276792")) {
            iSurgeon.surgeon$dispatch("-728276792", new Object[]{this, lVar});
        } else {
            lw.d dVarC = this.a.c();
            lVar.invoke(new lw.e(true, dVarC == null || dVarC.b(((Number) this.b.invoke()).longValue()) || dVarC.a(), null));
        }
    }
}
