package te;

import android.os.Build;
import android.text.TextUtils;
import androidx.core.util.Pair;
import anetwork.channel.statist.StatisticData;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams;
import com.alibaba.aliexpress.painter.exception.NoneNetWorkConnectException;
import com.alibaba.aliexpress.painter.exception.TNetConnectException;
import com.alibaba.aliexpress.painter.util.ImageRateUtil;
import com.alibaba.aliexpress.painter.util.NetWorkUtil;
import com.alibaba.aliexpress.painter.util.k;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f16112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ExecutorService f16113b;

    public final int a(ef.b bVar) {
        List<String> listG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-715014562")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-715014562", new Object[]{this, bVar})).intValue();
        }
        if (bVar == null || bVar.f13181g == null || (listG = g(bVar)) == null || listG.size() <= 0) {
            return -1;
        }
        String lowerCase = listG.get(0).toLowerCase();
        if (!TextUtils.isEmpty(lowerCase)) {
            return -1;
        }
        if (lowerCase.contains("tcp_mem_hit")) {
            return 1;
        }
        if (lowerCase.contains("tcp_hit")) {
            return 2;
        }
        return lowerCase.contains("tcp_miss") ? 3 : 0;
    }

    public final int b(ef.b bVar) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "650919312")) {
            return ((Integer) iSurgeon.surgeon$dispatch("650919312", new Object[]{this, bVar})).intValue();
        }
        if (bVar == null || bVar.f13181g == null) {
            return -1;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-76283555")) {
            str = (String) iSurgeon2.surgeon$dispatch("-76283555", new Object[]{this, bVar});
        } else {
            List<String> list = bVar.f13181g.get("cdn-type");
            if (list == null) {
                list = bVar.f13181g.get("Cdn-Type");
            }
            str = (list == null || list.isEmpty()) ? null : list.get(0);
        }
        if (TextUtils.isEmpty(str)) {
            List<String> listG = g(bVar);
            if (listG == null || listG.isEmpty()) {
                return -1;
            }
            str = listG.get(0);
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.contains("akamai")) {
            return 0;
        }
        if (lowerCase.contains("cloudfront")) {
            return 3;
        }
        if (lowerCase.contains("dirn")) {
            return 1;
        }
        return lowerCase.contains("cloudflare") ? 4 : -1;
    }

    public final String c(ef.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-525136017")) {
            return (String) iSurgeon.surgeon$dispatch("-525136017", new Object[]{this, bVar});
        }
        List<String> list = bVar.f13181g.get("content-type");
        if (list == null) {
            list = bVar.f13181g.get("Content-Type");
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    public final String d(ef.b bVar) {
        List<String> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1205079868")) {
            return (String) iSurgeon.surgeon$dispatch("1205079868", new Object[]{this, bVar});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1293413658")) {
            list = (List) iSurgeon2.surgeon$dispatch("-1293413658", new Object[]{this, bVar});
        } else {
            List<String> list2 = bVar.f13181g.get("x-cache-remote");
            list = list2 == null ? bVar.f13181g.get("X-Cache-Remote") : list2;
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public final String e(ef.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1185882172")) {
            return (String) iSurgeon.surgeon$dispatch("1185882172", new Object[]{this, bVar});
        }
        List<String> list = bVar.f13181g.get("traceid");
        if (list == null) {
            list = bVar.f13181g.get("Traceid");
        }
        if (list != null) {
            return list.get(0);
        }
        return null;
    }

    public final String f(ef.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1674079830")) {
            return (String) iSurgeon.surgeon$dispatch("-1674079830", new Object[]{this, bVar});
        }
        List<String> list = bVar.f13181g.get("via");
        if (list == null) {
            list = bVar.f13181g.get("Via");
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    public final List<String> g(ef.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-853564724")) {
            return (List) iSurgeon.surgeon$dispatch("-853564724", new Object[]{this, bVar});
        }
        List<String> list = bVar.f13181g.get("CF-Cache-Status");
        if (list == null) {
            list = bVar.f13181g.get("x-cache");
        }
        return list == null ? bVar.f13181g.get("X-Cache") : list;
    }

    public final void h(ef.b bVar, Throwable th2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "248978961")) {
            iSurgeon.surgeon$dispatch("248978961", new Object[]{this, bVar, th2, obj});
            return;
        }
        boolean z10 = ph0.c.b;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "456765054")) {
            iSurgeon2.surgeon$dispatch("456765054", new Object[]{this, bVar, th2, obj});
            return;
        }
        boolean z11 = th2 instanceof NoneNetWorkConnectException;
        h hVar = this.f16112a;
        if (!z11 || hVar.v()) {
            if (th2 != null) {
                k(bVar, false);
            }
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            String strA = c.a(th2);
            map.put("isConnected", String.valueOf(hVar.v()));
            map.put("originUrl", String.valueOf(bVar.A));
            String str = bVar.f13187m;
            if (str == null) {
                str = "http";
            }
            map.put("protocol", str);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(System.currentTimeMillis());
            String strReplaceAll = CodeInputView.EMPTY_TEXT;
            sb2.append(CodeInputView.EMPTY_TEXT);
            map.put(Log.FIELD_NAME_TIME, sb2.toString());
            map.put("network", NetWorkUtil.d());
            map.put("SDK", Build.VERSION.RELEASE);
            map.put("newNetwork", String.valueOf(bVar.f13191q));
            map.put("asyncNetwork", String.valueOf(bVar.f13192r));
            map.put("scene", String.valueOf(bVar.f13196v));
            map.put("page", String.valueOf(bVar.f13199y));
            map.put("enablePicThread", String.valueOf(bVar.f13184j));
            map.put("moreLevelMemoryFind", String.valueOf(bVar.B));
            map2.put("avifAlphaEnable", rh0.b.b() ? "true" : "false");
            if (!TextUtils.isEmpty(bVar.f13195u)) {
                map.put("area", bVar.f13195u);
                map2.put("area", bVar.f13195u);
            }
            if (!TextUtils.isEmpty(bVar.f13197w)) {
                map.put("tag", bVar.f13197w);
                map2.put("tag", bVar.f13197w);
            } else if (obj != null) {
                map2.put("target", obj.toString());
            }
            int iA = a(bVar);
            int iB = b(bVar);
            if (iA > 0) {
                map2.put("type", String.valueOf(iA));
            }
            if (iB >= 0) {
                map2.put("cdn", String.valueOf(iB));
            }
            if (bVar.b() != null) {
                for (Pair<String, String> pair : bVar.b()) {
                    if (pair != null) {
                        String str2 = pair.f1868a;
                        if (!TextUtils.isEmpty(str2)) {
                            String str3 = pair.f1869b;
                            if (!TextUtils.isEmpty(str3)) {
                                String str4 = str2;
                                String str5 = str3;
                                map2.put(str4, str5);
                                map.put(str4, str5);
                            }
                        }
                    }
                }
            }
            int i10 = bVar.f13193s;
            c cVarC = (i10 <= 0 || i10 / 100 == 2 || th2 != null) ? c.c(th2) : c.b(i10);
            map.put("errorCode", cVarC.toString());
            String property = System.getProperty("line.separator");
            if (map.size() > 0) {
                strReplaceAll = new JSONObject(map).toString().replaceAll(",", property);
            }
            map2.put("skip", String.valueOf(false));
            map2.put("info", strReplaceAll);
            map2.put("img_url", bVar.f13188n);
            map2.put("stack", strA);
            map2.put("type", cVarC.toString());
            map2.put("newRefactor", Boolean.toString(bVar.f13190p));
            if (th2 instanceof TNetConnectException) {
                map2.put("isDownloadReused", bVar.G ? "false" : "true");
                int i11 = ((TNetConnectException) th2).statusCode;
                map2.put("analysisErrorCode", String.valueOf(i11));
                map.put("analysisErrorCode", String.valueOf(i11));
            }
            StatisticData statisticData = bVar.f13185k;
            if (statisticData != null) {
                map2.put("requestId", String.valueOf(statisticData.falcoId));
            }
            if (com.alibaba.aliexpress.painter.util.c.d()) {
                l.c("Painter.OnTrackImageInfoImpl", map2.toString(), new Object[0]);
            }
            if (th2 != null) {
                hVar.x("IMAGE_DOWNLOAD_ERR", map2);
            } else {
                hVar.x("IMAGE_COMPRESS_ERR", map2);
            }
            bVar.a("isDownloadError", String.valueOf(th2 != null));
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-55908623")) {
                iSurgeon3.surgeon$dispatch("-55908623", new Object[]{this, bVar, Boolean.FALSE, obj});
            }
            cf.a aVarP = hVar.p();
            if (aVarP instanceof we.b) {
                bVar.a("retryOnFailure", String.valueOf(((we.b) aVarP).B()));
            } else {
                bVar.a("retryOnFailure", "false");
            }
        }
    }

    public final void i(ef.b bVar, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1444987688")) {
            iSurgeon.surgeon$dispatch("1444987688", new Object[]{this, bVar, obj});
        } else {
            boolean z10 = ph0.c.b;
            k(bVar, true);
        }
    }

    public final void j(ef.b bVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1978410128")) {
            iSurgeon.surgeon$dispatch("-1978410128", new Object[]{this, bVar, str});
            return;
        }
        if (bVar != null) {
            try {
                if (bVar.f13188n != null) {
                    HashMap map = new HashMap();
                    map.put("img_url", bVar.f13188n);
                    String[] strArrSplit = bVar.f13188n.split("_\\.");
                    if (strArrSplit.length == 2) {
                        map.put("rq_type", strArrSplit[1]);
                        String[] strArrSplit2 = strArrSplit[0].split("_");
                        if (strArrSplit2.length >= 2) {
                            String[] strArrSplit3 = strArrSplit2[strArrSplit2.length - 1].split("\\.");
                            if (strArrSplit3.length == 2) {
                                String str2 = strArrSplit3[0];
                                String[] strArrSplit4 = str2.split(SearchPageParams.KEY_QUERY);
                                if (strArrSplit4.length == 2) {
                                    str2 = strArrSplit4[0];
                                    map.put("rq_qt", strArrSplit4[1]);
                                }
                                String[] strArrSplit5 = str2.split("x");
                                if (strArrSplit5.length == 2) {
                                    map.put("rq_wd", strArrSplit5[0]);
                                    map.put("rq_ht", strArrSplit5[1]);
                                }
                            }
                        }
                    }
                    map.put("newRefactor", Boolean.toString(bVar.f13190p));
                    int i10 = bVar.C;
                    if (i10 != 0 && bVar.D != 0) {
                        map.put("imageWidth", String.valueOf(i10));
                        map.put("imageHeight", String.valueOf(bVar.D));
                    }
                    if (!TextUtils.isEmpty(str)) {
                        map.put("Content-Type", str);
                    }
                    this.f16112a.x("IMAGE_CDN_PARAMS", map);
                }
            } catch (Exception e10) {
                k.b(e10, new Object[0]);
            }
        }
    }

    public final void k(ef.b bVar, boolean z10) {
        long j10;
        String str;
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "458189553")) {
            iSurgeon.surgeon$dispatch("458189553", new Object[]{this, bVar, Boolean.valueOf(z10)});
            return;
        }
        if (bVar != null) {
            try {
                if (bVar.f13175a <= 0 || !ImageRateUtil.a(sh0.e.b)) {
                    return;
                }
                long j11 = bVar.f13194t;
                long j12 = bVar.f13179e;
                long j13 = j12 - bVar.f13178d;
                long j14 = bVar.f13176b - bVar.f13175a;
                if (j12 > 0) {
                    try {
                        j10 = bVar.f13180f - j12;
                    } catch (Exception e10) {
                        e = e10;
                    }
                } else {
                    j10 = 0;
                }
                HashMap map = new HashMap();
                String str2 = "false";
                map.put("avifAlphaEnable", rh0.b.b() ? "true" : "false");
                map.put("img_url", bVar.f13188n);
                map.put("originUrl", String.valueOf(bVar.A));
                map.put("ttfb", j14 > 0 ? String.valueOf(j14) : SplashScreen.track.spmD);
                map.put("size", j11 + CodeInputView.EMPTY_TEXT);
                map.put("downloaded", Boolean.toString(z10));
                map.put("protocol", TextUtils.isEmpty(bVar.f13187m) ? "http" : bVar.f13187m);
                map.put("downgrade", "false");
                map.put("skip", String.valueOf(false));
                map.put("hit", String.valueOf(bVar.f13200z));
                map.put("moreLevelMemoryFind", String.valueOf(bVar.B));
                map.put("newUrlProcessEnable", String.valueOf(true));
                map.put("newRefactor", Boolean.toString(bVar.f13190p));
                if (!TextUtils.isEmpty(bVar.f13197w)) {
                    map.put("tag", bVar.f13197w);
                }
                if (!TextUtils.isEmpty(bVar.f13199y)) {
                    map.put("page", bVar.f13199y);
                }
                if (!TextUtils.isEmpty(bVar.f13195u)) {
                    map.put("area", bVar.f13195u);
                }
                if (!TextUtils.isEmpty(bVar.f13198x)) {
                    map.put(AHESnapshotModel.KEY_BIZ_TYPE, bVar.f13198x);
                }
                int iA = a(bVar);
                int iB = b(bVar);
                if (iA > 0) {
                    map.put("type", String.valueOf(iA));
                }
                if (iB >= 0) {
                    map.put("cdn", String.valueOf(iB));
                }
                if (j10 >= 0) {
                    map.put("processTime", String.valueOf(j10));
                }
                if (j13 >= 0) {
                    map.put("ioTime", String.valueOf(j13));
                }
                long j15 = bVar.f13180f - bVar.f13175a;
                long j16 = 1;
                if (j15 == 0) {
                    j15 = 1;
                }
                if (j15 > 0) {
                    map.put(Log.FIELD_NAME_TIME, String.valueOf(j15));
                    map.put("loadTime", String.valueOf(j15));
                }
                if (!bVar.G && bVar.f13200z == 0) {
                    str2 = "true";
                }
                map.put("isDownloadReused", str2);
                long j17 = bVar.f13177c - bVar.f13175a;
                if (j17 != 0) {
                    j16 = j17;
                }
                if (j16 > 0) {
                    map.put("fastImgLoadTime", String.valueOf(j16));
                }
                String strC = c(bVar);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "537236886")) {
                    str = (String) iSurgeon2.surgeon$dispatch("537236886", new Object[]{this, bVar});
                } else {
                    List<String> listG = g(bVar);
                    str = (listG == null || listG.size() <= 0) ? null : listG.get(0);
                }
                String strD = d(bVar);
                String strF = f(bVar);
                if (!TextUtils.isEmpty(strC)) {
                    map.put("Content-Type", strC);
                }
                if (!TextUtils.isEmpty(str)) {
                    map.put("X-Cache", str);
                }
                if (!TextUtils.isEmpty(strD)) {
                    map.put("X-Cache-Remote", strD);
                }
                if (!TextUtils.isEmpty(strF)) {
                    map.put("Via", strF);
                }
                String strE = e(bVar);
                if (!TextUtils.isEmpty(strE)) {
                    map.put("traceID", strE);
                }
                int i11 = bVar.C;
                if (i11 != 0 && bVar.D != 0 && bVar.F != 0 && bVar.E != 0) {
                    map.put("imageWidth", String.valueOf(i11));
                    map.put("imageHeight", String.valueOf(bVar.D));
                    map.put("UIWidth", String.valueOf(bVar.E));
                    map.put("UIHeight", String.valueOf(bVar.F));
                }
                if (bVar.b() != null) {
                    for (Pair<String, String> pair : bVar.b()) {
                        if (pair != null) {
                            String str3 = pair.f1869b;
                            String str4 = pair.f1868a;
                            if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
                                map.put(str4, str3);
                            }
                        }
                    }
                }
                if (bVar.f13200z == 0) {
                    map.put("newNetwork", String.valueOf(bVar.f13191q));
                    map.put("asyncNetwork", String.valueOf(bVar.f13192r));
                }
                map.put("scene", String.valueOf(bVar.f13196v));
                map.put("cacheThreshold", String.valueOf(bVar.f13183i));
                map.put("cacheSizeLimit", String.valueOf(bVar.f13182h));
                map.put("enablePicThread", String.valueOf(bVar.f13184j));
                StatisticData statisticData = bVar.f13185k;
                if (statisticData != null) {
                    map.put("requestId", String.valueOf(statisticData.falcoId));
                }
                this.f16112a.x("IMAGE_LOAD_RT", map);
                j(bVar, strC);
                if (com.alibaba.aliexpress.painter.util.c.d()) {
                    l.a("Painter.OnTrackImageInfoImpl", map.toString(), new Object[0]);
                    return;
                }
                return;
            } catch (Exception e11) {
                e = e11;
                i10 = 0;
            }
            k.b(e, new Object[i10]);
        }
    }
}
