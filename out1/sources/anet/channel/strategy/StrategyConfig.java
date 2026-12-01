package anet.channel.strategy;

import android.text.TextUtils;
import android.util.Log;
import anet.channel.strategy.utils.SerialLruCache;
import anet.channel.util.ALog;
import com.aidc.netdetect.accs.AmdcPushHandlerService;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class StrategyConfig implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int MAX_CACHE_SIZE = 256;
    public static final String NO_RESULT = "No_Result";
    private static final String TAG = "awcn.StrategyConfig";
    private static transient boolean isStrategyUpgrade = anet.channel.b.k1();
    private static final long serialVersionUID = -7798500032935529499L;
    private SerialLruCache<String, String> schemeMap = null;
    private Map<String, String> unitMap = null;
    private Map<String, Long> versionMap = null;
    private transient StrategyInfoHolder holder = null;
    private Map<String, String> bssidUniqueIdMap = null;
    private String utAllowSampling = null;

    private TreeMap<String, String> updateDns(q.d[] dVarArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "48047629")) {
            return (TreeMap) iSurgeon.surgeon$dispatch("48047629", new Object[]{this, dVarArr});
        }
        TreeMap<String, String> treeMap = null;
        if (dVarArr != null && dVarArr.length != 0) {
            for (q.d dVar : dVarArr) {
                boolean z10 = dVar.f4110f;
                String str = dVar.f4105a;
                if (z10) {
                    this.schemeMap.remove(str);
                } else {
                    long j10 = dVar.f4112h;
                    if (j10 > 0) {
                        this.versionMap.put(str, Long.valueOf(j10));
                    } else {
                        this.versionMap.remove(str);
                    }
                    String str2 = dVar.f4108d;
                    if (str2 != null) {
                        if (treeMap == null) {
                            treeMap = new TreeMap<>();
                        }
                        treeMap.put(str, str2);
                    } else {
                        String str3 = dVar.f4107c;
                        if ("http".equalsIgnoreCase(str3) || "https".equalsIgnoreCase(str3)) {
                            this.schemeMap.put(str, str3);
                        } else {
                            this.schemeMap.put(str, NO_RESULT);
                        }
                        String str4 = dVar.f4109e;
                        if (TextUtils.isEmpty(str4)) {
                            this.unitMap.remove(str);
                        } else {
                            this.unitMap.put(str, str4);
                        }
                    }
                }
            }
        }
        return treeMap;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0091  */
    private TreeMap<String, String> updateDnsInfo(q.e[] eVarArr) {
        String str;
        q.e[] eVarArr2 = eVarArr;
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "386036301")) {
            return (TreeMap) iSurgeon.surgeon$dispatch("386036301", new Object[]{this, eVarArr2});
        }
        if (eVarArr2 == null || eVarArr2.length == 0) {
            return null;
        }
        int i11 = 0;
        TreeMap<String, String> treeMap = null;
        while (i11 < eVarArr2.length) {
            q.e eVar = eVarArr2[i11];
            boolean z10 = eVar.f4126j;
            String str2 = eVar.f4117a;
            if (z10) {
                this.schemeMap.remove(str2);
            } else {
                long j10 = eVar.f4128l;
                if (j10 > 0) {
                    this.versionMap.put(str2, Long.valueOf(j10));
                } else {
                    this.versionMap.remove(str2);
                }
                String str3 = eVar.f4120d;
                if (str3 != null) {
                    if (treeMap == null) {
                        treeMap = new TreeMap<>();
                    }
                    treeMap.put(str2, str3);
                } else {
                    String str4 = eVar.f4119c;
                    if ("http".equalsIgnoreCase(str4) || "https".equalsIgnoreCase(str4)) {
                        this.schemeMap.put(str2, str4);
                    } else {
                        this.schemeMap.put(str2, NO_RESULT);
                        if (anet.channel.b.F() && TextUtils.isEmpty(str4)) {
                            q.j[] jVarArr = eVar.f4125i;
                            q.a[] aVarArr = eVar.f4124h;
                            if (aVarArr != null || jVarArr != null) {
                                if (aVarArr != null && aVarArr.length > 0) {
                                    int length = aVarArr.length;
                                    while (i10 < length) {
                                        q.a aVar = aVarArr[i10];
                                        if (aVar != null && (str = aVar.f4082b) != null && (str.startsWith("https") || str.startsWith("http2") || str.startsWith("http3") || str.startsWith("h2"))) {
                                            this.schemeMap.put(str2, "https");
                                            ALog.f(TAG, "host use https safeAisles:" + str2, null, new Object[0]);
                                            break;
                                        }
                                        i10++;
                                    }
                                }
                                if (jVarArr == null || jVarArr.length <= 0) {
                                    i10 = 0;
                                } else {
                                    int length2 = jVarArr.length;
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 >= length2) {
                                            i10 = 0;
                                        } else {
                                            q.j jVar = jVarArr[i12];
                                            if (jVar != null) {
                                                q.a aVar2 = jVar.f4152b;
                                                String str5 = aVar2 != null ? aVar2.f4082b : null;
                                                if (str5.startsWith("https") || str5.startsWith("http2") || str5.startsWith("http3") || str5.startsWith("h2")) {
                                                    this.schemeMap.put(str2, "https");
                                                    i10 = 0;
                                                    ALog.f(TAG, "host use https safeAisles:" + str2, null, new Object[0]);
                                                }
                                            }
                                            i12++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    String str6 = eVar.f4121e;
                    if (TextUtils.isEmpty(str6)) {
                        this.unitMap.remove(str2);
                    } else {
                        this.unitMap.put(str2, str6);
                    }
                }
                i11++;
                eVarArr2 = eVarArr;
            }
            i11++;
            eVarArr2 = eVarArr;
        }
        return treeMap;
    }

    private void updateUTAllowSampling(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1833364795")) {
            iSurgeon.surgeon$dispatch("1833364795", new Object[]{this, str});
            return;
        }
        ALog.f(TAG, android.taobao.windvane.embed.a.c("updateUTAllowSampling:", str), null, new Object[0]);
        boolean zEquals = "true".equals(str);
        try {
            y2.a.C0231a c0231a = y2.a.f17057a;
            int i10 = zEquals ? 10000 : 0;
            if (c0231a.f17059a != null) {
                try {
                    AppMonitor.setSampling(i10);
                } catch (Throwable th2) {
                    ALog.e("awcn.DefaultAppMonitor", "setSampling error:" + Log.getStackTraceString(th2), null, new Object[0]);
                }
            }
        } catch (Throwable th3) {
            ALog.e(TAG, "updateUTAllowSampling error: " + Log.getStackTraceString(th3), null, new Object[0]);
        }
    }

    public void checkInit() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1334303359")) {
            iSurgeon.surgeon$dispatch("-1334303359", new Object[]{this});
            return;
        }
        if (this.schemeMap == null) {
            this.schemeMap = new SerialLruCache<>(256);
        }
        if (this.unitMap == null) {
            this.unitMap = new ConcurrentHashMap();
        }
        if (this.versionMap == null) {
            this.versionMap = new ConcurrentHashMap();
        }
        if (this.bssidUniqueIdMap == null) {
            this.bssidUniqueIdMap = new ConcurrentHashMap();
        }
        if (TextUtils.isEmpty(this.utAllowSampling)) {
            return;
        }
        updateUTAllowSampling(this.utAllowSampling);
    }

    public StrategyConfig createSelf() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1959784630")) {
            return (StrategyConfig) iSurgeon.surgeon$dispatch("-1959784630", new Object[]{this});
        }
        StrategyConfig strategyConfig = new StrategyConfig();
        synchronized (this) {
            strategyConfig.schemeMap = new SerialLruCache<>(this.schemeMap, 256);
            strategyConfig.unitMap = new ConcurrentHashMap(this.unitMap);
            strategyConfig.versionMap = new ConcurrentHashMap(this.versionMap);
            strategyConfig.bssidUniqueIdMap = new ConcurrentHashMap(this.bssidUniqueIdMap);
            strategyConfig.holder = this.holder;
            strategyConfig.utAllowSampling = this.utAllowSampling;
        }
        return strategyConfig;
    }

    public String getSafeAislesByHost(String str) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "683514638")) {
            return (String) iSurgeon.surgeon$dispatch("683514638", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str) || !s3.b.a(str)) {
            return null;
        }
        synchronized (this) {
            try {
                str2 = this.schemeMap.get(str);
                if (str2 == null) {
                    this.schemeMap.put(str, NO_RESULT);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (str2 == null) {
            this.holder.c().sendAmdcRequest(str, false);
            return str2;
        }
        if (NO_RESULT.equals(str2)) {
            return null;
        }
        return str2;
    }

    public String getUniqueIdByBssid(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1966263017")) {
            return (String) iSurgeon.surgeon$dispatch("1966263017", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.bssidUniqueIdMap.get(str);
    }

    public String getUnitByHost(String str) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1346996426")) {
            return (String) iSurgeon.surgeon$dispatch("-1346996426", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this) {
            str2 = this.unitMap.get(str);
        }
        return str2;
    }

    public Long getVersionByHost(String str) {
        Long l10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1335066075")) {
            return (Long) iSurgeon.surgeon$dispatch("1335066075", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this) {
            l10 = this.versionMap.get(str);
        }
        return l10;
    }

    public void setHolder(StrategyInfoHolder strategyInfoHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-413791952")) {
            iSurgeon.surgeon$dispatch("-413791952", new Object[]{this, strategyInfoHolder});
        } else {
            this.holder = strategyInfoHolder;
        }
    }

    public void setUTAllowSampling(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-231645620")) {
            iSurgeon.surgeon$dispatch("-231645620", new Object[]{this, str});
        } else {
            this.utAllowSampling = str;
            updateUTAllowSampling(str);
        }
    }

    public void update(q.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1473187949")) {
            iSurgeon.surgeon$dispatch("1473187949", new Object[]{this, gVar});
            return;
        }
        synchronized (this) {
            try {
                TreeMap<String, String> treeMapUpdateDns = isStrategyUpgrade ? updateDns(gVar.f4137c) : updateDnsInfo(gVar.f4136b);
                if (treeMapUpdateDns != null) {
                    for (Map.Entry<String, String> entry : treeMapUpdateDns.entrySet()) {
                        String value = entry.getValue();
                        if (this.schemeMap.containsKey(value)) {
                            this.schemeMap.put(entry.getKey(), this.schemeMap.get(value));
                        } else {
                            this.schemeMap.put(entry.getKey(), NO_RESULT);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ALog.f(TAG, CodeInputView.EMPTY_TEXT, null, "SchemeMap", this.schemeMap.toString());
        ALog.f(TAG, CodeInputView.EMPTY_TEXT, null, "UnitMap", this.unitMap.toString());
        ALog.f(TAG, CodeInputView.EMPTY_TEXT, null, "VersionMap", this.versionMap.toString());
        String str = gVar.f4144j;
        this.utAllowSampling = str;
        ALog.f(TAG, "update strategy config", null, AmdcPushHandlerService.KEY_ALLOW_SAMPLING, str);
        if (TextUtils.isEmpty(this.utAllowSampling)) {
            return;
        }
        updateUTAllowSampling(this.utAllowSampling);
    }

    public void updateBssidUniqueIdMap(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2102466313")) {
            iSurgeon.surgeon$dispatch("2102466313", new Object[]{this, str, str2});
        } else {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            this.bssidUniqueIdMap.put(str, str2);
        }
    }
}
