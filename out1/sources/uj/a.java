package uj;

import com.alibaba.global.payment.cards.d;
import com.alibaba.global.payment.ui.viewmodel.o0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements we1.a.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f16531a;

    public a(b bVar) {
        this.f16531a = bVar;
    }

    public final void onResult(int i10, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1884155890")) {
            iSurgeon.surgeon$dispatch("-1884155890", new Object[]{this, Integer.valueOf(i10), map});
            return;
        }
        b bVar = this.f16531a;
        if (101 == i10) {
            String str = map != null ? map.get("token") : null;
            o0.c cVar = bVar.f16533b;
            if (cVar != null) {
                cVar.c(d.a("paymentAuthToken", str));
                return;
            }
            return;
        }
        if (100 == i10) {
            o0.c cVar2 = bVar.f16533b;
            if (cVar2 != null) {
                cVar2.b("wallet validate failed");
                return;
            }
            return;
        }
        o0.c cVar3 = bVar.f16533b;
        if (cVar3 != null) {
            cVar3.a();
        }
    }
}
