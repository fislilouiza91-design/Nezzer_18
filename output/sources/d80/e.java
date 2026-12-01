package d80;

import aa0.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class e {

    public static final class b extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f51052a = new b();
    }

    public static final class c extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final c f51053a = new c();
    }

    public static final class d extends e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final JSONObject f51054a;

        public d(@NotNull JSONObject rawResponse) {
            kotlin.jvm.internal.i.f(rawResponse, "rawResponse");
            this.f51054a = rawResponse;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-443772096")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-443772096", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && kotlin.jvm.internal.i.a(this.f51054a, ((d) obj).f51054a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1109853943") ? ((Integer) iSurgeon.surgeon$dispatch("1109853943", new Object[]{this})).intValue() : this.f51054a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "239643117") ? (String) iSurgeon.surgeon$dispatch("239643117", new Object[]{this}) : android.taobao.windvane.webview.c.b(new StringBuilder("Rendered(rawResponse="), this.f51054a, ')');
        }
    }

    public static final class a extends e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f51051a;

        public a(@Nullable String str) {
            this.f51051a = str;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1324954546") ? (String) iSurgeon.surgeon$dispatch("1324954546", new Object[]{this}) : this.f51051a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2019714760")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("2019714760", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.i.a(this.f51051a, ((a) obj).f51051a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1961159295")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1961159295", new Object[]{this})).intValue();
            }
            String str = this.f51051a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-701675675") ? (String) iSurgeon.surgeon$dispatch("-701675675", new Object[]{this}) : z0.b(new StringBuilder("Empty(errorMessage="), this.f51051a, ')');
        }

        public a() {
            this(null);
        }
    }
}
