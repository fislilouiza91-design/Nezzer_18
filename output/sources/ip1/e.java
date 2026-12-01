package ip1;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends a<e> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ip1.a
    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1193211360")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1193211360", new Object[]{this})).intValue();
        }
        return 10003;
    }

    @Override // ip1.a
    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1051399238")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1051399238", new Object[]{this})).intValue();
        }
        return 10006;
    }

    public final void f(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1775152278")) {
        } else {
            this.f56522a.put("actionUrl", str);
        }
    }

    public final void g(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1725321581")) {
        } else {
            this.f56522a.put("iconUrl", str);
        }
    }

    public final void h(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "63768347")) {
        } else {
            this.f56522a.put("itemId", str);
        }
    }

    public final void i(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-966567430")) {
        } else {
            this.f56522a.put(FirebaseAnalytics.Param.PRICE, str);
        }
    }

    public final void j(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1658057424")) {
        } else {
            this.f56522a.put("priceV2Info", str);
        }
    }

    public final void k(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1626095819")) {
        } else {
            this.f56522a.put("title", str);
        }
    }
}
