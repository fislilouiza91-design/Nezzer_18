package zz;

import android.taobao.windvane.extra.uc.m;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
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

    @Nullable
    public final Map<String, String> f;

    @NotNull
    public final String g;

    @Nullable
    public final Map<String, String> h;

    public a() {
        this(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "false", InitSecurityBridge.BLANK_STRING, null, InitSecurityBridge.BLANK_STRING, null);
    }

    public static a a(a aVar, String str) {
        String str2 = aVar.a;
        String str3 = aVar.b;
        String str4 = aVar.c;
        String str5 = aVar.e;
        Map<String, String> map = aVar.f;
        String str6 = aVar.g;
        Map<String, String> map2 = aVar.h;
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "33799873")) {
            return (a) iSurgeon.surgeon$dispatch("33799873", new Object[]{aVar, str2, str3, str4, str, str5, map, str6, map2});
        }
        i.f(str2, "categoryName");
        i.f(str3, "categoryImage");
        i.f(str4, "categoryLevel");
        i.f(str5, DialogData.ActionBtn.ACTION_URL);
        i.f(str6, "displayQuery");
        return new a(str2, str3, str4, str, str5, map, str6, map2);
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1211897930") ? (String) iSurgeon.surgeon$dispatch("-1211897930", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1037029690") ? (String) iSurgeon.surgeon$dispatch("-1037029690", new Object[]{this}) : this.a;
    }

    @Nullable
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2141303150") ? (Map) iSurgeon.surgeon$dispatch("2141303150", new Object[]{this}) : this.h;
    }

    @Nullable
    public final Map<String, String> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-34425777") ? (Map) iSurgeon.surgeon$dispatch("-34425777", new Object[]{this}) : this.f;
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
        return i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c) && i.a(this.d, aVar.d) && i.a(this.e, aVar.e) && i.a(this.f, aVar.f) && i.a(this.g, aVar.g) && i.a(this.h, aVar.h);
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-112660296") ? (String) iSurgeon.surgeon$dispatch("-112660296", new Object[]{this}) : this.d;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1634050871")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1634050871", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        Map<String, String> map = this.f;
        int iA2 = d1.a((iA + (map == null ? 0 : map.hashCode())) * 31, 31, this.g);
        Map<String, String> map2 = this.h;
        return iA2 + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1979019867")) {
            return (String) iSurgeon.surgeon$dispatch("1979019867", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryItem(categoryName=");
        sb.append(this.a);
        sb.append(", categoryImage=");
        sb.append(this.b);
        sb.append(", categoryLevel=");
        sb.append(this.c);
        sb.append(", selected=");
        sb.append(this.d);
        sb.append(", url=");
        sb.append(this.e);
        sb.append(", searchUrlParams=");
        sb.append(this.f);
        sb.append(", displayQuery=");
        sb.append(this.g);
        sb.append(", itemUtLogMap=");
        return m.b(sb, this.h, ')');
    }

    public a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable Map<String, String> map, @NotNull String str6, @Nullable Map<String, String> map2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = map;
        this.g = str6;
        this.h = map2;
    }
}
