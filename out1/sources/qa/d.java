package qa;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements oa.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ oa.a f15439a;

    public d(oa.a aVar) {
        this.f15439a = aVar;
    }

    @Override // oa.a
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1779014815")) {
            iSurgeon.surgeon$dispatch("-1779014815", new Object[]{this});
            return;
        }
        oa.a aVar = this.f15439a;
        if (aVar != null) {
            e.a(new com.aliexpress.anc.core.container.d(aVar, 3));
        }
    }

    @Override // oa.a
    public final void b(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-882630358")) {
            iSurgeon.surgeon$dispatch("-882630358", new Object[]{this, jSONObject});
            return;
        }
        oa.a aVar = this.f15439a;
        if (aVar == null || jSONObject == null) {
            return;
        }
        e.a(new l51.a(aVar, jSONObject, 1));
    }
}
