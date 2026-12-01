package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class BottomBarRenderLogic {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final BottomBarRenderLogic a = new BottomBarRenderLogic();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/bottombar/BottomBarRenderLogic$ButtonArrangement;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "MERGED", "SPLITED", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum ButtonArrangement {
        MERGED,
        SPLITED
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/bottombar/BottomBarRenderLogic$DisplayEntry;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "AddCart", "BuyNow", "GroupBuy", "LadderAddCart", "JumpUrl", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum DisplayEntry {
        AddCart,
        BuyNow,
        GroupBuy,
        LadderAddCart,
        JumpUrl
    }

    public static abstract class a {

        /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.ui.bottombar.BottomBarRenderLogic$a$a, reason: collision with other inner class name */
        public static final class C0061a extends a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final String a;

            public C0061a(@Nullable String str) {
                this.a = str;
            }

            @Nullable
            public final String a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "665936060") ? (String) iSurgeon.surgeon$dispatch("665936060", new Object[]{this}) : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1954607293")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1954607293", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0061a) && kotlin.jvm.internal.i.a(this.a, ((C0061a) obj).a);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-266344198")) {
                    return ((Integer) iSurgeon.surgeon$dispatch("-266344198", new Object[]{this})).intValue();
                }
                String str = this.a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "648392266") ? (String) iSurgeon.surgeon$dispatch("648392266", new Object[]{this}) : aa0.z0.b(new StringBuilder("ColorTint(colorString="), this.a, ')');
            }
        }

        public static final class b extends a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final Object a;

            public b(@NotNull Object obj) {
                this.a = obj;
            }

            @NotNull
            public final Object a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "907173926") ? iSurgeon.surgeon$dispatch("907173926", new Object[]{this}) : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1254291435")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("1254291435", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && kotlin.jvm.internal.i.a(this.a, ((b) obj).a);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1264198050") ? ((Integer) iSurgeon.surgeon$dispatch("1264198050", new Object[]{this})).intValue() : this.a.hashCode();
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1340005026") ? (String) iSurgeon.surgeon$dispatch("1340005026", new Object[]{this}) : anet.channel.session.h.c(new StringBuilder("Drawable(drawable="), this.a, ')');
            }
        }

        public static final class c extends a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final int a;

            public c(int i) {
                this.a = i;
            }

            public final int a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2023689906") ? ((Integer) iSurgeon.surgeon$dispatch("-2023689906", new Object[]{this})).intValue() : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-463395871")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-463395871", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && this.a == ((c) obj).a;
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1739916904") ? ((Integer) iSurgeon.surgeon$dispatch("-1739916904", new Object[]{this})).intValue() : this.a;
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-368693908") ? (String) iSurgeon.surgeon$dispatch("-368693908", new Object[]{this}) : android.taobao.windvane.webview.c.a(new StringBuilder("Res(resId="), this.a, ')');
            }
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;

        public b() {
            this(0);
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1471673703")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1471673703", new Object[]{this})).intValue();
            }
            return 0;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1902634176") ? ((Integer) iSurgeon.surgeon$dispatch("1902634176", new Object[]{this})).intValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "609837670")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("609837670", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.a == ((b) obj).a;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-321723875") ? ((Integer) iSurgeon.surgeon$dispatch("-321723875", new Object[]{this})).intValue() : this.a * 31;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1458192505") ? (String) iSurgeon.surgeon$dispatch("-1458192505", new Object[]{this}) : com.alibaba.fastjson.serializer.b.c(this.a, ", endDp=0)", new StringBuilder("ButtonMargin(startDp="));
        }

        public b(int i) {
            this.a = i;
        }
    }

    public static final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b a;

        @NotNull
        public final b b;

        @NotNull
        public final b c;

        @NotNull
        public final b d;

        public c() {
            this(0);
        }

        @NotNull
        public final b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1280063090") ? (b) iSurgeon.surgeon$dispatch("1280063090", new Object[]{this}) : this.a;
        }

        @NotNull
        public final b b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-909750583") ? (b) iSurgeon.surgeon$dispatch("-909750583", new Object[]{this}) : this.b;
        }

        @NotNull
        public final b c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1257869019") ? (b) iSurgeon.surgeon$dispatch("-1257869019", new Object[]{this}) : this.d;
        }

        @NotNull
        public final b d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-906871581") ? (b) iSurgeon.surgeon$dispatch("-906871581", new Object[]{this}) : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1766949775")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1766949775", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return kotlin.jvm.internal.i.a(this.a, cVar.a) && kotlin.jvm.internal.i.a(this.b, cVar.b) && kotlin.jvm.internal.i.a(this.c, cVar.c) && kotlin.jvm.internal.i.a(this.d, cVar.d);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1847358790") ? ((Integer) iSurgeon.surgeon$dispatch("1847358790", new Object[]{this})).intValue() : this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "52544382")) {
                return (String) iSurgeon.surgeon$dispatch("52544382", new Object[]{this});
            }
            return "MarginPlan(buyNow=" + this.a + ", groupBuy=" + this.b + ", ladderAddCart=" + this.c + ", jumpUrl=" + this.d + ')';
        }

        public c(@NotNull b bVar, @NotNull b bVar2, @NotNull b bVar3, @NotNull b bVar4) {
            kotlin.jvm.internal.i.f(bVar, "buyNow");
            kotlin.jvm.internal.i.f(bVar2, "groupBuy");
            kotlin.jvm.internal.i.f(bVar3, "ladderAddCart");
            kotlin.jvm.internal.i.f(bVar4, "jumpUrl");
            this.a = bVar;
            this.b = bVar2;
            this.c = bVar3;
            this.d = bVar4;
        }

        public /* synthetic */ c(int i) {
            this(new b(0), new b(0), new b(0), new b(0));
        }
    }

    public static final class d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;
        public final boolean b;

        public d(@Nullable String str, boolean z) {
            this.a = str;
            this.b = z;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1417609143") ? (String) iSurgeon.surgeon$dispatch("1417609143", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-482081409")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-482081409", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof d) {
                    d dVar = (d) obj;
                    if (kotlin.jvm.internal.i.a(this.a, dVar.a) && this.b == dVar.b) {
                    }
                }
                return false;
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1817127114")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1817127114", new Object[]{this})).intValue();
            }
            String str = this.a;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            boolean z = this.b;
            return iHashCode + (z ? 1 : z);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-947945586")) {
                return (String) iSurgeon.surgeon$dispatch("-947945586", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("RemindMeTextResult(text=");
            sb.append(this.a);
            sb.append(", enable=");
            return androidx.recyclerview.widget.c.c(sb, this.b, ')');
        }
    }

    public static final b e(DisplayEntry displayEntry, DisplayEntry displayEntry2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1787593586")) {
            return (b) iSurgeon.surgeon$dispatch("-1787593586", new Object[]{displayEntry, displayEntry2, Boolean.valueOf(z)});
        }
        return (!z || displayEntry2 == displayEntry) ? new b(0) : new b(8);
    }

    @NotNull
    public final Pair<String, String> a(@NotNull z50.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "886728083")) {
            return (Pair) iSurgeon.surgeon$dispatch("886728083", new Object[]{this, aVar});
        }
        kotlin.jvm.internal.i.f(aVar, "item");
        if (!aVar.k()) {
            return new Pair<>((Object) null, (Object) null);
        }
        String strN = aVar.n("jointSellPrice");
        String strN2 = aVar.n("jointUnitTextLabel");
        if (strN2 == null) {
            String strN3 = aVar.n("jointText");
            strN2 = strN3 != null ? strN3.concat(" 1") : null;
        }
        return new Pair<>(strN, strN2);
    }

    @NotNull
    public final Triple<String, String, String> b(@NotNull z50.a aVar) {
        String strU;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-448520760")) {
            return (Triple) iSurgeon.surgeon$dispatch("-448520760", new Object[]{this, aVar});
        }
        JSONObject jSONObjectL = aVar.l("jointLadderPrice");
        if (jSONObjectL == null || (strU = jSONObjectL.getString("bulkPrice")) == null) {
            strU = aVar.u();
        }
        String strN = aVar.n("jointUnitText");
        String str = null;
        String strConcat = (strN == null || strN.length() == 0) ? null : "/".concat(strN);
        String strN2 = aVar.n("jointUnitTextLabel");
        if (strN2 == null) {
            String strN3 = aVar.n("jointText");
            Integer integer = jSONObjectL != null ? jSONObjectL.getInteger("bulkQuantity") : null;
            if (strN3 != null && integer != null) {
                str = strN3 + ' ' + integer;
            }
            strN2 = str;
        }
        return new Triple<>(strU, strConcat, strN2);
    }

    @NotNull
    public final d c(@Nullable z50.f fVar, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "864874439")) {
            return (d) iSurgeon.surgeon$dispatch("864874439", new Object[]{this, fVar, str});
        }
        if (fVar == null) {
            return new d(str, true);
        }
        if (fVar.b()) {
            return new d(fVar.c(), false);
        }
        return fVar.d() ? new d(str, false) : new d(fVar.e(), true);
    }

    @NotNull
    public final c d(@NotNull z50.d dVar, boolean z) {
        Object next;
        DisplayEntry displayEntry;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2127979080")) {
            return (c) iSurgeon.surgeon$dispatch("-2127979080", new Object[]{this, dVar, Boolean.valueOf(z)});
        }
        Iterator it = kotlin.collections.r.g(new Pair[]{new Pair(DisplayEntry.AddCart, Boolean.valueOf(dVar.b().q())), new Pair(DisplayEntry.BuyNow, Boolean.valueOf(dVar.f().q())), new Pair(DisplayEntry.GroupBuy, Boolean.valueOf(dVar.i().q())), new Pair(DisplayEntry.LadderAddCart, Boolean.valueOf(dVar.l().q())), new Pair(DisplayEntry.JumpUrl, Boolean.valueOf(dVar.k().q()))}).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((Boolean) ((Pair) next).getSecond()).booleanValue());
        Pair pair = (Pair) next;
        return (pair == null || (displayEntry = (DisplayEntry) pair.getFirst()) == null) ? new c(i) : new c(e(displayEntry, DisplayEntry.BuyNow, dVar.f().q()), e(displayEntry, DisplayEntry.GroupBuy, dVar.i().q()), e(displayEntry, DisplayEntry.LadderAddCart, dVar.l().q()), e(displayEntry, DisplayEntry.JumpUrl, dVar.k().q()));
    }

    @NotNull
    public final ButtonArrangement f(@NotNull z50.d dVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1547864710")) {
            return (ButtonArrangement) iSurgeon.surgeon$dispatch("-1547864710", new Object[]{this, dVar, Boolean.valueOf(z)});
        }
        return (kotlin.jvm.internal.i.a(dVar.e(), "merged") || z) ? ButtonArrangement.MERGED : ButtonArrangement.SPLITED;
    }

    @NotNull
    public final a g(@NotNull z50.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2070607023")) {
            return (a) iSurgeon.surgeon$dispatch("-2070607023", new Object[]{this, aVar});
        }
        kotlin.jvm.internal.i.f(aVar, "item");
        Object objE = aVar.e();
        if (objE != null) {
            return new a.b(objE);
        }
        return aVar.f() != 0 ? new a.c(aVar.f()) : new a.C0061a(aVar.c());
    }

    @Nullable
    public final String h(@NotNull z50.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2147159774")) {
            return (String) iSurgeon.surgeon$dispatch("-2147159774", new Object[]{this, aVar, Boolean.TRUE});
        }
        if (aVar.q() && aVar.j()) {
            Map<String, Object> mapM = aVar.m();
            Object obj = mapM != null ? mapM.get("slideText") : null;
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return null;
    }

    public final boolean i(@NotNull z50.d dVar, boolean z) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1668385432")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1668385432", new Object[]{this, dVar, Boolean.valueOf(z)})).booleanValue();
        }
        if (f(dVar, z) == ButtonArrangement.MERGED) {
            boolean zA = e50.b.a.a();
            List<z50.a> listG = kotlin.collections.r.g(new z50.a[]{dVar.b(), dVar.f(), dVar.j(), dVar.i(), dVar.p(), dVar.l(), dVar.m(), dVar.k(), dVar.g()});
            if ((listG instanceof Collection) && listG.isEmpty()) {
                i = 0;
            } else {
                i = 0;
                for (z50.a aVar : listG) {
                    if (aVar != z50.e.a() && (!zA || aVar.q())) {
                        i++;
                        if (i < 0) {
                            kotlin.collections.r.k();
                            throw null;
                        }
                    }
                }
            }
            if (i >= 2) {
                return true;
            }
        }
        return false;
    }
}
