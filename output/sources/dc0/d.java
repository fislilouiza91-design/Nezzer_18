package dc0;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f51189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f51190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f51191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f51192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f51193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f51194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f51195g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f51196h;

    public d(@NotNull String str, boolean z12, @NotNull String str2, @Nullable String str3, int i12, float f12, int i13, float f13) {
        this.f51189a = str;
        this.f51190b = z12;
        this.f51191c = str2;
        this.f51192d = str3;
        this.f51193e = i12;
        this.f51194f = f12;
        this.f51195g = i13;
        this.f51196h = f13;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-797370873") ? (String) iSurgeon.surgeon$dispatch("-797370873", new Object[]{this}) : this.f51192d;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "582376654") ? ((Integer) iSurgeon.surgeon$dispatch("582376654", new Object[]{this})).intValue() : this.f51195g;
    }

    public final float c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1319123205") ? ((Float) iSurgeon.surgeon$dispatch("-1319123205", new Object[]{this})).floatValue() : this.f51196h;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1041473067") ? ((Boolean) iSurgeon.surgeon$dispatch("-1041473067", new Object[]{this})).booleanValue() : this.f51190b;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1150465434") ? ((Integer) iSurgeon.surgeon$dispatch("1150465434", new Object[]{this})).intValue() : this.f51193e;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-238957464")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-238957464", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return i.a(this.f51189a, dVar.f51189a) && this.f51190b == dVar.f51190b && i.a(this.f51191c, dVar.f51191c) && i.a(this.f51192d, dVar.f51192d) && this.f51193e == dVar.f51193e && Float.valueOf(this.f51194f).equals(Float.valueOf(dVar.f51194f)) && this.f51195g == dVar.f51195g && Float.valueOf(this.f51196h).equals(Float.valueOf(dVar.f51196h));
    }

    public final float f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1854987089") ? ((Float) iSurgeon.surgeon$dispatch("-1854987089", new Object[]{this})).floatValue() : this.f51194f;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1574554133") ? (String) iSurgeon.surgeon$dispatch("-1574554133", new Object[]{this}) : this.f51191c;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-171780869") ? (String) iSurgeon.surgeon$dispatch("-171780869", new Object[]{this}) : this.f51189a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "67342367")) {
            return ((Integer) iSurgeon.surgeon$dispatch("67342367", new Object[]{this})).intValue();
        }
        int iHashCode = this.f51189a.hashCode() * 31;
        boolean z12 = this.f51190b;
        int iA = d1.a((iHashCode + (z12 ? 1 : z12)) * 31, 31, this.f51191c);
        String str = this.f51192d;
        return Float.floatToIntBits(this.f51196h) + ((((Float.floatToIntBits(this.f51194f) + ((((iA + (str != null ? str.hashCode() : 0)) * 31) + this.f51193e) * 31)) * 31) + this.f51195g) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2001037883")) {
            return (String) iSurgeon.surgeon$dispatch("-2001037883", new Object[]{this});
        }
        return "TabBean(title=" + this.f51189a + ", select=" + this.f51190b + ", subTitle=" + this.f51191c + ", imageUrl=" + ((Object) this.f51192d) + ", selectedTitleColor=" + this.f51193e + ", selectedTitleSize=" + this.f51194f + ", normalTitleColor=" + this.f51195g + ", normalTitleSize=" + this.f51196h + ')';
    }
}
