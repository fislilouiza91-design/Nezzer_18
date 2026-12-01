package f80;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: f80.a$a, reason: collision with other inner class name */
    public static final class C0530a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C0530a f52718a = new C0530a();
    }

    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f52719a = new b();
    }

    public static final class c extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f52720a;

        public c(@NotNull String url) {
            i.f(url, "url");
            this.f52720a = url;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1395695970") ? (String) iSurgeon.surgeon$dispatch("-1395695970", new Object[]{this}) : this.f52720a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "749407196")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("749407196", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && i.a(this.f52720a, ((c) obj).f52720a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-568182893") ? ((Integer) iSurgeon.surgeon$dispatch("-568182893", new Object[]{this})).intValue() : this.f52720a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1426504495") ? (String) iSurgeon.surgeon$dispatch("-1426504495", new Object[]{this}) : z0.b(new StringBuilder("DownstreamUrl(url="), this.f52720a, ')');
        }
    }
}
