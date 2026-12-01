package com.alibaba.aliexpress.painter.url.urlOpt;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.framework.common.ContainerUtils;
import com.taobao.ju.track.impl.TrackImpl;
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
    public static final a f10057i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f10058j = Pattern.compile("_(?:(?:\\.(webp|avif))|((?:(?:(\\d+)x(\\d+)(?:xz)?)|(?:q\\d{2})|(?:s\\d{3})){1,3}(?:\\.(png|jpg|jpeg|webp))?(?:_\\.(webp|avif))?))$");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final e<int[]> f10059k = f.b(new kv1.a<int[]>() { // from class: com.alibaba.aliexpress.painter.url.urlOpt.UrlInfo$Companion$LEVEL_MODEL_CDN$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // kv1.a
        @NotNull
        public final int[] invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-339703400")) {
                return (int[]) iSurgeon.surgeon$dispatch("-339703400", new Object[]{this});
            }
            int[] cdnLevel = h.f68247k;
            i.e(cdnLevel, "cdnLevel");
            if (cdnLevel.length == 0) {
                return new int[]{PhoneRegisterParamsCheckResult.PHONE_NUMBER_ALREADY_EXIST, 480, 720, 960};
            }
            int[] cdnLevel2 = h.f68247k;
            i.e(cdnLevel2, "cdnLevel");
            return cdnLevel2;
        }
    });

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final e<int[]> f10060l = f.b(new kv1.a<int[]>() { // from class: com.alibaba.aliexpress.painter.url.urlOpt.UrlInfo$Companion$THRESHOLDLIST$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // kv1.a
        public final int[] invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1760921339") ? (int[]) iSurgeon.surgeon$dispatch("-1760921339", new Object[]{this}) : h.f68248l;
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public RequestParams f10061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public URL f10062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public LinkedHashMap f10063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f10064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public StringBuilder f10065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public String f10067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public String f10068h;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final int[] a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2050428640") ? (int[]) iSurgeon.surgeon$dispatch("-2050428640", new Object[]{this}) : UrlInfo.f10059k.getValue();
        }

        @NotNull
        public final int[] b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1628252301")) {
                return (int[]) iSurgeon.surgeon$dispatch("1628252301", new Object[]{this});
            }
            int[] value = UrlInfo.f10060l.getValue();
            i.e(value, "<get-THRESHOLDLIST>(...)");
            return value;
        }
    }

    public UrlInfo(@Nullable RequestParams requestParams) {
        RequestParams requestParams2;
        String strL;
        this.f10061a = requestParams;
        if (requestParams != null) {
            requestParams.C0(this);
        }
        RequestParams requestParams3 = this.f10061a;
        this.f10062b = requestParams3 == null ? null : requestParams3.B();
        RequestParams requestParams4 = this.f10061a;
        String strL2 = requestParams4 != null ? requestParams4.L() : null;
        String str = "";
        if (strL2 != null && strL2.length() != 0 && (requestParams2 = this.f10061a) != null && (strL = requestParams2.L()) != null) {
            str = strL;
        }
        this.f10064d = str;
        this.f10065e = new StringBuilder(str);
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
        if (this.f10065e.length() <= 0) {
            return this.f10064d;
        }
        String string = this.f10065e.toString();
        i.e(string, "{\n            newStringB…rUrl.toString()\n        }");
        return string;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1365683221") ? (String) iSurgeon.surgeon$dispatch("1365683221", new Object[]{this}) : this.f10067g;
    }

    @Nullable
    public final RequestParams d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "11232177") ? (RequestParams) iSurgeon.surgeon$dispatch("11232177", new Object[]{this}) : this.f10061a;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-155879756") ? (String) iSurgeon.surgeon$dispatch("-155879756", new Object[]{this}) : this.f10068h;
    }

    @Nullable
    public final URL f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1588607227") ? (URL) iSurgeon.surgeon$dispatch("1588607227", new Object[]{this}) : this.f10062b;
    }

    @Nullable
    public final Map<String, String> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1725152321") ? (Map) iSurgeon.surgeon$dispatch("-1725152321", new Object[]{this}) : this.f10063c;
    }

    public final int h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-617967556") ? ((Integer) iSurgeon.surgeon$dispatch("-617967556", new Object[]{this})).intValue() : this.f10066f;
    }

    @NotNull
    public final StringBuilder i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1947239170") ? (StringBuilder) iSurgeon.surgeon$dispatch("-1947239170", new Object[]{this}) : this.f10065e;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    public final void j() {
        String strSubstring;
        int iG;
        String strSubstring2;
        String strSubstring3 = this.f10064d;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-735635515")) {
            iSurgeon.surgeon$dispatch("-735635515", new Object[]{this});
            return;
        }
        if (strSubstring3.length() == 0) {
            strSubstring = "";
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-564080105")) {
                iSurgeon2.surgeon$dispatch("-564080105", new Object[]{this});
            } else {
                try {
                    URL url = this.f10062b;
                    if (url == null) {
                        url = new URL(strSubstring3);
                    }
                    String query = url.getQuery();
                    if (query != null && query.length() != 0) {
                        this.f10063c = new LinkedHashMap();
                        Iterator it = w.M(query, new String[]{ContainerUtils.FIELD_DELIMITER}, 0, 6).iterator();
                        while (it.hasNext()) {
                            List listM = w.M((String) it.next(), new String[]{"="}, 2, 2);
                            if (!listM.isEmpty()) {
                                String str = (String) listM.get(0);
                                String str2 = listM.size() > 1 ? (String) listM.get(1) : "";
                                Map<String, String> mapG = g();
                                if (mapG != null) {
                                    mapG.put(str, str2);
                                }
                            }
                        }
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            int iC = w.C(strSubstring3, "#", 0, false, 6);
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
                    strSubstring = "";
                }
            }
        }
        if (strSubstring3.length() != 0 && (iG = w.G(strSubstring3, 0, '.', 6)) >= 0) {
            strSubstring2 = strSubstring3.substring(iG);
            i.e(strSubstring2, "(this as java.lang.String).substring(startIndex)");
        } else {
            strSubstring2 = "";
        }
        try {
            Matcher matcher = f10058j.matcher(strSubstring3);
            int iG2 = w.G(strSubstring3, 0, '/', 6);
            if (iG2 >= 0) {
                i12 = iG2;
            }
            if (matcher.find(i12)) {
                int iGroupCount = matcher.groupCount();
                if (iGroupCount >= 4) {
                    String widthStr = matcher.group(3);
                    String heightStr = matcher.group(4);
                    if (iGroupCount >= 5 && !TextUtils.isEmpty(matcher.group(5))) {
                        strSubstring2 = i.l(matcher.group(5), TrackImpl.PARAM_INTERNAL_SPM_SPLIT);
                    }
                    if (!TextUtils.isEmpty(widthStr)) {
                        i.e(widthStr, "widthStr");
                        Integer.parseInt(widthStr);
                    }
                    if (!TextUtils.isEmpty(heightStr)) {
                        i.e(heightStr, "heightStr");
                        Integer.parseInt(heightStr);
                    }
                }
                String strReplaceFirst = matcher.replaceFirst("");
                i.e(strReplaceFirst, "matcher.replaceFirst(\"\")");
                strSubstring3 = strReplaceFirst;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        this.f10065e = new StringBuilder(strSubstring3);
        this.f10067g = strSubstring2;
        this.f10068h = strSubstring;
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "161979396")) {
            iSurgeon.surgeon$dispatch("161979396", new Object[]{this});
        } else {
            this.f10066f = b.f54947a.a().b(this);
        }
    }

    public final void l() {
        RequestParams requestParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1240378673")) {
            iSurgeon.surgeon$dispatch("1240378673", new Object[]{this});
        } else {
            if (!h.f68241e || (requestParams = this.f10061a) == null) {
                return;
            }
            jf.a.f57018c.put(requestParams == null ? null : Integer.valueOf(requestParams.hashCode()), this);
            this.f10061a = null;
            this.f10062b = null;
        }
    }

    public final void m(@NotNull RequestParams params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1631534849")) {
            iSurgeon.surgeon$dispatch("-1631534849", new Object[]{this, params});
            return;
        }
        i.f(params, "params");
        this.f10061a = params;
        params.C0(this);
    }

    public final void n(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1377719270")) {
            iSurgeon.surgeon$dispatch("1377719270", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f10066f = i12;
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
