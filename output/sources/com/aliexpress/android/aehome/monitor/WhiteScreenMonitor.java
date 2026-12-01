package com.aliexpress.android.aehome.monitor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class WhiteScreenMonitor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final WhiteScreenMonitor f17977a = new WhiteScreenMonitor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ArrayList f17978b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final ArrayList f17979c = new ArrayList();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/android/aehome/monitor/WhiteScreenMonitor$SourceType;", "", "(Ljava/lang/String;I)V", "NETWORK", "CACHE", "CDN", "SNAPSHOT", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum SourceType {
        NETWORK,
        CACHE,
        CDN,
        SNAPSHOT
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f17980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f17981b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final SourceType f17982c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f17983d;

        public a(@NotNull String tag, @Nullable String str, @NotNull SourceType source, long j12) {
            i.f(tag, "tag");
            i.f(source, "source");
            this.f17980a = tag;
            this.f17981b = str;
            this.f17982c = source;
            this.f17983d = j12;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1839635514")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1839635514", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (i.a(this.f17980a, aVar.f17980a) && i.a(this.f17981b, aVar.f17981b) && this.f17982c == aVar.f17982c && this.f17983d == aVar.f17983d) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1918256113")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1918256113", new Object[]{this})).intValue();
            }
            int iHashCode = ((this.f17980a.hashCode() * 31) + 1) * 31;
            String str = this.f17981b;
            int iHashCode2 = (this.f17982c.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31;
            long j12 = this.f17983d;
            return iHashCode2 + ((int) (j12 ^ (j12 >>> 32)));
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1989165005")) {
                return (String) iSurgeon.surgeon$dispatch("-1989165005", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("ErrorRecord(tag=");
            sb2.append(this.f17980a);
            sb2.append(", errorCode=1, message=");
            sb2.append(this.f17981b);
            sb2.append(", source=");
            sb2.append(this.f17982c);
            sb2.append(", timestampMs=");
            return androidx.appcompat.view.menu.a.b(sb2, this.f17983d, ')');
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f17984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final SourceType f17985b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f17986c;

        public b(@NotNull String tag, @NotNull SourceType source, long j12) {
            i.f(tag, "tag");
            i.f(source, "source");
            this.f17984a = tag;
            this.f17985b = source;
            this.f17986c = j12;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "483491522")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("483491522", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return i.a(this.f17984a, bVar.f17984a) && this.f17985b == bVar.f17985b && this.f17986c == bVar.f17986c;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-748210567")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-748210567", new Object[]{this})).intValue();
            }
            int iHashCode = (this.f17985b.hashCode() + (this.f17984a.hashCode() * 31)) * 31;
            long j12 = this.f17986c;
            return iHashCode + ((int) (j12 ^ (j12 >>> 32)));
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1079955797")) {
                return (String) iSurgeon.surgeon$dispatch("-1079955797", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("HitTimeRecord(tag=");
            sb2.append(this.f17984a);
            sb2.append(", source=");
            sb2.append(this.f17985b);
            sb2.append(", timestampMs=");
            return androidx.appcompat.view.menu.a.b(sb2, this.f17986c, ')');
        }
    }

    static {
        new ConcurrentHashMap();
    }

    public final void a(@NotNull String tag, @Nullable String str, @NotNull SourceType source) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "17715827")) {
            iSurgeon.surgeon$dispatch("17715827", new Object[]{this, 1, tag, str, source});
            return;
        }
        i.f(tag, "tag");
        i.f(source, "source");
        a aVar = new a(tag, str, source, System.currentTimeMillis());
        ArrayList arrayList = f17979c;
        synchronized (arrayList) {
            arrayList.add(aVar);
        }
        source.toString();
    }

    public final void b(@NotNull String tag, @NotNull SourceType source) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1592006238")) {
            iSurgeon.surgeon$dispatch("-1592006238", new Object[]{this, tag, source});
            return;
        }
        i.f(tag, "tag");
        i.f(source, "source");
        b bVar = new b(tag, source, System.currentTimeMillis());
        ArrayList arrayList = f17978b;
        synchronized (arrayList) {
            arrayList.add(bVar);
        }
        source.toString();
    }
}
