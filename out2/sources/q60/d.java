package q60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.nav.AIDetailPreRequestModule;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y50.g;
import y50.i;
import y50.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AIDetailPreRequestModule.AnonymousClass1 a;
    public final /* synthetic */ i b;

    public d(AIDetailPreRequestModule.AnonymousClass1 anonymousClass1, i iVar) {
        this.a = anonymousClass1;
        this.b = iVar;
    }

    @Override // y50.g
    public final void a(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-51700473")) {
            iSurgeon.surgeon$dispatch("-51700473", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "rawData");
        if (str.length() == 0) {
            return;
        }
        this.a.invoke(str, this.b);
    }

    @Override // y50.g
    public final void b(@NotNull j.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1033355281")) {
            iSurgeon.surgeon$dispatch("-1033355281", new Object[]{this, bVar});
        }
    }
}
