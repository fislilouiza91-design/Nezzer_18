package com.mohamedrejeb.ksoup.html.parser;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.mohamedrejeb.ksoup.html.tokenizer.KsoupTokenizer;
import com.taobao.accs.common.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.o;
import kotlin.collections.o0;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import kotlin.text.j;
import nq1.c;
import nq1.d;
import nq1.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class KsoupHtmlParser {

    @Deprecated
    @NotNull
    public static final Object o;

    @Deprecated
    @NotNull
    public static final Set<String> p;

    @Deprecated
    @NotNull
    public static final Set<String> q;

    @Deprecated
    @NotNull
    public static final Set<String> r;

    @Deprecated
    @NotNull
    public static final Regex s;

    @NotNull
    public final d a;

    @NotNull
    public final e b;
    public int c;
    public int d;

    @NotNull
    public String e;

    @NotNull
    public String f;

    @NotNull
    public String g;

    @Nullable
    public LinkedHashMap h;

    @NotNull
    public final ArrayList i;

    @NotNull
    public final ArrayList j;

    @NotNull
    public final ArrayList k;
    public int l;
    public boolean m;

    @NotNull
    public final KsoupTokenizer n;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mohamedrejeb/ksoup/html/parser/KsoupHtmlParser$QuoteType;", "", "(Ljava/lang/String;I)V", "NoValue", "Unquoted", "Single", "Double", "htmlspannable_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum QuoteType {
        NoValue,
        Unquoted,
        Single,
        Double
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[QuoteType.values().length];
            iArr[QuoteType.Double.ordinal()] = 1;
            iArr[QuoteType.Single.ordinal()] = 2;
            a = iArr;
        }
    }

    static {
        Set setA = o.A(new String[]{ProtocolConst.KEY_INPUT, "option", "optgroup", "select", "button", "datalist", "textarea"});
        Set setE = o0.e("p");
        Set setA2 = o.A(new String[]{"thead", "tbody"});
        Set setA3 = o.A(new String[]{"dt", "dd"});
        Set setA4 = o.A(new String[]{"rt", "rp"});
        o = i0.i(new Pair[]{new Pair("tr", o.A(new String[]{"tr", "th", "td"})), new Pair("th", o0.e("th")), new Pair("td", o.A(new String[]{"thead", "th", "td"})), new Pair("body", o.A(new String[]{"head", "link", "script"})), new Pair("li", o0.e("li")), new Pair("p", setE), new Pair("h1", setE), new Pair("h2", setE), new Pair("h3", setE), new Pair("h4", setE), new Pair("h5", setE), new Pair("h6", setE), new Pair("select", setA), new Pair(ProtocolConst.KEY_INPUT, setA), new Pair("output", setA), new Pair("button", setA), new Pair("datalist", setA), new Pair("textarea", setA), new Pair("option", o0.e("option")), new Pair("optgroup", o.A(new String[]{"optgroup", "option"})), new Pair("dd", setA3), new Pair("dt", setA3), new Pair("address", setE), new Pair("article", setE), new Pair("aside", setE), new Pair("blockquote", setE), new Pair("details", setE), new Pair("div", setE), new Pair("dl", setE), new Pair("fieldset", setE), new Pair("figcaption", setE), new Pair("figure", setE), new Pair(ProtocolConst.VAL_POSITION_FOOTER, setE), new Pair("form", setE), new Pair(ProtocolConst.VAL_POSITION_HEADER, setE), new Pair("hr", setE), new Pair("main", setE), new Pair("menu", setE), new Pair("nav", setE), new Pair("ol", setE), new Pair("pre", setE), new Pair("section", setE), new Pair("table", setE), new Pair("ul", setE), new Pair("rt", setA4), new Pair("rp", setA4), new Pair("tbody", setA2), new Pair("tfoot", setA2)});
        p = o.A(new String[]{"area", "base", "basefont", "br", "col", Constants.KEY_COMMAND, "embed", "frame", "hr", "img", ProtocolConst.KEY_INPUT, "isindex", "keygen", "link", "meta", RemoteMessageConst.MessageBody.PARAM, "source", "track", "wbr"});
        q = o.A(new String[]{"math", "svg"});
        r = o.A(new String[]{"mi", "mo", "mn", "ms", "mtext", "annotation-xml", "foreignobject", "desc", "title"});
        s = new Regex("\\s|/");
    }

    public KsoupHtmlParser(c cVar) {
        e eVar = e.d;
        this.a = cVar;
        this.b = eVar;
        this.e = "";
        this.f = "";
        this.g = "";
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.n = new KsoupTokenizer(eVar, this);
    }

    public final void a(boolean z) {
        String str = this.e;
        c(z);
        ArrayList arrayList = this.i;
        if (arrayList.size() <= 0 || !i.a(arrayList.get(arrayList.size() - 1), str)) {
            return;
        }
        this.a.g(str, !z);
        arrayList.remove(r.f(arrayList));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    public final void b(String str) {
        this.d = this.c;
        this.e = str;
        Set set = (Set) o.get(str);
        this.b.getClass();
        ArrayList arrayList = this.i;
        d dVar = this.a;
        if (set != null) {
            while (!arrayList.isEmpty() && set.contains(y.P(arrayList))) {
                dVar.g((String) arrayList.remove(r.f(arrayList)), true);
            }
        }
        if (!f(str)) {
            arrayList.add(str);
            boolean zContains = q.contains(str);
            ArrayList arrayList2 = this.j;
            if (zContains) {
                arrayList2.add(Boolean.TRUE);
            } else if (r.contains(str)) {
                arrayList2.add(Boolean.FALSE);
            }
        }
        dVar.d(str);
        this.h = new LinkedHashMap();
    }

    public final void c(boolean z) {
        this.c = this.d;
        LinkedHashMap linkedHashMap = this.h;
        d dVar = this.a;
        if (linkedHashMap != null) {
            dVar.e(this.e, linkedHashMap, z);
            this.h = null;
        }
        if (f(this.e)) {
            dVar.g(this.e, true);
        }
        this.e = "";
    }

    public final String d(String str) {
        IntRange intRangeC;
        Integer start;
        j jVarFind$default = Regex.find$default(s, str, 0, 2, (Object) null);
        int iIntValue = -1;
        if (jVarFind$default != null && (intRangeC = jVarFind$default.c()) != null && (start = intRangeC.getStart()) != null) {
            iIntValue = start.intValue();
        }
        if (iIntValue >= 0) {
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            str = str.substring(0, iIntValue);
            i.e(str, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        if (!this.b.b) {
            return str;
        }
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        i.e(lowerCase, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
        return lowerCase;
    }

    public final String e(int i, int i2) {
        ArrayList arrayList;
        while (true) {
            int i3 = i - this.l;
            arrayList = this.k;
            if (i3 < ((String) y.G(arrayList)).length()) {
                break;
            }
            n();
        }
        String str = (String) y.G(arrayList);
        int i4 = this.l;
        int i5 = i - i4;
        int i6 = i2 - i4;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(i5, i6);
        i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        while (i2 - this.l > ((String) y.G(arrayList)).length()) {
            n();
            String str2 = (String) y.G(arrayList);
            int i7 = i2 - this.l;
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring2 = str2.substring(0, i7);
            i.e(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            strSubstring = i.l(strSubstring2, strSubstring);
        }
        return strSubstring;
    }

    public final boolean f(String str) {
        this.b.getClass();
        return p.contains(str);
    }

    public final void g(int i, int i2) {
        this.g = i.l(e(i, i2), this.g);
    }

    public final void h(@NotNull QuoteType quoteType) {
        String str;
        i.f(quoteType, "quote");
        String str2 = this.f;
        String str3 = this.g;
        int i = a.a[quoteType.ordinal()];
        if (i != 1) {
            str = i != 2 ? null : "'";
        } else {
            str = "\"";
        }
        this.a.b(str2, str3, str);
        LinkedHashMap linkedHashMap = this.h;
        if (linkedHashMap != null) {
            linkedHashMap.put(this.f, this.g);
        }
        this.g = "";
    }

    public final void i(int i) {
        String str = this.g;
        if (i < kotlin.a.access$getCode$p((char) 0) || i > kotlin.a.access$getCode$p((char) 65535)) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i, "Invalid Char code: "));
        }
        this.g = i.l(Character.valueOf((char) i), str);
    }

    public final void j(int i, int i2, int i3) {
        String strE = e(i, i2 - i3);
        this.b.getClass();
        d dVar = this.a;
        dVar.a("[CDATA[" + strE + "]]");
        dVar.h();
        this.c = i2 + 1;
    }

    public final void k(int i, int i2, int i3) {
        String strE = e(i, i2 - i3);
        d dVar = this.a;
        dVar.a(strE);
        dVar.h();
        this.c = i2 + 1;
    }

    public final void l(int i) {
        c(false);
        this.c = i + 1;
    }

    public final void m(int i, int i2) {
        this.a.c(e(i, i2));
        this.c = i2;
    }

    public final void n() {
        int i = this.l;
        ArrayList arrayList = this.k;
        this.l = ((String) y.G(arrayList)).length() + i;
        arrayList.remove(0);
    }
}
