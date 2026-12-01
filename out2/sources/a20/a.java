package a20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final void a(@NotNull fy.a aVar, @Nullable kx.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1066200290")) {
            iSurgeon.surgeon$dispatch("1066200290", new Object[]{aVar, bVar});
            return;
        }
        i.f(aVar, "pageData");
        kx.a.C0156a c0156aC = kx.a.a.c(aVar.f().getJSONArray("templates"), bVar);
        aVar.i(c0156aC.a());
        aVar.h(c0156aC.b());
        if (bVar != null) {
            bVar.a(c0156aC.b(), c0156aC.a());
        }
    }
}
