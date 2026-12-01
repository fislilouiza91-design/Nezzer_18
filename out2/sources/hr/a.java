package hr;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.prefetch.html.h;
import dr.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends dr.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // dr.e
    public final boolean a(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1485118943")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1485118943", new Object[]{this, gVar})).booleanValue();
        }
        return (er.a.a.b(gVar.e()) || gVar.c() || gVar.p() || !h.a.c(gVar.e())) ? false : true;
    }

    @Override // dr.e
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1439275689") ? (String) iSurgeon.surgeon$dispatch("1439275689", new Object[]{this}) : "csr_snapshot";
    }

    @Override // dr.e
    @Nullable
    public final Uri c(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "725632729") ? (Uri) iSurgeon.surgeon$dispatch("725632729", new Object[]{this, gVar}) : h.a.b(gVar.e());
    }
}
