package z50;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.types.bottombar.ButtonType;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a;
    public final boolean b;
    public final boolean c;

    @Nullable
    public final String d;

    @Nullable
    public final Object e;
    public final int f;
    public final boolean g;

    @Nullable
    public final String h;

    @Nullable
    public final String i;

    @Nullable
    public final String j;

    @Nullable
    public final String k;

    @Nullable
    public final String l;

    @Nullable
    public final String m;

    @NotNull
    public final ButtonType n;

    @Nullable
    public final String o;

    @Nullable
    public final String p;

    @Nullable
    public final String q;
    public final boolean r;

    @Nullable
    public final Map<String, Object> s;

    public a() {
        this(null, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, 524287);
    }

    public static a a(a aVar, String str, String str2, String str3, String str4, String str5, boolean z, Map map, int i) {
        String str6 = (i & 1) != 0 ? aVar.a : str;
        boolean z2 = aVar.b;
        boolean z3 = aVar.c;
        String str7 = (i & 8) != 0 ? aVar.d : str2;
        Object obj = aVar.e;
        int i2 = aVar.f;
        boolean z4 = aVar.g;
        String str8 = (i & 128) != 0 ? aVar.h : str3;
        String str9 = (i & 256) != 0 ? aVar.i : str4;
        String str10 = aVar.j;
        String str11 = (i & 1024) != 0 ? aVar.k : str5;
        String str12 = aVar.l;
        String str13 = aVar.m;
        ButtonType buttonType = aVar.n;
        String str14 = aVar.o;
        String str15 = aVar.p;
        String str16 = aVar.q;
        boolean z5 = (i & 131072) != 0 ? aVar.r : z;
        Map map2 = (i & 262144) != 0 ? aVar.s : map;
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2103679765")) {
            return (a) iSurgeon.surgeon$dispatch("-2103679765", new Object[]{aVar, str6, Boolean.valueOf(z2), Boolean.valueOf(z3), str7, obj, Integer.valueOf(i2), Boolean.valueOf(z4), str8, str9, str10, str11, str12, str13, buttonType, str14, str15, str16, Boolean.valueOf(z5), map2});
        }
        i.f(buttonType, "buttonType");
        return new a(str6, z2, z3, str7, obj, i2, z4, str8, str9, str10, str11, str12, str13, buttonType, str14, str15, str16, z5, map2);
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-829736320") ? (String) iSurgeon.surgeon$dispatch("-829736320", new Object[]{this}) : this.o;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1655450258") ? (String) iSurgeon.surgeon$dispatch("1655450258", new Object[]{this}) : this.d;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2124240313") ? ((Boolean) iSurgeon.surgeon$dispatch("-2124240313", new Object[]{this})).booleanValue() : this.g;
    }

    @Nullable
    public final Object e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1642620567") ? iSurgeon.surgeon$dispatch("1642620567", new Object[]{this}) : this.e;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1146861838")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1146861838", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.a, aVar.a) && this.b == aVar.b && this.c == aVar.c && i.a(this.d, aVar.d) && i.a(this.e, aVar.e) && this.f == aVar.f && this.g == aVar.g && i.a(this.h, aVar.h) && i.a(this.i, aVar.i) && i.a(this.j, aVar.j) && i.a(this.k, aVar.k) && i.a(this.l, aVar.l) && i.a(this.m, aVar.m) && this.n == aVar.n && i.a(this.o, aVar.o) && i.a(this.p, aVar.p) && i.a(this.q, aVar.q) && this.r == aVar.r && i.a(this.s, aVar.s);
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1941428124") ? ((Integer) iSurgeon.surgeon$dispatch("-1941428124", new Object[]{this})).intValue() : this.f;
    }

    @Nullable
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "40156742") ? (String) iSurgeon.surgeon$dispatch("40156742", new Object[]{this}) : this.i;
    }

    @Nullable
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2027763679") ? (String) iSurgeon.surgeon$dispatch("2027763679", new Object[]{this}) : this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r3v13, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1620604731")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1620604731", new Object[]{this})).intValue();
        }
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z = this.b;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        int i = (iHashCode + r3) * 31;
        boolean z2 = this.c;
        ?? r4 = z2;
        if (z2) {
            r4 = 1;
        }
        int i2 = (i + r4) * 31;
        String str2 = this.d;
        int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.e;
        int iHashCode3 = (((iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31) + this.f) * 31;
        boolean z3 = this.g;
        ?? r5 = z3;
        if (z3) {
            r5 = 1;
        }
        int i3 = (iHashCode3 + r5) * 31;
        String str3 = this.h;
        int iHashCode4 = (i3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.i;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.j;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.k;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.l;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.m;
        int iHashCode9 = (this.n.hashCode() + ((iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31)) * 31;
        String str9 = this.o;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.p;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.q;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        boolean z4 = this.r;
        int i4 = (iHashCode12 + (z4 ? 1 : z4)) * 31;
        Map<String, Object> map = this.s;
        return i4 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public final ButtonType i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1163013178") ? (ButtonType) iSurgeon.surgeon$dispatch("-1163013178", new Object[]{this}) : this.n;
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-743904248") ? ((Boolean) iSurgeon.surgeon$dispatch("-743904248", new Object[]{this})).booleanValue() : this.c;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0063 A[RETURN] */
    public final boolean k() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-201441281")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-201441281", new Object[]{this, "jointPriceAndQuantity", Boolean.FALSE})).booleanValue();
        }
        Map<String, Object> map = this.s;
        if (map != null && (obj = map.get("jointPriceAndQuantity")) != null) {
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
            if (obj instanceof Number) {
                if (((Number) obj).intValue() != 0) {
                    return true;
                }
                return false;
            }
            if (obj instanceof String) {
                if (((String) obj).equalsIgnoreCase("true") || obj.equals("1")) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Nullable
    public final JSONObject l(@NotNull String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1727124778")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1727124778", new Object[]{this, str});
        }
        Map<String, Object> map = this.s;
        if (map == null || (obj = map.get(str)) == null) {
            return null;
        }
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        if (obj instanceof Map) {
            return new JSONObject((Map) obj);
        }
        return null;
    }

    @Nullable
    public final Map<String, Object> m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1979138096") ? (Map) iSurgeon.surgeon$dispatch("1979138096", new Object[]{this}) : this.s;
    }

    @Nullable
    public final String n(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-258626828")) {
            return (String) iSurgeon.surgeon$dispatch("-258626828", new Object[]{this, str});
        }
        Map<String, Object> map = this.s;
        Object obj = map != null ? map.get(str) : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    public final String o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-158647464") ? (String) iSurgeon.surgeon$dispatch("-158647464", new Object[]{this}) : this.q;
    }

    @Nullable
    public final String p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "615636339") ? (String) iSurgeon.surgeon$dispatch("615636339", new Object[]{this}) : this.p;
    }

    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1048125646") ? ((Boolean) iSurgeon.surgeon$dispatch("1048125646", new Object[]{this})).booleanValue() : this.b;
    }

    @Nullable
    public final String r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1916243512") ? (String) iSurgeon.surgeon$dispatch("-1916243512", new Object[]{this}) : this.j;
    }

    @Nullable
    public final String s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1679076734") ? (String) iSurgeon.surgeon$dispatch("1679076734", new Object[]{this}) : this.m;
    }

    @Nullable
    public final String t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1315123781") ? (String) iSurgeon.surgeon$dispatch("-1315123781", new Object[]{this}) : this.l;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1990312481")) {
            return (String) iSurgeon.surgeon$dispatch("-1990312481", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("BottomBarButtonItem(text=");
        sb.append(this.a);
        sb.append(", show=");
        sb.append(this.b);
        sb.append(", enable=");
        sb.append(this.c);
        sb.append(", backgroundColor=");
        sb.append(this.d);
        sb.append(", backgroundDrawable=");
        sb.append(this.e);
        sb.append(", backgroundRes=");
        sb.append(this.f);
        sb.append(", backgroundDisableAlpha=");
        sb.append(this.g);
        sb.append(", bgStartColor=");
        sb.append(this.h);
        sb.append(", bgEndColor=");
        sb.append(this.i);
        sb.append(", strokeColor=");
        sb.append(this.j);
        sb.append(", textColor=");
        sb.append(this.k);
        sb.append(", subtitleTextColor=");
        sb.append(this.l);
        sb.append(", subtitleText=");
        sb.append(this.m);
        sb.append(", buttonType=");
        sb.append(this.n);
        sb.append(", actionTarget=");
        sb.append(this.o);
        sb.append(", iconUrl=");
        sb.append(this.p);
        sb.append(", iconSelectedUrl=");
        sb.append(this.q);
        sb.append(", isSelected=");
        sb.append(this.r);
        sb.append(", extraMap=");
        return m.b(sb, this.s, ')');
    }

    @Nullable
    public final String u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1248414906") ? (String) iSurgeon.surgeon$dispatch("-1248414906", new Object[]{this}) : this.a;
    }

    @Nullable
    public final String v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-555801357") ? (String) iSurgeon.surgeon$dispatch("-555801357", new Object[]{this}) : this.k;
    }

    public final boolean w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-74917684") ? ((Boolean) iSurgeon.surgeon$dispatch("-74917684", new Object[]{this})).booleanValue() : this.r;
    }

    public a(@Nullable String str, boolean z, boolean z2, @Nullable String str2, @Nullable Object obj, int i, boolean z3, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @NotNull ButtonType buttonType, @Nullable String str9, @Nullable String str10, @Nullable String str11, boolean z4, @Nullable Map<String, ? extends Object> map) {
        i.f(buttonType, "buttonType");
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = str2;
        this.e = obj;
        this.f = i;
        this.g = z3;
        this.h = str3;
        this.i = str4;
        this.j = str5;
        this.k = str6;
        this.l = str7;
        this.m = str8;
        this.n = buttonType;
        this.o = str9;
        this.p = str10;
        this.q = str11;
        this.r = z4;
        this.s = map;
    }

    public /* synthetic */ a(String str, boolean z, boolean z2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, ButtonType buttonType, String str9, String str10, String str11, boolean z3, JSONObject jSONObject, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? true : z, (i & 4) != 0 ? true : z2, (i & 8) != 0 ? null : str2, null, 0, false, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? null : str5, (i & 1024) != 0 ? null : str6, (i & 2048) != 0 ? null : str7, (i & 4096) != 0 ? null : str8, (i & 8192) != 0 ? ButtonType.Unknown : buttonType, (i & 16384) != 0 ? null : str9, (32768 & i) != 0 ? null : str10, (65536 & i) != 0 ? null : str11, (131072 & i) != 0 ? false : z3, (i & 262144) != 0 ? null : jSONObject);
    }
}
