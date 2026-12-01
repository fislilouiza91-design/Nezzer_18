package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.session.SessionRaceManager;
import anet.channel.statist.StrategyStatObject;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.utils.SerialLruCache;
import anet.channel.util.ALog;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.io.Serializable;
import java.net.URLEncoder;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class StrategyInfoHolder implements NetworkStatusHelper.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f4004f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile NetworkStatusHelper.NetworkStatus f4007i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LruStrategyMap f3999a = new LruStrategyMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile StrategyConfig f4000b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f4001c = new j();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final StrategyTable f4002d = new StrategyTable("Unknown");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f4003e = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile String f4005g = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f4006h = false;

    public static class LruStrategyMap extends SerialLruCache<String, StrategyTable> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 1866478394612290927L;

        public class a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Map.Entry f4008a;

            public a(Map.Entry entry) {
                this.f4008a = entry;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1186838309")) {
                    iSurgeon.surgeon$dispatch("-1186838309", new Object[]{this});
                    return;
                }
                Map.Entry entry = this.f4008a;
                StrategyTable strategyTable = (StrategyTable) entry.getValue();
                if (strategyTable.isChanged) {
                    StrategyStatObject strategyStatObject = new StrategyStatObject(1);
                    strategyStatObject.writeStrategyFileId = strategyTable.uniqueId;
                    r.h((Serializable) entry.getValue(), strategyTable.uniqueId, strategyStatObject);
                    strategyTable.isChanged = false;
                }
            }
        }

        public LruStrategyMap() {
            super(3);
        }

        @Override // anet.channel.strategy.utils.SerialLruCache
        public boolean entryRemoved(Map.Entry<String, StrategyTable> entry) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "377337752")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("377337752", new Object[]{this, entry})).booleanValue();
            }
            s3.a.c(new a(entry));
            return true;
        }
    }

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "930286675")) {
                iSurgeon.surgeon$dispatch("930286675", new Object[]{this});
                return;
            }
            try {
                ALog.f("awcn.StrategyInfoHolder", "start loading strategy files", null, new Object[0]);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (anet.channel.b.N()) {
                    ALog.f("awcn.StrategyInfoHolder", "load strategy, restore async", null, new Object[0]);
                    StrategyConfig strategyConfig = (StrategyConfig) r.j("StrategyConfig", null);
                    if (strategyConfig != null) {
                        strategyConfig.checkInit();
                        strategyConfig.setHolder(StrategyInfoHolder.this);
                        synchronized (StrategyInfoHolder.this) {
                            StrategyInfoHolder.this.f4000b = strategyConfig;
                        }
                    }
                    StrategyInfoHolder.this.g();
                    String str = StrategyInfoHolder.this.f4005g;
                    if (!TextUtils.isEmpty(str)) {
                        StrategyInfoHolder.this.f(str, true);
                    }
                }
                File[] fileArrD = r.d();
                if (fileArrD == null) {
                    return;
                }
                int i10 = 0;
                for (int i11 = 0; i11 < fileArrD.length && i10 < 2; i11++) {
                    File file = fileArrD[i11];
                    if (!file.isDirectory()) {
                        String name = file.getName();
                        if (!name.equals(StrategyInfoHolder.this.f4005g) && !name.startsWith("StrategyConfig")) {
                            StrategyInfoHolder.this.f(name, false);
                            i10++;
                        }
                    }
                }
                ALog.f("awcn.StrategyInfoHolder", "end loading strategy files", null, "fileToLoad", Integer.valueOf(i10), "total cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Exception unused) {
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f4010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ NetworkStatusHelper.NetworkStatus f4011b;

        public b(String str, NetworkStatusHelper.NetworkStatus networkStatus) {
            this.f4010a = str;
            this.f4011b = networkStatus;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-877167788")) {
                iSurgeon.surgeon$dispatch("-877167788", new Object[]{this});
                return;
            }
            String str = this.f4010a;
            ALog.f("awcn.StrategyInfoHolder", "onNetworkStatusChanged submit load strategy file, and send amdc request", null, "uniqueId", str);
            Set<String> setE = r3.g.f().e();
            StrategyInfoHolder strategyInfoHolder = StrategyInfoHolder.this;
            if (setE != null && !setE.isEmpty()) {
                strategyInfoHolder.c().sendAmdcRequest(setE, SplashScreen.track.spmD, null);
            }
            strategyInfoHolder.f(str, true);
            k3.a.k(this.f4011b, true);
            d3.j.b();
        }
    }

    public StrategyInfoHolder() {
        try {
            e();
            i();
            SessionRaceManager.j().o();
            a();
        } catch (Throwable th2) {
            try {
                ALog.d("awcn.StrategyInfoHolder", "StrategyInfoHolder init error", null, th2, new Object[0]);
            } finally {
                a();
            }
        }
    }

    public static StrategyInfoHolder h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2006395841") ? (StrategyInfoHolder) iSurgeon.surgeon$dispatch("-2006395841", new Object[0]) : new StrategyInfoHolder();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1250907065")) {
            iSurgeon.surgeon$dispatch("1250907065", new Object[]{this});
            return;
        }
        synchronized (this.f3999a) {
            try {
                Iterator<Map.Entry<String, StrategyTable>> it = this.f3999a.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().checkInit();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this) {
            try {
                if (this.f4000b == null) {
                    StrategyConfig strategyConfig = new StrategyConfig();
                    strategyConfig.checkInit();
                    strategyConfig.setHolder(this);
                    this.f4000b = strategyConfig;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1457995388")) {
            iSurgeon.surgeon$dispatch("-1457995388", new Object[]{this});
        } else {
            NetworkStatusHelper.g(this);
        }
    }

    public final StrategyTable c() {
        StrategyTable strategyTable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-935164039")) {
            return (StrategyTable) iSurgeon.surgeon$dispatch("-935164039", new Object[]{this});
        }
        StrategyTable strategyTable2 = this.f4002d;
        String str = this.f4005g;
        if (TextUtils.isEmpty(str)) {
            return strategyTable2;
        }
        synchronized (this.f3999a) {
            strategyTable = this.f3999a.get(str);
            if (strategyTable == null) {
                strategyTable = new StrategyTable(str);
                this.f3999a.put(str, strategyTable);
            }
        }
        return strategyTable;
    }

    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1881847825") ? (String) iSurgeon.surgeon$dispatch("1881847825", new Object[]{this}) : this.f4005g;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1033739927")) {
            iSurgeon.surgeon$dispatch("-1033739927", new Object[]{this});
            return;
        }
        NetworkStatusHelper.f3970c.add(this);
        this.f4007i = anet.channel.status.b.f3974c;
        String strL = anet.channel.g.l();
        try {
            strL = URLEncoder.encode(strL, "utf-8");
        } catch (Throwable unused) {
        }
        this.f4004f = android.taobao.windvane.embed.a.c("WIFI$", strL);
    }

    public final void f(String str, boolean z10) {
        StrategyStatObject strategyStatObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1815956173")) {
            iSurgeon.surgeon$dispatch("-1815956173", new Object[]{this, str, Boolean.valueOf(z10)});
            return;
        }
        synchronized (this.f4003e) {
            if (this.f4003e.contains(str)) {
                return;
            }
            this.f4003e.add(str);
            if (z10) {
                strategyStatObject = new StrategyStatObject(0);
                strategyStatObject.readStrategyFileId = str;
            } else {
                strategyStatObject = null;
            }
            StrategyTable strategyTable = (StrategyTable) r.j(str, strategyStatObject);
            if (strategyTable != null) {
                strategyTable.printCurrStrategyTable("restore->" + strategyTable.uniqueId);
                strategyTable.checkInit();
                strategyTable.parseStrategyData();
                synchronized (this.f3999a) {
                    this.f3999a.put(strategyTable.uniqueId, strategyTable);
                }
            }
            synchronized (this.f4003e) {
                this.f4003e.remove(str);
            }
            if (z10) {
                strategyStatObject.isSucceed = strategyTable == null ? 0 : 1;
                y2.a.f17057a.commitStat(strategyStatObject);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00df A[PHI: r5
      0x00df: PHI (r5v3 java.lang.String) = (r5v2 java.lang.String), (r5v6 java.lang.String) binds: [B:48:0x00c3, B:40:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    public final void g() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1141003417")) {
            iSurgeon.surgeon$dispatch("-1141003417", new Object[]{this});
            return;
        }
        NetworkStatusHelper.NetworkStatus networkStatus = this.f4007i;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "66161882")) {
            string = (String) iSurgeon2.surgeon$dispatch("66161882", new Object[]{this, networkStatus});
        } else {
            boolean zIsWifi = networkStatus.isWifi();
            String str = CodeInputView.EMPTY_TEXT;
            if (zIsWifi) {
                boolean z10 = NetworkStatusHelper.f3968a;
                String str2 = anet.channel.status.b.f3978g;
                if (anet.channel.b.i1()) {
                    string = (this.f4000b == null || TextUtils.isEmpty(str2) || "02:00:00:00:00:00".equals(str2)) ? CodeInputView.EMPTY_TEXT : this.f4000b.getUniqueIdByBssid(u3.q.d(str2));
                    if (TextUtils.isEmpty(string)) {
                        this.f4006h = true;
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "156982908")) {
                            string = (String) iSurgeon3.surgeon$dispatch("156982908", new Object[]{this});
                        } else {
                            File[] fileArrD = r.d();
                            if (fileArrD == null) {
                                string = this.f4004f;
                            } else {
                                for (File file : fileArrD) {
                                    if (!file.isDirectory()) {
                                        String name = file.getName();
                                        if (name.startsWith("WIFI")) {
                                            str = name;
                                            break;
                                        }
                                    }
                                }
                                if (TextUtils.isEmpty(str)) {
                                    string = this.f4004f;
                                } else {
                                    string = str;
                                }
                            }
                        }
                    }
                } else {
                    String strD = u3.q.d(str2);
                    if (!TextUtils.isEmpty(strD)) {
                        str = strD;
                    }
                    string = android.taobao.windvane.embed.a.c("WIFI$", str);
                }
            } else if (networkStatus.isMobile()) {
                StringBuilder sb2 = new StringBuilder(networkStatus.getType());
                sb2.append("$");
                boolean z11 = NetworkStatusHelper.f3968a;
                sb2.append(anet.channel.status.b.f3976e);
                string = sb2.toString();
            } else {
                string = str;
            }
            if (TextUtils.isEmpty(string)) {
                string = this.f4004f;
            }
        }
        this.f4005g = string;
        ALog.f("awcn.StrategyInfoHolder", "loadUniqueId", null, "uniqueId", this.f4005g);
        if (anet.channel.b.i1() && this.f4007i.isWifi() && this.f4006h) {
            if (anet.channel.b.E() && !anet.channel.g.p()) {
                ALog.f("awcn.StrategyInfoHolder", "sendAmdcRequest return, loadUniqueId not send amdc", null, "uniqueId", this.f4005g);
                this.f4006h = false;
                return;
            }
            ALog.f("awcn.StrategyInfoHolder", "loadUniqueId uniqueId not from amdc", null, "uniqueId", this.f4005g);
            Set<String> setE = r3.g.f().e();
            if (setE != null && !setE.isEmpty()) {
                c().sendAmdcRequest(setE);
            }
            this.f4006h = false;
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1563245917")) {
            iSurgeon.surgeon$dispatch("-1563245917", new Object[]{this});
            return;
        }
        ALog.f("awcn.StrategyInfoHolder", "restore", null, new Object[0]);
        if (!anet.channel.b.N()) {
            this.f4000b = (StrategyConfig) r.j("StrategyConfig", null);
            if (this.f4000b != null) {
                this.f4000b.checkInit();
                this.f4000b.setHolder(this);
            }
            g();
            String str = this.f4005g;
            if (!TextUtils.isEmpty(str)) {
                f(str, true);
            }
        }
        s3.a.c(new a());
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "589239890")) {
            iSurgeon.surgeon$dispatch("589239890", new Object[]{this});
            return;
        }
        synchronized (this.f3999a) {
            try {
                for (StrategyTable strategyTable : this.f3999a.values()) {
                    if (strategyTable.isChanged) {
                        StrategyStatObject strategyStatObject = new StrategyStatObject(1);
                        strategyStatObject.writeStrategyFileId = strategyTable.uniqueId;
                        strategyTable.printCurrStrategyTable("persist->" + strategyTable.uniqueId);
                        r.h(strategyTable, strategyTable.uniqueId, strategyStatObject);
                        strategyTable.isChanged = false;
                    }
                }
                r.h(this.f4000b.createSelf(), "StrategyConfig", null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void k(q.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140975413")) {
            iSurgeon.surgeon$dispatch("2140975413", new Object[]{this, gVar});
            return;
        }
        int i10 = gVar.f4140f;
        if (i10 != 0) {
            r3.a.l(i10, gVar.f4141g);
        }
        String str = gVar.f4142h;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1702957934")) {
            iSurgeon2.surgeon$dispatch("1702957934", new Object[]{this, str});
        } else if (anet.channel.b.i1() && this.f4007i.isWifi()) {
            String strC = android.taobao.windvane.embed.a.c("WIFI$", str);
            if (TextUtils.isEmpty(str)) {
                strC = this.f4004f;
            }
            if (!strC.equals(this.f4005g)) {
                ALog.f("awcn.StrategyInfoHolder", "update uniqueId old uniqueId :" + this.f4005g, strC, new Object[0]);
                this.f4005g = strC;
                boolean z10 = NetworkStatusHelper.f3968a;
                String str2 = anet.channel.status.b.f3978g;
                if (!TextUtils.isEmpty(str2) && !"02:00:00:00:00:00".equals(str2) && !this.f4005g.equals(this.f4004f)) {
                    this.f4000b.updateBssidUniqueIdMap(u3.q.d(str2), this.f4005g);
                }
                synchronized (this.f3999a) {
                    try {
                        if (!this.f3999a.containsKey(this.f4005g)) {
                            f(this.f4005g, true);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        c().update(gVar);
        this.f4000b.update(gVar);
    }

    @Override // anet.channel.status.NetworkStatusHelper.b
    public final void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-735950897")) {
            iSurgeon.surgeon$dispatch("-735950897", new Object[]{this, networkStatus});
            return;
        }
        this.f4007i = networkStatus;
        g();
        String str = this.f4005g;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f3999a) {
            try {
                if (this.f3999a.containsKey(str)) {
                    k3.a.k(networkStatus, true);
                    d3.j.b();
                } else {
                    s3.a.c(new b(str, networkStatus));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
