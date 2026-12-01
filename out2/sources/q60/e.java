package q60;

import com.alibaba.aliexpresshd.push.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.nav.AIDetailPreRequestModule;
import org.jetbrains.annotations.NotNull;
import y50.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final w50.e a = new w50.e();

    public final void a(@NotNull AIDetailPreRequestModule.AnonymousClass1 anonymousClass1, @NotNull i iVar) {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-925632340")) {
            iSurgeon.surgeon$dispatch("-925632340", new Object[]{this, iVar, anonymousClass1});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1677235558") ? ((Boolean) iSurgeon2.surgeon$dispatch("1677235558", new Object[]{this})).booleanValue() : o.b("ae_detail_switches", "nav_pre_request_enable", "true")) {
            String strJ = iVar.J();
            if (strJ != null && strJ.length() != 0) {
                z = false;
            }
            if (z) {
                return;
            }
            this.a.i(new c(iVar, null, null).a(), new d(anonymousClass1, iVar));
        }
    }
}
