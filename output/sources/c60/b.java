package c60;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f6436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f6438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f6439d;

    public b(@NotNull String str, int i12, @Nullable String str2, @Nullable String str3) {
        this.f6436a = str;
        this.f6437b = i12;
        this.f6438c = str2;
        this.f6439d = str3;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1653379412") ? (String) iSurgeon.surgeon$dispatch("1653379412", new Object[]{this}) : this.f6436a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1582371960") ? (String) iSurgeon.surgeon$dispatch("1582371960", new Object[]{this}) : this.f6438c;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-555087938") ? ((Integer) iSurgeon.surgeon$dispatch("-555087938", new Object[]{this})).intValue() : this.f6437b;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1846390413") ? (String) iSurgeon.surgeon$dispatch("1846390413", new Object[]{this}) : this.f6439d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "130344223")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("130344223", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return i.a(this.f6436a, bVar.f6436a) && this.f6437b == bVar.f6437b && i.a(this.f6438c, bVar.f6438c) && i.a(this.f6439d, bVar.f6439d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "606402262")) {
            return ((Integer) iSurgeon.surgeon$dispatch("606402262", new Object[]{this})).intValue();
        }
        int iHashCode = ((this.f6436a.hashCode() * 31) + this.f6437b) * 31;
        String str = this.f6438c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f6439d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "857379822")) {
            return (String) iSurgeon.surgeon$dispatch("857379822", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("OpenSkuPanelTrigger(from=");
        sb2.append(this.f6436a);
        sb2.append(", quantity=");
        sb2.append(this.f6437b);
        sb2.append(", overrideSkuId=");
        sb2.append(this.f6438c);
        sb2.append(", subChannel=");
        return z0.b(sb2, this.f6439d, ')');
    }
}
