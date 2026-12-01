package h10;

import aa0.z0;
import android.taobao.windvane.extra.uc.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: h10.a$a, reason: collision with other inner class name */
    public static final class C0126a extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        public C0126a(@NotNull String str, @NotNull String str2) {
            i.f(str2, "filterValue");
            this.a = str;
            this.b = str2;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1809530678") ? (String) iSurgeon.surgeon$dispatch("-1809530678", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1114926812") ? (String) iSurgeon.surgeon$dispatch("1114926812", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-289005432")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-289005432", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0126a)) {
                return false;
            }
            C0126a c0126a = (C0126a) obj;
            return i.a(this.a, c0126a.a) && i.a(this.b, c0126a.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1753996225") ? ((Integer) iSurgeon.surgeon$dispatch("-1753996225", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "742442405")) {
                return (String) iSurgeon.surgeon$dispatch("742442405", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("CategoryNewcomerResult(filterKey=");
            sb.append(this.a);
            sb.append(", filterValue=");
            return z0.b(sb, this.b, ')');
        }
    }

    public static final class b extends a {

        @NotNull
        public static final b a = new b();
    }

    public static final class c extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Map<String, String> a;

        public c(@NotNull Map<String, String> map) {
            this.a = map;
        }

        @NotNull
        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1702933100") ? (Map) iSurgeon.surgeon$dispatch("-1702933100", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "977593552")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("977593552", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && i.a(this.a, ((c) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "911505543") ? ((Integer) iSurgeon.surgeon$dispatch("911505543", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1352305245") ? (String) iSurgeon.surgeon$dispatch("1352305245", new Object[]{this}) : m.b(new StringBuilder("PageRefreshResult(params="), this.a, ')');
        }
    }
}
