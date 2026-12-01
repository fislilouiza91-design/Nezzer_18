package j10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.types.SearchBarStyleVariant;
import com.aliexpress.android.aesearch.common.searchbar.types.SearchBoxStyle;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import hy.g;
import i10.b;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import ky.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final List<String> b = r.g(new String[]{"keywords", "query", "q", "SearchText", "disp_q", "osf", "companyId", "sellerAdminSeq"});

    @NotNull
    public final g a = new g();

    public final boolean a(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1763236685")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1763236685", new Object[]{this, map})).booleanValue();
        }
        i.f(map, "params");
        String str = map.get("searchBizScene");
        String str2 = map.get("sellerId");
        return (!i.a(str, "shopSearch") || str2 == null || str2.length() == 0) ? false : true;
    }

    @NotNull
    public final b b(@Nullable String str, @NotNull Map map) {
        String str2;
        Boolean boolW;
        Boolean boolW2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1777006138")) {
            return (b) iSurgeon.surgeon$dispatch("-1777006138", new Object[]{this, map, str});
        }
        i.f(map, "params");
        if (str == null) {
            Iterator it = r.g(new String[]{"keywords", "query", "q", "SearchText"}).iterator();
            do {
                str2 = null;
                if (!it.hasNext()) {
                    break;
                }
                String str3 = (String) map.get((String) it.next());
                if (str3 != null && str3.length() > 0) {
                    str2 = str3;
                }
            } while (str2 == null);
            if (str2 == null) {
                str2 = InitSecurityBridge.BLANK_STRING;
            }
            str = g(str2);
        }
        String str4 = str;
        String str5 = (String) map.get("disp_q");
        if (str5 == null) {
            str5 = InitSecurityBridge.BLANK_STRING;
        }
        String strG = g(str5);
        String str6 = (String) map.get("osf");
        String str7 = str6 == null ? InitSecurityBridge.BLANK_STRING : str6;
        String str8 = (String) map.get("isMainSearch");
        boolean zBooleanValue = (str8 == null || (boolW2 = w.W(str8)) == null) ? true : boolW2.booleanValue();
        String str9 = (String) map.get("companyId");
        String str10 = str9 == null ? InitSecurityBridge.BLANK_STRING : str9;
        String str11 = (String) map.get("sellerAdminSeq");
        String str12 = str11 == null ? InitSecurityBridge.BLANK_STRING : str11;
        String str13 = (String) map.get("is_from_aff");
        return new b(str4, strG, str7, zBooleanValue, str10, str12, (str13 == null || (boolW = w.W(str13)) == null) ? false : boolW.booleanValue());
    }

    public final boolean c(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-175242331")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-175242331", new Object[]{this, str, Boolean.valueOf(z)})).booleanValue();
        }
        i.f(str, "bgdImageUrl");
        return this.a.a(new gy.a(10, str, z));
    }

    public final boolean d(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "415876570") ? ((Boolean) iSurgeon.surgeon$dispatch("415876570", new Object[]{this, Float.valueOf(f)})).booleanValue() : this.a.b(f);
    }

    @NotNull
    public final String e(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-315912809")) {
            return (String) iSurgeon.surgeon$dispatch("-315912809", new Object[]{this, str, str2, str3});
        }
        i.f(str, "rawQuery");
        i.f(str2, "dispQ");
        if (str3.length() > 0) {
            return str3;
        }
        return str2.length() > 0 ? str2 : str;
    }

    @NotNull
    public final SearchBoxStyle f(float f, @NotNull String str, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1493209748")) {
            return (SearchBoxStyle) iSurgeon.surgeon$dispatch("1493209748", new Object[]{this, Boolean.valueOf(z), Float.valueOf(f), str, Boolean.valueOf(z2)});
        }
        i.f(str, "bgdImageUrl");
        return this.a.c(new gy.a(f, str, z2, z), SearchBarStyleVariant.DEFAULT);
    }

    @NotNull
    public final String g(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1281368458") ? (String) iSurgeon.surgeon$dispatch("-1281368458", new Object[]{this, str}) : w.X(c.a(str)).toString();
    }
}
