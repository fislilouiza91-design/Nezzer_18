package zz;

import android.taobao.windvane.extra.uc.m;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f75823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f75824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f75825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f75826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f75827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final Map<String, String> f75828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f75829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final Map<String, String> f75830h;

    public a() {
        this("", "", "", "false", "", null, "", null);
    }

    public static a a(a aVar, String str) {
        String categoryName = aVar.f75823a;
        String categoryImage = aVar.f75824b;
        String categoryLevel = aVar.f75825c;
        String url = aVar.f75827e;
        Map<String, String> map = aVar.f75828f;
        String displayQuery = aVar.f75829g;
        Map<String, String> map2 = aVar.f75830h;
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "33799873")) {
            return (a) iSurgeon.surgeon$dispatch("33799873", new Object[]{aVar, categoryName, categoryImage, categoryLevel, str, url, map, displayQuery, map2});
        }
        i.f(categoryName, "categoryName");
        i.f(categoryImage, "categoryImage");
        i.f(categoryLevel, "categoryLevel");
        i.f(url, "url");
        i.f(displayQuery, "displayQuery");
        return new a(categoryName, categoryImage, categoryLevel, str, url, map, displayQuery, map2);
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1211897930") ? (String) iSurgeon.surgeon$dispatch("-1211897930", new Object[]{this}) : this.f75824b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1037029690") ? (String) iSurgeon.surgeon$dispatch("-1037029690", new Object[]{this}) : this.f75823a;
    }

    @Nullable
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2141303150") ? (Map) iSurgeon.surgeon$dispatch("2141303150", new Object[]{this}) : this.f75830h;
    }

    @Nullable
    public final Map<String, String> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-34425777") ? (Map) iSurgeon.surgeon$dispatch("-34425777", new Object[]{this}) : this.f75828f;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1911683822")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1911683822", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f75823a, aVar.f75823a) && i.a(this.f75824b, aVar.f75824b) && i.a(this.f75825c, aVar.f75825c) && i.a(this.f75826d, aVar.f75826d) && i.a(this.f75827e, aVar.f75827e) && i.a(this.f75828f, aVar.f75828f) && i.a(this.f75829g, aVar.f75829g) && i.a(this.f75830h, aVar.f75830h);
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-112660296") ? (String) iSurgeon.surgeon$dispatch("-112660296", new Object[]{this}) : this.f75826d;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1634050871")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1634050871", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(d1.a(d1.a(this.f75823a.hashCode() * 31, 31, this.f75824b), 31, this.f75825c), 31, this.f75826d), 31, this.f75827e);
        Map<String, String> map = this.f75828f;
        int iA2 = d1.a((iA + (map == null ? 0 : map.hashCode())) * 31, 31, this.f75829g);
        Map<String, String> map2 = this.f75830h;
        return iA2 + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1979019867")) {
            return (String) iSurgeon.surgeon$dispatch("1979019867", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CategoryItem(categoryName=");
        sb2.append(this.f75823a);
        sb2.append(", categoryImage=");
        sb2.append(this.f75824b);
        sb2.append(", categoryLevel=");
        sb2.append(this.f75825c);
        sb2.append(", selected=");
        sb2.append(this.f75826d);
        sb2.append(", url=");
        sb2.append(this.f75827e);
        sb2.append(", searchUrlParams=");
        sb2.append(this.f75828f);
        sb2.append(", displayQuery=");
        sb2.append(this.f75829g);
        sb2.append(", itemUtLogMap=");
        return m.b(sb2, this.f75830h, ')');
    }

    public a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable Map<String, String> map, @NotNull String str6, @Nullable Map<String, String> map2) {
        this.f75823a = str;
        this.f75824b = str2;
        this.f75825c = str3;
        this.f75826d = str4;
        this.f75827e = str5;
        this.f75828f = map;
        this.f75829g = str6;
        this.f75830h = map2;
    }
}
