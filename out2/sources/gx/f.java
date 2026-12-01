package gx;

import android.taobao.windvane.extra.uc.m;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final Map<String, String> d;

    public f() {
        this(15, null);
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
    public static f a(f fVar, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "2058034921");
        String str = fVar.a;
        String str2 = fVar.b;
        String str3 = fVar.c;
        if (zSupport) {
            return (f) iSurgeon.surgeon$dispatch("2058034921", new Object[]{fVar, str, str2, str3, map});
        }
        kotlin.jvm.internal.i.f(str, "alias");
        kotlin.jvm.internal.i.f(str2, "version");
        kotlin.jvm.internal.i.f(str3, "appId");
        return new f(str, str2, str3, map);
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-484886585") ? (String) iSurgeon.surgeon$dispatch("-484886585", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2131049837") ? (String) iSurgeon.surgeon$dispatch("-2131049837", new Object[]{this}) : this.c;
    }

    @NotNull
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1799990576") ? (Map) iSurgeon.surgeon$dispatch("-1799990576", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "359722831") ? (String) iSurgeon.surgeon$dispatch("359722831", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2031188204")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2031188204", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.i.a(this.a, fVar.a) && kotlin.jvm.internal.i.a(this.b, fVar.b) && kotlin.jvm.internal.i.a(this.c, fVar.c) && kotlin.jvm.internal.i.a(this.d, fVar.d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1148396235") ? ((Integer) iSurgeon.surgeon$dispatch("1148396235", new Object[]{this})).intValue() : this.d.hashCode() + d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1725615975")) {
            return (String) iSurgeon.surgeon$dispatch("-1725615975", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryRequest(alias=");
        sb.append(this.a);
        sb.append(", version=");
        sb.append(this.b);
        sb.append(", appId=");
        sb.append(this.c);
        sb.append(", params=");
        return m.b(sb, this.d, ')');
    }

    public f(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Map<String, String> map) {
        kotlin.jvm.internal.i.f(str3, "appId");
        kotlin.jvm.internal.i.f(map, "params");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = map;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ f(int i, Map map) {
        String str;
        if ((i & 4) != 0) {
            str = "35917";
        } else {
            str = "668";
        }
        this("mtop.relationrecommend.aliexpressrecommend.recommend", "1.0", str, (i & 8) != 0 ? i0.e() : map);
    }
}
