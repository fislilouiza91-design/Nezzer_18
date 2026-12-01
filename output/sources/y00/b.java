package y00;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f73664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f73665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f73666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f73667d;

    public b(@Nullable String str, @Nullable String str2, @NotNull a config, @NotNull Map<String, String> utLogMap) {
        i.f(config, "config");
        i.f(utLogMap, "utLogMap");
        this.f73664a = str;
        this.f73665b = str2;
        this.f73666c = config;
        this.f73667d = utLogMap;
    }

    @NotNull
    public final a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1953515837") ? (a) iSurgeon.surgeon$dispatch("1953515837", new Object[]{this}) : this.f73666c;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2020701766") ? (String) iSurgeon.surgeon$dispatch("2020701766", new Object[]{this}) : this.f73665b;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1627640514") ? (String) iSurgeon.surgeon$dispatch("1627640514", new Object[]{this}) : this.f73664a;
    }

    @NotNull
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1406650738") ? (Map) iSurgeon.surgeon$dispatch("1406650738", new Object[]{this}) : this.f73667d;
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
        return i.a(this.f73664a, bVar.f73664a) && i.a(this.f73665b, bVar.f73665b) && i.a(this.f73666c, bVar.f73666c) && i.a(this.f73667d, bVar.f73667d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-81260680")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-81260680", new Object[]{this})).intValue();
        }
        String str = this.f73664a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f73665b;
        return this.f73667d.hashCode() + ((this.f73666c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-201616500")) {
            return (String) iSurgeon.surgeon$dispatch("-201616500", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("FeedbackToastContent(title=");
        sb2.append(this.f73664a);
        sb2.append(", link=");
        sb2.append(this.f73665b);
        sb2.append(", config=");
        sb2.append(this.f73666c);
        sb2.append(", utLogMap=");
        return m.b(sb2, this.f73667d, ')');
    }
}
