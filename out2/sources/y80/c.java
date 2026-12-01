package y80;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @Nullable
    public static JSONObject b;

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "957953635") ? (JSONObject) iSurgeon.surgeon$dispatch("957953635", new Object[]{this}) : b;
    }

    public final void b(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1613429302")) {
            iSurgeon.surgeon$dispatch("1613429302", new Object[]{this, jSONObject});
        } else {
            if (jSONObject == null) {
                return;
            }
            b = jSONObject;
        }
    }
}
