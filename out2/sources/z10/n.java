package z10;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class n {

    public static final class a extends n {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final z10.b a;

        public a(@NotNull z10.b bVar) {
            kotlin.jvm.internal.i.f(bVar, "errorInfo");
            this.a = bVar;
        }

        @NotNull
        public final z10.b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-652341158") ? (z10.b) iSurgeon.surgeon$dispatch("-652341158", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1012340586")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1012340586", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.i.a(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-254490547") ? ((Integer) iSurgeon.surgeon$dispatch("-254490547", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-206110889")) {
                return (String) iSurgeon.surgeon$dispatch("-206110889", new Object[]{this});
            }
            return "Failure(errorInfo=" + this.a + ')';
        }
    }

    public static final class b extends n {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final JSONObject a;

        @NotNull
        public final String b;

        @Nullable
        public final Object c;

        public b(@NotNull JSONObject jSONObject, @Nullable Object obj, @NotNull String str) {
            kotlin.jvm.internal.i.f(jSONObject, AHEWrapperView.DATA);
            kotlin.jvm.internal.i.f(str, "traceId");
            this.a = jSONObject;
            this.b = str;
            this.c = obj;
        }

        @NotNull
        public final JSONObject a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1709077646") ? (JSONObject) iSurgeon.surgeon$dispatch("1709077646", new Object[]{this}) : this.a;
        }

        @Nullable
        public final Object b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-479305574") ? iSurgeon.surgeon$dispatch("-479305574", new Object[]{this}) : this.c;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2029892242") ? (String) iSurgeon.surgeon$dispatch("-2029892242", new Object[]{this}) : this.b;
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
            return kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b) && kotlin.jvm.internal.i.a(this.c, bVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-287914380")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-287914380", new Object[]{this})).intValue();
            }
            int iA = d1.a(this.a.hashCode() * 31, 31, this.b);
            Object obj = this.c;
            return iA + (obj != null ? obj.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1214919696")) {
                return (String) iSurgeon.surgeon$dispatch("1214919696", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Success(data=");
            sb.append(this.a);
            sb.append(", traceId=");
            sb.append(this.b);
            sb.append(", statisticData=");
            return anet.channel.session.h.c(sb, this.c, ')');
        }
    }
}
