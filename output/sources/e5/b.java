package e5;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b implements h5.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // h5.a
    public void a(int i12, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "390100526")) {
            iSurgeon.surgeon$dispatch("390100526", new Object[]{this, Long.valueOf(j12), Integer.valueOf(i12)});
        }
    }

    @Override // h5.a
    public void b(long j12, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-330412535")) {
            iSurgeon.surgeon$dispatch("-330412535", new Object[]{this, Long.valueOf(j12), obj});
        }
    }

    @Override // h5.a
    public void c(long j12, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1257703573")) {
            iSurgeon.surgeon$dispatch("1257703573", new Object[]{this, Long.valueOf(j12), str});
        }
    }

    @Override // h5.a
    public void d(long j12, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "875538886")) {
            iSurgeon.surgeon$dispatch("875538886", new Object[]{this, Long.valueOf(j12), jSONArray});
        }
    }

    @Override // h5.a
    public void e(h5.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-884157629")) {
            iSurgeon.surgeon$dispatch("-884157629", new Object[]{this, aVar});
        }
    }

    @Override // h5.a
    public void f(long j12, double d12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-552029741")) {
            iSurgeon.surgeon$dispatch("-552029741", new Object[]{this, Long.valueOf(j12), Double.valueOf(d12)});
        }
    }

    @Override // h5.a
    public void g(long j12, long j13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1233820228")) {
            iSurgeon.surgeon$dispatch("1233820228", new Object[]{this, Long.valueOf(j12), Long.valueOf(j13)});
        }
    }

    @Override // h5.a
    public void h(long j12, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "534431560")) {
            iSurgeon.surgeon$dispatch("534431560", new Object[]{this, Long.valueOf(j12), jSONObject});
        }
    }
}
