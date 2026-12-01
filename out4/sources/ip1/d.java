package ip1;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.feature.result.CommonConstant;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends a<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ip1.a
    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-532368159")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-532368159", new Object[]{this})).intValue();
        }
        return 10004;
    }

    @Override // ip1.a
    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1712242439")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1712242439", new Object[]{this})).intValue();
        }
        return 10007;
    }

    public final void f(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "602025290")) {
        } else {
            this.a.put("actionUrl", str);
        }
    }

    public final void g(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2036436182")) {
        } else {
            this.a.put("content", str);
        }
    }

    public final void h(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1952666675")) {
        } else {
            this.a.put("iconUrl", str);
        }
    }

    public final void i(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1610219674")) {
        } else {
            this.a.put("orderId", str);
        }
    }

    public final void j(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1778685575")) {
        } else {
            this.a.put(CommonConstant.KEY_STATUS, str);
        }
    }

    public final void k(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-683760021")) {
        } else {
            this.a.put("title", str);
        }
    }
}
