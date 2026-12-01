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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f54074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f54075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f54076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f54077d;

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
        String alias = fVar.f54074a;
        String version = fVar.f54075b;
        String appId = fVar.f54076c;
        if (zSupport) {
            return (f) iSurgeon.surgeon$dispatch("2058034921", new Object[]{fVar, alias, version, appId, map});
        }
        kotlin.jvm.internal.i.f(alias, "alias");
        kotlin.jvm.internal.i.f(version, "version");
        kotlin.jvm.internal.i.f(appId, "appId");
        return new f(alias, version, appId, map);
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-484886585") ? (String) iSurgeon.surgeon$dispatch("-484886585", new Object[]{this}) : this.f54074a;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2131049837") ? (String) iSurgeon.surgeon$dispatch("-2131049837", new Object[]{this}) : this.f54076c;
    }

    @NotNull
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1799990576") ? (Map) iSurgeon.surgeon$dispatch("-1799990576", new Object[]{this}) : this.f54077d;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "359722831") ? (String) iSurgeon.surgeon$dispatch("359722831", new Object[]{this}) : this.f54075b;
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
        return kotlin.jvm.internal.i.a(this.f54074a, fVar.f54074a) && kotlin.jvm.internal.i.a(this.f54075b, fVar.f54075b) && kotlin.jvm.internal.i.a(this.f54076c, fVar.f54076c) && kotlin.jvm.internal.i.a(this.f54077d, fVar.f54077d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1148396235") ? ((Integer) iSurgeon.surgeon$dispatch("1148396235", new Object[]{this})).intValue() : this.f54077d.hashCode() + d1.a(d1.a(this.f54074a.hashCode() * 31, 31, this.f54075b), 31, this.f54076c);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1725615975")) {
            return (String) iSurgeon.surgeon$dispatch("-1725615975", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CategoryRequest(alias=");
        sb2.append(this.f54074a);
        sb2.append(", version=");
        sb2.append(this.f54075b);
        sb2.append(", appId=");
        sb2.append(this.f54076c);
        sb2.append(", params=");
        return m.b(sb2, this.f54077d, ')');
    }

    public f(@NotNull String str, @NotNull String str2, @NotNull String appId, @NotNull Map<String, String> params) {
        kotlin.jvm.internal.i.f(appId, "appId");
        kotlin.jvm.internal.i.f(params, "params");
        this.f54074a = str;
        this.f54075b = str2;
        this.f54076c = appId;
        this.f54077d = params;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ f(int i12, Map map) {
        String str;
        if ((i12 & 4) != 0) {
            str = "35917";
        } else {
            str = "668";
        }
        this("mtop.relationrecommend.aliexpressrecommend.recommend", "1.0", str, (i12 & 8) != 0 ? i0.e() : map);
    }
}
