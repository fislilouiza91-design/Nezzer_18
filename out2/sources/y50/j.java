package y50;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class j {

    public static final class a extends j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final d a;

        @NotNull
        public final String b;

        @Nullable
        public final String c;

        public a(@NotNull d dVar, @NotNull String str, @Nullable String str2) {
            kotlin.jvm.internal.i.f(dVar, "chunkType");
            this.a = dVar;
            this.b = str;
            this.c = str2;
        }

        @NotNull
        public final d a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1747520600") ? (d) iSurgeon.surgeon$dispatch("1747520600", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1534640402") ? (String) iSurgeon.surgeon$dispatch("-1534640402", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1809872874") ? (String) iSurgeon.surgeon$dispatch("1809872874", new Object[]{this}) : InitSecurityBridge.BLANK_STRING;
        }

        @Nullable
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "347898172") ? (String) iSurgeon.surgeon$dispatch("347898172", new Object[]{this}) : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-348076113")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-348076113", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (kotlin.jvm.internal.i.a(this.a, aVar.a) && this.b.equals(aVar.b) && kotlin.jvm.internal.i.a(this.c, aVar.c)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "441973094")) {
                return ((Integer) iSurgeon.surgeon$dispatch("441973094", new Object[]{this})).intValue();
            }
            int iA = d1.a(this.a.hashCode() * 31, 961, this.b);
            String str = this.c;
            return iA + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1088748706")) {
                return (String) iSurgeon.surgeon$dispatch("-1088748706", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Chunk(chunkType=");
            sb.append(this.a);
            sb.append(", rawData=");
            sb.append(this.b);
            sb.append(", renderType=, traceId=");
            return z0.b(sb, this.c, ')');
        }
    }

    public static final class b extends j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @Nullable
        public final Throwable b;

        public b(@NotNull String str, @Nullable Throwable th) {
            this.a = str;
            this.b = th;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1237065246") ? (String) iSurgeon.surgeon$dispatch("1237065246", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-788635148")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-788635148", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1403732565")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1403732565", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            Throwable th = this.b;
            return iHashCode + (th != null ? th.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1861176903")) {
                return (String) iSurgeon.surgeon$dispatch("-1861176903", new Object[]{this});
            }
            return "Error(message=" + this.a + ", exception=" + this.b + ')';
        }
    }
}
