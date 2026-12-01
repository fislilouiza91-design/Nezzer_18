package hx;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Result;
import kotlin.collections.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final JSONArray b;

    @Nullable
    public final JSONObject c;
    public final boolean d;

    @Nullable
    public final JSONObject e;

    @Nullable
    public final JSONObject f;
    public final boolean g;

    @Nullable
    public final JSONObject h;

    @Nullable
    public JSONObject i;
    public boolean j;

    @NotNull
    public String k;
    public boolean l;
    public boolean m;

    public b() {
        this(null, null, null, false, null, null, false, null, 8191);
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
    public static b a(b bVar, String str, JSONArray jSONArray) {
        JSONObject jSONObject = bVar.i;
        String str2 = bVar.k;
        boolean z = bVar.l;
        boolean z2 = bVar.m;
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "-1947872152");
        JSONObject jSONObject2 = bVar.c;
        boolean z3 = bVar.d;
        JSONObject jSONObject3 = bVar.e;
        JSONObject jSONObject4 = bVar.f;
        boolean z4 = bVar.g;
        JSONObject jSONObject5 = bVar.h;
        if (zSupport) {
            return (b) iSurgeon.surgeon$dispatch("-1947872152", new Object[]{bVar, str, jSONArray, jSONObject2, Boolean.valueOf(z3), jSONObject3, jSONObject4, Boolean.valueOf(z4), jSONObject5, jSONObject, true, str2, Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        kotlin.jvm.internal.i.f(str, "selectedTab");
        kotlin.jvm.internal.i.f(jSONArray, "items");
        kotlin.jvm.internal.i.f(str2, "renderFrom");
        return new b(str, jSONArray, jSONObject2, z3, jSONObject3, jSONObject4, z4, jSONObject5, jSONObject, true, str2, z, z2);
    }

    @Nullable
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-217788711") ? (JSONObject) iSurgeon.surgeon$dispatch("-217788711", new Object[]{this}) : this.e;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2031967261") ? ((Boolean) iSurgeon.surgeon$dispatch("-2031967261", new Object[]{this})).booleanValue() : this.l;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-14312516") ? ((Boolean) iSurgeon.surgeon$dispatch("-14312516", new Object[]{this})).booleanValue() : this.m;
    }

    @NotNull
    public final JSONArray e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1916714463") ? (JSONArray) iSurgeon.surgeon$dispatch("1916714463", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1339809526")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1339809526", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b) && kotlin.jvm.internal.i.a(this.c, bVar.c) && this.d == bVar.d && kotlin.jvm.internal.i.a(this.e, bVar.e) && kotlin.jvm.internal.i.a(this.f, bVar.f) && this.g == bVar.g && kotlin.jvm.internal.i.a(this.h, bVar.h) && kotlin.jvm.internal.i.a(this.i, bVar.i) && this.j == bVar.j && kotlin.jvm.internal.i.a(this.k, bVar.k) && this.l == bVar.l && this.m == bVar.m;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1173734134") ? ((Boolean) iSurgeon.surgeon$dispatch("-1173734134", new Object[]{this})).booleanValue() : this.j;
    }

    @Nullable
    public final JSONObject g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "702038555") ? (JSONObject) iSurgeon.surgeon$dispatch("702038555", new Object[]{this}) : this.h;
    }

    @Nullable
    public final JSONObject h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1167284366") ? (JSONObject) iSurgeon.surgeon$dispatch("1167284366", new Object[]{this}) : this.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v16, types: [int] */
    /* JADX WARN: Type inference failed for: r2v22, types: [int] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* JADX WARN: Type inference failed for: r4v19, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-375953215")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-375953215", new Object[]{this})).intValue();
        }
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        JSONObject jSONObject = this.c;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        boolean z = this.d;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode2 + r2) * 31;
        JSONObject jSONObject2 = this.e;
        int iHashCode3 = (i + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        JSONObject jSONObject3 = this.f;
        int iHashCode4 = (iHashCode3 + (jSONObject3 == null ? 0 : jSONObject3.hashCode())) * 31;
        boolean z2 = this.g;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        int i2 = (iHashCode4 + r3) * 31;
        JSONObject jSONObject4 = this.h;
        int iHashCode5 = (i2 + (jSONObject4 == null ? 0 : jSONObject4.hashCode())) * 31;
        JSONObject jSONObject5 = this.i;
        int iHashCode6 = (iHashCode5 + (jSONObject5 != null ? jSONObject5.hashCode() : 0)) * 31;
        boolean z3 = this.j;
        ?? r0 = z3;
        if (z3) {
            r0 = 1;
        }
        int iA = d1.a((iHashCode6 + r0) * 31, 31, this.k);
        boolean z4 = this.l;
        ?? r4 = z4;
        if (z4) {
            r4 = 1;
        }
        int i3 = (iA + r4) * 31;
        boolean z5 = this.m;
        return i3 + (z5 ? 1 : z5);
    }

    @NotNull
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1580920459") ? (String) iSurgeon.surgeon$dispatch("-1580920459", new Object[]{this}) : this.k;
    }

    @NotNull
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "865413051") ? (String) iSurgeon.surgeon$dispatch("865413051", new Object[]{this}) : this.a;
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "809489031") ? ((Boolean) iSurgeon.surgeon$dispatch("809489031", new Object[]{this})).booleanValue() : this.d;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1717121154") ? ((Boolean) iSurgeon.surgeon$dispatch("1717121154", new Object[]{this})).booleanValue() : this.g;
    }

    @Nullable
    public final JSONObject m() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "245992243")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("245992243", new Object[]{this});
        }
        JSONArray jSONArray = this.b;
        if (jSONArray == null || jSONArray.isEmpty()) {
            return null;
        }
        d0 it = kotlin.ranges.h.e(0, jSONArray.size()).iterator();
        while (it.hasNext()) {
            try {
                obj = Result.constructor-impl(jSONArray.getJSONObject(it.c()));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            JSONObject jSONObject = (JSONObject) obj;
            JSONObject jSONObject2 = kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("id") : null, this.a) ? jSONObject.getJSONObject("appUrlParams") : null;
            if (jSONObject2 != null) {
                return jSONObject2;
            }
        }
        return null;
    }

    public final void n(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "629488969")) {
            iSurgeon.surgeon$dispatch("629488969", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.l = z;
        }
    }

    public final void o(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-71404656")) {
            iSurgeon.surgeon$dispatch("-71404656", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.m = z;
        }
    }

    public final void p(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1105940478")) {
            iSurgeon.surgeon$dispatch("-1105940478", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.j = z;
        }
    }

    public final void q(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1804282802")) {
            iSurgeon.surgeon$dispatch("-1804282802", new Object[]{this, jSONObject});
        } else {
            this.i = jSONObject;
        }
    }

    public final void r(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "421189897")) {
            iSurgeon.surgeon$dispatch("421189897", new Object[]{this, str});
        } else {
            this.k = str;
        }
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1767713437")) {
            return (String) iSurgeon.surgeon$dispatch("-1767713437", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryConfigData(selectedTab=");
        sb.append(this.a);
        sb.append(", items=");
        sb.append(this.b);
        sb.append(", themeTabs=");
        sb.append(this.c);
        sb.append(", themeStyle=");
        sb.append(this.d);
        sb.append(", feedAppUrlParams=");
        sb.append(this.e);
        sb.append(", utLogMap=");
        sb.append(this.f);
        sb.append(", isEmpty=");
        sb.append(this.g);
        sb.append(", originData=");
        sb.append(this.h);
        sb.append(", preLoadRecommendData=");
        sb.append(this.i);
        sb.append(", needRequest=");
        sb.append(this.j);
        sb.append(", renderFrom=");
        sb.append(this.k);
        sb.append(", hasRecommendCache=");
        sb.append(this.l);
        sb.append(", hasRequestRecommend=");
        return androidx.recyclerview.widget.c.c(sb, this.m, ')');
    }

    public b(@NotNull String str, @NotNull JSONArray jSONArray, @Nullable JSONObject jSONObject, boolean z, @Nullable JSONObject jSONObject2, @Nullable JSONObject jSONObject3, boolean z2, @Nullable JSONObject jSONObject4, @Nullable JSONObject jSONObject5, boolean z3, @NotNull String str2, boolean z4, boolean z5) {
        kotlin.jvm.internal.i.f(str, "selectedTab");
        kotlin.jvm.internal.i.f(jSONArray, "items");
        this.a = str;
        this.b = jSONArray;
        this.c = jSONObject;
        this.d = z;
        this.e = jSONObject2;
        this.f = jSONObject3;
        this.g = z2;
        this.h = jSONObject4;
        this.i = jSONObject5;
        this.j = z3;
        this.k = str2;
        this.l = z4;
        this.m = z5;
    }

    public /* synthetic */ b(String str, JSONArray jSONArray, JSONObject jSONObject, boolean z, JSONObject jSONObject2, JSONObject jSONObject3, boolean z2, JSONObject jSONObject4, int i) {
        this((i & 1) != 0 ? InitSecurityBridge.BLANK_STRING : str, (i & 2) != 0 ? new JSONArray() : jSONArray, (i & 4) != 0 ? null : jSONObject, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : jSONObject2, (i & 32) != 0 ? null : jSONObject3, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? null : jSONObject4, null, false, "3", false, false);
    }
}
