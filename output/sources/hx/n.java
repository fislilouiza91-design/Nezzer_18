package hx;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f55440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f55441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f55442c;

    public n(@NotNull b pageData, @NotNull String selectedTab, @NotNull Map<String, String> passThroughParams) {
        kotlin.jvm.internal.i.f(pageData, "pageData");
        kotlin.jvm.internal.i.f(selectedTab, "selectedTab");
        kotlin.jvm.internal.i.f(passThroughParams, "passThroughParams");
        this.f55440a = pageData;
        this.f55441b = selectedTab;
        this.f55442c = passThroughParams;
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
    public static n a(n nVar, LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "-2075678047");
        b pageData = nVar.f55440a;
        String selectedTab = nVar.f55441b;
        if (zSupport) {
            return (n) iSurgeon.surgeon$dispatch("-2075678047", new Object[]{nVar, pageData, selectedTab, linkedHashMap});
        }
        kotlin.jvm.internal.i.f(pageData, "pageData");
        kotlin.jvm.internal.i.f(selectedTab, "selectedTab");
        return new n(pageData, selectedTab, linkedHashMap);
    }

    @NotNull
    public final b b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-259805871") ? (b) iSurgeon.surgeon$dispatch("-259805871", new Object[]{this}) : this.f55440a;
    }

    @NotNull
    public final Map<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "776921455") ? (Map) iSurgeon.surgeon$dispatch("776921455", new Object[]{this}) : this.f55442c;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-367047994") ? (String) iSurgeon.surgeon$dispatch("-367047994", new Object[]{this}) : this.f55441b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1832420447")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1832420447", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.i.a(this.f55440a, nVar.f55440a) && kotlin.jvm.internal.i.a(this.f55441b, nVar.f55441b) && kotlin.jvm.internal.i.a(this.f55442c, nVar.f55442c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1094653462") ? ((Integer) iSurgeon.surgeon$dispatch("1094653462", new Object[]{this})).intValue() : this.f55442c.hashCode() + d1.a(this.f55440a.hashCode() * 31, 31, this.f55441b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2082135214")) {
            return (String) iSurgeon.surgeon$dispatch("2082135214", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("FirstTabDataPackage(pageData=");
        sb2.append(this.f55440a);
        sb2.append(", selectedTab=");
        sb2.append(this.f55441b);
        sb2.append(", passThroughParams=");
        return android.taobao.windvane.extra.uc.m.b(sb2, this.f55442c, ')');
    }

    public /* synthetic */ n(b bVar, String str) {
        this(bVar, str, i0.e());
    }
}
