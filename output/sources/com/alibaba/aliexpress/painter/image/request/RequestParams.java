package com.alibaba.aliexpress.painter.image.request;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.image.shape.PainterShapeType;
import com.alibaba.aliexpress.painter.url.urlOpt.UrlInfo;
import com.alibaba.aliexpress.painter.util.f;
import com.alibaba.aliexpress.painter.util.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OConstant;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import ue.b;
import we.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class RequestParams implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public UrlInfo C;
    public String D;
    public URL E;
    public boolean F;

    @Nullable
    public Boolean G;
    public boolean H;
    public ArrayList K;
    public ArrayList L;
    public ArrayList N;
    public String O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10029b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f10033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f10034g;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g.a f10040m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10041n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10042o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10043p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f10045r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10046s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f10047t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f10048u;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public h f10052y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public f f10053z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10030c = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10035h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10036i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10037j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10038k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f10039l = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10044q = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f10050w = "NATIVE";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f10051x = false;
    public int A = 0;
    public boolean B = false;
    public boolean I = true;
    public boolean J = false;
    public Bitmap.Config M = Bitmap.Config.RGB_565;
    public boolean P = true;
    public boolean Q = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Priority f10049v = Priority.NORMAL;

    public enum Priority {
        IMMEDIATE,
        HIGH,
        NORMAL,
        LOW
    }

    public static RequestParams p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-727902735") ? (RequestParams) iSurgeon.surgeon$dispatch("-727902735", new Object[0]) : new RequestParams();
    }

    public final String A() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1603974770") ? (String) iSurgeon.surgeon$dispatch("1603974770", new Object[]{this}) : this.D;
    }

    public final RequestParams A0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-568964766")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("-568964766", new Object[]{this, str});
        }
        this.O = str;
        return this;
    }

    public final URL B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "760386054") ? (URL) iSurgeon.surgeon$dispatch("760386054", new Object[]{this}) : this.E;
    }

    public final void B0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1847544948")) {
        } else if (this.O == null) {
            A0(str);
        }
    }

    public final void C0(UrlInfo urlInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1619745975")) {
            iSurgeon.surgeon$dispatch("-1619745975", new Object[]{this, urlInfo});
        } else {
            this.C = urlInfo;
        }
    }

    @Deprecated
    public final List<b> D() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1916765299") ? (List) iSurgeon.surgeon$dispatch("1916765299", new Object[]{this}) : this.N;
    }

    public final String D0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2137237361") ? (String) iSurgeon.surgeon$dispatch("2137237361", new Object[]{this}) : this.f10047t;
    }

    public final void E0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1512584427")) {
        } else {
            this.f10047t = str;
        }
    }

    public final int F() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-55599427") ? ((Integer) iSurgeon.surgeon$dispatch("-55599427", new Object[]{this})).intValue() : this.A;
    }

    public final RequestParams F0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1566746307")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("-1566746307", new Object[]{this, str});
        }
        this.f10029b = str;
        return this;
    }

    public final Drawable G() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1882444372") ? (Drawable) iSurgeon.surgeon$dispatch("1882444372", new Object[]{this}) : this.f10033f;
    }

    public final int G0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1844469449") ? ((Integer) iSurgeon.surgeon$dispatch("1844469449", new Object[]{this})).intValue() : this.f10045r;
    }

    public final int H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "994794110") ? ((Integer) iSurgeon.surgeon$dispatch("994794110", new Object[]{this})).intValue() : this.f10031d;
    }

    public final RequestParams H0(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1899208041")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("-1899208041", new Object[]{this, Integer.valueOf(i12)});
        }
        this.f10045r = i12;
        return this;
    }

    public final String I() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "6810133") ? (String) iSurgeon.surgeon$dispatch("6810133", new Object[]{this}) : this.f10050w;
    }

    public final int I0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-582862598") ? ((Integer) iSurgeon.surgeon$dispatch("-582862598", new Object[]{this})).intValue() : this.f10046s;
    }

    public final String J() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1687085916") ? (String) iSurgeon.surgeon$dispatch("1687085916", new Object[]{this}) : this.O;
    }

    public final void J0(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "567211336")) {
        } else {
            this.f10046s = i12;
        }
    }

    public final String K() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1556995211") ? (String) iSurgeon.surgeon$dispatch("-1556995211", new Object[]{this}) : this.f10029b;
    }

    public final void K0(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "856825699")) {
        } else {
            this.L = arrayList;
        }
    }

    public final String L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1290101000") ? (String) iSurgeon.surgeon$dispatch("-1290101000", new Object[]{this}) : this.f10028a;
    }

    public final List<Pair<String, String>> L0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1642046272") ? (List) iSurgeon.surgeon$dispatch("1642046272", new Object[]{this}) : this.L;
    }

    public final UrlInfo M() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-128301447") ? (UrlInfo) iSurgeon.surgeon$dispatch("-128301447", new Object[]{this}) : this.C;
    }

    public final int M0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1881869749") ? ((Integer) iSurgeon.surgeon$dispatch("-1881869749", new Object[]{this})).intValue() : this.f10044q;
    }

    public final List<Pair<String, String>> N() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "823536708") ? (List) iSurgeon.surgeon$dispatch("823536708", new Object[]{this}) : this.K;
    }

    public final RequestParams N0(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1570109209")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("1570109209", new Object[]{this, Integer.valueOf(i12)});
        }
        this.f10044q = i12;
        if (this.f10053z == null) {
            this.f10053z = f.a("uisizePixel").d(this.f10044q);
        }
        return this;
    }

    public final int O() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1660735725") ? ((Integer) iSurgeon.surgeon$dispatch("1660735725", new Object[]{this})).intValue() : this.f10042o;
    }

    public final RequestParams O0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2110441664")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("2110441664", new Object[]{this, str});
        }
        if (this.f10028a == null) {
            this.D = str;
        }
        this.f10028a = str;
        return this;
    }

    public final RequestParams P(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "601646779")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("601646779", new Object[]{this, Integer.valueOf(i12)});
        }
        this.f10042o = i12;
        return this;
    }

    public final boolean P0() {
        String strTrim;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-386310760")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-386310760", new Object[]{this})).booleanValue();
        }
        String str = this.f10028a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1713999358")) {
            strTrim = (String) iSurgeon2.surgeon$dispatch("-1713999358", new Object[]{this, str});
        } else if (str == null || str.isEmpty()) {
            strTrim = "";
        } else {
            strTrim = str.trim();
            if (strTrim.startsWith(WVUtils.URL_SEPARATOR)) {
                strTrim = "https:".concat(strTrim);
            } else if (this.P && !strTrim.startsWith(OConstant.HTTPS) && strTrim.startsWith(OConstant.HTTP)) {
                strTrim = strTrim.replaceFirst(OConstant.HTTP, OConstant.HTTPS);
            }
        }
        this.f10028a = strTrim;
        if (strTrim.isEmpty()) {
            return false;
        }
        try {
            this.E = new URL(this.f10028a);
        } catch (MalformedURLException unused) {
            this.E = null;
        }
        return this.E != null;
    }

    public final boolean Q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1292920364") ? ((Boolean) iSurgeon.surgeon$dispatch("1292920364", new Object[]{this})).booleanValue() : this.Q;
    }

    public final void Q0(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-840199979")) {
        } else {
            this.f10035h = z12;
        }
    }

    public final boolean R() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1076065882") ? ((Boolean) iSurgeon.surgeon$dispatch("1076065882", new Object[]{this})).booleanValue() : this.f10036i;
    }

    public final int R0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1905062486") ? ((Integer) iSurgeon.surgeon$dispatch("1905062486", new Object[]{this})).intValue() : this.f10043p;
    }

    public final boolean S() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-655877657") ? ((Boolean) iSurgeon.surgeon$dispatch("-655877657", new Object[]{this})).booleanValue() : this.I;
    }

    public final RequestParams S0(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "509336740")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("509336740", new Object[]{this, Integer.valueOf(i12)});
        }
        this.f10043p = i12;
        return this;
    }

    public final boolean T() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-378503202") ? ((Boolean) iSurgeon.surgeon$dispatch("-378503202", new Object[]{this})).booleanValue() : this.f10041n;
    }

    public final boolean U() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1113226534")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1113226534", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean V() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-401522150") ? ((Boolean) iSurgeon.surgeon$dispatch("-401522150", new Object[]{this})).booleanValue() : this.f10038k;
    }

    public final boolean W() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1574807181") ? ((Boolean) iSurgeon.surgeon$dispatch("-1574807181", new Object[]{this})).booleanValue() : this.J;
    }

    public final boolean X() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "724221124") ? ((Boolean) iSurgeon.surgeon$dispatch("724221124", new Object[]{this})).booleanValue() : this.H;
    }

    public final boolean Y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-815247171") ? ((Boolean) iSurgeon.surgeon$dispatch("-815247171", new Object[]{this})).booleanValue() : this.f10039l;
    }

    public final boolean Z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1368656025") ? ((Boolean) iSurgeon.surgeon$dispatch("-1368656025", new Object[]{this})).booleanValue() : this.F;
    }

    public final RequestParams a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "164107191") ? (RequestParams) iSurgeon.surgeon$dispatch("164107191", new Object[]{this}) : g0(true);
    }

    public final boolean a0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1695302779") ? ((Boolean) iSurgeon.surgeon$dispatch("-1695302779", new Object[]{this})).booleanValue() : this.f10037j;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1143540203")) {
            return;
        }
        if (this.K == null) {
            this.K = new ArrayList();
        }
        this.K.add(new Pair("Pragma", "akamai-x-cache-on, akamai-x-cache-remote-on"));
    }

    public final boolean b0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1819999371") ? ((Boolean) iSurgeon.surgeon$dispatch("-1819999371", new Object[]{this})).booleanValue() : this.f10051x;
    }

    @Deprecated
    public final RequestParams c(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-50731276")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("-50731276", new Object[]{this, bVar});
        }
        if (bVar != null) {
            if (this.N == null) {
                this.N = new ArrayList();
            }
            this.N.add(bVar);
        }
        return this;
    }

    public final boolean c0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "3223551") ? ((Boolean) iSurgeon.surgeon$dispatch("3223551", new Object[]{this})).booleanValue() : this.f10035h;
    }

    @NonNull
    public final Object clone() throws CloneNotSupportedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-40653128")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("-40653128", new Object[]{this});
        }
        RequestParams requestParamsP = p();
        requestParamsP.f10042o = this.f10042o;
        requestParamsP.f10043p = this.f10043p;
        requestParamsP.f10044q = this.f10044q;
        requestParamsP.B = this.B;
        requestParamsP.H = this.H;
        requestParamsP.J = this.J;
        requestParamsP.P = this.P;
        requestParamsP.D = this.D;
        requestParamsP.f10053z = this.f10053z;
        return requestParamsP;
    }

    @Deprecated
    public final RequestParams d(g.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "778087252")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("778087252", new Object[]{this, aVar});
        }
        this.f10040m = aVar;
        return this;
    }

    public final RequestParams d0(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "983795098")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("983795098", new Object[]{this, Boolean.valueOf(z12)});
        }
        this.H = z12;
        return this;
    }

    public final RequestParams e(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "887201584")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("887201584", new Object[]{this, Boolean.valueOf(z12)});
        }
        this.f10036i = z12;
        return this;
    }

    @Deprecated
    public final RequestParams e0(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1443772187") ? (RequestParams) iSurgeon.surgeon$dispatch("-1443772187", new Object[]{this, Boolean.valueOf(z12)}) : this;
    }

    public final boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-272116030")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-272116030", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj != null && RequestParams.class == obj.getClass()) {
                RequestParams requestParams = (RequestParams) obj;
                if (this.f10042o != requestParams.f10042o || this.f10043p != requestParams.f10043p || this.f10044q != requestParams.f10044q || this.B != requestParams.B || this.H != requestParams.H || this.J != requestParams.J || this.P != requestParams.P || !Objects.equals(this.D, requestParams.D) || !Objects.equals(this.f10053z, requestParams.f10053z)) {
                }
            }
            return false;
        }
        return true;
    }

    public final RequestParams f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "947457915")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("947457915", new Object[]{this});
        }
        this.f10037j = true;
        return this;
    }

    public final RequestParams f0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1756117163")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("-1756117163", new Object[]{this});
        }
        this.f10039l = true;
        return this;
    }

    public final void g(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "131389885")) {
        } else {
            this.I = z12;
        }
    }

    public final RequestParams g0(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-264196211")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("-264196211", new Object[]{this, Boolean.valueOf(z12)});
        }
        this.f10041n = z12;
        return this;
    }

    public final RequestParams h0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "833317773")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("833317773", new Object[]{this});
        }
        if (this.f10031d != 0) {
            throw new IllegalStateException("Placeholder resource already set.");
        }
        if (this.f10033f != null) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.f10030c = false;
        return this;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1309511289") ? ((Integer) iSurgeon.surgeon$dispatch("1309511289", new Object[]{this})).intValue() : Objects.hash(this.D, Integer.valueOf(this.f10042o), Integer.valueOf(this.f10043p), Integer.valueOf(this.f10044q), this.f10053z, Boolean.TRUE, Boolean.FALSE, Boolean.valueOf(this.H), Boolean.valueOf(this.J), Boolean.valueOf(this.P), Boolean.valueOf(this.B));
    }

    public final Bitmap.Config i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "341937043") ? (Bitmap.Config) iSurgeon.surgeon$dispatch("341937043", new Object[]{this}) : this.M;
    }

    public final RequestParams i0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-366711480")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("-366711480", new Object[]{this, str});
        }
        this.f10048u = str;
        return this;
    }

    public final RequestParams j(Bitmap.Config config) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1288980119")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("-1288980119", new Object[]{this, config});
        }
        this.M = config;
        return this;
    }

    public final String j0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-484454066") ? (String) iSurgeon.surgeon$dispatch("-484454066", new Object[]{this}) : this.f10048u;
    }

    @Deprecated
    public final RequestParams k(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "919929755") ? (RequestParams) iSurgeon.surgeon$dispatch("919929755", new Object[]{this, Integer.valueOf(i12)}) : this;
    }

    public final RequestParams k0(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "183508055")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("183508055", new Object[]{this, Integer.valueOf(i12)});
        }
        if (!this.f10030c) {
            throw new IllegalStateException("Already explicitly declared as no placeholder.");
        }
        if (i12 == 0) {
            throw new IllegalArgumentException("Placeholder image resource invalid.");
        }
        if (this.f10033f != null) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.f10031d = i12;
        return this;
    }

    public final RequestParams l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-200146133") ? (RequestParams) iSurgeon.surgeon$dispatch("-200146133", new Object[]{this}) : this;
    }

    public final RequestParams l0(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1930314922")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("1930314922", new Object[]{this, drawable});
        }
        if (!this.f10030c) {
            throw new IllegalStateException("Already explicitly declared as no placeholder.");
        }
        if (this.f10031d != 0) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.f10033f = drawable;
        return this;
    }

    public final RequestParams m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1916350084") ? (RequestParams) iSurgeon.surgeon$dispatch("-1916350084", new Object[]{this, Boolean.TRUE}) : this;
    }

    public final Priority m0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1138461159") ? (Priority) iSurgeon.surgeon$dispatch("1138461159", new Object[]{this}) : this.f10049v;
    }

    public final void n(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "303282210")) {
        } else {
            if (i12 == 0) {
                throw new IllegalArgumentException("Error image resource invalid.");
            }
            if (this.f10034g != null) {
                throw new IllegalStateException("Error image already set.");
            }
            this.f10032e = i12;
        }
    }

    public final RequestParams n0(Priority priority) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1819084313")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("-1819084313", new Object[]{this, priority});
        }
        this.f10049v = priority;
        return this;
    }

    public final void o(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "911113471")) {
        } else {
            if (drawable == null) {
                throw new IllegalArgumentException("Error image may not be null.");
            }
            if (this.f10032e != 0) {
                throw new IllegalStateException("Error image already set.");
            }
            this.f10034g = drawable;
        }
    }

    @Deprecated
    public final RequestParams o0(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1869866026") ? (RequestParams) iSurgeon.surgeon$dispatch("-1869866026", new Object[]{this, Boolean.valueOf(z12)}) : this;
    }

    public final void p0(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1101236312")) {
        } else {
            this.Q = z12;
        }
    }

    @Deprecated
    public final g.a q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1304489958") ? (g.a) iSurgeon.surgeon$dispatch("-1304489958", new Object[]{this}) : this.f10040m;
    }

    public final void q0(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1958754894")) {
            iSurgeon.surgeon$dispatch("1958754894", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f10038k = z12;
        }
    }

    public final void r0(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1452995189")) {
            iSurgeon.surgeon$dispatch("1452995189", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.J = z12;
        }
    }

    public final void s0(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-275619419")) {
            iSurgeon.surgeon$dispatch("-275619419", new Object[]{this, fVar});
        } else {
            this.f10053z = fVar;
        }
    }

    public final String t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "556641988")) {
            return (String) iSurgeon.surgeon$dispatch("556641988", new Object[]{this});
        }
        UrlInfo urlInfo = this.C;
        if (urlInfo == null) {
            return null;
        }
        return urlInfo.a();
    }

    public final RequestParams t0(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1399858717")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("-1399858717", new Object[]{this, hVar});
        }
        this.f10052y = hVar;
        return this;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1266013867")) {
            return (String) iSurgeon.surgeon$dispatch("1266013867", new Object[]{this});
        }
        return "RequestParams{height=" + this.f10042o + ", width=" + this.f10043p + ", uisizePixel=" + this.f10044q + ", enableAvif=true, onlyDecideUrl=" + this.B + ", newProcessorEnable=false, loadOriginal=" + this.H + ", isGif=" + this.J + ", forceHttps=" + this.P + ", originUrl='" + this.D + "', imageBizType='" + this.f10053z + "'}";
    }

    public final Drawable u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1399982249") ? (Drawable) iSurgeon.surgeon$dispatch("1399982249", new Object[]{this}) : this.f10034g;
    }

    public final void u0(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1682815272")) {
        } else {
            this.B = z12;
        }
    }

    public final int v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1211615379") ? ((Integer) iSurgeon.surgeon$dispatch("1211615379", new Object[]{this})).intValue() : this.f10032e;
    }

    public final RequestParams v0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1603177987")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("1603177987", new Object[]{this, Boolean.TRUE});
        }
        this.F = true;
        return this;
    }

    public final f w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-245393115") ? (f) iSurgeon.surgeon$dispatch("-245393115", new Object[]{this}) : this.f10053z;
    }

    @Deprecated
    public final RequestParams w0(PainterScaleType painterScaleType) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1906886685") ? (RequestParams) iSurgeon.surgeon$dispatch("-1906886685", new Object[]{this, painterScaleType}) : this;
    }

    public final String x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1530136458")) {
            return (String) iSurgeon.surgeon$dispatch("1530136458", new Object[]{this});
        }
        f fVar = this.f10053z;
        if (fVar != null) {
            return fVar.b();
        }
        return null;
    }

    @Deprecated
    public final void x0(PainterShapeType painterShapeType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "562833420")) {
        }
    }

    @NonNull
    public final RequestParams y0(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1946507415")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("1946507415", new Object[]{this, Integer.valueOf(i12)});
        }
        this.A = i12;
        return this;
    }

    public final h z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-218820889") ? (h) iSurgeon.surgeon$dispatch("-218820889", new Object[]{this}) : this.f10052y;
    }

    public final RequestParams z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1076714499")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("1076714499", new Object[]{this, "adc"});
        }
        this.f10050w = "adc";
        return this;
    }
}
