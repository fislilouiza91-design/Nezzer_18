package et;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.MutableTypes;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Class<?> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "946247491")) {
                return (Class) iSurgeon.surgeon$dispatch("946247491", new Object[]{this});
            }
            return null;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1950821264")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1950821264", new Object[]{this})).intValue();
            }
            return 0;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1430058626")) {
                return (String) iSurgeon.surgeon$dispatch("-1430058626", new Object[]{this});
            }
            return null;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1586311865")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1586311865", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            ((a) obj).getClass();
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1738557328")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1738557328", new Object[]{this})).intValue();
            }
            throw null;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1252263532") ? (String) iSurgeon.surgeon$dispatch("-1252263532", new Object[]{this}) : "ViewCacheType(clazz=null, viewTypeId=null, viewType=0)";
        }
    }

    public final int a(int i12, @NotNull MutableTypes types) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-92240213")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-92240213", new Object[]{this, Integer.valueOf(i12), types})).intValue();
        }
        i.f(types, "types");
        if (i12 < 20000) {
            return i12;
        }
        for (a aVar : c.f52422a.a()) {
            if (aVar.b() == i12) {
                return aVar.a() != null ? types.a(aVar.a()) : types.b(aVar.c());
            }
        }
        return i12;
    }

    @NotNull
    public final et.a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-545779163")) {
            return (et.a) iSurgeon.surgeon$dispatch("-545779163", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final View c(@NotNull String viewTypeId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1538857807")) {
            return (View) iSurgeon.surgeon$dispatch("1538857807", new Object[]{this, viewTypeId});
        }
        i.f(viewTypeId, "viewTypeId");
        throw null;
    }

    public final int d(int i12, @NotNull Class cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "75889929")) {
            return ((Integer) iSurgeon.surgeon$dispatch("75889929", new Object[]{this, cls, Integer.valueOf(i12)})).intValue();
        }
        Integer numB = c.f52422a.b(cls);
        return numB == null ? i12 : numB.intValue();
    }

    public final int e(int i12, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1103609532")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1103609532", new Object[]{this, str, Integer.valueOf(i12)})).intValue();
        }
        Integer numC = c.f52422a.c(str);
        return numC == null ? i12 : numC.intValue();
    }
}
