package sw;

import android.taobao.windvane.extra.uc.m;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @Nullable
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final Map<String, Object> d;

    public d(@Nullable String str, @NotNull String str2, @NotNull Map map) {
        i.f(str2, "traceId");
        this.a = InitSecurityBridge.BLANK_STRING;
        this.b = str;
        this.c = str2;
        this.d = map;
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
        return i.a(this.a, dVar.a) && i.a(this.b, dVar.b) && i.a(this.c, dVar.c) && i.a(this.d, dVar.d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "425158512")) {
            return ((Integer) iSurgeon.surgeon$dispatch("425158512", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.d.hashCode() + d1.a((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.c);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "450374292")) {
            return (String) iSurgeon.surgeon$dispatch("450374292", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("PageMeta(pageId=");
        sb.append(this.a);
        sb.append(", abTraceId=");
        sb.append(this.b);
        sb.append(", traceId=");
        sb.append(this.c);
        sb.append(", extras=");
        return m.b(sb, this.d, ')');
    }

    public d() {
        this(null, InitSecurityBridge.BLANK_STRING, i0.e());
    }
}
