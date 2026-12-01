package gb0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class a extends va0.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;

    public a(String str, String str2, String str3, HashMap map, boolean z) {
        super(str, str, str2, str3);
        this.a = true;
        for (Map.Entry entry : map.entrySet()) {
            putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        this.a = z;
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "546123753") ? ((Boolean) iSurgeon.surgeon$dispatch("546123753", new Object[]{this})).booleanValue() : this.a;
    }

    public final boolean isMock() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1363770614")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1363770614", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "870339621")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("870339621", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
