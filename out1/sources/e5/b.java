package e5;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b implements h5.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // h5.a
    public void a(int i10, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "390100526")) {
            iSurgeon.surgeon$dispatch("390100526", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
        }
    }

    @Override // h5.a
    public void b(long j10, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-330412535")) {
            iSurgeon.surgeon$dispatch("-330412535", new Object[]{this, Long.valueOf(j10), obj});
        }
    }

    @Override // h5.a
    public void c(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1257703573")) {
            iSurgeon.surgeon$dispatch("1257703573", new Object[]{this, Long.valueOf(j10), str});
        }
    }

    @Override // h5.a
    public void d(long j10, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "875538886")) {
            iSurgeon.surgeon$dispatch("875538886", new Object[]{this, Long.valueOf(j10), jSONArray});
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
    public void f(long j10, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-552029741")) {
            iSurgeon.surgeon$dispatch("-552029741", new Object[]{this, Long.valueOf(j10), Double.valueOf(d10)});
        }
    }

    @Override // h5.a
    public void g(long j10, long j11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1233820228")) {
            iSurgeon.surgeon$dispatch("1233820228", new Object[]{this, Long.valueOf(j10), Long.valueOf(j11)});
        }
    }

    @Override // h5.a
    public void h(long j10, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "534431560")) {
            iSurgeon.surgeon$dispatch("534431560", new Object[]{this, Long.valueOf(j10), jSONObject});
        }
    }
}
