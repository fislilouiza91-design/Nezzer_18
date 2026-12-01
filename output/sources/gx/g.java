package gx;

import aa0.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class g {

    public static final class a extends g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final j f54078a;

        public a(@NotNull j errorInfo) {
            kotlin.jvm.internal.i.f(errorInfo, "errorInfo");
            this.f54078a = errorInfo;
        }

        @NotNull
        public final j a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-294346150") ? (j) iSurgeon.surgeon$dispatch("-294346150", new Object[]{this}) : this.f54078a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1766595780")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1766595780", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.i.a(this.f54078a, ((a) obj).f54078a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "479336571") ? ((Integer) iSurgeon.surgeon$dispatch("479336571", new Object[]{this})).intValue() : this.f54078a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "41570537")) {
                return (String) iSurgeon.surgeon$dispatch("41570537", new Object[]{this});
            }
            return "Failure(errorInfo=" + this.f54078a + ')';
        }
    }

    public static final class b extends g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final JSONObject f54079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f54080b;

        public b(@NotNull JSONObject data, @NotNull String str) {
            kotlin.jvm.internal.i.f(data, "data");
            this.f54079a = data;
            this.f54080b = str;
        }

        @NotNull
        public final JSONObject a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1893556576") ? (JSONObject) iSurgeon.surgeon$dispatch("-1893556576", new Object[]{this}) : this.f54079a;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-231243136") ? (String) iSurgeon.surgeon$dispatch("-231243136", new Object[]{this}) : this.f54080b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "426962155")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("426962155", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.i.a(this.f54079a, bVar.f54079a) && kotlin.jvm.internal.i.a(this.f54080b, bVar.f54080b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "445912738") ? ((Integer) iSurgeon.surgeon$dispatch("445912738", new Object[]{this})).intValue() : this.f54080b.hashCode() + (this.f54079a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1462601122")) {
                return (String) iSurgeon.surgeon$dispatch("1462601122", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("Success(data=");
            sb2.append(this.f54079a);
            sb2.append(", traceId=");
            return z0.b(sb2, this.f54080b, ')');
        }
    }
}
