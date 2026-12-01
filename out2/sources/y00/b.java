package y00;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a;

    @Nullable
    public final String b;

    @NotNull
    public final a c;

    @NotNull
    public final Map<String, String> d;

    public b(@Nullable String str, @Nullable String str2, @NotNull a aVar, @NotNull Map<String, String> map) {
        i.f(aVar, ManifestProperty.FetchType.CONFIG);
        i.f(map, "utLogMap");
        this.a = str;
        this.b = str2;
        this.c = aVar;
        this.d = map;
    }

    @NotNull
    public final a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1953515837") ? (a) iSurgeon.surgeon$dispatch("1953515837", new Object[]{this}) : this.c;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2020701766") ? (String) iSurgeon.surgeon$dispatch("2020701766", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1627640514") ? (String) iSurgeon.surgeon$dispatch("1627640514", new Object[]{this}) : this.a;
    }

    @NotNull
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1406650738") ? (Map) iSurgeon.surgeon$dispatch("1406650738", new Object[]{this}) : this.d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1897298369")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1897298369", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return i.a(this.a, bVar.a) && i.a(this.b, bVar.b) && i.a(this.c, bVar.c) && i.a(this.d, bVar.d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-81260680")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-81260680", new Object[]{this})).intValue();
        }
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-201616500")) {
            return (String) iSurgeon.surgeon$dispatch("-201616500", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("FeedbackToastContent(title=");
        sb.append(this.a);
        sb.append(", link=");
        sb.append(this.b);
        sb.append(", config=");
        sb.append(this.c);
        sb.append(", utLogMap=");
        return m.b(sb, this.d, ')');
    }
}
