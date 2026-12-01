package hx;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;

    @Nullable
    public final JSONArray g;

    @Nullable
    public final JSONObject h;

    @NotNull
    public final String i;
    public final int j;
    public final int k;

    @NotNull
    public final String l;

    @NotNull
    public final String m;

    @NotNull
    public final String n;

    @Nullable
    public final JSONObject o;

    @Nullable
    public final JSONObject p;

    public d() {
        this(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, null, null, InitSecurityBridge.BLANK_STRING, 0, 0, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, null, null);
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
    public static d a(d dVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "-1932005420");
        String str2 = dVar.a;
        String str3 = dVar.b;
        String str4 = dVar.c;
        String str5 = dVar.d;
        String str6 = dVar.f;
        JSONArray jSONArray = dVar.g;
        JSONObject jSONObject = dVar.h;
        String str7 = dVar.i;
        int i = dVar.j;
        int i2 = dVar.k;
        String str8 = dVar.l;
        String str9 = dVar.m;
        String str10 = dVar.n;
        JSONObject jSONObject2 = dVar.o;
        JSONObject jSONObject3 = dVar.p;
        if (zSupport) {
            return (d) iSurgeon.surgeon$dispatch("-1932005420", new Object[]{dVar, str2, str3, str4, str5, str, str6, jSONArray, jSONObject, str7, Integer.valueOf(i), Integer.valueOf(i2), str8, str9, str10, jSONObject2, jSONObject3});
        }
        kotlin.jvm.internal.i.f(str2, "id");
        kotlin.jvm.internal.i.f(str3, "title");
        kotlin.jvm.internal.i.f(str4, "titleType");
        kotlin.jvm.internal.i.f(str5, "filterLabel");
        kotlin.jvm.internal.i.f(str6, "priority");
        kotlin.jvm.internal.i.f(str7, "iconUrl");
        kotlin.jvm.internal.i.f(str8, "selectedImageUrl");
        kotlin.jvm.internal.i.f(str9, "existSelectedValue");
        kotlin.jvm.internal.i.f(str10, "selectedTitle");
        return new d(str2, str3, str4, str5, str, str6, jSONArray, jSONObject, str7, i, i2, str8, str9, str10, jSONObject2, jSONObject3);
    }

    public final JSONObject b() {
        Object next;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1359318948")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1359318948", new Object[]{this});
        }
        JSONArray jSONArray = this.g;
        if (jSONArray == null) {
            next = null;
            break;
        }
        Iterator it = jSONArray.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            jSONObject = next instanceof JSONObject ? (JSONObject) next : null;
        } while (!kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("selected") : null, "true"));
        if (next instanceof JSONObject) {
            return (JSONObject) next;
        }
        return null;
    }

    @Nullable
    public final JSONObject c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "639247990") ? (JSONObject) iSurgeon.surgeon$dispatch("639247990", new Object[]{this}) : this.o;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-804754628") ? (String) iSurgeon.surgeon$dispatch("-804754628", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1729285994") ? (String) iSurgeon.surgeon$dispatch("-1729285994", new Object[]{this}) : this.i;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1536618699")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1536618699", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.i.a(this.a, dVar.a) && kotlin.jvm.internal.i.a(this.b, dVar.b) && kotlin.jvm.internal.i.a(this.c, dVar.c) && kotlin.jvm.internal.i.a(this.d, dVar.d) && kotlin.jvm.internal.i.a(this.e, dVar.e) && kotlin.jvm.internal.i.a(this.f, dVar.f) && kotlin.jvm.internal.i.a(this.g, dVar.g) && kotlin.jvm.internal.i.a(this.h, dVar.h) && kotlin.jvm.internal.i.a(this.i, dVar.i) && this.j == dVar.j && this.k == dVar.k && kotlin.jvm.internal.i.a(this.l, dVar.l) && kotlin.jvm.internal.i.a(this.m, dVar.m) && kotlin.jvm.internal.i.a(this.n, dVar.n) && kotlin.jvm.internal.i.a(this.o, dVar.o) && kotlin.jvm.internal.i.a(this.p, dVar.p);
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-901900623") ? (String) iSurgeon.surgeon$dispatch("-901900623", new Object[]{this}) : this.a;
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "855375889") ? ((Integer) iSurgeon.surgeon$dispatch("855375889", new Object[]{this})).intValue() : this.k;
    }

    public final int h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-753316174") ? ((Integer) iSurgeon.surgeon$dispatch("-753316174", new Object[]{this})).intValue() : this.j;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "301718146")) {
            return ((Integer) iSurgeon.surgeon$dispatch("301718146", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(d1.a(d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
        JSONArray jSONArray = this.g;
        int iHashCode = (iA + (jSONArray == null ? 0 : jSONArray.hashCode())) * 31;
        JSONObject jSONObject = this.h;
        int iA2 = d1.a(d1.a(d1.a((((d1.a((iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31, 31, this.i) + this.j) * 31) + this.k) * 31, 31, this.l), 31, this.m), 31, this.n);
        JSONObject jSONObject2 = this.o;
        int iHashCode2 = (iA2 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        JSONObject jSONObject3 = this.p;
        return iHashCode2 + (jSONObject3 != null ? jSONObject3.hashCode() : 0);
    }

    @Nullable
    public final JSONObject i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-3547344") ? (JSONObject) iSurgeon.surgeon$dispatch("-3547344", new Object[]{this}) : this.p;
    }

    @NotNull
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1373211099") ? (String) iSurgeon.surgeon$dispatch("-1373211099", new Object[]{this}) : this.l;
    }

    @Nullable
    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-252576527")) {
            return (String) iSurgeon.surgeon$dispatch("-252576527", new Object[]{this});
        }
        JSONObject jSONObjectB = b();
        if (jSONObjectB != null) {
            return jSONObjectB.getString("title");
        }
        return null;
    }

    @NotNull
    public final String l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-849831523") ? (String) iSurgeon.surgeon$dispatch("-849831523", new Object[]{this}) : this.n;
    }

    @NotNull
    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-963494664") ? (String) iSurgeon.surgeon$dispatch("-963494664", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1571966766") ? (String) iSurgeon.surgeon$dispatch("-1571966766", new Object[]{this}) : this.c;
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "797238159")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("797238159", new Object[]{this})).booleanValue();
        }
        JSONArray jSONArray = this.g;
        return !(jSONArray == null || jSONArray.isEmpty());
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1078488652")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1078488652", new Object[]{this})).booleanValue();
        }
        return kotlin.jvm.internal.i.a(this.c, "image_text") && this.i.length() > 0 && this.j > 0 && this.k > 0;
    }

    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "441429833")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("441429833", new Object[]{this})).booleanValue();
        }
        return kotlin.jvm.internal.i.a(this.e, "true") || kotlin.jvm.internal.i.a(this.m, "true") || b() != null;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1502215618")) {
            return (String) iSurgeon.surgeon$dispatch("1502215618", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryFilterItem(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", titleType=");
        sb.append(this.c);
        sb.append(", filterLabel=");
        sb.append(this.d);
        sb.append(", selected=");
        sb.append(this.e);
        sb.append(", priority=");
        sb.append(this.f);
        sb.append(", subFilters=");
        sb.append(this.g);
        sb.append(", trace=");
        sb.append(this.h);
        sb.append(", iconUrl=");
        sb.append(this.i);
        sb.append(", imageWidth=");
        sb.append(this.j);
        sb.append(", imageHeight=");
        sb.append(this.k);
        sb.append(", selectedImageUrl=");
        sb.append(this.l);
        sb.append(", existSelectedValue=");
        sb.append(this.m);
        sb.append(", selectedTitle=");
        sb.append(this.n);
        sb.append(", appUrlParams=");
        sb.append(this.o);
        sb.append(", rawJson=");
        return android.taobao.windvane.webview.c.b(sb, this.p, ')');
    }

    public d(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @Nullable JSONArray jSONArray, @Nullable JSONObject jSONObject, @NotNull String str7, int i, int i2, @NotNull String str8, @NotNull String str9, @NotNull String str10, @Nullable JSONObject jSONObject2, @Nullable JSONObject jSONObject3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = jSONArray;
        this.h = jSONObject;
        this.i = str7;
        this.j = i;
        this.k = i2;
        this.l = str8;
        this.m = str9;
        this.n = str10;
        this.o = jSONObject2;
        this.p = jSONObject3;
    }
}
