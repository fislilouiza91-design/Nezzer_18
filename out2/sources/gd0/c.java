package gd0;

import android.text.TextUtils;
import android.widget.TextView;
import cd0.k;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.monitor.requestmonitor.AERequestPerformanceModel;
import com.aliexpress.service.utils.x;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.util.MD5Util;
import ec.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a;

    @NotNull
    public static final d b;
    public static final boolean c;
    public static final int d;

    static {
        boolean zBooleanValue;
        boolean zEquals;
        int iF;
        c cVar = new c();
        a = cVar;
        b = new d();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-819531426")) {
            zBooleanValue = ((Boolean) iSurgeon.surgeon$dispatch("-819531426", new Object[]{cVar})).booleanValue();
        } else {
            try {
                boolean zA = ib0.a.c().a("global_first_open_after_install", true);
                boolean zA2 = ib0.a.c().a("ete_statistic_enable_monitor", zA);
                Map configs = OrangeConfig.getInstance().getConfigs("ete_statistic");
                if (configs == null || configs.isEmpty() || configs.get("enable_monitor") == null) {
                    com.aliexpress.module.launcher.monitor.util.a.b("PageRequestMonitor", i.l(Boolean.valueOf(zA2), "getEnableMonitor, spValue: "), new Object[0]);
                    zEquals = zA2;
                } else {
                    com.aliexpress.module.launcher.monitor.util.a.b("PageRequestMonitor", i.l(configs, "getEnableMonitor, configValue: "), new Object[0]);
                    zEquals = "true".equals(configs.get("enable_monitor"));
                }
                com.aliexpress.module.launcher.monitor.util.a.b("PageRequestMonitor", "getEnableMonitor, isFirstOpen: " + zA + ", finalResult: " + zEquals, new Object[0]);
                zBooleanValue = zEquals;
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                zBooleanValue = false;
            }
        }
        c = zBooleanValue;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "82047030")) {
            iF = ((Integer) iSurgeon2.surgeon$dispatch("82047030", new Object[]{a})).intValue();
        } else {
            iF = 100;
            try {
                iF = ib0.a.c().f("ete_statistic_max_num", 100);
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
            }
        }
        d = iF;
        OrangeConfig.getInstance().registerListener(new String[]{"ete_statistic"}, new b(), true);
    }

    public static void r(String str, Map map) {
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "920587850")) {
            iSurgeon.surgeon$dispatch("920587850", new Object[]{str, map});
            return;
        }
        if ("ete_statistic".equals(str)) {
            Map configs = OrangeConfig.getInstance().getConfigs(str);
            com.aliexpress.module.launcher.monitor.util.a.b("PageRequestMonitor", i.l(configs, "init, onConfigUpdate, map: "), new Object[0]);
            if (configs == null || configs.isEmpty()) {
                return;
            }
            if (configs.get("enable_monitor") != null) {
                ib0.a.c().u("ete_statistic_enable_monitor", "true".equals(configs.get("enable_monitor")));
            }
            if (configs.get("track_max_one_page") != null) {
                String str2 = (String) configs.get("track_max_one_page");
                int iIntValue = 100;
                if (str2 != null && (numH = s.h(str2)) != null) {
                    iIntValue = numH.intValue();
                }
                ib0.a.c().w("ete_statistic_max_num", iIntValue);
            }
        }
    }

    @Override // gd0.a
    public final void a(@Nullable String str, @Nullable l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "714981755")) {
            iSurgeon.surgeon$dispatch("714981755", new Object[]{this, str, lVar, Boolean.FALSE});
        } else {
            b(str, lVar, null);
        }
    }

    @Override // gd0.a
    public final void b(@Nullable String str, @Nullable l lVar, @Nullable LinkedHashMap linkedHashMap) {
        Object next;
        f fVar;
        Object next2;
        Object next3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "963613866")) {
            iSurgeon.surgeon$dispatch("963613866", new Object[]{this, str, lVar, Boolean.FALSE, linkedHashMap});
            return;
        }
        if (!c || str == null) {
            return;
        }
        List<f> list = b.a().get(str);
        String str2 = linkedHashMap == null ? null : (String) linkedHashMap.get("uniqueSeed");
        if (str2 != null && str2.length() > 0) {
            if (list == null) {
                fVar = null;
            } else {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                    f fVar2 = (f) next2;
                    if (fVar2 != null && i.a(fVar2.r(), MD5Util.md5(str2))) {
                        break;
                    }
                }
                fVar = (f) next2;
            }
            if (fVar == null) {
                if (list == null) {
                    fVar = null;
                } else {
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it2.next();
                        f fVar3 = (f) next3;
                        if (fVar3 != null && fVar3.o() == null) {
                            break;
                        }
                    }
                    fVar = (f) next3;
                }
                if (fVar == null) {
                    return;
                }
            }
        } else {
            if (list == null) {
                fVar = null;
            } else {
                Iterator<T> it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                    f fVar4 = (f) next;
                    if (fVar4 != null && fVar4.r() == null && fVar4.o() == null) {
                        break;
                    }
                }
                fVar = (f) next;
            }
            if (fVar == null) {
                return;
            }
        }
        if (fVar.j() < 0) {
            fVar.E(k.a.a());
            if (fVar.c() < 0 && fVar.m() > 0) {
                fVar.t(fVar.j() - fVar.m());
            }
        }
        fVar.N(lVar == null ? null : lVar.n);
        fVar.I(lVar == null ? null : lVar.o);
        fVar.z(lVar == null ? null : Long.valueOf(lVar.i).toString());
        fVar.H(lVar == null ? null : Long.valueOf(lVar.j).toString());
        fVar.C(lVar == null ? null : Long.valueOf(lVar.k).toString());
        fVar.A(lVar == null ? null : lVar.a);
        fVar.y(lVar != null ? lVar.c : null);
        long j = lVar == null ? 0L : lVar.w;
        if (j > 0) {
            fVar.L(String.valueOf(j));
        }
        long j2 = lVar == null ? 0L : lVar.x;
        if (j2 > 0) {
            fVar.B(String.valueOf(j2));
        }
        fVar.R(Boolean.FALSE);
    }

    @Override // gd0.a
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1798678605")) {
            iSurgeon.surgeon$dispatch("1798678605", new Object[]{this, "ProductList"});
        } else if (c) {
            s("ProductList", false);
        }
    }

    @Override // gd0.a
    public final void d(@Nullable String str, @Nullable LinkedHashMap linkedHashMap, boolean z) {
        Object next;
        f fVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "396117189")) {
            iSurgeon.surgeon$dispatch("396117189", new Object[]{this, str, Boolean.valueOf(z), linkedHashMap});
            return;
        }
        if (!c || str == null) {
            return;
        }
        d dVar = b;
        if (dVar.a().get(str) == null) {
            dVar.a().put(str, Collections.synchronizedList(new ArrayList()));
        }
        List<f> list = dVar.a().get(str);
        if (list == null) {
            fVar = null;
        } else {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                f fVar2 = (f) next;
                if (fVar2 != null && fVar2.o() == null) {
                    break;
                }
            }
            fVar = (f) next;
        }
        k kVar = k.a;
        if (z && fVar != null) {
            fVar.K(kVar.a());
            return;
        }
        long jA = kVar.a();
        f fVar3 = new f(str);
        fVar3.J(jA);
        String str2 = linkedHashMap != null ? (String) linkedHashMap.get("uniqueSeed") : null;
        if (str2 != null && str2.length() > 0) {
            fVar3.Q(MD5Util.md5(str2));
        }
        if (list == null) {
            return;
        }
        list.add(fVar3);
    }

    @Override // gd0.a
    public final void e(@Nullable String str, @Nullable String str2, @Nullable Map map, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1030992202")) {
            iSurgeon.surgeon$dispatch("-1030992202", new Object[]{this, str, map, Boolean.valueOf(z), str2});
        } else {
            n(str, map, z, str2, null);
        }
    }

    @Override // gd0.a
    public final void f(@NotNull AERequestPerformanceModel aERequestPerformanceModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1010076568")) {
            iSurgeon.surgeon$dispatch("-1010076568", new Object[]{this, aERequestPerformanceModel});
            return;
        }
        i.f(aERequestPerformanceModel, "model");
        if (c) {
            try {
                Map<String, String> trackData = aERequestPerformanceModel.toTrackData();
                if (!TextUtils.isEmpty(trackData.get("traceId")) && !TextUtils.isEmpty(trackData.get("allDataTime")) && !TextUtils.isEmpty(trackData.get("bizTag"))) {
                    a.t(trackData);
                    String pageName = aERequestPerformanceModel.getPageName();
                    if (pageName == null) {
                        pageName = aERequestPerformanceModel.getBizTag();
                    }
                    ke.i.t(pageName, "ete_full_link_time_statistic", trackData);
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    @Override // gd0.a
    public final void g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1980426192")) {
            iSurgeon.surgeon$dispatch("1980426192", new Object[]{this, str, Boolean.FALSE});
        } else if (c) {
            s(str, false);
        }
    }

    @Override // gd0.a
    public final void h(@Nullable String str, long j, @Nullable l lVar) {
        List<Long> listK;
        ISurgeon iSurgeon = $surgeonFlag;
        f fVar = null;
        Object obj = null;
        if (InstrumentAPI.support(iSurgeon, "-901975864")) {
            iSurgeon.surgeon$dispatch("-901975864", new Object[]{this, str, Long.valueOf(j), lVar, null});
            return;
        }
        if (!c || str == null) {
            return;
        }
        List<f> list = b.a().get(str);
        if (list != null) {
            for (Object obj2 : list) {
                f fVar2 = (f) obj2;
                if (fVar2 != null && fVar2.r() == null && (fVar2.o() == null || ((listK = fVar2.k()) != null && (!listK.isEmpty())))) {
                    obj = obj2;
                    break;
                }
            }
            fVar = (f) obj;
        }
        if (fVar == null) {
            return;
        }
        k kVar = k.a;
        fVar.E(kVar.a());
        fVar.h().add(Long.valueOf(kVar.a()));
        if (lVar != null) {
            fVar.N(lVar.n);
            fVar.I(lVar.o);
            fVar.z(Long.valueOf(lVar.i).toString());
            fVar.H(Long.valueOf(lVar.j).toString());
            fVar.C(Long.valueOf(lVar.k).toString());
            fVar.A(lVar.a);
            fVar.y(lVar.c);
            long j2 = lVar.w;
            if (j2 > 0) {
                fVar.L(String.valueOf(j2));
            }
            long j3 = lVar.x;
            if (j3 > 0) {
                fVar.B(String.valueOf(j3));
            }
        }
        fVar.F(j);
        List<Long> listK2 = fVar.k();
        if (listK2 == null) {
            return;
        }
        listK2.add(Long.valueOf(j));
    }

    @Override // gd0.a
    public final void i(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1033714564")) {
            iSurgeon.surgeon$dispatch("1033714564", new Object[]{this, str});
        } else {
            if (!c || str == null) {
                return;
            }
            s(str, true);
        }
    }

    @Override // gd0.a
    public final void j(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-548052158")) {
            iSurgeon.surgeon$dispatch("-548052158", new Object[]{this, str});
            return;
        }
        if (!c || str == null) {
            return;
        }
        d dVar = b;
        if (dVar.a().get(str) == null) {
            dVar.a().put(str, Collections.synchronizedList(new ArrayList()));
        }
    }

    @Override // gd0.a
    public final void k(@NotNull String str, @NotNull String str2, @Nullable Long l, @Nullable LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1716814571")) {
            iSurgeon.surgeon$dispatch("-1716814571", new Object[]{this, str, str2, l, linkedHashMap});
            return;
        }
        i.f(str, "pageName");
        i.f(str2, "ttiTime");
        if (c) {
            LinkedHashMap linkedHashMapD = ag0.i.d("bizTag", str, "ttiTime", str2);
            String strG = tg0.e.q().g();
            i.e(strG, "getInstance().countryCode");
            linkedHashMapD.put("shipTo", strG);
            if (l != null) {
                linkedHashMapD.put("dataSize", l.toString());
            }
            if (linkedHashMap != null) {
                String str3 = (String) linkedHashMap.get("apm");
                if (str3 != null) {
                    linkedHashMapD.put("apm", str3);
                }
                String jSONString = JSON.toJSONString(linkedHashMap);
                i.e(jSONString, "toJSONString(it)");
                linkedHashMapD.put("bizData", jSONString);
            }
            ke.i.t(str, "page_tti_time_statistic", linkedHashMapD);
        }
    }

    @Override // gd0.a
    public final void l(@NotNull String str, @NotNull String str2, @Nullable Map<String, String> map) {
        Double dF;
        Double dF2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "791043393")) {
            iSurgeon.surgeon$dispatch("791043393", new Object[]{this, str, str2, map});
            return;
        }
        i.f(str2, "traceId");
        if (c) {
            try {
                List<f> list = b.a().get(str);
                Object obj = null;
                f fVar = null;
                if (list != null) {
                    for (Object obj2 : list) {
                        f fVar2 = (f) obj2;
                        if (fVar2 != null && i.a(fVar2.o(), str2)) {
                            obj = obj2;
                            break;
                        }
                    }
                    fVar = (f) obj;
                }
                if (fVar == null) {
                    return;
                }
                if (map != null) {
                    long jDoubleValue = -1;
                    if (map.get("TTI") != null) {
                        String str3 = map.get("TTI");
                        fVar.O((str3 == null || (dF2 = s.f(str3)) == null) ? -1L : (long) dF2.doubleValue());
                    }
                    if (map.get("apm") != null) {
                        String str4 = map.get("apm");
                        if (str4 != null && (dF = s.f(str4)) != null) {
                            jDoubleValue = (long) dF.doubleValue();
                        }
                        fVar.u(jDoubleValue);
                    }
                    Map<String, String> mapI = fVar.i();
                    if (mapI != null) {
                        mapI.putAll(map);
                    }
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    @Override // gd0.a
    public final void m(@Nullable String str, @Nullable Map<String, String> map, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1924712428")) {
            iSurgeon.surgeon$dispatch("1924712428", new Object[]{this, str, map, Boolean.valueOf(z)});
        } else {
            e(str, null, map, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01d2 A[Catch: all -> 0x0099, TryCatch #0 {all -> 0x0099, blocks: (B:10:0x003a, B:88:0x013c, B:93:0x014b, B:95:0x0153, B:97:0x015b, B:99:0x0169, B:101:0x0171, B:103:0x0179, B:104:0x0185, B:108:0x0191, B:128:0x01d2, B:130:0x01da, B:111:0x019c, B:113:0x01a3, B:115:0x01a9, B:120:0x01b9, B:127:0x01ce, B:123:0x01c3, B:126:0x01ca, B:118:0x01b3, B:131:0x01e6, B:149:0x0228, B:151:0x0230, B:153:0x023c, B:157:0x0248, B:171:0x027a, B:170:0x0274, B:180:0x0296, B:179:0x0290, B:196:0x02c2, B:189:0x02ae, B:192:0x02b7, B:195:0x02be, B:200:0x02cb, B:211:0x02eb, B:204:0x02d7, B:207:0x02e0, B:210:0x02e7, B:212:0x02ee, B:184:0x02a0, B:175:0x0284, B:166:0x0268, B:160:0x0258, B:162:0x025e, B:134:0x01ed, B:137:0x01f8, B:140:0x01ff, B:141:0x0203, B:145:0x0219, B:148:0x0221, B:144:0x0215, B:91:0x0145, B:67:0x00f8, B:68:0x00fe, B:70:0x0104, B:72:0x010d, B:74:0x0113, B:76:0x011b, B:85:0x0135, B:78:0x0123, B:81:0x012a, B:17:0x005a, B:46:0x00b6, B:47:0x00bc, B:49:0x00c2, B:51:0x00cb, B:53:0x00d3, B:62:0x00ed, B:55:0x00db, B:58:0x00e2, B:21:0x0064, B:22:0x006b, B:24:0x0071, B:26:0x007a, B:28:0x0088, B:30:0x0090, B:42:0x00ae, B:35:0x009c, B:38:0x00a3, B:13:0x004b), top: B:216:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:130:0x01da A[Catch: all -> 0x0099, TryCatch #0 {all -> 0x0099, blocks: (B:10:0x003a, B:88:0x013c, B:93:0x014b, B:95:0x0153, B:97:0x015b, B:99:0x0169, B:101:0x0171, B:103:0x0179, B:104:0x0185, B:108:0x0191, B:128:0x01d2, B:130:0x01da, B:111:0x019c, B:113:0x01a3, B:115:0x01a9, B:120:0x01b9, B:127:0x01ce, B:123:0x01c3, B:126:0x01ca, B:118:0x01b3, B:131:0x01e6, B:149:0x0228, B:151:0x0230, B:153:0x023c, B:157:0x0248, B:171:0x027a, B:170:0x0274, B:180:0x0296, B:179:0x0290, B:196:0x02c2, B:189:0x02ae, B:192:0x02b7, B:195:0x02be, B:200:0x02cb, B:211:0x02eb, B:204:0x02d7, B:207:0x02e0, B:210:0x02e7, B:212:0x02ee, B:184:0x02a0, B:175:0x0284, B:166:0x0268, B:160:0x0258, B:162:0x025e, B:134:0x01ed, B:137:0x01f8, B:140:0x01ff, B:141:0x0203, B:145:0x0219, B:148:0x0221, B:144:0x0215, B:91:0x0145, B:67:0x00f8, B:68:0x00fe, B:70:0x0104, B:72:0x010d, B:74:0x0113, B:76:0x011b, B:85:0x0135, B:78:0x0123, B:81:0x012a, B:17:0x005a, B:46:0x00b6, B:47:0x00bc, B:49:0x00c2, B:51:0x00cb, B:53:0x00d3, B:62:0x00ed, B:55:0x00db, B:58:0x00e2, B:21:0x0064, B:22:0x006b, B:24:0x0071, B:26:0x007a, B:28:0x0088, B:30:0x0090, B:42:0x00ae, B:35:0x009c, B:38:0x00a3, B:13:0x004b), top: B:216:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00db A[Catch: all -> 0x0099, TryCatch #0 {all -> 0x0099, blocks: (B:10:0x003a, B:88:0x013c, B:93:0x014b, B:95:0x0153, B:97:0x015b, B:99:0x0169, B:101:0x0171, B:103:0x0179, B:104:0x0185, B:108:0x0191, B:128:0x01d2, B:130:0x01da, B:111:0x019c, B:113:0x01a3, B:115:0x01a9, B:120:0x01b9, B:127:0x01ce, B:123:0x01c3, B:126:0x01ca, B:118:0x01b3, B:131:0x01e6, B:149:0x0228, B:151:0x0230, B:153:0x023c, B:157:0x0248, B:171:0x027a, B:170:0x0274, B:180:0x0296, B:179:0x0290, B:196:0x02c2, B:189:0x02ae, B:192:0x02b7, B:195:0x02be, B:200:0x02cb, B:211:0x02eb, B:204:0x02d7, B:207:0x02e0, B:210:0x02e7, B:212:0x02ee, B:184:0x02a0, B:175:0x0284, B:166:0x0268, B:160:0x0258, B:162:0x025e, B:134:0x01ed, B:137:0x01f8, B:140:0x01ff, B:141:0x0203, B:145:0x0219, B:148:0x0221, B:144:0x0215, B:91:0x0145, B:67:0x00f8, B:68:0x00fe, B:70:0x0104, B:72:0x010d, B:74:0x0113, B:76:0x011b, B:85:0x0135, B:78:0x0123, B:81:0x012a, B:17:0x005a, B:46:0x00b6, B:47:0x00bc, B:49:0x00c2, B:51:0x00cb, B:53:0x00d3, B:62:0x00ed, B:55:0x00db, B:58:0x00e2, B:21:0x0064, B:22:0x006b, B:24:0x0071, B:26:0x007a, B:28:0x0088, B:30:0x0090, B:42:0x00ae, B:35:0x009c, B:38:0x00a3, B:13:0x004b), top: B:216:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0123 A[Catch: all -> 0x0099, TryCatch #0 {all -> 0x0099, blocks: (B:10:0x003a, B:88:0x013c, B:93:0x014b, B:95:0x0153, B:97:0x015b, B:99:0x0169, B:101:0x0171, B:103:0x0179, B:104:0x0185, B:108:0x0191, B:128:0x01d2, B:130:0x01da, B:111:0x019c, B:113:0x01a3, B:115:0x01a9, B:120:0x01b9, B:127:0x01ce, B:123:0x01c3, B:126:0x01ca, B:118:0x01b3, B:131:0x01e6, B:149:0x0228, B:151:0x0230, B:153:0x023c, B:157:0x0248, B:171:0x027a, B:170:0x0274, B:180:0x0296, B:179:0x0290, B:196:0x02c2, B:189:0x02ae, B:192:0x02b7, B:195:0x02be, B:200:0x02cb, B:211:0x02eb, B:204:0x02d7, B:207:0x02e0, B:210:0x02e7, B:212:0x02ee, B:184:0x02a0, B:175:0x0284, B:166:0x0268, B:160:0x0258, B:162:0x025e, B:134:0x01ed, B:137:0x01f8, B:140:0x01ff, B:141:0x0203, B:145:0x0219, B:148:0x0221, B:144:0x0215, B:91:0x0145, B:67:0x00f8, B:68:0x00fe, B:70:0x0104, B:72:0x010d, B:74:0x0113, B:76:0x011b, B:85:0x0135, B:78:0x0123, B:81:0x012a, B:17:0x005a, B:46:0x00b6, B:47:0x00bc, B:49:0x00c2, B:51:0x00cb, B:53:0x00d3, B:62:0x00ed, B:55:0x00db, B:58:0x00e2, B:21:0x0064, B:22:0x006b, B:24:0x0071, B:26:0x007a, B:28:0x0088, B:30:0x0090, B:42:0x00ae, B:35:0x009c, B:38:0x00a3, B:13:0x004b), top: B:216:0x003a }] */
    @Override // gd0.a
    public final void n(@Nullable String str, @Nullable Map<String, String> map, boolean z, @Nullable String str2, @Nullable Long l) {
        Object next;
        f fVar;
        Object next2;
        List<Long> listK;
        String str3;
        Long lI;
        String str4;
        Long lI2;
        Long lI3;
        Object next3;
        List<Long> listK2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2018223371")) {
            iSurgeon.surgeon$dispatch("-2018223371", new Object[]{this, str, map, Boolean.valueOf(z), str2, l});
            return;
        }
        if (!c || str == null) {
            return;
        }
        try {
            List<f> list = b.a().get(str);
            String str5 = map == null ? null : map.get("uniqueSeed");
            if (str5 != null && str5.length() > 0) {
                if (list == null) {
                    fVar = null;
                } else {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        f fVar2 = (f) next;
                        if (fVar2 != null && i.a(fVar2.r(), MD5Util.md5(str5))) {
                            if (fVar2.p() < 0 && fVar2.f() > 0) {
                                break;
                            }
                            List<Long> listK3 = fVar2.k();
                            if (listK3 != null && (!listK3.isEmpty())) {
                                break;
                            }
                        }
                    }
                    fVar = (f) next;
                }
                if (fVar == null) {
                    if (list == null) {
                        fVar = null;
                    } else {
                        Iterator<T> it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it2.next();
                            f fVar3 = (f) next2;
                            if (fVar3 != null) {
                                if (fVar3.p() < 0) {
                                    if (fVar3.f() <= 0) {
                                        listK = fVar3.k();
                                        if (listK != null) {
                                            break;
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                } else {
                                    listK = fVar3.k();
                                    if (listK != null && (!listK.isEmpty())) {
                                        break;
                                    }
                                }
                            }
                        }
                        fVar = (f) next2;
                    }
                    if (fVar == null) {
                        return;
                    }
                }
            } else {
                if (list == null) {
                    fVar = null;
                } else {
                    Iterator<T> it3 = list.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it3.next();
                        f fVar4 = (f) next3;
                        if (fVar4 != null) {
                            if (fVar4.r() == null) {
                                if (fVar4.p() < 0) {
                                    if (fVar4.f() <= 0) {
                                        listK2 = fVar4.k();
                                        if (listK2 != null) {
                                            break;
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                } else {
                                    listK2 = fVar4.k();
                                    if (listK2 != null && (!listK2.isEmpty())) {
                                        break;
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    fVar = (f) next3;
                }
                if (fVar == null) {
                    return;
                }
            }
            Boolean boolS = fVar.s();
            boolean zBooleanValue = boolS == null ? z : boolS.booleanValue();
            if (!zBooleanValue && fVar.c() < 0 && fVar.m() > 0) {
                fVar.t(fVar.j() - fVar.m());
            }
            if (zBooleanValue && fVar.c() < 0 && fVar.n() > 0) {
                fVar.t(fVar.j() - fVar.n());
            }
            long jP = fVar.p();
            k kVar = k.a;
            if (jP < 0) {
                if (l != null) {
                    fVar.P(l.longValue());
                } else if (map != null && (!map.isEmpty()) && map.containsKey("uiRenderTime")) {
                    String str6 = map.get("uiRenderTime");
                    if ((str6 == null ? null : s.i(str6)) != null) {
                        String str7 = map.get("uiRenderTime");
                        fVar.P((str7 == null || (lI3 = s.i(str7)) == null) ? 0L : lI3.longValue());
                    } else if (fVar.f() > 0) {
                        fVar.P(kVar.a() - fVar.f());
                    }
                } else if (fVar.f() > 0) {
                    fVar.P(kVar.a() - fVar.f());
                }
            }
            List<Long> listK4 = fVar.k();
            if (listK4 != null && (!listK4.isEmpty())) {
                if (l != null) {
                    List<Long> listQ = fVar.q();
                    if (listQ != null) {
                        listQ.add(l);
                    }
                } else {
                    long jA = kVar.a();
                    Long l2 = (Long) y.Q(fVar.g());
                    long jLongValue = jA - (l2 == null ? 0L : l2.longValue());
                    List<Long> listQ2 = fVar.q();
                    if (listQ2 != null) {
                        listQ2.add(Long.valueOf(jLongValue));
                    }
                }
            }
            if (fVar.l() < 0) {
                long jP2 = fVar.p();
                if (fVar.c() > 0 && fVar.d() > 0 && jP2 > 0) {
                    fVar.G(fVar.c() + fVar.d() + jP2);
                }
            }
            if (str2 != null && str2.length() > 0) {
                fVar.D(str2);
            }
            if ((map == null ? null : map.get("renderType")) != null) {
                fVar.D(map == null ? null : map.get("renderType"));
            }
            if ((map == null ? null : map.get("subBiz")) != null) {
                fVar.M(map == null ? null : map.get("subBiz"));
            }
            long jLongValue2 = -1;
            if ((map == null ? null : map.get("TTI")) != null) {
                fVar.O((map == null || (str4 = map.get("TTI")) == null || (lI2 = s.i(str4)) == null) ? -1L : lI2.longValue());
            }
            if ((map != null ? map.get("apm") : null) != null) {
                if (map != null && (str3 = map.get("apm")) != null && (lI = s.i(str3)) != null) {
                    jLongValue2 = lI.longValue();
                }
                fVar.u(jLongValue2);
            }
            fVar.v(map);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x018b  */
    @Override // gd0.a
    public final void o(@Nullable LinkedHashMap linkedHashMap, @Nullable String str) {
        Object next;
        f fVar;
        List<Long> listK;
        Long lI;
        Object next2;
        List<Long> listK2;
        Object next3;
        List<Long> listK3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "670294651")) {
            iSurgeon.surgeon$dispatch("670294651", new Object[]{this, str, linkedHashMap});
            return;
        }
        if (!c || str == null) {
            return;
        }
        List<f> list = b.a().get(str);
        String str2 = linkedHashMap == null ? null : (String) linkedHashMap.get("uniqueSeed");
        if (str2 != null && str2.length() > 0) {
            if (list == null) {
                fVar = null;
            } else {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                    f fVar2 = (f) next2;
                    if (fVar2 != null && i.a(fVar2.r(), MD5Util.md5(str2)) && ((fVar2.f() < 0 && fVar2.j() > 0) || ((listK2 = fVar2.k()) != null && (!listK2.isEmpty())))) {
                        break;
                    }
                }
                fVar = (f) next2;
            }
            if (fVar == null) {
                if (list == null) {
                    fVar = null;
                } else {
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it2.next();
                        f fVar3 = (f) next3;
                        if (fVar3 != null && ((fVar3.f() < 0 && fVar3.j() > 0) || ((listK3 = fVar3.k()) != null && (!listK3.isEmpty())))) {
                            break;
                        }
                    }
                    fVar = (f) next3;
                }
                if (fVar == null) {
                    return;
                }
            }
        } else {
            if (list == null) {
                fVar = null;
            } else {
                Iterator<T> it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                    f fVar4 = (f) next;
                    if (fVar4 != null && fVar4.r() == null && ((fVar4.f() < 0 && fVar4.j() > 0) || ((listK = fVar4.k()) != null && (!listK.isEmpty())))) {
                        break;
                    }
                }
                fVar = (f) next;
            }
            if (fVar == null) {
                return;
            }
        }
        long jF = fVar.f();
        k kVar = k.a;
        if (jF < 0) {
            fVar.x(kVar.a());
        }
        fVar.g().add(Long.valueOf(kVar.a()));
        if (fVar.d() < 0 && fVar.j() > 0) {
            if (linkedHashMap != null && (!linkedHashMap.isEmpty()) && linkedHashMap.containsKey("bizParseTime")) {
                String str3 = (String) linkedHashMap.get("bizParseTime");
                if ((str3 != null ? s.i(str3) : null) != null) {
                    String str4 = (String) linkedHashMap.get("bizParseTime");
                    fVar.w((str4 == null || (lI = s.i(str4)) == null) ? 0L : lI.longValue());
                } else {
                    fVar.w(fVar.f() - fVar.j());
                }
            } else {
                fVar.w(fVar.f() - fVar.j());
            }
        }
        List<Long> listK4 = fVar.k();
        if (listK4 != null && (!listK4.isEmpty())) {
            long jA = kVar.a();
            Long l = (Long) y.Q(fVar.h());
            long jLongValue = jA - (l != null ? l.longValue() : 0L);
            List<Long> listE = fVar.e();
            if (listE == null) {
                return;
            }
            listE.add(Long.valueOf(jLongValue));
        }
    }

    @Override // gd0.a
    public final void p(@Nullable String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "383270592")) {
            iSurgeon.surgeon$dispatch("383270592", new Object[]{this, str, Boolean.valueOf(z)});
        } else {
            d(str, null, z);
        }
    }

    @Override // gd0.a
    public final void q(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-582243382")) {
            iSurgeon.surgeon$dispatch("-582243382", new Object[]{this, str});
        } else {
            o(null, str);
        }
    }

    public final void s(String str, boolean z) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1441671941")) {
            iSurgeon.surgeon$dispatch("-1441671941", new Object[]{this, str, Boolean.valueOf(z), Boolean.FALSE});
            return;
        }
        d dVar = b;
        if (dVar.a().get(str) != null) {
            List<f> list = dVar.a().get(str);
            if (list != null && list.isEmpty()) {
                return;
            }
            try {
                List<f> list2 = dVar.a().get(str);
                if (list2 != null) {
                    for (Object obj : list2) {
                        int i2 = i + 1;
                        if (i < 0) {
                            r.l();
                            throw null;
                        }
                        f fVar = (f) obj;
                        if (i < d && !TextUtils.isEmpty(fVar.o())) {
                            Map<String, String> mapS = fVar.S();
                            if (!TextUtils.isEmpty(mapS.get("allDataTime")) && !TextUtils.isEmpty(mapS.get("bizTag"))) {
                                a.t(mapS);
                                ke.i.t(str, "ete_full_link_time_statistic", mapS);
                            }
                        }
                        i = i2;
                    }
                }
                List<f> list3 = dVar.a().get(str);
                if (list3 != null) {
                    list3.clear();
                }
                if (z) {
                    for (Map.Entry<String, List<f>> entry : dVar.a().entrySet()) {
                        if (!x.a(entry.getKey(), str)) {
                            List<f> value = entry.getValue();
                            Iterator<f> it = value == null ? null : value.iterator();
                            if (it != null) {
                                while (it.hasNext()) {
                                    f next = it.next();
                                    if ((next.o() != null && next.p() > 0) || k.a.a() - next.m() > 10000) {
                                        it.remove();
                                    }
                                }
                            }
                        }
                    }
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    public final void t(Map<String, String> map) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1234446009")) {
            iSurgeon.surgeon$dispatch("-1234446009", new Object[]{this, map});
            return;
        }
        if (ib0.a.c().a("enableEnd2EndMonitorUniqueId", false)) {
            try {
                TextView textView = (TextView) kb0.a.c().f().findViewById(2131363250);
                if (textView == null) {
                    return;
                }
                String string = textView.getText().toString();
                if (string.length() > 0) {
                    map.put("report_uniqueId", string);
                }
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                th2.printStackTrace();
            }
        }
    }
}
