package com.aliexpress.android.aehome.monitor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class WhiteScreenMonitor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final WhiteScreenMonitor a = new WhiteScreenMonitor();

    @NotNull
    public static final ArrayList b = new ArrayList();

    @NotNull
    public static final ArrayList c = new ArrayList();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/android/aehome/monitor/WhiteScreenMonitor$SourceType;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "NETWORK", "CACHE", "CDN", "SNAPSHOT", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum SourceType {
        NETWORK,
        CACHE,
        CDN,
        SNAPSHOT
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @Nullable
        public final String b;

        @NotNull
        public final SourceType c;
        public final long d;

        public a(@NotNull String str, @Nullable String str2, @NotNull SourceType sourceType, long j) {
            i.f(str, "tag");
            i.f(sourceType, "source");
            this.a = str;
            this.b = str2;
            this.c = sourceType;
            this.d = j;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1839635514")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1839635514", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d) {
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
            int iHashCode = ((this.a.hashCode() * 31) + 1) * 31;
            String str = this.b;
            int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31;
            long j = this.d;
            return iHashCode2 + ((int) (j ^ (j >>> 32)));
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1989165005")) {
                return (String) iSurgeon.surgeon$dispatch("-1989165005", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ErrorRecord(tag=");
            sb.append(this.a);
            sb.append(", errorCode=1, message=");
            sb.append(this.b);
            sb.append(", source=");
            sb.append(this.c);
            sb.append(", timestampMs=");
            return androidx.appcompat.view.menu.a.b(sb, this.d, ')');
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final SourceType b;
        public final long c;

        public b(@NotNull String str, @NotNull SourceType sourceType, long j) {
            i.f(str, "tag");
            i.f(sourceType, "source");
            this.a = str;
            this.b = sourceType;
            this.c = j;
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
            return i.a(this.a, bVar.a) && this.b == bVar.b && this.c == bVar.c;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-748210567")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-748210567", new Object[]{this})).intValue();
            }
            int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
            long j = this.c;
            return iHashCode + ((int) (j ^ (j >>> 32)));
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1079955797")) {
                return (String) iSurgeon.surgeon$dispatch("-1079955797", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("HitTimeRecord(tag=");
            sb.append(this.a);
            sb.append(", source=");
            sb.append(this.b);
            sb.append(", timestampMs=");
            return androidx.appcompat.view.menu.a.b(sb, this.c, ')');
        }
    }

    static {
        new ConcurrentHashMap();
    }

    public final void a(@NotNull String str, @Nullable String str2, @NotNull SourceType sourceType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "17715827")) {
            iSurgeon.surgeon$dispatch("17715827", new Object[]{this, 1, str, str2, sourceType});
            return;
        }
        i.f(str, "tag");
        i.f(sourceType, "source");
        a aVar = new a(str, str2, sourceType, System.currentTimeMillis());
        ArrayList arrayList = c;
        synchronized (arrayList) {
            arrayList.add(aVar);
        }
        sourceType.toString();
    }

    public final void b(@NotNull String str, @NotNull SourceType sourceType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1592006238")) {
            iSurgeon.surgeon$dispatch("-1592006238", new Object[]{this, str, sourceType});
            return;
        }
        i.f(str, "tag");
        i.f(sourceType, "source");
        b bVar = new b(str, sourceType, System.currentTimeMillis());
        ArrayList arrayList = b;
        synchronized (arrayList) {
            arrayList.add(bVar);
        }
        sourceType.toString();
    }
}
