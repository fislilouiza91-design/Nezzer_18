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
    public static final class C0581a extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f54300a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f54301b;

        public C0581a(@NotNull String str, @NotNull String filterValue) {
            i.f(filterValue, "filterValue");
            this.f54300a = str;
            this.f54301b = filterValue;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1809530678") ? (String) iSurgeon.surgeon$dispatch("-1809530678", new Object[]{this}) : this.f54300a;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1114926812") ? (String) iSurgeon.surgeon$dispatch("1114926812", new Object[]{this}) : this.f54301b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-289005432")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-289005432", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0581a)) {
                return false;
            }
            C0581a c0581a = (C0581a) obj;
            return i.a(this.f54300a, c0581a.f54300a) && i.a(this.f54301b, c0581a.f54301b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1753996225") ? ((Integer) iSurgeon.surgeon$dispatch("-1753996225", new Object[]{this})).intValue() : this.f54301b.hashCode() + (this.f54300a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "742442405")) {
                return (String) iSurgeon.surgeon$dispatch("742442405", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("CategoryNewcomerResult(filterKey=");
            sb2.append(this.f54300a);
            sb2.append(", filterValue=");
            return z0.b(sb2, this.f54301b, ')');
        }
    }

    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f54302a = new b();
    }

    public static final class c extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Map<String, String> f54303a;

        public c(@NotNull Map<String, String> map) {
            this.f54303a = map;
        }

        @NotNull
        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1702933100") ? (Map) iSurgeon.surgeon$dispatch("-1702933100", new Object[]{this}) : this.f54303a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "977593552")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("977593552", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && i.a(this.f54303a, ((c) obj).f54303a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "911505543") ? ((Integer) iSurgeon.surgeon$dispatch("911505543", new Object[]{this})).intValue() : this.f54303a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1352305245") ? (String) iSurgeon.surgeon$dispatch("1352305245", new Object[]{this}) : m.b(new StringBuilder("PageRefreshResult(params="), this.f54303a, ')');
        }
    }
}
