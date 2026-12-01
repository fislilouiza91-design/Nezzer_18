package hg0;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // hg0.a
    public final void a(@Nullable JSONObject jSONObject, @Nullable c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1200604862")) {
            iSurgeon.surgeon$dispatch("-1200604862", new Object[]{this, jSONObject, cVar});
        }
    }
}
