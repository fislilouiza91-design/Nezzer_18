package sw;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class c {

    public static final class a extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final sw.b a;

        public a(@NotNull sw.b bVar) {
            i.f(bVar, "result");
            this.a = bVar;
        }

        @NotNull
        public final sw.b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1937906153") ? (sw.b) iSurgeon.surgeon$dispatch("-1937906153", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1058435814")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1058435814", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && i.a(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1750529233") ? ((Integer) iSurgeon.surgeon$dispatch("1750529233", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1635062957")) {
                return (String) iSurgeon.surgeon$dispatch("-1635062957", new Object[]{this});
            }
            return "RenderCache(result=" + this.a + ')';
        }
    }

    public static final class b extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final sw.b a;
        public final boolean b;

        public b(@NotNull sw.b bVar) {
            i.f(bVar, "result");
            this.a = bVar;
            this.b = true;
        }

        @NotNull
        public final sw.b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "672622157") ? (sw.b) iSurgeon.surgeon$dispatch("672622157", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1038936868")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1038936868", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof b) {
                    b bVar = (b) obj;
                    if (i.a(this.a, bVar.a) && this.b == bVar.b) {
                    }
                }
                return false;
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "710649563")) {
                return ((Integer) iSurgeon.surgeon$dispatch("710649563", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            boolean z = this.b;
            return iHashCode + (z ? 1 : z);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1041019255")) {
                return (String) iSurgeon.surgeon$dispatch("-1041019255", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("RenderData(result=");
            sb.append(this.a);
            sb.append(", isFirstScreen=");
            return androidx.recyclerview.widget.c.c(sb, this.b, ')');
        }
    }

    /* JADX INFO: renamed from: sw.c$c, reason: collision with other inner class name */
    public static final class C0202c extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @Nullable
        public final String b;

        public C0202c(@NotNull String str, @Nullable String str2) {
            this.a = str;
            this.b = str2;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "745701460")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("745701460", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0202c)) {
                return false;
            }
            C0202c c0202c = (C0202c) obj;
            return i.a(this.a, c0202c.a) && i.a(this.b, c0202c.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1905368075")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1905368075", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            String str = this.b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1541382311")) {
                return (String) iSurgeon.surgeon$dispatch("-1541382311", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("RenderError(code=");
            sb.append(this.a);
            sb.append(", message=");
            return z0.b(sb, this.b, ')');
        }
    }

    public static final class d extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;

        @Nullable
        public final JSONObject b;
        public final boolean c;

        @Nullable
        public final String d;

        public d(int i, @Nullable JSONObject jSONObject, @Nullable String str, boolean z) {
            this.a = i;
            this.b = jSONObject;
            this.c = z;
            this.d = str;
        }

        @Nullable
        public final JSONObject a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2119667104") ? (JSONObject) iSurgeon.surgeon$dispatch("-2119667104", new Object[]{this}) : this.b;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-629071800") ? (String) iSurgeon.surgeon$dispatch("-629071800", new Object[]{this}) : this.d;
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "969234132") ? ((Integer) iSurgeon.surgeon$dispatch("969234132", new Object[]{this})).intValue() : this.a;
        }

        public final boolean d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "90307763") ? ((Boolean) iSurgeon.surgeon$dispatch("90307763", new Object[]{this})).booleanValue() : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "335024427")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("335024427", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.a == dVar.a && i.a(this.b, dVar.b) && this.c == dVar.c && i.a(this.d, dVar.d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3 */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1651096290")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1651096290", new Object[]{this})).intValue();
            }
            int i = this.a * 31;
            JSONObject jSONObject = this.b;
            int iHashCode = (i + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
            boolean z = this.c;
            int i2 = (iHashCode + (z ? 1 : z)) * 31;
            String str = this.d;
            return i2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1387468446")) {
                return (String) iSurgeon.surgeon$dispatch("-1387468446", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("RenderRecommendSubTab(position=");
            sb.append(this.a);
            sb.append(", data=");
            sb.append(this.b);
            sb.append(", isRefresh=");
            sb.append(this.c);
            sb.append(", error=");
            return z0.b(sb, this.d, ')');
        }
    }

    public static final class e extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final sw.b a;

        public e(@NotNull sw.b bVar) {
            this.a = bVar;
        }

        @NotNull
        public final sw.b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1287173529") ? (sw.b) iSurgeon.surgeon$dispatch("-1287173529", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-858163510")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-858163510", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && i.a(this.a, ((e) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1630551681") ? ((Integer) iSurgeon.surgeon$dispatch("1630551681", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "278411171")) {
                return (String) iSurgeon.surgeon$dispatch("278411171", new Object[]{this});
            }
            return "RenderSnapshot(result=" + this.a + ')';
        }
    }

    public static final class f extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final JSONArray b;

        @NotNull
        public final String c;
        public final boolean d;

        public f(String str, JSONArray jSONArray, String str2, int i) {
            str2 = (i & 4) != 0 ? InitSecurityBridge.BLANK_STRING : str2;
            boolean z = (i & 8) == 0;
            i.f(jSONArray, "floorsJson");
            i.f(str2, "snapshotDataTag");
            this.a = str;
            this.b = jSONArray;
            this.c = str2;
            this.d = z;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1854715812") ? (String) iSurgeon.surgeon$dispatch("1854715812", new Object[]{this}) : this.a;
        }

        @NotNull
        public final JSONArray b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1460925063") ? (JSONArray) iSurgeon.surgeon$dispatch("1460925063", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1776867992") ? (String) iSurgeon.surgeon$dispatch("-1776867992", new Object[]{this}) : this.c;
        }

        public final boolean d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-128439950") ? ((Boolean) iSurgeon.surgeon$dispatch("-128439950", new Object[]{this})).booleanValue() : this.d;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1676983407")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1676983407", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return i.a(this.a, fVar.a) && i.a(this.b, fVar.b) && i.a(this.c, fVar.c) && this.d == fVar.d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r1v6, types: [int] */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "621637158")) {
                return ((Integer) iSurgeon.surgeon$dispatch("621637158", new Object[]{this})).intValue();
            }
            int iA = d1.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
            boolean z = this.d;
            return iA + (z ? 1 : z);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1558554270")) {
                return (String) iSurgeon.surgeon$dispatch("1558554270", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("RenderStreamChunk(chunkId=");
            sb.append(this.a);
            sb.append(", floorsJson=");
            sb.append(this.b);
            sb.append(", snapshotDataTag=");
            sb.append(this.c);
            sb.append(", isFromCache=");
            return androidx.recyclerview.widget.c.c(sb, this.d, ')');
        }
    }

    public static final class g extends c {

        @NotNull
        public static final g a = new g();
    }
}
