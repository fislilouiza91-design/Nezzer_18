package com.uc.webview.stats;

import com.alibaba.aliexpress.android.search.core.net.datasource.bean.SearchPageParams;
import com.iap.ac.android.rpc.constant.BodyFields;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q0 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        long jA = h2.a(map, "t3", 0L);
        long jA2 = h2.a(map, "t3n", 0L);
        long jA3 = h2.a(map, "blob", 0L);
        String str = (String) map.get("ph");
        if (str == null) {
            str = "";
        }
        String str2 = (String) map.get("src");
        if (str2 == null) {
            str2 = "";
        }
        long jA4 = h2.a(map, "nt", 0L);
        long jA5 = h2.a(map, "errt", 0L);
        long jA6 = h2.a(map, "errc", 0L);
        long jA7 = h2.a(map, "erre", 0L);
        long jA8 = h2.a(map, "ket", 0L);
        long jA9 = h2.a(map, "kec", 0L);
        long jA10 = h2.a(map, "kee", 0L);
        long jA11 = h2.a(map, "cv", 0L);
        long jA12 = h2.a(map, "tm", 0L);
        long jA13 = h2.a(map, "td", 0L);
        long jA14 = h2.a(map, "tdn", 0L);
        long jA15 = h2.a(map, "pr", 0L);
        long jA16 = h2.a(map, "dur", 0L);
        long jA17 = h2.a(map, "pd", 0L);
        long jA18 = h2.a(map, "sc", 0L);
        long jA19 = h2.a(map, SearchPageParams.KEY_ST, 0L);
        long jA20 = h2.a(map, "bc", 0L);
        long jA21 = h2.a(map, "bt", 0L);
        long jA22 = h2.a(map, "pt", 0L);
        long jA23 = h2.a(map, "t0", 0L);
        long jA24 = h2.a(map, "gcf", 0L);
        long jA25 = h2.a(map, "bk", 0L);
        long jA26 = h2.a(map, "ap", 0L);
        long jA27 = h2.a(map, "mss", 0L);
        long jA28 = h2.a(map, "ctr", 0L);
        long jA29 = h2.a(map, "at", 0L);
        long jA30 = h2.a(map, "mt", 0L);
        long jA31 = h2.a(map, "aty", 0L);
        long jA32 = h2.a(map, "lp", 0L);
        long jA33 = h2.a(map, "fr", 0L);
        String str3 = (String) map.get("ver");
        String str4 = str3 == null ? "" : str3;
        long jA34 = h2.a(map, "rhp", 0L);
        long jA35 = h2.a(map, "ucf", 0L);
        long jA36 = h2.a(map, "tp", 0L);
        long jA37 = h2.a(map, BodyFields.TS, 0L);
        long jA38 = h2.a(map, "tpp", 0L);
        long jA39 = h2.a(map, "tpp2", 0L);
        long jA40 = h2.a(map, "dl", 0L);
        long jA41 = h2.a(map, "vm", 0L);
        long jA42 = h2.a(map, "sf", 0L);
        long jA43 = h2.a(map, "se", 0L);
        long jA44 = h2.a(map, "af", 0L);
        long jA45 = h2.a(map, "ef", 0L);
        long jA46 = h2.a(map, "cf", 0L);
        long jA47 = h2.a(map, "ef1", 0L);
        long jA48 = h2.a(map, "cf1", 0L);
        long jA49 = h2.a(map, "lw", 0L);
        long jA50 = h2.a(map, "lh", 0L);
        long jA51 = h2.a(map, "adt", 0L);
        long jA52 = h2.a(map, "adtd", 0L);
        long jA53 = h2.a(map, "rt", 0L);
        long jA54 = h2.a(map, "bc2", 0L);
        long jA55 = h2.a(map, "bt2", 0L);
        long jA56 = h2.a(map, "upr", 0L);
        long jA57 = h2.a(map, "upt", 0L);
        long jA58 = h2.a(map, "csv", 0L);
        long jA59 = h2.a(map, "csv1", 0L);
        long jA60 = h2.a(map, "usm", 0L);
        long jA61 = h2.a(map, "udmc", 0L);
        long jA62 = h2.a(map, "pl", 0L);
        long jA63 = h2.a(map, "wt", 0L);
        long jA64 = h2.a(map, "efc", 0L);
        long jA65 = h2.a(map, "efct", 0L);
        long jA66 = h2.a(map, "jsc", 0L);
        long jA67 = h2.a(map, "th", 0L);
        long jA68 = h2.a(map, "ce", 0L);
        long jA69 = h2.a(map, "hb", 0L);
        long jA70 = h2.a(map, "hbr", 0L);
        long jA71 = h2.a(map, "el", 0L);
        long jA72 = h2.a(map, "cl", 0L);
        long jA73 = h2.a(map, "ef3", 0L);
        long jA74 = h2.a(map, "cf3", 0L);
        long jA75 = h2.a(map, "sd", 0L);
        long jA76 = h2.a(map, "sd2", 0L);
        long jA77 = h2.a(map, "ib", 0L);
        String str5 = (String) map.get("bid");
        String str6 = str5 == null ? "" : str5;
        long jA78 = h2.a(map, "unca", 0L);
        long jA79 = h2.a(map, "jsf", 0L);
        long jA80 = h2.a(map, "cvc", 0L);
        long jA81 = h2.a(map, "nafr", 0L);
        String str7 = (String) map.get("fd");
        String str8 = str7 == null ? "" : str7;
        long jA82 = h2.a(map, "mini", 0L);
        long jA83 = h2.a(map, "fbm", 0L);
        long jA84 = h2.a(map, "kp", 0L);
        long jA85 = h2.a(map, "ef2", 0L);
        long jA86 = h2.a(map, "sc2", 0L);
        long jA87 = h2.a(map, "psmt", 0L);
        long jA88 = h2.a(map, "prd", 0L);
        String str9 = (String) map.get("pu");
        return new p0(jA, jA2, jA3, str, str2, jA4, jA5, jA6, jA7, jA8, jA9, jA10, jA11, jA12, jA13, jA14, jA15, jA16, jA17, jA18, jA19, jA20, jA21, jA22, jA23, jA24, jA25, jA26, jA27, jA28, jA29, jA30, jA31, jA32, jA33, str4, jA34, jA35, jA36, jA37, jA38, jA39, jA40, jA41, jA42, jA43, jA44, jA45, jA46, jA47, jA48, jA49, jA50, jA51, jA52, jA53, jA54, jA55, jA56, jA57, jA58, jA59, jA60, jA61, jA62, jA63, jA64, jA65, jA66, jA67, jA68, jA69, jA70, jA71, jA72, jA73, jA74, jA75, jA76, jA77, str6, jA78, jA79, jA80, jA81, str8, jA82, jA83, jA84, jA85, jA86, jA87, jA88, str9 != null ? str9 : "", h2.a(map, "jref", 0L), h2.a(map, "fh", 0L));
    }
}
