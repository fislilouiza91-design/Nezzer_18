package ia;

import ca.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class e extends da.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public e() {
        new ConcurrentHashMap();
    }

    @Override // da.c
    public h.a e(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1886682022")) {
            return (h.a) iSurgeon.surgeon$dispatch("-1886682022", new Object[]{this, map});
        }
        String[] strArr = z9.a.f75284a;
        return new h.a(strArr[0], strArr[1], strArr[2]);
    }
}
