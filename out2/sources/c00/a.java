package c00;

import com.alibaba.global.payment.cards.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final b a;

    public a(@NotNull b bVar) {
        this.a = bVar;
    }

    @NotNull
    public final Map<String, String> a(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1914295254")) {
            return (Map) iSurgeon.surgeon$dispatch("-1914295254", new Object[]{this, Boolean.valueOf(z)});
        }
        if (!z) {
            return i0.e();
        }
        int iA = this.a.a();
        return iA > 0 ? d.a("dayFloorFatigue", String.valueOf(iA)) : i0.e();
    }
}
