package y80;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f74068a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static JSONObject f74069b;

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "957953635") ? (JSONObject) iSurgeon.surgeon$dispatch("957953635", new Object[]{this}) : f74069b;
    }

    public final void b(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1613429302")) {
            iSurgeon.surgeon$dispatch("1613429302", new Object[]{this, jSONObject});
        } else {
            if (jSONObject == null) {
                return;
            }
            f74069b = jSONObject;
        }
    }
}
