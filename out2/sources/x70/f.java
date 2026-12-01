package x70;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class f {

    public static final class a extends f {

        @NotNull
        public static final a a = new a();
    }

    public static final class b extends f {

        @NotNull
        public static final b a = new b();
    }

    public static final class c extends f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        public c(@NotNull String str) {
            kotlin.jvm.internal.i.f(str, "previousCode");
            this.a = str;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1863990607") ? (String) iSurgeon.surgeon$dispatch("-1863990607", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1864329310")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1864329310", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && kotlin.jvm.internal.i.a(this.a, ((c) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "394530649") ? ((Integer) iSurgeon.surgeon$dispatch("394530649", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-847957557") ? (String) iSurgeon.surgeon$dispatch("-847957557", new Object[]{this}) : z0.b(new StringBuilder("StatusTabNetError(previousCode="), this.a, ')');
        }
    }
}
