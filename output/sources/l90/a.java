package l90;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final lt.c f60625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final JSONObject f60626b;

    public a(@Nullable JSONObject jSONObject, @Nullable lt.c cVar) {
        this.f60625a = cVar;
        this.f60626b = jSONObject;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "513535107") ? (JSONObject) iSurgeon.surgeon$dispatch("513535107", new Object[]{this}) : this.f60626b;
    }

    @Nullable
    public final lt.c b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1495756197") ? (lt.c) iSurgeon.surgeon$dispatch("-1495756197", new Object[]{this}) : this.f60625a;
    }
}
