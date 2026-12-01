package kp;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.CopyOnWriteArraySet;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements zq.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ d a;
    public final /* synthetic */ String b;

    public c(d dVar, String str) {
        this.a = dVar;
        this.b = str;
    }

    @Override // zq.a
    public final void a(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "61421883")) {
            iSurgeon.surgeon$dispatch("61421883", new Object[]{this, jSONObject});
            return;
        }
        d dVar = this.a;
        CopyOnWriteArraySet<String> copyOnWriteArraySet = dVar.b;
        String str = this.b;
        copyOnWriteArraySet.remove(str);
        d.g(dVar, str);
    }
}
