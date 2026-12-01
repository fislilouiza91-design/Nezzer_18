package hr;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.j;
import dr.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends dr.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // dr.e
    public final boolean a(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "907317288") ? ((Boolean) iSurgeon.surgeon$dispatch("907317288", new Object[]{this, gVar})).booleanValue() : j.a.f();
    }

    @Override // dr.e
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1033908160") ? (String) iSurgeon.surgeon$dispatch("-1033908160", new Object[]{this}) : "debugTime";
    }

    @Override // dr.e
    @Nullable
    public final Uri c(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "200127984") ? (Uri) iSurgeon.surgeon$dispatch("200127984", new Object[]{this, gVar}) : kq.b.b(gVar.e());
    }
}
