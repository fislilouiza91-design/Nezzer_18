package d80;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: d80.a$a, reason: collision with other inner class name */
    public static final class C0097a extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        public C0097a(@NotNull String str) {
            kotlin.jvm.internal.i.f(str, "addressInfo");
            this.a = str;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1411667342") ? (String) iSurgeon.surgeon$dispatch("1411667342", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "351499615")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("351499615", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0097a) && kotlin.jvm.internal.i.a(this.a, ((C0097a) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-151255274") ? ((Integer) iSurgeon.surgeon$dispatch("-151255274", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-876737618") ? (String) iSurgeon.surgeon$dispatch("-876737618", new Object[]{this}) : z0.b(new StringBuilder("Failure(addressInfo="), this.a, ')');
        }
    }

    public static final class b extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        public b(@NotNull String str) {
            this.a = str;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "904607476") ? (String) iSurgeon.surgeon$dispatch("904607476", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-988134010")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-988134010", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && kotlin.jvm.internal.i.a(this.a, ((b) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-184679107") ? ((Integer) iSurgeon.surgeon$dispatch("-184679107", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "544292967") ? (String) iSurgeon.surgeon$dispatch("544292967", new Object[]{this}) : z0.b(new StringBuilder("Success(addressId="), this.a, ')');
        }
    }
}
