package y50;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class j {

    public static final class a extends j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final d f73887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f73888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f73889c;

        public a(@NotNull d chunkType, @NotNull String str, @Nullable String str2) {
            kotlin.jvm.internal.i.f(chunkType, "chunkType");
            this.f73887a = chunkType;
            this.f73888b = str;
            this.f73889c = str2;
        }

        @NotNull
        public final d a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1747520600") ? (d) iSurgeon.surgeon$dispatch("1747520600", new Object[]{this}) : this.f73887a;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1534640402") ? (String) iSurgeon.surgeon$dispatch("-1534640402", new Object[]{this}) : this.f73888b;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1809872874") ? (String) iSurgeon.surgeon$dispatch("1809872874", new Object[]{this}) : "";
        }

        @Nullable
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "347898172") ? (String) iSurgeon.surgeon$dispatch("347898172", new Object[]{this}) : this.f73889c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-348076113")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-348076113", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (kotlin.jvm.internal.i.a(this.f73887a, aVar.f73887a) && this.f73888b.equals(aVar.f73888b) && kotlin.jvm.internal.i.a(this.f73889c, aVar.f73889c)) {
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
            int iA = d1.a(this.f73887a.hashCode() * 31, 961, this.f73888b);
            String str = this.f73889c;
            return iA + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1088748706")) {
                return (String) iSurgeon.surgeon$dispatch("-1088748706", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("Chunk(chunkType=");
            sb2.append(this.f73887a);
            sb2.append(", rawData=");
            sb2.append(this.f73888b);
            sb2.append(", renderType=, traceId=");
            return z0.b(sb2, this.f73889c, ')');
        }
    }

    public static final class b extends j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f73890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final Throwable f73891b;

        public b(@NotNull String str, @Nullable Throwable th2) {
            this.f73890a = str;
            this.f73891b = th2;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1237065246") ? (String) iSurgeon.surgeon$dispatch("1237065246", new Object[]{this}) : this.f73890a;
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
            return kotlin.jvm.internal.i.a(this.f73890a, bVar.f73890a) && kotlin.jvm.internal.i.a(this.f73891b, bVar.f73891b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1403732565")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1403732565", new Object[]{this})).intValue();
            }
            int iHashCode = this.f73890a.hashCode() * 31;
            Throwable th2 = this.f73891b;
            return iHashCode + (th2 != null ? th2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1861176903")) {
                return (String) iSurgeon.surgeon$dispatch("-1861176903", new Object[]{this});
            }
            return "Error(message=" + this.f73890a + ", exception=" + this.f73891b + ')';
        }
    }
}
