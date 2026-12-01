package wu;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.CartPageFragment;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    @NotNull
    public static final WeakHashMap<ke.f, a> b = new WeakHashMap<>();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;
        public final boolean b;

        public a(@NotNull String str, boolean z) {
            this.a = str;
            this.b = z;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1855392689") ? (String) iSurgeon.surgeon$dispatch("-1855392689", new Object[]{this}) : this.a;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1753689459") ? ((Boolean) iSurgeon.surgeon$dispatch("-1753689459", new Object[]{this})).booleanValue() : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1139828092")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1139828092", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.a, aVar.a) && this.b == aVar.b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1569640755")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1569640755", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            boolean z = this.b;
            return iHashCode + (z ? 1 : z);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2086608689")) {
                return (String) iSurgeon.surgeon$dispatch("2086608689", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("PageTrackingState(traceId=");
            sb.append(this.a);
            sb.append(", isSearch=");
            return androidx.recyclerview.widget.c.c(sb, this.b, ')');
        }
    }

    public static void f(d dVar, ke.f fVar, String str, LinkedHashMap linkedHashMap) {
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1551505258")) {
            iSurgeon.surgeon$dispatch("-1551505258", new Object[]{dVar, fVar, str, linkedHashMap, null, null});
            return;
        }
        kotlin.jvm.internal.i.f(str, "controlName");
        if ((fVar != null ? fVar.getPage() : null) == null) {
            return;
        }
        try {
            ke.i.t(fVar.getPage(), str, a.a(fVar, linkedHashMap));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void h(d dVar, ke.f fVar, String str, Map map, String str2, int i) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1221604800")) {
            iSurgeon.surgeon$dispatch("1221604800", new Object[]{dVar, fVar, str, map, str2, null});
            return;
        }
        kotlin.jvm.internal.i.f(str, "controlName");
        kotlin.jvm.internal.i.f(map, "kvMap");
        if ((fVar != null ? fVar.getPage() : null) == null) {
            return;
        }
        try {
            String page = fVar.getPage();
            String spm_b = fVar.getSPM_B();
            if (str2 == null && (str2 = (String) map.get("spmc")) == null) {
                str2 = str;
            }
            ke.i.e(page, str, ke.i.j(fVar, spm_b, str2, (String) null), a.a(fVar, map));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void j(d dVar, ke.f fVar, String str, Map map, String str2, int i) {
        if ((i & 4) != 0) {
            map = new LinkedHashMap();
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1952894894")) {
            iSurgeon.surgeon$dispatch("1952894894", new Object[]{dVar, fVar, str, map, str2, null});
            return;
        }
        kotlin.jvm.internal.i.f(str, "controlName");
        kotlin.jvm.internal.i.f(map, "kvMap");
        if ((fVar != null ? fVar.getPage() : null) == null) {
            return;
        }
        try {
            String page = fVar.getPage();
            String spm_b = fVar.getSPM_B();
            if (str2 == null && (str2 = (String) map.get("spmc")) == null) {
                str2 = str;
            }
            ke.i.E(page, str, ke.i.j(fVar, spm_b, str2, (String) null), a.a(fVar, map));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final Map<String, String> a(ke.f fVar, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-294708313")) {
            return (Map) iSurgeon.surgeon$dispatch("-294708313", new Object[]{this, fVar, map});
        }
        a aVar = b.get(fVar);
        map.put("is_search_result", (aVar == null || !aVar.b()) ? "false" : "true");
        String strA = aVar != null ? aVar.a() : null;
        if (strA != null) {
            map.put("cart_trace_id", strA);
        }
        return map;
    }

    public final ke.f b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1376421951")) {
            return (ke.f) iSurgeon.surgeon$dispatch("-1376421951", new Object[]{this});
        }
        ke.f fVarF = kb0.a.c().f();
        if (fVarF instanceof ke.f) {
            return fVarF;
        }
        return null;
    }

    @Nullable
    public final String c(@NotNull ke.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2034624243")) {
            return (String) iSurgeon.surgeon$dispatch("-2034624243", new Object[]{this, fVar});
        }
        a aVar = b.get(fVar);
        if (aVar != null) {
            return aVar.a();
        }
        return null;
    }

    public final void d(@NotNull CartPageFragment cartPageFragment, @NotNull Context context, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1207574583")) {
            iSurgeon.surgeon$dispatch("1207574583", new Object[]{this, cartPageFragment, context, Boolean.valueOf(z)});
            return;
        }
        String strB = ne.a.b(context);
        WeakHashMap<ke.f, a> weakHashMap = b;
        kotlin.jvm.internal.i.e(strB, "traceId");
        weakHashMap.put(cartPageFragment, new a(strB, z));
    }

    public final boolean e(@NotNull ke.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298904676")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-298904676", new Object[]{this, fVar})).booleanValue();
        }
        a aVar = b.get(fVar);
        return aVar != null && aVar.b();
    }

    public final void g(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1215166219")) {
            iSurgeon.surgeon$dispatch("1215166219", new Object[]{this, str, str2, str3, linkedHashMap});
            return;
        }
        ke.f fVarB = b();
        if (fVarB == null) {
            return;
        }
        h(this, fVarB, str2, linkedHashMap, str3, 16);
    }

    public final void i(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1082589219")) {
            iSurgeon.surgeon$dispatch("-1082589219", new Object[]{this, str, str2, str3, linkedHashMap});
            return;
        }
        ke.f fVarB = b();
        if (fVarB == null) {
            return;
        }
        j(this, fVarB, str, linkedHashMap, str3, 16);
    }

    public final void k(@NotNull LinkedHashMap linkedHashMap, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-279753619")) {
            iSurgeon.surgeon$dispatch("-279753619", new Object[]{this, "Page_Cart", str, linkedHashMap});
            return;
        }
        try {
            ke.f fVarB = b();
            String page = fVarB != null ? fVarB.getPage() : null;
            if (page == null) {
                page = InitSecurityBridge.BLANK_STRING;
            }
            linkedHashMap.put("invokeFrom", page);
            ke.i.t("Page_Cart", str, linkedHashMap);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
