package sw;

import android.taobao.windvane.extra.uc.m;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f68590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f68591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f68592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<String, Object> f68593d;

    public d(@Nullable String str, @NotNull String traceId, @NotNull Map map) {
        i.f(traceId, "traceId");
        this.f68590a = "";
        this.f68591b = str;
        this.f68592c = traceId;
        this.f68593d = map;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "809951673")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("809951673", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return i.a(this.f68590a, dVar.f68590a) && i.a(this.f68591b, dVar.f68591b) && i.a(this.f68592c, dVar.f68592c) && i.a(this.f68593d, dVar.f68593d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "425158512")) {
            return ((Integer) iSurgeon.surgeon$dispatch("425158512", new Object[]{this})).intValue();
        }
        int iHashCode = this.f68590a.hashCode() * 31;
        String str = this.f68591b;
        return this.f68593d.hashCode() + d1.a((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.f68592c);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "450374292")) {
            return (String) iSurgeon.surgeon$dispatch("450374292", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PageMeta(pageId=");
        sb2.append(this.f68590a);
        sb2.append(", abTraceId=");
        sb2.append(this.f68591b);
        sb2.append(", traceId=");
        sb2.append(this.f68592c);
        sb2.append(", extras=");
        return m.b(sb2, this.f68593d, ')');
    }

    public d() {
        this(null, "", i0.e());
    }
}
