package y4;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface d {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static boolean a(@NotNull d dVar, long j10, @NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "953044486")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("953044486", new Object[]{dVar, Long.valueOf(j10), jSONObject})).booleanValue();
            }
            return false;
        }
    }

    boolean a(long j10, @NotNull JSONObject jSONObject);
}
