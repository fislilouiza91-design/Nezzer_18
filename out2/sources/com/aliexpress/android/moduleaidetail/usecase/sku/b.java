package com.aliexpress.android.moduleaidetail.usecase.sku;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.types.sku.AdjustTriggerType;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final y50.e b;

    @NotNull
    public final AdjustTriggerType c;

    @Nullable
    public final String d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;

    @Nullable
    public final String g;

    @Nullable
    public final String h;

    @Nullable
    public final Map<String, Object> i;

    @Nullable
    public final String j;
    public final int k;

    @Nullable
    public final String l;

    @Nullable
    public final String m;
    public final boolean n;

    public b(@NotNull String str, @NotNull y50.e eVar, @NotNull AdjustTriggerType adjustTriggerType, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Map<String, ? extends Object> map, @Nullable String str7, int i, @Nullable String str8, @Nullable String str9, boolean z) {
        i.f(str, "productId");
        i.f(adjustTriggerType, "triggerType");
        this.a = str;
        this.b = eVar;
        this.c = adjustTriggerType;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = map;
        this.j = str7;
        this.k = i;
        this.l = str8;
        this.m = str9;
        this.n = z;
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
    public static b a(b bVar, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "-398082190");
        String str = bVar.a;
        y50.e eVar = bVar.b;
        AdjustTriggerType adjustTriggerType = bVar.c;
        String str2 = bVar.d;
        String str3 = bVar.e;
        String str4 = bVar.f;
        String str5 = bVar.g;
        String str6 = bVar.h;
        String str7 = bVar.j;
        int i = bVar.k;
        String str8 = bVar.l;
        String str9 = bVar.m;
        boolean z = bVar.n;
        if (zSupport) {
            return (b) iSurgeon.surgeon$dispatch("-398082190", new Object[]{bVar, str, eVar, adjustTriggerType, str2, str3, str4, str5, str6, map, str7, Integer.valueOf(i), str8, str9, Boolean.valueOf(z)});
        }
        i.f(str, "productId");
        i.f(eVar, "detailParams");
        i.f(adjustTriggerType, "triggerType");
        return new b(str, eVar, adjustTriggerType, str2, str3, str4, str5, str6, map, str7, i, str8, str9, z);
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-562147903") ? (String) iSurgeon.surgeon$dispatch("-562147903", new Object[]{this}) : this.f;
    }

    @NotNull
    public final y50.e c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1321471207") ? (y50.e) iSurgeon.surgeon$dispatch("1321471207", new Object[]{this}) : this.b;
    }

    @Nullable
    public final Map<String, Object> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "487486891") ? (Map) iSurgeon.surgeon$dispatch("487486891", new Object[]{this}) : this.i;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-922097307") ? (String) iSurgeon.surgeon$dispatch("-922097307", new Object[]{this}) : this.d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1273222984")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1273222984", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return i.a(this.a, bVar.a) && i.a(this.b, bVar.b) && this.c == bVar.c && i.a(this.d, bVar.d) && i.a(this.e, bVar.e) && i.a(this.f, bVar.f) && i.a(this.g, bVar.g) && i.a(this.h, bVar.h) && i.a(this.i, bVar.i) && i.a(this.j, bVar.j) && this.k == bVar.k && i.a(this.l, bVar.l) && i.a(this.m, bVar.m) && this.n == bVar.n;
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1183969030") ? (String) iSurgeon.surgeon$dispatch("-1183969030", new Object[]{this}) : this.m;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-11280083") ? (String) iSurgeon.surgeon$dispatch("-11280083", new Object[]{this}) : this.a;
    }

    public final int h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-452999435") ? ((Integer) iSurgeon.surgeon$dispatch("-452999435", new Object[]{this})).intValue() : this.k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v28, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-967353601")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-967353601", new Object[]{this})).intValue();
        }
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Map<String, Object> map = this.i;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode8 = (((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.k) * 31;
        String str7 = this.l;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.m;
        int iHashCode10 = (iHashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31;
        boolean z = this.n;
        return iHashCode10 + (z ? 1 : z);
    }

    @Nullable
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1098619236") ? (String) iSurgeon.surgeon$dispatch("1098619236", new Object[]{this}) : this.j;
    }

    @Nullable
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2029560489") ? (String) iSurgeon.surgeon$dispatch("2029560489", new Object[]{this}) : this.e;
    }

    @Nullable
    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1962739096") ? (String) iSurgeon.surgeon$dispatch("1962739096", new Object[]{this}) : this.l;
    }

    @Nullable
    public final String l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1920319711") ? (String) iSurgeon.surgeon$dispatch("-1920319711", new Object[]{this}) : this.h;
    }

    @NotNull
    public final AdjustTriggerType m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-686002372") ? (AdjustTriggerType) iSurgeon.surgeon$dispatch("-686002372", new Object[]{this}) : this.c;
    }

    @Nullable
    public final String n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1245635432") ? (String) iSurgeon.surgeon$dispatch("1245635432", new Object[]{this}) : this.g;
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-597262289") ? ((Boolean) iSurgeon.surgeon$dispatch("-597262289", new Object[]{this})).booleanValue() : this.n;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1926883045")) {
            return (String) iSurgeon.surgeon$dispatch("1926883045", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AdjustContext(productId=");
        sb.append(this.a);
        sb.append(", detailParams=");
        sb.append(this.b);
        sb.append(", triggerType=");
        sb.append(this.c);
        sb.append(", localSelectedSkuId=");
        sb.append(this.d);
        sb.append(", selectedSkuIds=");
        sb.append(this.e);
        sb.append(", currentVehicleId=");
        sb.append(this.f);
        sb.append(", vehicleTreeKey=");
        sb.append(this.g);
        sb.append(", tdIdentity=");
        sb.append(this.h);
        sb.append(", extraPdpExtFParams=");
        sb.append(this.i);
        sb.append(", selectedDeliveryOptionCode=");
        sb.append(this.j);
        sb.append(", quantity=");
        sb.append(this.k);
        sb.append(", sizeCountry=");
        sb.append(this.l);
        sb.append(", pdp2pdpParam=");
        sb.append(this.m);
        sb.append(", isAnotherTab=");
        return androidx.recyclerview.widget.c.c(sb, this.n, ')');
    }
}
