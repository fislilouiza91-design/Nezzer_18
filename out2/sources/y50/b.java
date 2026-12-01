package y50;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class b {

    public static final class a extends b {

        @NotNull
        public static final a a = new a();
    }

    /* JADX INFO: renamed from: y50.b$b, reason: collision with other inner class name */
    public static final class C0233b extends b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final h a;

        public C0233b(@NotNull h hVar) {
            this.a = hVar;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "669379966")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("669379966", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0233b) && kotlin.jvm.internal.i.a(this.a, ((C0233b) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-716661451") ? ((Integer) iSurgeon.surgeon$dispatch("-716661451", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "387618671")) {
                return (String) iSurgeon.surgeon$dispatch("387618671", new Object[]{this});
            }
            return "Render(parsedResult=" + this.a + ')';
        }
    }

    public static final class c extends b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final JSONObject a;

        public c(@Nullable JSONObject jSONObject) {
            this.a = jSONObject;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2116398831")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2116398831", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && kotlin.jvm.internal.i.a(this.a, ((c) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1487177416")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1487177416", new Object[]{this})).intValue();
            }
            JSONObject jSONObject = this.a;
            if (jSONObject == null) {
                return 0;
            }
            return jSONObject.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-72178116") ? (String) iSurgeon.surgeon$dispatch("-72178116", new Object[]{this}) : android.taobao.windvane.webview.c.b(new StringBuilder("StorePanel(rawData="), this.a, ')');
        }
    }

    public static final class d extends b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final y50.a a = y50.a.I;

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "814368258")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("814368258", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && kotlin.jvm.internal.i.a(this.a, ((d) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-568951367") ? ((Integer) iSurgeon.surgeon$dispatch("-568951367", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "587288427")) {
                return (String) iSurgeon.surgeon$dispatch("587288427", new Object[]{this});
            }
            return "UpdateSku(bizContext=" + this.a + ')';
        }
    }
}
