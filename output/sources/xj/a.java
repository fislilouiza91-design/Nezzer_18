package xj;

import android.content.Context;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface a {

    /* JADX INFO: renamed from: xj.a$a, reason: collision with other inner class name */
    public static final class C1063a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f73102a;

        public C1063a(@NotNull String str) {
            this.f73102a = str;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1288764213") ? (String) iSurgeon.surgeon$dispatch("-1288764213", new Object[]{this}) : this.f73102a;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-846682482") ? (String) iSurgeon.surgeon$dispatch("-846682482", new Object[]{this}) : "1.0";
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-679923659")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-679923659", new Object[]{this, obj})).booleanValue();
            }
            return this == obj || ((obj instanceof C1063a) && this.f73102a.equals(((C1063a) obj).f73102a));
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2022583788") ? ((Integer) iSurgeon.surgeon$dispatch("2022583788", new Object[]{this})).intValue() : (this.f73102a.hashCode() * 31) + 48563;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1508879256") ? (String) iSurgeon.surgeon$dispatch("1508879256", new Object[]{this}) : a0.b(new StringBuilder("Api(name="), this.f73102a, ", version=1.0)");
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public static String a(@NotNull a aVar, @NotNull Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2127334659")) {
                return (String) iSurgeon.surgeon$dispatch("2127334659", new Object[]{aVar, context});
            }
            i.f(context, "context");
            return null;
        }

        @Nullable
        public static Map<String, String> b(@NotNull a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-103423688")) {
                return (Map) iSurgeon.surgeon$dispatch("-103423688", new Object[]{aVar});
            }
            return null;
        }
    }

    @Nullable
    Map<String, String> a();

    @NotNull
    C1063a b();

    @NotNull
    C1063a c();

    boolean d();

    @Nullable
    String e(@NotNull Context context);
}
