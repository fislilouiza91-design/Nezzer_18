package iz;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final jz.a a = new jz.a();

    @NotNull
    public final List<wx.a> a(@NotNull JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "250068700")) {
            return (List) iSurgeon.surgeon$dispatch("250068700", new Object[]{this, jSONArray});
        }
        i.f(jSONArray, "componentsJson");
        return this.a.a(jSONArray);
    }
}
