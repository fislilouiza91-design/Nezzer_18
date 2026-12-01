package hr;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.prefetch.html.j;
import dr.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sr.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends dr.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // dr.e
    public final boolean a(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1821914641")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1821914641", new Object[]{this, gVar})).booleanValue();
        }
        return (er.a.a.y(gVar.e()) || !l.a(gVar.e()) || gVar.h() || gVar.j() || gVar.c()) ? false : true;
    }

    @Override // dr.e
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1885600921") ? (String) iSurgeon.surgeon$dispatch("1885600921", new Object[]{this}) : "ssr_snapshot";
    }

    @Override // dr.e
    @Nullable
    public final Uri c(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "658735305")) {
            return (Uri) iSurgeon.surgeon$dispatch("658735305", new Object[]{this, gVar});
        }
        Uri uriE = gVar.e();
        j jVar = j.a;
        if (jVar.d(uriE)) {
            return jVar.c(uriE);
        }
        return null;
    }
}
