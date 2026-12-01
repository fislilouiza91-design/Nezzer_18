package f00;

import androidx.recyclerview.widget.c;
import com.alibaba.aliexpresshd.home.ui.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavDisplayType;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final SmartNavDisplayType b;

    @Nullable
    public final String c;

    @NotNull
    public final Map<String, String> d;

    @NotNull
    public final Map<String, String> e;

    @NotNull
    public final Map<String, String> f;

    @Nullable
    public final String g;
    public final boolean h;

    public a(@NotNull String str, @NotNull SmartNavDisplayType smartNavDisplayType, @Nullable String str2, @NotNull Map<String, String> map, @NotNull Map<String, String> map2, @NotNull Map<String, String> map3, @Nullable String str3, boolean z) {
        i.f(smartNavDisplayType, "displayType");
        i.f(map, "actionPayload");
        i.f(map2, "termUrlParams");
        i.f(map3, "utLogMap");
        this.a = str;
        this.b = smartNavDisplayType;
        this.c = str2;
        this.d = map;
        this.e = map2;
        this.f = map3;
        this.g = str3;
        this.h = z;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static a a(a aVar, boolean z) {
        String str = aVar.a;
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "1606895022");
        SmartNavDisplayType smartNavDisplayType = aVar.b;
        String str2 = aVar.c;
        Map<String, String> map = aVar.d;
        Map<String, String> map2 = aVar.e;
        Map<String, String> map3 = aVar.f;
        String str3 = aVar.g;
        if (zSupport) {
            return (a) iSurgeon.surgeon$dispatch("1606895022", new Object[]{aVar, str, smartNavDisplayType, str2, map, map2, map3, str3, Boolean.valueOf(z)});
        }
        i.f(smartNavDisplayType, "displayType");
        i.f(map, "actionPayload");
        i.f(map2, "termUrlParams");
        i.f(map3, "utLogMap");
        return new a(str, smartNavDisplayType, str2, map, map2, map3, str3, z);
    }

    @NotNull
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-379205204") ? (Map) iSurgeon.surgeon$dispatch("-379205204", new Object[]{this}) : this.d;
    }

    @NotNull
    public final SmartNavDisplayType c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1061481263") ? (SmartNavDisplayType) iSurgeon.surgeon$dispatch("1061481263", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1140631705") ? (String) iSurgeon.surgeon$dispatch("1140631705", new Object[]{this}) : this.c;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "979363076") ? ((Boolean) iSurgeon.surgeon$dispatch("979363076", new Object[]{this})).booleanValue() : this.h;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-284592134")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-284592134", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.a, aVar.a) && this.b == aVar.b && i.a(this.c, aVar.c) && i.a(this.d, aVar.d) && i.a(this.e, aVar.e) && i.a(this.f, aVar.f) && i.a(this.g, aVar.g) && this.h == aVar.h;
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "532979687") ? (String) iSurgeon.surgeon$dispatch("532979687", new Object[]{this}) : this.g;
    }

    @NotNull
    public final Map<String, String> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-54323333") ? (Map) iSurgeon.surgeon$dispatch("-54323333", new Object[]{this}) : this.e;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1615098418") ? (String) iSurgeon.surgeon$dispatch("1615098418", new Object[]{this}) : this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1986568113")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1986568113", new Object[]{this})).intValue();
        }
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        int iB = j.b(j.b(j.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f);
        String str2 = this.g;
        int iHashCode2 = (iB + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z = this.h;
        return iHashCode2 + (z ? 1 : z);
    }

    @NotNull
    public final Map<String, String> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1807445415") ? (Map) iSurgeon.surgeon$dispatch("-1807445415", new Object[]{this}) : this.f;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "879254643")) {
            return (String) iSurgeon.surgeon$dispatch("879254643", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SmartNavItem(text=");
        sb.append(this.a);
        sb.append(", displayType=");
        sb.append(this.b);
        sb.append(", imageUrl=");
        sb.append(this.c);
        sb.append(", actionPayload=");
        sb.append(this.d);
        sb.append(", termUrlParams=");
        sb.append(this.e);
        sb.append(", utLogMap=");
        sb.append(this.f);
        sb.append(", selectedValue=");
        sb.append(this.g);
        sb.append(", selected=");
        return c.c(sb, this.h, ')');
    }
}
