package z70;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public static JSONObject f75281a;

    @Nullable
    public static final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1390463312") ? (JSONObject) iSurgeon.surgeon$dispatch("-1390463312", new Object[0]) : f75281a;
    }

    @JvmStatic
    @NotNull
    public static final JSONObject b(@NotNull JSONObject... jSONObjectArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1644796815")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1644796815", new Object[]{jSONObjectArr});
        }
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : jSONObjectArr) {
            if (jSONObject2 != null) {
                jSONObject.putAll(jSONObject2);
            }
        }
        return jSONObject;
    }

    public static final void c(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1643337260")) {
            iSurgeon.surgeon$dispatch("-1643337260", new Object[]{jSONObject});
        } else {
            f75281a = jSONObject;
        }
    }
}
