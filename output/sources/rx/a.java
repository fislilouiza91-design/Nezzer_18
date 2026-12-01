package rx;

import androidx.credentials.d1;
import anet.channel.session.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f67723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f67724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f67725c;

    public a(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
        this.f67723a = str;
        this.f67724b = str2;
        this.f67725c = map;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1833472026") ? (String) iSurgeon.surgeon$dispatch("1833472026", new Object[]{this}) : this.f67723a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.String>] */
    @NotNull
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1193745348") ? (Map) iSurgeon.surgeon$dispatch("-1193745348", new Object[]{this}) : this.f67725c;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-72713168") ? (String) iSurgeon.surgeon$dispatch("-72713168", new Object[]{this}) : this.f67724b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "295767330")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("295767330", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f67723a.equals(aVar.f67723a) && this.f67724b.equals(aVar.f67724b) && this.f67725c.equals(aVar.f67725c)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1226865447") ? ((Integer) iSurgeon.surgeon$dispatch("-1226865447", new Object[]{this})).intValue() : this.f67725c.hashCode() + d1.a(this.f67723a.hashCode() * 31, 31, this.f67724b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1690528843")) {
            return (String) iSurgeon.surgeon$dispatch("1690528843", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ExceptionEvent(code=");
        sb2.append(this.f67723a);
        sb2.append(", message=");
        sb2.append(this.f67724b);
        sb2.append(", extra=");
        return h.c(sb2, this.f67725c, ')');
    }
}
