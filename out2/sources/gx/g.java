package gx;

import aa0.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class g {

    public static final class a extends g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final j a;

        public a(@NotNull j jVar) {
            kotlin.jvm.internal.i.f(jVar, "errorInfo");
            this.a = jVar;
        }

        @NotNull
        public final j a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-294346150") ? (j) iSurgeon.surgeon$dispatch("-294346150", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1766595780")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1766595780", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.i.a(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "479336571") ? ((Integer) iSurgeon.surgeon$dispatch("479336571", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "41570537")) {
                return (String) iSurgeon.surgeon$dispatch("41570537", new Object[]{this});
            }
            return "Failure(errorInfo=" + this.a + ')';
        }
    }

    public static final class b extends g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final JSONObject a;

        @NotNull
        public final String b;

        public b(@NotNull JSONObject jSONObject, @NotNull String str) {
            kotlin.jvm.internal.i.f(jSONObject, AHEWrapperView.DATA);
            this.a = jSONObject;
            this.b = str;
        }

        @NotNull
        public final JSONObject a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1893556576") ? (JSONObject) iSurgeon.surgeon$dispatch("-1893556576", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-231243136") ? (String) iSurgeon.surgeon$dispatch("-231243136", new Object[]{this}) : this.b;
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
            return kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "445912738") ? ((Integer) iSurgeon.surgeon$dispatch("445912738", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1462601122")) {
                return (String) iSurgeon.surgeon$dispatch("1462601122", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Success(data=");
            sb.append(this.a);
            sb.append(", traceId=");
            return z0.b(sb, this.b, ')');
        }
    }
}
