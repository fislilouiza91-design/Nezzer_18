package x70;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class l {

    public static final class b extends l {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        public b(@NotNull String str) {
            this.a = str;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "557146404") ? (String) iSurgeon.surgeon$dispatch("557146404", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1195479886")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1195479886", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && kotlin.jvm.internal.i.a(this.a, ((b) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1010179323") ? ((Integer) iSurgeon.surgeon$dispatch("-1010179323", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-483152993") ? (String) iSurgeon.surgeon$dispatch("-483152993", new Object[]{this}) : z0.b(new StringBuilder("MainLimitExceeded(toast="), this.a, ')');
        }
    }

    public static final class c extends l {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        public c(@NotNull String str) {
            this.a = str;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "217621497") ? (String) iSurgeon.surgeon$dispatch("217621497", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "491790809")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("491790809", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && kotlin.jvm.internal.i.a(this.a, ((c) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1009051536") ? ((Integer) iSurgeon.surgeon$dispatch("1009051536", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-822677900") ? (String) iSurgeon.surgeon$dispatch("-822677900", new Object[]{this}) : z0.b(new StringBuilder("SubLimitExceeded(toast="), this.a, ')');
        }
    }

    public static final class d extends l {

        @NotNull
        public static final d a = new d();
    }

    public static final class a extends l {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;

        public a(@Nullable String str) {
            this.a = str;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "494114458")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("494114458", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.i.a(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1323041199")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1323041199", new Object[]{this})).intValue();
            }
            String str = this.a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-750644781") ? (String) iSurgeon.surgeon$dispatch("-750644781", new Object[]{this}) : z0.b(new StringBuilder("GroupBlocked(reason="), this.a, ')');
        }

        public a() {
            this(null);
        }
    }
}
