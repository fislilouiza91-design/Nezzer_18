package h00;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.sortbar.types.PriceSortState;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import g00.c;
import g00.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h00.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0125a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PriceSortState.values().length];
            iArr[PriceSortState.NONE.ordinal()] = 1;
            iArr[PriceSortState.DESC.ordinal()] = 2;
            iArr[PriceSortState.ASC.ordinal()] = 3;
            a = iArr;
        }
    }

    @NotNull
    public final Map<String, String> a(@NotNull String str, @NotNull String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-489339595")) {
            return (Map) iSurgeon.surgeon$dispatch("-489339595", new Object[]{this, str, str2, str3});
        }
        i.f(str, "sortType");
        i.f(str2, "sortOrder");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(str, str2);
        linkedHashMap.put("spm-cnt", "search_sort_click");
        if (str3 != null && str3.length() != 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tpp_buckets", str3);
            String jSONString = jSONObject.toJSONString();
            i.e(jSONString, "utLogMap.toJSONString()");
            linkedHashMap.put("utLogMap", jSONString);
        }
        return linkedHashMap;
    }

    @NotNull
    public final PriceSortState b(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-569288031")) {
            return (PriceSortState) iSurgeon.surgeon$dispatch("-569288031", new Object[]{this, cVar});
        }
        if (!cVar.f()) {
            return PriceSortState.NONE;
        }
        d dVar = (d) y.J(0, cVar.d());
        if (dVar != null && dVar.c()) {
            return PriceSortState.ASC;
        }
        d dVar2 = (d) y.J(1, cVar.d());
        return (dVar2 == null || !dVar2.c()) ? PriceSortState.NONE : PriceSortState.DESC;
    }

    @NotNull
    public final Pair c(int i, @NotNull List list) {
        List list2;
        c cVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1892852798")) {
            return (Pair) iSurgeon.surgeon$dispatch("1892852798", new Object[]{this, list, Integer.valueOf(i)});
        }
        i.f(list, "items");
        if (i < 0 || i >= list.size()) {
            return new Pair(list, (Object) null);
        }
        c cVar = (c) list.get(i);
        d dVar = (d) y.I(cVar.d());
        if (dVar != null && dVar.c()) {
            List<c> list3 = list;
            ArrayList arrayList = new ArrayList(s.m(list3));
            for (c cVar2 : list3) {
                List<d> listD = cVar2.d();
                ArrayList arrayList2 = new ArrayList(s.m(listD));
                Iterator<T> it = listD.iterator();
                while (it.hasNext()) {
                    arrayList2.add(d.a((d) it.next(), false));
                }
                arrayList.add(c.a(cVar2, arrayList2));
            }
            return new Pair(arrayList, (Object) null);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "910520368")) {
            list2 = (List) iSurgeon2.surgeon$dispatch("910520368", new Object[]{this, list, Integer.valueOf(i)});
        } else {
            List list4 = list;
            ArrayList arrayList3 = new ArrayList(s.m(list4));
            int i2 = 0;
            for (Object obj : list4) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    r.l();
                    throw null;
                }
                c cVar3 = (c) obj;
                if (i2 == i) {
                    List<d> listD2 = cVar3.d();
                    ArrayList arrayList4 = new ArrayList(s.m(listD2));
                    int i4 = 0;
                    for (Object obj2 : listD2) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            r.l();
                            throw null;
                        }
                        arrayList4.add(d.a((d) obj2, i4 == 0));
                        i4 = i5;
                    }
                    cVarA = c.a(cVar3, arrayList4);
                } else {
                    List<d> listD3 = cVar3.d();
                    ArrayList arrayList5 = new ArrayList(s.m(listD3));
                    Iterator<T> it2 = listD3.iterator();
                    while (it2.hasNext()) {
                        arrayList5.add(d.a((d) it2.next(), false));
                    }
                    cVarA = c.a(cVar3, arrayList5);
                }
                arrayList3.add(cVarA);
                i2 = i3;
            }
            list2 = arrayList3;
        }
        d dVar2 = (d) y.I(cVar.d());
        String strB = dVar2 != null ? dVar2.b() : null;
        if (strB == null) {
            strB = InitSecurityBridge.BLANK_STRING;
        }
        return new Pair(list2, new Pair(cVar.e(), strB));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Pair<PriceSortState, Pair<String, String>> d(@NotNull PriceSortState priceSortState, @NotNull String str) throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "648117007")) {
            return (Pair) iSurgeon.surgeon$dispatch("648117007", new Object[]{this, priceSortState, str});
        }
        i.f(priceSortState, "currentState");
        int i = C0125a.a[priceSortState.ordinal()];
        if (i == 1 || i == 2) {
            return new Pair<>(PriceSortState.ASC, new Pair(str, "asc"));
        }
        if (i == 3) {
            return new Pair<>(PriceSortState.DESC, new Pair(str, "desc"));
        }
        throw new NoWhenBranchMatchedException();
    }
}
