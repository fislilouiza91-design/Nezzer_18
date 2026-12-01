package i8;

import android.app.Activity;
import android.text.TextUtils;
import com.alibaba.aliexpress.android.search.activate.bean.LocalSearchHistoryItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f14002a;

    public static void a(Activity activity, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1976261326")) {
            iSurgeon.surgeon$dispatch("1976261326", new Object[]{activity, str, str2});
            return;
        }
        try {
            ib0.a.c().B(d(str, str2));
            ib0.a.c().B(e(str, str2));
        } catch (Exception e10) {
            l.d("RecentViewedUtil", e10, new Object[0]);
        }
    }

    public static LocalSearchHistoryItem b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "858867449")) {
            return (LocalSearchHistoryItem) iSurgeon.surgeon$dispatch("858867449", new Object[]{str});
        }
        LocalSearchHistoryItem localSearchHistoryItem = new LocalSearchHistoryItem();
        localSearchHistoryItem.keyWord = str;
        try {
            String[] strArrSplit = str.split("\\|-f-\\|");
            if (strArrSplit.length > 0) {
                localSearchHistoryItem.keyWord = strArrSplit[0];
            } else {
                localSearchHistoryItem.keyWord = str;
            }
            if (strArrSplit.length > 1) {
                localSearchHistoryItem.catId = strArrSplit[1];
            }
            if (strArrSplit.length > 2) {
                localSearchHistoryItem.catName = strArrSplit[2];
            }
            if (strArrSplit.length > 3) {
                localSearchHistoryItem.type = strArrSplit[3];
            }
            if (strArrSplit.length > 4) {
                localSearchHistoryItem.action = strArrSplit[4];
            }
            if (strArrSplit.length > 5) {
                localSearchHistoryItem.icon = strArrSplit[5];
                return localSearchHistoryItem;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return localSearchHistoryItem;
    }

    public static String c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1135978220")) {
            return (String) iSurgeon.surgeon$dispatch("-1135978220", new Object[]{str});
        }
        return (str == null || str.isEmpty()) ? "CACHE_RECENTLY_SEARCH" : "CACHE_RECENTLY_SEARCH_shop_".concat(str);
    }

    public static String d(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "266078090")) {
            return (String) iSurgeon.surgeon$dispatch("266078090", new Object[]{str, str2});
        }
        return e.f14003a.b(str2) ? android.taobao.windvane.embed.a.c("CACHE_RECENTLY_SEARCH_", str2) : c(str);
    }

    public static String e(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "682866898")) {
            return (String) iSurgeon.surgeon$dispatch("682866898", new Object[]{str, str2});
        }
        if (e.f14003a.b(str2)) {
            return android.taobao.windvane.embed.a.c("CACHE_RECENTLY_SEARCH_FOR_SEARCH_", str2);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-420656036")) {
            return (String) iSurgeon2.surgeon$dispatch("-420656036", new Object[]{str});
        }
        return (str == null || str.isEmpty()) ? "CACHE_RECENTLY_SEARCH_FOR_SEARCH" : "CACHE_RECENTLY_SEARCH_FOR_SEARCH_shop_".concat(str);
    }

    public static boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1910727709")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1910727709", new Object[0])).booleanValue();
        }
        if (f14002a == null) {
            f14002a = ib0.a.c().n("ENABLE_PRODUCT_IMAGE", "false");
        }
        return TextUtils.equals("true", f14002a);
    }

    public static List<LocalSearchHistoryItem> g(int i10, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1207754717")) {
            return (List) iSurgeon.surgeon$dispatch("1207754717", new Object[]{Integer.valueOf(i10), str, str2});
        }
        ArrayList arrayList = new ArrayList(i10);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-646961333")) {
            iSurgeon2.surgeon$dispatch("-646961333", new Object[]{Integer.valueOf(i10), str, str2});
        } else {
            try {
                if (!ib0.a.c().a("CACHE_FOR_TRANSFER", false)) {
                    ArrayList<String> arrayListQ = ib0.a.c().q(i10, d(str, str2));
                    if (arrayListQ != null && !arrayListQ.isEmpty()) {
                        HashMap map = new HashMap();
                        for (String str3 : arrayListQ) {
                            map.put("query", str3);
                            map.put(str3, str3);
                            ib0.a.c().y(e(str, str2), str3, map);
                        }
                    }
                    ib0.a.c().u("CACHE_FOR_TRANSFER", true);
                }
            } catch (Exception unused) {
            }
        }
        try {
            if (f()) {
                ArrayList<Map> arrayListJ = ib0.a.c().j(e(str, str2));
                if (arrayListJ != null) {
                    for (Map map2 : arrayListJ) {
                        LocalSearchHistoryItem localSearchHistoryItemB = b((String) map2.get("query"));
                        localSearchHistoryItemB.imageUrl = (String) map2.get("image_url");
                        arrayList.add(localSearchHistoryItemB);
                    }
                }
            } else {
                ArrayList arrayListQ2 = ib0.a.c().q(i10, d(str, str2));
                if (arrayListQ2 != null) {
                    Iterator it = arrayListQ2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(b((String) it.next()));
                    }
                }
            }
        } catch (Exception unused2) {
        }
        return arrayList;
    }

    public static List h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1014365927") ? (List) iSurgeon.surgeon$dispatch("1014365927", new Object[]{10, str}) : g(10, str, null);
    }

    public static ArrayList i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1421102346")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("1421102346", new Object[]{str, 2, null});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-456736300")) {
            return (ArrayList) iSurgeon2.surgeon$dispatch("-456736300", new Object[]{str, 2, null, null});
        }
        ArrayList arrayListQ = ib0.a.c().q(20, d(null, null));
        if (arrayListQ == null || arrayListQ.size() <= 0) {
            return arrayListQ;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < arrayListQ.size(); i10++) {
            if (((String) arrayListQ.get(i10)).contains(str) && i10 < 2) {
                arrayList.add((String) arrayListQ.get(i10));
            }
        }
        return arrayList;
    }

    public static void j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1309750766")) {
            iSurgeon.surgeon$dispatch("1309750766", new Object[]{str});
        } else {
            ib0.a.c().A("ENABLE_PRODUCT_IMAGE", str);
            f14002a = str;
        }
    }
}
