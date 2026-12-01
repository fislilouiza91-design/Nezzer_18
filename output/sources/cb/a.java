package cb;

import android.graphics.RectF;
import com.alibaba.aliexpress.android.search.core.net.bean.SparkDesc;
import com.alibaba.aliexpress.android.search.image.bean.CompareTips;
import com.alibaba.aliexpress.android.search.image.rapid.d;
import com.alibaba.aliexpress.android.search.image.similar.ImageSearchSimilarBeanV3;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6593a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public ArrayList f6595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public RectF f6596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public JSONObject f6597e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6599g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6600h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public String f6601i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public String f6602j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public String f6603k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public JSONObject f6604l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public ImageSearchSimilarBeanV3 f6606n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public SparkDesc f6607o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public fb.b f6608p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public d f6609q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public w9.a f6612t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public JSONObject f6613u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public String f6614v;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6594b = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final JSONObject f6598f = new JSONObject();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public String f6605m = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final ArrayList f6610r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final ArrayList f6611s = new ArrayList();

    public final void A(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "483383506")) {
            iSurgeon.surgeon$dispatch("483383506", new Object[]{this, jSONObject});
        } else {
            this.f6604l = jSONObject;
        }
    }

    public final void B(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196097230")) {
            iSurgeon.surgeon$dispatch("-196097230", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f6594b = z12;
        }
    }

    public final void C(@Nullable d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1936100945")) {
            iSurgeon.surgeon$dispatch("-1936100945", new Object[]{this, dVar});
        } else {
            this.f6609q = dVar;
        }
    }

    public final void D(@Nullable RectF rectF) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1315344803")) {
            iSurgeon.surgeon$dispatch("-1315344803", new Object[]{this, rectF});
        } else {
            this.f6596d = rectF;
        }
    }

    public final void E(@Nullable ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "191191871")) {
            iSurgeon.surgeon$dispatch("191191871", new Object[]{this, arrayList});
        } else {
            this.f6595c = arrayList;
        }
    }

    public final void F(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1115209475")) {
            iSurgeon.surgeon$dispatch("-1115209475", new Object[]{this, jSONObject});
        } else {
            this.f6613u = jSONObject;
        }
    }

    public final void G(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1729764427")) {
            iSurgeon.surgeon$dispatch("1729764427", new Object[]{this, str});
        } else {
            this.f6603k = str;
        }
    }

    public final void H(@Nullable fb.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-953378259")) {
            iSurgeon.surgeon$dispatch("-953378259", new Object[]{this, bVar});
        } else {
            this.f6608p = bVar;
        }
    }

    public final void I(@Nullable SparkDesc sparkDesc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1890505215")) {
            iSurgeon.surgeon$dispatch("1890505215", new Object[]{this, sparkDesc});
        } else {
            this.f6607o = sparkDesc;
        }
    }

    public final void J(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1258255377")) {
            iSurgeon.surgeon$dispatch("-1258255377", new Object[]{this, str});
        } else {
            this.f6605m = str;
        }
    }

    public final void K(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "537361576")) {
            iSurgeon.surgeon$dispatch("537361576", new Object[]{this, jSONObject});
        } else {
            this.f6597e = jSONObject;
        }
    }

    public final void L(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1884462535")) {
            iSurgeon.surgeon$dispatch("-1884462535", new Object[]{this, str});
        } else {
            this.f6614v = str;
        }
    }

    public final void M(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "336270291")) {
            iSurgeon.surgeon$dispatch("336270291", new Object[]{this, str});
        } else {
            this.f6601i = str;
        }
    }

    public final void N(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1151497728")) {
            iSurgeon.surgeon$dispatch("-1151497728", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f6599g = z12;
        }
    }

    public final void O(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-970339375")) {
            iSurgeon.surgeon$dispatch("-970339375", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f6600h = i12;
        }
    }

    public final void P(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1372003574")) {
            iSurgeon.surgeon$dispatch("1372003574", new Object[]{this, str});
        } else {
            this.f6602j = str;
        }
    }

    @Nullable
    public final w9.a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-879093378") ? (w9.a) iSurgeon.surgeon$dispatch("-879093378", new Object[]{this}) : this.f6612t;
    }

    @NotNull
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1907826127") ? (JSONObject) iSurgeon.surgeon$dispatch("1907826127", new Object[]{this}) : this.f6598f;
    }

    @Nullable
    public final ImageSearchSimilarBeanV3 c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1234299726") ? (ImageSearchSimilarBeanV3) iSurgeon.surgeon$dispatch("1234299726", new Object[]{this}) : this.f6606n;
    }

    @NotNull
    public final List<w9.a> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "716382992") ? (List) iSurgeon.surgeon$dispatch("716382992", new Object[]{this}) : this.f6611s;
    }

    @Nullable
    public final JSONObject e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2824566") ? (JSONObject) iSurgeon.surgeon$dispatch("-2824566", new Object[]{this}) : this.f6604l;
    }

    @Nullable
    public final w9.a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "383037767") ? (w9.a) iSurgeon.surgeon$dispatch("383037767", new Object[]{this}) : this.f6609q;
    }

    @Nullable
    public final RectF g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-902286449") ? (RectF) iSurgeon.surgeon$dispatch("-902286449", new Object[]{this}) : this.f6596d;
    }

    @Nullable
    public final List<RectF> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1827954899") ? (List) iSurgeon.surgeon$dispatch("-1827954899", new Object[]{this}) : this.f6595c;
    }

    @Nullable
    public final JSONObject i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1674614375") ? (JSONObject) iSurgeon.surgeon$dispatch("1674614375", new Object[]{this}) : this.f6613u;
    }

    @Nullable
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "924882675") ? (String) iSurgeon.surgeon$dispatch("924882675", new Object[]{this}) : this.f6603k;
    }

    @Nullable
    public final fb.b k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1484387835") ? (fb.b) iSurgeon.surgeon$dispatch("-1484387835", new Object[]{this}) : this.f6608p;
    }

    @Nullable
    public final SparkDesc l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-789480037") ? (SparkDesc) iSurgeon.surgeon$dispatch("-789480037", new Object[]{this}) : this.f6607o;
    }

    @NotNull
    public final List<w9.a> m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "319910107") ? (List) iSurgeon.surgeon$dispatch("319910107", new Object[]{this}) : this.f6610r;
    }

    @NotNull
    public final String n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1984047409") ? (String) iSurgeon.surgeon$dispatch("-1984047409", new Object[]{this}) : this.f6605m;
    }

    @Nullable
    public final JSONObject o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "832296180") ? (JSONObject) iSurgeon.surgeon$dispatch("832296180", new Object[]{this}) : this.f6597e;
    }

    @Nullable
    public final String p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1034416315") ? (String) iSurgeon.surgeon$dispatch("-1034416315", new Object[]{this}) : this.f6614v;
    }

    @Nullable
    public final String q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "926656515") ? (String) iSurgeon.surgeon$dispatch("926656515", new Object[]{this}) : this.f6601i;
    }

    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-518990876") ? ((Boolean) iSurgeon.surgeon$dispatch("-518990876", new Object[]{this})).booleanValue() : this.f6599g;
    }

    public final int s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-704331687") ? ((Integer) iSurgeon.surgeon$dispatch("-704331687", new Object[]{this})).intValue() : this.f6600h;
    }

    @Nullable
    public final String t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1696577664") ? (String) iSurgeon.surgeon$dispatch("-1696577664", new Object[]{this}) : this.f6602j;
    }

    public final boolean u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1980607694") ? ((Boolean) iSurgeon.surgeon$dispatch("1980607694", new Object[]{this})).booleanValue() : this.f6593a;
    }

    public final boolean v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "59171752") ? ((Boolean) iSurgeon.surgeon$dispatch("59171752", new Object[]{this})).booleanValue() : this.f6594b;
    }

    public final void w(@Nullable w9.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "661544024")) {
            iSurgeon.surgeon$dispatch("661544024", new Object[]{this, aVar});
        } else {
            this.f6612t = aVar;
        }
    }

    public final void x(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-469354548")) {
            iSurgeon.surgeon$dispatch("-469354548", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f6593a = z12;
        }
    }

    public final void y(@Nullable CompareTips compareTips) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1090512065")) {
            iSurgeon.surgeon$dispatch("-1090512065", new Object[]{this, compareTips});
        }
    }

    public final void z(@Nullable ImageSearchSimilarBeanV3 imageSearchSimilarBeanV3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1782974922")) {
            iSurgeon.surgeon$dispatch("1782974922", new Object[]{this, imageSearchSimilarBeanV3});
        } else {
            this.f6606n = imageSearchSimilarBeanV3;
        }
    }
}
