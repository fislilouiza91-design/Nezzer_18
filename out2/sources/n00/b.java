package n00;

import android.taobao.windvane.webview.c;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final JSONObject a;

    public b(@Nullable JSONObject jSONObject) {
        this.a = jSONObject;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1836067450") ? (JSONObject) iSurgeon.surgeon$dispatch("-1836067450", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1789425979")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1789425979", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && i.a(this.a, ((b) obj).a);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "613131388")) {
            return ((Integer) iSurgeon.surgeon$dispatch("613131388", new Object[]{this})).intValue();
        }
        JSONObject jSONObject = this.a;
        if (jSONObject == null) {
            return 0;
        }
        return jSONObject.hashCode();
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1474045704") ? (String) iSurgeon.surgeon$dispatch("1474045704", new Object[]{this}) : c.b(new StringBuilder("FilterDataResult(data="), this.a, ')');
    }
}
