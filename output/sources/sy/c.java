package sy;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final JSONObject f68616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final f f68617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f68618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final JSONObject f68619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f68620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f68621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f68622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f68623h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final JSONObject f68624i;

    public c(@NotNull JSONObject info, @NotNull f template, @NotNull String position, @Nullable JSONObject jSONObject, boolean z12, long j12, long j13, int i12, @Nullable JSONObject jSONObject2) {
        i.f(info, "info");
        i.f(template, "template");
        i.f(position, "position");
        this.f68616a = info;
        this.f68617b = template;
        this.f68618c = position;
        this.f68619d = jSONObject;
        this.f68620e = z12;
        this.f68621f = j12;
        this.f68622g = j13;
        this.f68623h = i12;
        this.f68624i = jSONObject2;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1451074371") ? ((Boolean) iSurgeon.surgeon$dispatch("1451074371", new Object[]{this})).booleanValue() : this.f68620e;
    }

    @Nullable
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1807927800") ? (JSONObject) iSurgeon.surgeon$dispatch("-1807927800", new Object[]{this}) : this.f68624i;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1178198402") ? ((Long) iSurgeon.surgeon$dispatch("-1178198402", new Object[]{this})).longValue() : this.f68621f;
    }

    @NotNull
    public final JSONObject d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "925627580") ? (JSONObject) iSurgeon.surgeon$dispatch("925627580", new Object[]{this}) : this.f68616a;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1632775916") ? ((Integer) iSurgeon.surgeon$dispatch("-1632775916", new Object[]{this})).intValue() : this.f68623h;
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
        return i.a(this.f68616a, cVar.f68616a) && i.a(this.f68617b, cVar.f68617b) && i.a(this.f68618c, cVar.f68618c) && i.a(this.f68619d, cVar.f68619d) && this.f68620e == cVar.f68620e && this.f68621f == cVar.f68621f && this.f68622g == cVar.f68622g && this.f68623h == cVar.f68623h && i.a(this.f68624i, cVar.f68624i);
    }

    @NotNull
    public final f f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1739192494") ? (f) iSurgeon.surgeon$dispatch("-1739192494", new Object[]{this}) : this.f68617b;
    }

    public final long g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-783704546") ? ((Long) iSurgeon.surgeon$dispatch("-783704546", new Object[]{this})).longValue() : this.f68622g;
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
        int iA = d1.a((this.f68617b.hashCode() + (this.f68616a.hashCode() * 31)) * 31, 31, this.f68618c);
        JSONObject jSONObject = this.f68619d;
        int iHashCode = (iA + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        boolean z12 = this.f68620e;
        ?? r1 = z12 ? 1 : z12;
        long j12 = this.f68621f;
        int i12 = (((iHashCode + r1) * 31) + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.f68622g;
        int i13 = (((i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31) + this.f68623h) * 31;
        JSONObject jSONObject2 = this.f68624i;
        return i13 + (jSONObject2 != null ? jSONObject2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422320318")) {
            return (String) iSurgeon.surgeon$dispatch("-422320318", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("JarvisPendingData(info=");
        sb2.append(this.f68616a);
        sb2.append(", template=");
        sb2.append(this.f68617b);
        sb2.append(", position=");
        sb2.append(this.f68618c);
        sb2.append(", utLogMap=");
        sb2.append(this.f68619d);
        sb2.append(", animate=");
        sb2.append(this.f68620e);
        sb2.append(", delayedExposureTime=");
        sb2.append(this.f68621f);
        sb2.append(", timestamp=");
        sb2.append(this.f68622g);
        sb2.append(", itemIndex=");
        sb2.append(this.f68623h);
        sb2.append(", cardStatus=");
        return android.taobao.windvane.webview.c.b(sb2, this.f68624i, ')');
    }
}
