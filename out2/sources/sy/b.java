package sy;

import androidx.credentials.d1;
import com.alibaba.aliexpresshd.home.ui.j;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;
    public final int b;

    @NotNull
    public final Map<String, String> c;

    @NotNull
    public final String d;

    @NotNull
    public final JSONObject e;

    @Nullable
    public final JSONObject f;

    public b(@NotNull String str, int i, @NotNull Map<String, String> map, @NotNull String str2, @NotNull JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        i.f(str, "productId");
        i.f(map, "extInfo");
        i.f(str2, "scenario");
        this.a = str;
        this.b = i;
        this.c = map;
        this.d = str2;
        this.e = jSONObject;
        this.f = jSONObject2;
    }

    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1804670852") ? (Map) iSurgeon.surgeon$dispatch("-1804670852", new Object[]{this}) : this.c;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1451513207") ? ((Integer) iSurgeon.surgeon$dispatch("1451513207", new Object[]{this})).intValue() : this.b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1877724748") ? (String) iSurgeon.surgeon$dispatch("-1877724748", new Object[]{this}) : this.a;
    }

    @NotNull
    public final JSONObject d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1955494212") ? (JSONObject) iSurgeon.surgeon$dispatch("1955494212", new Object[]{this}) : this.e;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-327078148") ? (String) iSurgeon.surgeon$dispatch("-327078148", new Object[]{this}) : this.d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-63500703")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-63500703", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return i.a(this.a, bVar.a) && this.b == bVar.b && i.a(this.c, bVar.c) && i.a(this.d, bVar.d) && i.a(this.e, bVar.e) && i.a(this.f, bVar.f);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1246094360")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1246094360", new Object[]{this})).intValue();
        }
        int iHashCode = (this.e.hashCode() + d1.a(j.b(((this.a.hashCode() * 31) + this.b) * 31, 31, this.c), 31, this.d)) * 31;
        JSONObject jSONObject = this.f;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-856845588")) {
            return (String) iSurgeon.surgeon$dispatch("-856845588", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("JarvisItemData(productId=");
        sb.append(this.a);
        sb.append(", index=");
        sb.append(this.b);
        sb.append(", extInfo=");
        sb.append(this.c);
        sb.append(", scenario=");
        sb.append(this.d);
        sb.append(", rawData=");
        sb.append(this.e);
        sb.append(", utLogMap=");
        return android.taobao.windvane.webview.c.b(sb, this.f, ')');
    }
}
