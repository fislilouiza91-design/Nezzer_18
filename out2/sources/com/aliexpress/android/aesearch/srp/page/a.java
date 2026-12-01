package com.aliexpress.android.aesearch.srp.page;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final Object a = i0.i(new Pair[]{new Pair("searchProperties", "p"), new Pair("cateId", "cid"), new Pair("keywords", "q"), new Pair("companyId", "cpid"), new Pair("storeNo", "stid"), new Pair("sellerAdminSeq", "amId"), new Pair("q", "q"), new Pair("query", "q"), new Pair("cid", "cid"), new Pair("maxp", "maxp"), new Pair("minp", "minp"), new Pair("os", "os"), new Pair("ms", "ms"), new Pair("bs", "bs"), new Pair("sc", "sc"), new Pair("rtl", "rtl"), new Pair("shpt_co", "shpt_co"), new Pair("shpt_pr", "shpt_pr"), new Pair("shpt_ci", "shpt_ci"), new Pair("shpf_co", "shpf_co"), new Pair("shpf_pr", "shpf_pr"), new Pair("shpf_ci", "shpf_ci"), new Pair("dat", "dat"), new Pair("egt", "egt"), new Pair("st", "st"), new Pair("p", "p"), new Pair("pop", "pop"), new Pair("s1", "s1"), new Pair("f", "f"), new Pair("af_only", "af_only"), new Pair("groupId", "groupIds"), new Pair("ig_spu", "ig_spu"), new Pair("_lang", "_lang"), new Pair("spuId", "spu")});

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.srp.page.a$a, reason: collision with other inner class name */
    public static final class C0050a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Map<String, String> a;

        @Nullable
        public final String b;

        @NotNull
        public final String c;

        @NotNull
        public final String d;

        public C0050a(@Nullable String str, @NotNull String str2, @NotNull String str3, @NotNull Map map) {
            kotlin.jvm.internal.i.f(str2, "rawQuery");
            this.a = map;
            this.b = str;
            this.c = str2;
            this.d = str3;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-795918904") ? (String) iSurgeon.surgeon$dispatch("-795918904", new Object[]{this}) : this.d;
        }

        @NotNull
        public final Map<String, String> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "359669298") ? (Map) iSurgeon.surgeon$dispatch("359669298", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-350054915") ? (String) iSurgeon.surgeon$dispatch("-350054915", new Object[]{this}) : this.c;
        }

        @Nullable
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1431273984") ? (String) iSurgeon.surgeon$dispatch("1431273984", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "493758450")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("493758450", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0050a)) {
                return false;
            }
            C0050a c0050a = (C0050a) obj;
            return kotlin.jvm.internal.i.a(this.a, c0050a.a) && kotlin.jvm.internal.i.a(this.b, c0050a.b) && kotlin.jvm.internal.i.a(this.c, c0050a.c) && kotlin.jvm.internal.i.a(this.d, c0050a.d);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1163673513")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1163673513", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            String str = this.b;
            return this.d.hashCode() + d1.a((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.c);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-761681029")) {
                return (String) iSurgeon.surgeon$dispatch("-761681029", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("PageArgs(params=");
            sb.append(this.a);
            sb.append(", savedRawQuery=");
            sb.append(this.b);
            sb.append(", rawQuery=");
            sb.append(this.c);
            sb.append(", dispQ=");
            return z0.b(sb, this.d, ')');
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final C0050a a;

        @NotNull
        public final z10.i b;

        public b(@NotNull C0050a c0050a, @NotNull z10.i iVar) {
            kotlin.jvm.internal.i.f(iVar, "dynamicParams");
            this.a = c0050a;
            this.b = iVar;
        }

        @NotNull
        public final z10.i a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "850854368") ? (z10.i) iSurgeon.surgeon$dispatch("850854368", new Object[]{this}) : this.b;
        }

        @NotNull
        public final C0050a b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1926713419") ? (C0050a) iSurgeon.surgeon$dispatch("1926713419", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "174877948")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("174877948", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2146838349") ? ((Integer) iSurgeon.surgeon$dispatch("-2146838349", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2057041999")) {
                return (String) iSurgeon.surgeon$dispatch("-2057041999", new Object[]{this});
            }
            return "ParseResult(pageArgs=" + this.a + ", dynamicParams=" + this.b + ')';
        }
    }

    public final String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-122220243")) {
            return (String) iSurgeon.surgeon$dispatch("-122220243", new Object[]{this, str});
        }
        return (str == null || str.length() == 0) ? str : w.X(ky.c.a(str)).toString();
    }

    public final String b(String str, Map map) {
        String strE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-901700176")) {
            return (String) iSurgeon.surgeon$dispatch("-901700176", new Object[]{this, map, str});
        }
        String str2 = (String) map.get("keywords");
        if (str2 == null && (str2 = (String) map.get("q")) == null && (str2 = (String) map.get("query")) == null && (str2 = (String) map.get("SearchText")) == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "371537273")) {
                strE = (String) iSurgeon2.surgeon$dispatch("371537273", new Object[]{this, str});
            } else {
                if (str != null && str.length() != 0 && w.u(str, "/wholesale", false)) {
                    try {
                        strE = w.u(str, "w/wholesale-", false) ? e(str) : f(str);
                    } catch (Exception unused) {
                        str2 = null;
                    }
                }
                str2 = null;
            }
            str2 = strE;
        }
        String strA = a(str2);
        return strA == null ? InitSecurityBridge.BLANK_STRING : strA;
    }

    public final String c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1547676697")) {
            return (String) iSurgeon.surgeon$dispatch("-1547676697", new Object[]{this, str});
        }
        if (w.v(str, '+')) {
            str = t.q(str, '+', ' ');
        } else if (w.v(str, '-')) {
            str = t.q(str, '-', ' ');
        }
        if (str.length() == 0) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Map] */
    @NotNull
    public final b d(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull Map map) {
        z10.i iVar;
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        CharSequence charSequence4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "896948265")) {
            return (b) iSurgeon.surgeon$dispatch("896948265", new Object[]{this, map, str, str2, str3});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "185883331")) {
            iVar = (z10.i) iSurgeon2.surgeon$dispatch("185883331", new Object[]{this, map, str2, str3});
        } else {
            z10.i iVar2 = new z10.i();
            for (Map.Entry entry : map.entrySet()) {
                String str4 = (String) entry.getKey();
                String str5 = (String) entry.getValue();
                if (str5 != null) {
                    iVar2.h(str4, str5);
                }
            }
            for (Map.Entry entry2 : map.entrySet()) {
                String str6 = (String) entry2.getKey();
                String str7 = (String) entry2.getValue();
                String str8 = (String) a.get(str6);
                if (str8 != null && str7 != null && str7.length() != 0) {
                    iVar2.h(str8, str7);
                }
            }
            iVar2.h("s1", "MAIN");
            iVar2.h("refine_conf", "0");
            if (str2 != null) {
                iVar2.h("TmUrl", str2);
            }
            iVar2.h("q", b(str3, map));
            iVar = iVar2;
        }
        String strB = str == null ? b(str3, map) : str;
        Map mapN = (strB.length() <= 0 || !(((charSequence = (CharSequence) map.get("keywords")) == null || charSequence.length() == 0) && (((charSequence2 = (CharSequence) map.get("q")) == null || charSequence2.length() == 0) && (((charSequence3 = (CharSequence) map.get("query")) == null || charSequence3.length() == 0) && ((charSequence4 = (CharSequence) map.get("SearchText")) == null || charSequence4.length() == 0))))) ? map : i0.n(map, new Pair("q", strB));
        String strA = a((String) map.get("disp_q"));
        if (strA == null) {
            strA = InitSecurityBridge.BLANK_STRING;
        }
        return new b(new C0050a(str, strB, strA, mapN), iVar);
    }

    public final String e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-894060637")) {
            return (String) iSurgeon.surgeon$dispatch("-894060637", new Object[]{this, str});
        }
        int iC = w.C(str, "-", 0, false, 6) + 1;
        int iC2 = w.C(str, ".html", 0, false, 6);
        if (iC <= 0 || iC >= iC2 || iC2 >= str.length()) {
            return null;
        }
        String strSubstring = str.substring(iC, iC2);
        kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        if (w.v(strSubstring, '/')) {
            List listN = w.N(strSubstring, new char[]{'/'});
            if (listN.size() == 2) {
                strSubstring = (String) listN.get(0);
            }
        }
        if (strSubstring.length() == 0) {
            return null;
        }
        return c(strSubstring);
    }

    public final String f(String str) {
        List listF0;
        List listF1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1455926460")) {
            return (String) iSurgeon.surgeon$dispatch("1455926460", new Object[]{this, str});
        }
        int iC = w.C(str, "/wholesale", 0, false, 6);
        if (iC <= 0) {
            return null;
        }
        String strSubstring = str.substring(iC);
        kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        List listM = w.M(strSubstring, new String[]{"/"}, 0, 6);
        if (!listM.isEmpty()) {
            ListIterator listIterator = listM.listIterator(listM.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listF0 = EmptyList.INSTANCE;
                    break;
                }
                if (((String) listIterator.previous()).length() != 0) {
                    listF0 = y.f0(listM, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listF0 = EmptyList.INSTANCE;
            break;
        }
        if (listF0.size() < 3) {
            return null;
        }
        List listM2 = w.M((CharSequence) listF0.get(2), new String[]{"."}, 0, 6);
        if (!listM2.isEmpty()) {
            ListIterator listIterator2 = listM2.listIterator(listM2.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    listF1 = EmptyList.INSTANCE;
                    break;
                }
                if (((String) listIterator2.previous()).length() != 0) {
                    listF1 = y.f0(listM2, listIterator2.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listF1 = EmptyList.INSTANCE;
            break;
        }
        String str2 = (String) y.I(listF1);
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        if (str2.length() == 0) {
            return null;
        }
        return c(str2);
    }
}
