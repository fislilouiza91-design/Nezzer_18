package ka;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1379417123")) {
            return (String) iSurgeon.surgeon$dispatch("1379417123", new Object[]{this, str});
        }
        if (str == null) {
            return null;
        }
        return ib0.a.c().n("user_card_items".concat(str), (String) null);
    }

    public final void b(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "172381153")) {
            iSurgeon.surgeon$dispatch("172381153", new Object[]{this, str, str2});
        } else {
            if (str2 == null || str == null) {
                return;
            }
            ib0.a.c().A("user_card_items".concat(str2), str);
        }
    }
}
