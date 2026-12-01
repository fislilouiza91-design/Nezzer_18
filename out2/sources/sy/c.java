package sy;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONObject a;

    @NotNull
    public final f b;

    @NotNull
    public final String c;

    @Nullable
    public final JSONObject d;
    public final boolean e;
    public final long f;
    public final long g;
    public final int h;

    @Nullable
    public final JSONObject i;

    public c(@NotNull JSONObject jSONObject, @NotNull f fVar, @NotNull String str, @Nullable JSONObject jSONObject2, boolean z, long j, long j2, int i, @Nullable JSONObject jSONObject3) {
        i.f(jSONObject, "info");
        i.f(fVar, AHEWrapperView.TEMPLATE);
        i.f(str, "position");
        this.a = jSONObject;
        this.b = fVar;
        this.c = str;
        this.d = jSONObject2;
        this.e = z;
        this.f = j;
        this.g = j2;
        this.h = i;
        this.i = jSONObject3;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1451074371") ? ((Boolean) iSurgeon.surgeon$dispatch("1451074371", new Object[]{this})).booleanValue() : this.e;
    }

    @Nullable
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1807927800") ? (JSONObject) iSurgeon.surgeon$dispatch("-1807927800", new Object[]{this}) : this.i;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1178198402") ? ((Long) iSurgeon.surgeon$dispatch("-1178198402", new Object[]{this})).longValue() : this.f;
    }

    @NotNull
    public final JSONObject d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "925627580") ? (JSONObject) iSurgeon.surgeon$dispatch("925627580", new Object[]{this}) : this.a;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1632775916") ? ((Integer) iSurgeon.surgeon$dispatch("-1632775916", new Object[]{this})).intValue() : this.h;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1890178891")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1890178891", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.a, cVar.a) && i.a(this.b, cVar.b) && i.a(this.c, cVar.c) && i.a(this.d, cVar.d) && this.e == cVar.e && this.f == cVar.f && this.g == cVar.g && this.h == cVar.h && i.a(this.i, cVar.i);
    }

    @NotNull
    public final f f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1739192494") ? (f) iSurgeon.surgeon$dispatch("-1739192494", new Object[]{this}) : this.b;
    }

    public final long g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-783704546") ? ((Long) iSurgeon.surgeon$dispatch("-783704546", new Object[]{this})).longValue() : this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1923858690")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1923858690", new Object[]{this})).intValue();
        }
        int iA = d1.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        JSONObject jSONObject = this.d;
        int iHashCode = (iA + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        boolean z = this.e;
        ?? r1 = z ? 1 : z;
        long j = this.f;
        int i = (((iHashCode + r1) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.g;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.h) * 31;
        JSONObject jSONObject2 = this.i;
        return i2 + (jSONObject2 != null ? jSONObject2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422320318")) {
            return (String) iSurgeon.surgeon$dispatch("-422320318", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("JarvisPendingData(info=");
        sb.append(this.a);
        sb.append(", template=");
        sb.append(this.b);
        sb.append(", position=");
        sb.append(this.c);
        sb.append(", utLogMap=");
        sb.append(this.d);
        sb.append(", animate=");
        sb.append(this.e);
        sb.append(", delayedExposureTime=");
        sb.append(this.f);
        sb.append(", timestamp=");
        sb.append(this.g);
        sb.append(", itemIndex=");
        sb.append(this.h);
        sb.append(", cardStatus=");
        return android.taobao.windvane.webview.c.b(sb, this.i, ')');
    }
}
