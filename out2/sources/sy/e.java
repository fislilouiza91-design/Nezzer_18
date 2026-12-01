package sy;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONObject a;

    @NotNull
    public final f b;

    @NotNull
    public final String c;

    @Nullable
    public final JSONObject d;

    public e(@NotNull JSONObject jSONObject, @NotNull f fVar, @NotNull String str, @Nullable JSONObject jSONObject2) {
        this.a = jSONObject;
        this.b = fVar;
        this.c = str;
        this.d = jSONObject2;
    }

    @NotNull
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1943412682") ? (JSONObject) iSurgeon.surgeon$dispatch("1943412682", new Object[]{this}) : this.a;
    }

    @Nullable
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "335957772") ? (JSONObject) iSurgeon.surgeon$dispatch("335957772", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1017578417") ? (String) iSurgeon.surgeon$dispatch("1017578417", new Object[]{this}) : this.c;
    }

    @NotNull
    public final f d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-484814332") ? (f) iSurgeon.surgeon$dispatch("-484814332", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "807186941")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("807186941", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return i.a(this.a, eVar.a) && i.a(this.b, eVar.b) && i.a(this.c, eVar.c) && i.a(this.d, eVar.d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-457293900")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-457293900", new Object[]{this})).intValue();
        }
        int iA = d1.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        JSONObject jSONObject = this.d;
        return iA + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "364667600")) {
            return (String) iSurgeon.surgeon$dispatch("364667600", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("JarvisResponse(info=");
        sb.append(this.a);
        sb.append(", template=");
        sb.append(this.b);
        sb.append(", position=");
        sb.append(this.c);
        sb.append(", jarvisExpInfo=");
        return android.taobao.windvane.webview.c.b(sb, this.d, ')');
    }
}
