package x70;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class f {

    public static final class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f72853a = new a();
    }

    public static final class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f72854a = new b();
    }

    public static final class c extends f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f72855a;

        public c(@NotNull String previousCode) {
            kotlin.jvm.internal.i.f(previousCode, "previousCode");
            this.f72855a = previousCode;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1863990607") ? (String) iSurgeon.surgeon$dispatch("-1863990607", new Object[]{this}) : this.f72855a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1864329310")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1864329310", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && kotlin.jvm.internal.i.a(this.f72855a, ((c) obj).f72855a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "394530649") ? ((Integer) iSurgeon.surgeon$dispatch("394530649", new Object[]{this})).intValue() : this.f72855a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-847957557") ? (String) iSurgeon.surgeon$dispatch("-847957557", new Object[]{this}) : z0.b(new StringBuilder("StatusTabNetError(previousCode="), this.f72855a, ')');
        }
    }
}
