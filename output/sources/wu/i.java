package wu;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final i f72503a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static JSONObject f72504b;

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1184713507") ? (JSONObject) iSurgeon.surgeon$dispatch("1184713507", new Object[]{this}) : f72504b;
    }

    @NotNull
    public final JSONObject b(@NotNull JSONObject... jSONObjectArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-762020962")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-762020962", new Object[]{this, jSONObjectArr});
        }
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : jSONObjectArr) {
            if (jSONObject2 != null) {
                for (String str : jSONObject2.keySet()) {
                    jSONObject.put(str, jSONObject2.get(str));
                }
            }
        }
        return jSONObject;
    }

    public final void c(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "877732801")) {
            iSurgeon.surgeon$dispatch("877732801", new Object[]{this, jSONObject});
        } else {
            f72504b = jSONObject;
        }
    }
}
