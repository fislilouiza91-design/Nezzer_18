package wx;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(@NotNull b bVar, @NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1571399790")) {
                iSurgeon.surgeon$dispatch("1571399790", new Object[]{bVar, jSONObject});
            } else {
                i.f(jSONObject, "rawData");
            }
        }
    }

    void C(@Nullable JSONObject jSONObject);

    void F0(@Nullable fy.a aVar);

    @NotNull
    String getViewTypeId();

    @Nullable
    JSONObject y0();
}
