package v00;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f71157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f71158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f71159c;

    public e(@NotNull String str, @NotNull String str2, long j12) {
        this.f71157a = str;
        this.f71158b = str2;
        this.f71159c = j12;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1707133381") ? (String) iSurgeon.surgeon$dispatch("1707133381", new Object[]{this}) : this.f71157a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1427451899") ? (String) iSurgeon.surgeon$dispatch("1427451899", new Object[]{this}) : this.f71158b;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-117379181") ? ((Long) iSurgeon.surgeon$dispatch("-117379181", new Object[]{this})).longValue() : this.f71159c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "93436825")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("93436825", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return i.a(this.f71157a, eVar.f71157a) && i.a(this.f71158b, eVar.f71158b) && this.f71159c == eVar.f71159c;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "139592016")) {
            return ((Integer) iSurgeon.surgeon$dispatch("139592016", new Object[]{this})).intValue();
        }
        int iA = d1.a(this.f71157a.hashCode() * 31, 31, this.f71158b);
        long j12 = this.f71159c;
        return iA + ((int) (j12 ^ (j12 >>> 32)));
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-286749516")) {
            return (String) iSurgeon.surgeon$dispatch("-286749516", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SearchRequestStartEvent(actionName=");
        sb2.append(this.f71157a);
        sb2.append(", moduleName=");
        sb2.append(this.f71158b);
        sb2.append(", startTime=");
        return androidx.appcompat.view.menu.a.b(sb2, this.f71159c, ')');
    }
}
