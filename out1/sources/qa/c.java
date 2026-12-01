package qa;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements oa.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ oa.a f15437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f15438b;

    public c(Map map, oa.a aVar) {
        this.f15437a = aVar;
        this.f15438b = map;
    }

    @Override // oa.a
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1990365728")) {
            iSurgeon.surgeon$dispatch("-1990365728", new Object[]{this});
        } else {
            e.b(this.f15438b, this.f15437a);
        }
    }

    @Override // oa.a
    public final void b(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-902967733")) {
            iSurgeon.surgeon$dispatch("-902967733", new Object[]{this, jSONObject});
            return;
        }
        oa.a aVar = this.f15437a;
        if (aVar != null) {
            try {
                aVar.b(jSONObject);
            } catch (Exception unused) {
            }
        }
    }
}
