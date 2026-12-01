package or;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "345394909")) {
            return (String) iSurgeon.surgeon$dispatch("345394909", new Object[]{str, null});
        }
        d dVarK = ir.c.a().k();
        if (dVarK != null) {
            return dVarK.a(str);
        }
        return null;
    }

    public static e b(@NonNull String str, String str2, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1055953288")) {
            return (e) iSurgeon.surgeon$dispatch("-1055953288", new Object[]{str, str2, map});
        }
        d dVarK = ir.c.a().k();
        if (dVarK != null) {
            return dVarK.b(str, str2, map);
        }
        return null;
    }
}
