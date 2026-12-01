package da;

import androidx.annotation.WorkerThread;
import ca.g;
import ca.h;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class b implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ba.a f12898a;

    @Override // da.d
    public final void a(Map map, ea.a aVar, ia.b bVar, ba.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2055386310")) {
            iSurgeon.surgeon$dispatch("2055386310", new Object[]{this, map, aVar, bVar, eVar});
            return;
        }
        ba.b<?, ?> bVarA = this.f12898a.a();
        if (bVarA == null) {
            return;
        }
        ((g) bVarA).c(c(map), new a(this, bVarA, bVar, eVar));
    }

    @Override // da.d
    @WorkerThread
    public final JSONObject b(Map map, ea.a aVar, ia.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "408910855")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("408910855", new Object[]{this, map, aVar, bVar});
        }
        ba.b<?, ?> bVarA = this.f12898a.a();
        if (bVarA == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ba.d dVarA = bVarA.a(c(map), aVar);
        aVar.f13092d = System.currentTimeMillis() - jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        JSONObject jSONObjectD = d(dVarA, bVarA, bVar);
        aVar.f13093e = System.currentTimeMillis() - jCurrentTimeMillis2;
        return jSONObjectD;
    }

    public abstract h c(Map map);

    public abstract JSONObject d(ba.d dVar, ba.b bVar, ia.b bVar2);
}
