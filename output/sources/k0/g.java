package k0;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f57401a = new JSONObject(new ConcurrentHashMap());

    public final void a(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1318815436")) {
            iSurgeon.surgeon$dispatch("1318815436", new Object[]{this, gVar});
            return;
        }
        JSONObject jSONObjectB = gVar.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1467608579")) {
            iSurgeon2.surgeon$dispatch("1467608579", new Object[]{this, jSONObjectB});
            return;
        }
        if (jSONObjectB == this.f57401a) {
            return;
        }
        synchronized (this) {
            try {
                JSONObject jSONObject = this.f57401a;
                if (jSONObject != null) {
                    jSONObjectB.putAll(jSONObject);
                }
                this.f57401a = jSONObjectB;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-114681896") ? (JSONObject) iSurgeon.surgeon$dispatch("-114681896", new Object[]{this}) : this.f57401a;
    }
}
