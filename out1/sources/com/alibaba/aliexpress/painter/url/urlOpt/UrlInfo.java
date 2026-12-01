package com.alibaba.aliexpress.painter.url.urlOpt;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hf.b;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sh0.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class UrlInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final a f7950i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f7951j = Pattern.compile("_(?:(?:\\.(webp|avif))|((?:(?:(\\d+)x(\\d+)(?:xz)?)|(?:q\\d{2})|(?:s\\d{3})){1,3}(?:\\.(png|jpg|jpeg|webp))?(?:_\\.(webp|avif))?))$");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final e<int[]> f7952k = f.b(new kv1.a<int[]>() { // from class: com.alibaba.aliexpress.painter.url.urlOpt.UrlInfo$Companion$LEVEL_MODEL_CDN$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final int[] invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-339703400")) {
                return (int[]) iSurgeon.surgeon$dispatch("-339703400", new Object[]{this});
            }
            int[] iArr = h.k;
            i.e(iArr, "cdnLevel");
            if (iArr.length == 0) {
                return new int[]{220, 480, 720, 960};
            }
            int[] iArr2 = h.k;
            i.e(iArr2, "cdnLevel");
            return iArr2;
        }
    });

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final e<int[]> f7953l = f.b(new kv1.a<int[]>() { // from class: com.alibaba.aliexpress.painter.url.urlOpt.UrlInfo$Companion$THRESHOLDLIST$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final int[] invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1760921339") ? (int[]) iSurgeon.surgeon$dispatch("-1760921339", new Object[]{this}) : h.l;
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public RequestParams f7954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public URL f7955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public LinkedHashMap f7956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f7957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public StringBuilder f7958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public String f7960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public String f7961h;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final int[] a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2050428640") ? (int[]) iSurgeon.surgeon$dispatch("-2050428640", new Object[]{this}) : (int[]) UrlInfo.f7952k.getValue();
        }

        @NotNull
        public final int[] b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1628252301")) {
                return (int[]) iSurgeon.surgeon$dispatch("1628252301", new Object[]{this});
            }
            Object value = UrlInfo.f7953l.getValue();
            i.e(value, "<get-THRESHOLDLIST>(...)");
            return (int[]) value;
        }
    }

    public UrlInfo(@Nullable RequestParams requestParams) {
        RequestParams requestParams2;
        String strL;
        this.f7954a = requestParams;
        if (requestParams != null) {
            requestParams.C0(this);
        }
        RequestParams requestParams3 = this.f7954a;
        this.f7955b = requestParams3 == null ? null : requestParams3.B();
        RequestParams requestParams4 = this.f7954a;
        String strL2 = requestParams4 != null ? requestParams4.L() : null;
        String str = CodeInputView.EMPTY_TEXT;
        if (strL2 != null && strL2.length() != 0 && (requestParams2 = this.f7954a) != null && (strL = requestParams2.L()) != null) {
            str = strL;
        }
        this.f7957d = str;
        this.f7958e = new StringBuilder(str);
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-22837389")) {
            return (String) iSurgeon.surgeon$dispatch("-22837389", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1989757025")) {
            return (String) iSurgeon.surgeon$dispatch("1989757025", new Object[]{this});
        }
        if (this.f7958e.length() <= 0) {
            return this.f7957d;
        }
        String string = this.f7958e.toString();
        i.e(string, "{\n            newStringB…rUrl.toString()\n        }");
        return string;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1365683221") ? (String) iSurgeon.surgeon$dispatch("1365683221", new Object[]{this}) : this.f7960g;
    }

    @Nullable
    public final RequestParams d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "11232177") ? (RequestParams) iSurgeon.surgeon$dispatch("11232177", new Object[]{this}) : this.f7954a;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-155879756") ? (String) iSurgeon.surgeon$dispatch("-155879756", new Object[]{this}) : this.f7961h;
    }

    @Nullable
    public final URL f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1588607227") ? (URL) iSurgeon.surgeon$dispatch("1588607227", new Object[]{this}) : this.f7955b;
    }

    @Nullable
    public final Map<String, String> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1725152321") ? (Map) iSurgeon.surgeon$dispatch("-1725152321", new Object[]{this}) : this.f7956c;
    }

    public final int h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-617967556") ? ((Integer) iSurgeon.surgeon$dispatch("-617967556", new Object[]{this})).intValue() : this.f7959f;
    }

    @NotNull
    public final StringBuilder i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1947239170") ? (StringBuilder) iSurgeon.surgeon$dispatch("-1947239170", new Object[]{this}) : this.f7958e;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    public final void j() {
        String strSubstring;
        int iG;
        String strSubstring2;
        String strSubstring3 = this.f7957d;
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-735635515")) {
            iSurgeon.surgeon$dispatch("-735635515", new Object[]{this});
            return;
        }
        if (strSubstring3.length() == 0) {
            strSubstring = CodeInputView.EMPTY_TEXT;
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-564080105")) {
                iSurgeon2.surgeon$dispatch("-564080105", new Object[]{this});
            } else {
                try {
                    URL url = this.f7955b;
                    if (url == null) {
                        url = new URL(strSubstring3);
                    }
                    String query = url.getQuery();
                    if (query != null && query.length() != 0) {
                        this.f7956c = new LinkedHashMap();
                        Iterator it = w.M(query, new String[]{"&"}, 0, 6).iterator();
                        while (it.hasNext()) {
                            List listM = w.M((String) it.next(), new String[]{"="}, 2, 2);
                            if (!listM.isEmpty()) {
                                String str = (String) listM.get(0);
                                String str2 = listM.size() > 1 ? (String) listM.get(1) : CodeInputView.EMPTY_TEXT;
                                Map<String, String> mapG = g();
                                if (mapG != null) {
                                    mapG.put(str, str2);
                                }
                            }
                        }
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            int iC = w.C(strSubstring3, Constants.Prefix.COLOR_PREFIX, 0, false, 6);
            if (iC > 0) {
                strSubstring = strSubstring3.substring(iC);
                i.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
                strSubstring3 = strSubstring3.substring(0, iC);
                i.e(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            } else {
                int iC2 = w.C(strSubstring3, WVUtils.URL_DATA_CHAR, 0, false, 6);
                if (iC2 > 0) {
                    strSubstring = strSubstring3.substring(iC2);
                    i.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    strSubstring3 = strSubstring3.substring(0, iC2);
                    i.e(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                } else {
                    strSubstring = CodeInputView.EMPTY_TEXT;
                }
            }
        }
        if (strSubstring3.length() != 0 && (iG = w.G(strSubstring3, 0, '.', 6)) >= 0) {
            strSubstring2 = strSubstring3.substring(iG);
            i.e(strSubstring2, "(this as java.lang.String).substring(startIndex)");
        } else {
            strSubstring2 = CodeInputView.EMPTY_TEXT;
        }
        try {
            Matcher matcher = f7951j.matcher(strSubstring3);
            int iG2 = w.G(strSubstring3, 0, '/', 6);
            if (iG2 >= 0) {
                i10 = iG2;
            }
            if (matcher.find(i10)) {
                int iGroupCount = matcher.groupCount();
                if (iGroupCount >= 4) {
                    String strGroup = matcher.group(3);
                    String strGroup2 = matcher.group(4);
                    if (iGroupCount >= 5 && !TextUtils.isEmpty(matcher.group(5))) {
                        strSubstring2 = i.l(matcher.group(5), ".");
                    }
                    if (!TextUtils.isEmpty(strGroup)) {
                        i.e(strGroup, "widthStr");
                        Integer.parseInt(strGroup);
                    }
                    if (!TextUtils.isEmpty(strGroup2)) {
                        i.e(strGroup2, "heightStr");
                        Integer.parseInt(strGroup2);
                    }
                }
                String strReplaceFirst = matcher.replaceFirst(CodeInputView.EMPTY_TEXT);
                i.e(strReplaceFirst, "matcher.replaceFirst(\"\")");
                strSubstring3 = strReplaceFirst;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        this.f7958e = new StringBuilder(strSubstring3);
        this.f7960g = strSubstring2;
        this.f7961h = strSubstring;
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "161979396")) {
            iSurgeon.surgeon$dispatch("161979396", new Object[]{this});
        } else {
            this.f7959f = b.f13762a.a().b(this);
        }
    }

    public final void l() {
        RequestParams requestParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1240378673")) {
            iSurgeon.surgeon$dispatch("1240378673", new Object[]{this});
        } else {
            if (!h.e || (requestParams = this.f7954a) == null) {
                return;
            }
            jf.a.f14231c.put(requestParams == null ? null : Integer.valueOf(requestParams.hashCode()), this);
            this.f7954a = null;
            this.f7955b = null;
        }
    }

    public final void m(@NotNull RequestParams requestParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1631534849")) {
            iSurgeon.surgeon$dispatch("-1631534849", new Object[]{this, requestParams});
            return;
        }
        i.f(requestParams, "params");
        this.f7954a = requestParams;
        requestParams.C0(this);
    }

    public final void n(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1377719270")) {
            iSurgeon.surgeon$dispatch("1377719270", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f7959f = i10;
        }
    }

    @NotNull
    public final String o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "407777143")) {
            return (String) iSurgeon.surgeon$dispatch("407777143", new Object[]{this});
        }
        String string = i().toString();
        i.e(string, "newUrl().toString()");
        return string;
    }
}
