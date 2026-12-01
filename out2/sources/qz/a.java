package qz;

import androidx.annotation.NonNull;
import androidx.credentials.d1;
import anet.channel.session.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @Nullable
    public final String c;

    @NotNull
    public final Object d;

    public a(@NonNull @NotNull String str, @NonNull @NotNull String str2, @androidx.annotation.Nullable @Nullable String str3, @NonNull @NotNull List<b> list) {
        i.f(list, "contentList");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<qz.b>] */
    @NotNull
    public final List<b> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "469249464") ? (List) iSurgeon.surgeon$dispatch("469249464", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1143058541") ? (String) iSurgeon.surgeon$dispatch("1143058541", new Object[]{this}) : this.a;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1153097771") ? (String) iSurgeon.surgeon$dispatch("-1153097771", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1803706137") ? (String) iSurgeon.surgeon$dispatch("-1803706137", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1194865583")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1194865583", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.a.equals(aVar.a) && this.b.equals(aVar.b) && i.a(this.c, aVar.c) && i.a(this.d, aVar.d)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-831487480")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-831487480", new Object[]{this})).intValue();
        }
        int iA = d1.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return this.d.hashCode() + ((iA + (str != null ? str.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1569418500")) {
            return (String) iSurgeon.surgeon$dispatch("-1569418500", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AiContentBlock(contentType=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", icon=");
        sb.append(this.c);
        sb.append(", contentList=");
        return h.c(sb, this.d, ')');
    }
}
