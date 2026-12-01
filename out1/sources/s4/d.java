package s4;

import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.math.BigDecimal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f15772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f15773d;

    public d(int i10, long j10, double d10, Object obj) {
        this.f15770a = i10;
        this.f15771b = j10;
        this.f15772c = d10;
        this.f15773d = obj;
    }

    public static d B(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2026351193") ? (d) iSurgeon.surgeon$dispatch("2026351193", new Object[]{jSONArray}) : new d(6, 0L, 0.0d, jSONArray);
    }

    public static d C(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-690196748")) {
            return (d) iSurgeon.surgeon$dispatch("-690196748", new Object[]{Boolean.valueOf(z10)});
        }
        return new d(4, z10 ? 1L : 0L, 0.0d, null);
    }

    public static d D(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-420599108") ? (d) iSurgeon.surgeon$dispatch("-420599108", new Object[]{eVar}) : new d(8, 0L, 0.0d, eVar);
    }

    public static d E(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1851208548") ? (d) iSurgeon.surgeon$dispatch("1851208548", new Object[]{Double.valueOf(d10)}) : new d(3, 0L, d10, null);
    }

    public static d F(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1622122424") ? (d) iSurgeon.surgeon$dispatch("1622122424", new Object[]{gVar}) : new d(9, 0L, 0.0d, gVar);
    }

    public static d G(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-130982229") ? (d) iSurgeon.surgeon$dispatch("-130982229", new Object[]{Long.valueOf(j10)}) : new d(2, j10, 0.0d, null);
    }

    public static d H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "975666811") ? (d) iSurgeon.surgeon$dispatch("975666811", new Object[0]) : new d(1, 0L, 0.0d, null);
    }

    public static d I(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1433927709") ? (d) iSurgeon.surgeon$dispatch("-1433927709", new Object[]{jSONObject}) : new d(7, 0L, 0.0d, jSONObject);
    }

    public static d J(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1725735557")) {
            return (d) iSurgeon.surgeon$dispatch("-1725735557", new Object[]{str});
        }
        if (str != null) {
            return new d(5, 0L, 0.0d, str);
        }
        throw new IllegalStateException("string can't be null");
    }

    public static d K() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "434434104") ? (d) iSurgeon.surgeon$dispatch("434434104", new Object[0]) : new d(0, 0L, 0.0d, null);
    }

    public static Object L(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "370877660")) {
            return iSurgeon.surgeon$dispatch("370877660", new Object[]{dVar});
        }
        int iP = dVar.p();
        if (iP == -1) {
            throw new IllegalArgumentException("Invalid type");
        }
        switch (iP) {
            case 2:
                return Long.valueOf(dVar.l());
            case 3:
                return Double.valueOf(dVar.j());
            case 4:
                return Boolean.valueOf(dVar.h());
            case 5:
                return dVar.o();
            case 6:
                return dVar.g();
            case 7:
                return dVar.n();
            case 8:
                return dVar.i();
            case 9:
                return dVar.k();
            case 10:
                return dVar.m();
            default:
                return null;
        }
    }

    public static d d(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "45338523")) {
            return (d) iSurgeon.surgeon$dispatch("45338523", new Object[]{obj});
        }
        if (obj == null) {
            return K();
        }
        if (obj instanceof JSONObject) {
            return I((JSONObject) obj);
        }
        if (obj instanceof JSONArray) {
            return B((JSONArray) obj);
        }
        if (obj instanceof String) {
            return J((String) obj);
        }
        if (obj instanceof Boolean) {
            return C(((Boolean) obj).booleanValue());
        }
        if (obj instanceof Integer) {
            return G(((Integer) obj).intValue());
        }
        if (obj instanceof Float) {
            return E(((Float) obj).floatValue());
        }
        if (obj instanceof Long) {
            return G(((Long) obj).longValue());
        }
        if (obj instanceof Double) {
            return E(((Double) obj).doubleValue());
        }
        if (obj instanceof BigDecimal) {
            return E(((BigDecimal) obj).doubleValue());
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "2077559065") ? (d) iSurgeon2.surgeon$dispatch("2077559065", new Object[]{obj}) : new d(10, 0L, 0.0d, obj);
    }

    public final boolean A() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1408931599")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1408931599", new Object[]{this})).booleanValue();
        }
        return this.f15770a == 5;
    }

    public final String M() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "520211051")) {
            return (String) iSurgeon.surgeon$dispatch("520211051", new Object[]{this});
        }
        int i10 = this.f15770a;
        switch (i10) {
            case 0:
                return "undefined";
            case 1:
            case 6:
            case 7:
            case 8:
                return "object";
            case 2:
            case 3:
                return "number";
            case 4:
                return "boolean";
            case 5:
                return Constants.DefType.DEF_TYPE_STRING;
            case 9:
                return "function";
            default:
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i10, "Invalid type"));
        }
    }

    public final String a(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "583739173")) {
            return (String) iSurgeon.surgeon$dispatch("583739173", new Object[]{this, obj});
        }
        if (!(obj instanceof JSONArray)) {
            if (obj instanceof JSONObject) {
                return "[object Object]";
            }
            return obj != null ? obj.toString() : CodeInputView.EMPTY_TEXT;
        }
        JSONArray jSONArray = (JSONArray) obj;
        int size = jSONArray.size();
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < size; i10++) {
            sb2.append(a(jSONArray.get(i10)));
            if (i10 < size - 1) {
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    public final double b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "443882169")) {
            return ((Double) iSurgeon.surgeon$dispatch("443882169", new Object[]{this})).doubleValue();
        }
        int i10 = this.f15770a;
        if (i10 == 0) {
            return Double.NaN;
        }
        if (i10 == 1) {
            return 0.0d;
        }
        if (i10 == 2) {
            return this.f15771b;
        }
        if (i10 == 3) {
            return this.f15772c;
        }
        throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i10, "cannot cast to number, type: "));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x004d A[RETURN] */
    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-797289981")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-797289981", new Object[]{this})).booleanValue();
        }
        switch (this.f15770a) {
            case 0:
            case 1:
                return false;
            case 2:
            case 4:
                if (this.f15771b != 0) {
                    return true;
                }
                return false;
            case 3:
                if (this.f15772c != 0.0d) {
                    return true;
                }
                return false;
            case 5:
                String str = (String) this.f15773d;
                if (str.length() == 0 || str.equalsIgnoreCase("false")) {
                    return false;
                }
                return true;
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                throw new IllegalStateException("invalid type");
        }
    }

    public final long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524934937")) {
            return ((Long) iSurgeon.surgeon$dispatch("1524934937", new Object[]{this})).longValue();
        }
        int i10 = this.f15770a;
        if (i10 == 0 || i10 == 1) {
            return 0L;
        }
        if (i10 == 2) {
            return this.f15771b;
        }
        if (i10 == 3) {
            return (long) this.f15772c;
        }
        if (i10 == 5) {
            return Long.parseLong((String) this.f15773d);
        }
        throw new IllegalStateException("can't conver to int:" + this);
    }

    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1665673691")) {
            return (String) iSurgeon.surgeon$dispatch("1665673691", new Object[]{this});
        }
        long j10 = this.f15771b;
        int i10 = this.f15770a;
        switch (i10) {
            case 0:
                return "undefined";
            case 1:
                return "null";
            case 2:
                return String.valueOf(j10);
            case 3:
                return String.valueOf(this.f15772c);
            case 4:
                return String.valueOf(j10 != 0);
            case 5:
                return (String) this.f15773d;
            case 6:
                return "[object Array]";
            case 7:
            case 8:
                return "[object Object]";
            case 9:
                return "[function]";
            case 10:
                return "[java object]";
            default:
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i10, "Invalid type convert to string"));
        }
    }

    public final JSONArray g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1376810651")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("1376810651", new Object[]{this});
        }
        if (s()) {
            return (JSONArray) this.f15773d;
        }
        throw new IllegalStateException("getArray from a type:" + this.f15770a);
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-408965464")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-408965464", new Object[]{this})).booleanValue();
        }
        if (this.f15770a == 4) {
            return this.f15771b != 0;
        }
        throw new IllegalStateException("can't getBool :" + this);
    }

    public final e i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "824377066")) {
            return (e) iSurgeon.surgeon$dispatch("824377066", new Object[]{this});
        }
        if (t()) {
            return (e) this.f15773d;
        }
        throw new IllegalStateException("getBuiltInObject from a type:" + this.f15770a);
    }

    public final double j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "212838478")) {
            return ((Double) iSurgeon.surgeon$dispatch("212838478", new Object[]{this})).doubleValue();
        }
        if (this.f15770a == 3) {
            return this.f15772c;
        }
        throw new IllegalStateException("getInt from: " + this);
    }

    public final g k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1828436532")) {
            return (g) iSurgeon.surgeon$dispatch("1828436532", new Object[]{this});
        }
        if (v()) {
            return (g) this.f15773d;
        }
        throw new IllegalStateException("getFunction from a type:" + this.f15770a);
    }

    public final long l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-644912223")) {
            return ((Long) iSurgeon.surgeon$dispatch("-644912223", new Object[]{this})).longValue();
        }
        if (this.f15770a == 2) {
            return this.f15771b;
        }
        throw new IllegalStateException("getInt from: " + this);
    }

    public final Object m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1082031973")) {
            return iSurgeon.surgeon$dispatch("1082031973", new Object[]{this});
        }
        int i10 = this.f15770a;
        if (i10 == 10) {
            return this.f15773d;
        }
        throw new IllegalStateException(androidx.appcompat.view.menu.c.a(i10, "getText illegal type: "));
    }

    public final JSONObject n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1166809329")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1166809329", new Object[]{this});
        }
        if (z()) {
            return (JSONObject) this.f15773d;
        }
        throw new IllegalStateException("getObject from a type:" + this.f15770a);
    }

    public final String o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2076157853")) {
            return (String) iSurgeon.surgeon$dispatch("-2076157853", new Object[]{this});
        }
        int i10 = this.f15770a;
        if (i10 == 5) {
            return (String) this.f15773d;
        }
        throw new IllegalStateException(androidx.appcompat.view.menu.c.a(i10, "getText illegal type: "));
    }

    public final int p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1326761913") ? ((Integer) iSurgeon.surgeon$dispatch("-1326761913", new Object[]{this})).intValue() : this.f15770a;
    }

    public final String q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "703164791")) {
            return (String) iSurgeon.surgeon$dispatch("703164791", new Object[]{this});
        }
        int i10 = this.f15770a;
        switch (i10) {
            case 0:
                return "UNDEFINED";
            case 1:
                return "NULL";
            case 2:
                return "INT";
            case 3:
                return "FLOAT";
            case 4:
                return "BOOL";
            case 5:
                return "STRING";
            case 6:
                return "ARRAY";
            case 7:
                return "OBJECT";
            case 8:
                return "BUILTIN_OBJECT";
            case 9:
                return "FUNCTION";
            default:
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i10, "Invalid type"));
        }
    }

    public final Object r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "647777639")) {
            return iSurgeon.surgeon$dispatch("647777639", new Object[]{this});
        }
        int iP = p();
        if (iP == -1) {
            throw new IllegalArgumentException("Invalid type");
        }
        switch (iP) {
            case 2:
                return Long.valueOf(l());
            case 3:
                return Double.valueOf(j());
            case 4:
                return Boolean.valueOf(h());
            case 5:
                return o();
            case 6:
                return g();
            case 7:
                return n();
            case 8:
                return i();
            case 9:
                return k();
            case 10:
                return m();
            default:
                return null;
        }
    }

    public final boolean s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "698284121")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("698284121", new Object[]{this})).booleanValue();
        }
        return this.f15770a == 6;
    }

    public final boolean t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1055414224")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1055414224", new Object[]{this})).booleanValue();
        }
        return this.f15770a == 8;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "450626310")) {
            return (String) iSurgeon.surgeon$dispatch("450626310", new Object[]{this});
        }
        long j10 = this.f15771b;
        int i10 = this.f15770a;
        Object obj = this.f15773d;
        switch (i10) {
            case 0:
            case 1:
                return CodeInputView.EMPTY_TEXT;
            case 2:
                return String.valueOf(j10);
            case 3:
                return String.valueOf(this.f15772c);
            case 4:
                return String.valueOf(j10 != 0);
            case 5:
                return String.valueOf(obj);
            case 6:
                return a(obj);
            case 7:
            case 8:
                return "[object Object]";
            case 9:
                return "function " + ((g) obj).getAHEFunctionName() + "() { [native code] }";
            case 10:
                return "[java Object]".concat(obj != null ? obj.getClass().getSimpleName() : "null");
            default:
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i10, "Invalid type"));
        }
    }

    public final boolean u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-293689994")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-293689994", new Object[]{this})).booleanValue();
        }
        return this.f15770a == 3;
    }

    public final boolean v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "685433896")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("685433896", new Object[]{this})).booleanValue();
        }
        return this.f15770a == 9;
    }

    public final boolean w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1253999939")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1253999939", new Object[]{this})).booleanValue();
        }
        return this.f15770a == 2;
    }

    public final boolean x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1470147156")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1470147156", new Object[]{this})).booleanValue();
        }
        int i10 = this.f15770a;
        return i10 == 0 || i10 == 1;
    }

    public final boolean y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1046826793")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1046826793", new Object[]{this})).booleanValue();
        }
        int i10 = this.f15770a;
        return i10 == 2 || i10 == 3 || i10 == 1 || i10 == 0;
    }

    public final boolean z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "108616993")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("108616993", new Object[]{this})).booleanValue();
        }
        return this.f15770a == 7;
    }
}
