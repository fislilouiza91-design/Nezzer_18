package com.aliexpress.android.aehome.page.repo;

import aa0.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class HomeResult {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/aehome/page/repo/HomeResult$DataSource;", "", "(Ljava/lang/String;I)V", "NETWORK", "SNAPSHOT_MEMORY", "SNAPSHOT_DISK", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum DataSource {
        NETWORK,
        SNAPSHOT_MEMORY,
        SNAPSHOT_DISK
    }

    public static final class a extends HomeResult {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f18121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f18122b;

        public a(@NotNull String str, @Nullable String str2) {
            this.f18121a = str;
            this.f18122b = str2;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1514889407") ? (String) iSurgeon.surgeon$dispatch("-1514889407", new Object[]{this}) : this.f18121a;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-492714071") ? (String) iSurgeon.surgeon$dispatch("-492714071", new Object[]{this}) : this.f18122b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1242373193")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1242373193", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.f18121a, aVar.f18121a) && kotlin.jvm.internal.i.a(this.f18122b, aVar.f18122b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "361021952")) {
                return ((Integer) iSurgeon.surgeon$dispatch("361021952", new Object[]{this})).intValue();
            }
            int iHashCode = this.f18121a.hashCode() * 31;
            String str = this.f18122b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "970539524")) {
                return (String) iSurgeon.surgeon$dispatch("970539524", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("Failure(code=");
            sb2.append(this.f18121a);
            sb2.append(", message=");
            return z0.b(sb2, this.f18122b, ')');
        }
    }

    public static final class b extends HomeResult {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final JSONObject f18123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final DataSource f18124b;

        public b(@NotNull JSONObject jSONObject, @NotNull DataSource source) {
            kotlin.jvm.internal.i.f(source, "source");
            this.f18123a = jSONObject;
            this.f18124b = source;
        }

        @NotNull
        public final JSONObject a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1825831813") ? (JSONObject) iSurgeon.surgeon$dispatch("-1825831813", new Object[]{this}) : this.f18123a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-97260432")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-97260432", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.i.a(this.f18123a, bVar.f18123a) && this.f18124b == bVar.f18124b;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "327598119") ? ((Integer) iSurgeon.surgeon$dispatch("327598119", new Object[]{this})).intValue() : this.f18124b.hashCode() + (this.f18123a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1903397187")) {
                return (String) iSurgeon.surgeon$dispatch("-1903397187", new Object[]{this});
            }
            return "Success(data=" + this.f18123a + ", source=" + this.f18124b + ')';
        }
    }
}
