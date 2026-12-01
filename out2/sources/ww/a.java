package ww;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.types.CategoryLayoutArea;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final List<hx.a> b;

    @NotNull
    public static final LinkedHashMap c;

    static {
        hx.a aVar = new hx.a("categories", CategoryLayoutArea.CATEGORY_NAV, true);
        CategoryLayoutArea categoryLayoutArea = CategoryLayoutArea.UNKNOWN;
        List<hx.a> listG = r.g(new hx.a[]{aVar, new hx.a("subCategories", categoryLayoutArea, false), new hx.a("rankList", categoryLayoutArea, false), new hx.a("searchList", CategoryLayoutArea.CONTENT, true)});
        b = listG;
        List<hx.a> list = listG;
        int iA = h0.a(s.m(list));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : list) {
            linkedHashMap.put(((hx.a) obj).a(), obj);
        }
        c = linkedHashMap;
    }

    @NotNull
    public final List<hx.a> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-777868422") ? (List) iSurgeon.surgeon$dispatch("-777868422", new Object[]{this}) : b;
    }

    @NotNull
    public final hx.a b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-67166181")) {
            return (hx.a) iSurgeon.surgeon$dispatch("-67166181", new Object[]{this, str});
        }
        i.f(str, "key");
        hx.a aVar = (hx.a) c.get(str);
        return aVar == null ? new hx.a(str, CategoryLayoutArea.UNKNOWN, false) : aVar;
    }
}
