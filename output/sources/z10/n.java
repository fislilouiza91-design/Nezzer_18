package z10;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class n {

    public static final class a extends n {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final z10.b f75057a;

        public a(@NotNull z10.b errorInfo) {
            kotlin.jvm.internal.i.f(errorInfo, "errorInfo");
            this.f75057a = errorInfo;
        }

        @NotNull
        public final z10.b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-652341158") ? (z10.b) iSurgeon.surgeon$dispatch("-652341158", new Object[]{this}) : this.f75057a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1012340586")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1012340586", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.i.a(this.f75057a, ((a) obj).f75057a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-254490547") ? ((Integer) iSurgeon.surgeon$dispatch("-254490547", new Object[]{this})).intValue() : this.f75057a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-206110889")) {
                return (String) iSurgeon.surgeon$dispatch("-206110889", new Object[]{this});
            }
            return "Failure(errorInfo=" + this.f75057a + ')';
        }
    }

    public static final class b extends n {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final JSONObject f75058a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f75059b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Object f75060c;

        public b(@NotNull JSONObject data, @Nullable Object obj, @NotNull String traceId) {
            kotlin.jvm.internal.i.f(data, "data");
            kotlin.jvm.internal.i.f(traceId, "traceId");
            this.f75058a = data;
            this.f75059b = traceId;
            this.f75060c = obj;
        }

        @NotNull
        public final JSONObject a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1709077646") ? (JSONObject) iSurgeon.surgeon$dispatch("1709077646", new Object[]{this}) : this.f75058a;
        }

        @Nullable
        public final Object b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-479305574") ? iSurgeon.surgeon$dispatch("-479305574", new Object[]{this}) : this.f75060c;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2029892242") ? (String) iSurgeon.surgeon$dispatch("-2029892242", new Object[]{this}) : this.f75059b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1942993085")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1942993085", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.i.a(this.f75058a, bVar.f75058a) && kotlin.jvm.internal.i.a(this.f75059b, bVar.f75059b) && kotlin.jvm.internal.i.a(this.f75060c, bVar.f75060c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-287914380")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-287914380", new Object[]{this})).intValue();
            }
            int iA = d1.a(this.f75058a.hashCode() * 31, 31, this.f75059b);
            Object obj = this.f75060c;
            return iA + (obj != null ? obj.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1214919696")) {
                return (String) iSurgeon.surgeon$dispatch("1214919696", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("Success(data=");
            sb2.append(this.f75058a);
            sb2.append(", traceId=");
            sb2.append(this.f75059b);
            sb2.append(", statisticData=");
            return anet.channel.session.h.c(sb2, this.f75060c, ')');
        }
    }
}
