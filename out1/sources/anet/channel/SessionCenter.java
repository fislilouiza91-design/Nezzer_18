package anet.channel;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import anet.channel.entity.ConnType;
import anet.channel.entity.ENV;
import anet.channel.session.SessionRaceManager;
import anet.channel.statist.H3PreHotStat;
import anet.channel.statist.H3TransOptStat;
import anet.channel.statist.RequestStatistic;
import anet.channel.statist.SwitchFlowStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.IPConnStrategy;
import anet.channel.util.ALog;
import aq0.a0;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.net.ConnectException;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SessionCenter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TAG = "awcn.SessionCenter";
    static Map<anet.channel.c, SessionCenter> instancesMap = new HashMap();
    private static boolean mInit = false;
    final anet.channel.a accsSessionManager;
    final l attributeManager;
    public anet.channel.c config;
    Context context;
    final int[] createH3MinInternals;
    final e innerListener;
    Map<String, Long> lastTryCreateH3TimeMap;
    String seqNum;
    final q sessionPool = new q();
    final LruCache<String, v> srCache = new LruCache<>(32);
    Map<String, Integer> tryCreateH3FailCntMap;
    private Map<v, Future> tryCreateH3TaskMap;

    public class a implements r3.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f3722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ m3.a f3723b;

        public a(String str, m3.a aVar) {
            this.f3722a = str;
            this.f3723b = aVar;
        }

        @Override // r3.h
        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2093663153") ? ((Boolean) iSurgeon.surgeon$dispatch("-2093663153", new Object[]{this})).booleanValue() : true ^ this.f3723b.b();
        }

        @Override // r3.h
        public final String b(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-315683184") ? (String) iSurgeon.surgeon$dispatch("-315683184", new Object[]{this, str}) : this.f3723b.a(this.f3722a, str);
        }

        @Override // r3.h
        public final String c(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1843850136") ? (String) iSurgeon.surgeon$dispatch("-1843850136", new Object[]{this, str}) : this.f3723b.e(this.f3722a, str);
        }

        @Override // r3.h
        public final String getAppkey() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-16898829") ? (String) iSurgeon.surgeon$dispatch("-16898829", new Object[]{this}) : this.f3722a;
        }

        @Override // r3.h
        public final String sign(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1000233834") ? (String) iSurgeon.surgeon$dispatch("1000233834", new Object[]{this, str}) : this.f3723b.g(SessionCenter.this.context, getAppkey(), str);
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v f3725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ k f3726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f3727c;

        public b(v vVar, k kVar, String str) {
            this.f3725a = vVar;
            this.f3726b = kVar;
            this.f3727c = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-193570569")) {
                iSurgeon.surgeon$dispatch("-193570569", new Object[]{this});
                return;
            }
            try {
                SessionCenter.this.tryCreateH3Session(this.f3725a, this.f3726b);
            } catch (Exception e10) {
                ALog.d(SessionCenter.TAG, "tryCreateH3Session error", this.f3727c, e10, new Object[0]);
            }
        }
    }

    public class c implements m {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ HashSet f3729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f3730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f3731c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f3732d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ v f3733e;

        public c(HashSet hashSet, String str, boolean z10, String str2, v vVar) {
            this.f3729a = hashSet;
            this.f3730b = str;
            this.f3731c = z10;
            this.f3732d = str2;
            this.f3733e = vVar;
        }

        @Override // anet.channel.m
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-932780470")) {
                iSurgeon.surgeon$dispatch("-932780470", new Object[]{this});
                return;
            }
            int tryCreateH3FailCnt = SessionCenter.this.getTryCreateH3FailCnt(this.f3730b) + 1;
            SessionCenter.this.setTryCreateH3FailCnt(this.f3730b, tryCreateH3FailCnt);
            ALog.f(SessionCenter.TAG, "tryCreateH3SessionInner 迁移策略建连 fail", this.f3732d, "host", this.f3730b, "isLocalStrategytrans", Boolean.valueOf(this.f3731c));
            H3TransOptStat h3TransOptStat = new H3TransOptStat();
            h3TransOptStat.host = this.f3730b;
            h3TransOptStat.type = this.f3731c ? "local_strategy_trans_fail" : "h3_trans_create_fail";
            h3TransOptStat.failCnt = tryCreateH3FailCnt;
            y2.a.f17057a.commitStat(h3TransOptStat);
            if (u3.a.f16337r.booleanValue()) {
                SessionCenter.this.submitTryCreateH3Task(this.f3733e);
            }
        }

        @Override // anet.channel.m
        public final void b(k kVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-478367529")) {
                iSurgeon.surgeon$dispatch("-478367529", new Object[]{this, kVar});
                return;
            }
            Iterator it = this.f3729a.iterator();
            while (it.hasNext()) {
                ((k) it.next()).isDeprecated = true;
            }
            SessionCenter.this.setTryCreateH3FailCnt(this.f3730b, 0);
            if (kVar.getConnType().b()) {
                k3.a.l();
            }
            boolean z10 = this.f3731c;
            if (z10) {
                kVar.mSessionStat.sessionStrategyTransType = 1;
            } else {
                kVar.mSessionStat.sessionStrategyTransType = 2;
            }
            ALog.f(SessionCenter.TAG, "tryCreateH3SessionInner 迁移策略建连 success", this.f3732d, "host", kVar.mRealHost, "isLocalStrategytrans", Boolean.valueOf(z10), "标记废弃session", this.f3729a);
            H3TransOptStat h3TransOptStat = new H3TransOptStat();
            h3TransOptStat.host = kVar.mRealHost;
            h3TransOptStat.type = this.f3731c ? "local_strategy_trans_fail" : "h3_trans_create_succ";
            h3TransOptStat.xqcConnEnv = kVar.mSessionStat.xqcConnEnv;
            y2.a.f17057a.commitStat(h3TransOptStat);
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v f3735a;

        public d(v vVar) {
            this.f3735a = vVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            v vVar = this.f3735a;
            SessionCenter sessionCenter = SessionCenter.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "486487801")) {
                iSurgeon.surgeon$dispatch("486487801", new Object[]{this});
                return;
            }
            try {
                sessionCenter.tryCreateH3TaskMap.remove(vVar);
                ALog.f(SessionCenter.TAG, "submitTryCreateH3Task task run", sessionCenter.seqNum, new Object[0]);
                k kVarG = sessionCenter.sessionPool.g(vVar, e3.e.f13025a, e3.d.f13024a);
                if (kVarG == null) {
                    sessionCenter.tryCreateH3Session(vVar, null);
                    return;
                }
                if (kVarG.getConnType() == null || kVarG.getConnType().b()) {
                    if (!sessionCenter.currSessionNeedTransAMDC(kVarG)) {
                        return;
                    }
                }
                sessionCenter.tryCreateH3Session(vVar, kVarG);
            } catch (Exception e10) {
                ALog.d(SessionCenter.TAG, "tryCreateH3Task error", sessionCenter.seqNum, e10, new Object[0]);
            }
        }
    }

    public class e implements NetworkStatusHelper.b, u3.d.InterfaceC0205d, anet.channel.strategy.g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3737a = false;

        public e() {
        }

        @Override // anet.channel.strategy.g
        public final void a(anet.channel.strategy.q.g gVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2142738026")) {
                iSurgeon.surgeon$dispatch("-2142738026", new Object[]{this, gVar});
                return;
            }
            SessionCenter sessionCenter = SessionCenter.this;
            ALog.f(SessionCenter.TAG, "onStrategyUpdated ", sessionCenter.seqNum, new Object[0]);
            if (anet.channel.b.k1()) {
                sessionCenter.checkAndUpdateStrategy(gVar);
            } else {
                sessionCenter.checkStrategy(gVar);
            }
            sessionCenter.accsSessionManager.a();
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-210586756")) {
                iSurgeon.surgeon$dispatch("-210586756", new Object[]{this});
                return;
            }
            u3.d.e(this);
            NetworkStatusHelper.a(this);
            anet.channel.strategy.n.a().j(this);
        }

        @Override // u3.d.InterfaceC0205d
        public final void background() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1595618850")) {
                iSurgeon.surgeon$dispatch("1595618850", new Object[]{this});
                return;
            }
            SessionCenter sessionCenter = SessionCenter.this;
            ALog.f(SessionCenter.TAG, "[background]", sessionCenter.seqNum, new Object[0]);
            if (!SessionCenter.mInit) {
                ALog.e(SessionCenter.TAG, "background not inited!", sessionCenter.seqNum, new Object[0]);
                return;
            }
            sessionCenter.tryCreateH3FailCntMap.clear();
            try {
                anet.channel.strategy.n.a().q();
                SessionRaceManager.j().n();
                if (anet.channel.b.w() && "OPPO".equalsIgnoreCase(Build.BRAND)) {
                    ALog.f(SessionCenter.TAG, "close session for OPPO", sessionCenter.seqNum, new Object[0]);
                    sessionCenter.accsSessionManager.c(false);
                }
            } catch (Exception unused) {
            }
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1011650251")) {
                iSurgeon.surgeon$dispatch("-1011650251", new Object[]{this});
                return;
            }
            anet.channel.strategy.n.a().c(this);
            u3.d.f16346a.remove(this);
            NetworkStatusHelper.g(this);
        }

        @Override // u3.d.InterfaceC0205d
        public final void forground() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-447455254")) {
                iSurgeon.surgeon$dispatch("-447455254", new Object[]{this});
                return;
            }
            ALog.f(SessionCenter.TAG, "[forground]", SessionCenter.this.seqNum, new Object[0]);
            if (SessionCenter.this.context == null || this.f3737a) {
                return;
            }
            this.f3737a = true;
            try {
                if (!SessionCenter.mInit) {
                    ALog.e(SessionCenter.TAG, "forground not inited!", SessionCenter.this.seqNum, new Object[0]);
                    return;
                }
                try {
                    if (!anet.channel.b.Y0() || u3.d.f16347b == 0 || System.currentTimeMillis() - u3.d.f16347b <= FelinCountDownView.MIN_MILL) {
                        SessionCenter.this.accsSessionManager.a();
                    } else {
                        SessionCenter.this.accsSessionManager.c(true);
                    }
                    if (anet.channel.b.R() && u3.d.f16347b != 0) {
                        ALog.e(SessionCenter.TAG, "foreground check session available.", SessionCenter.this.seqNum, new Object[0]);
                        List<v> listD = SessionCenter.this.sessionPool.d();
                        if (!listD.isEmpty()) {
                            Iterator<v> it = listD.iterator();
                            while (it.hasNext()) {
                                it.next().e();
                            }
                        }
                    }
                } catch (Exception unused) {
                } finally {
                    this.f3737a = false;
                }
            } catch (Exception unused2) {
            }
        }

        @Override // anet.channel.status.NetworkStatusHelper.b
        public final void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-648630312")) {
                iSurgeon.surgeon$dispatch("-648630312", new Object[]{this, networkStatus});
                return;
            }
            SessionCenter sessionCenter = SessionCenter.this;
            ALog.e(SessionCenter.TAG, "onNetworkStatusChanged.", sessionCenter.seqNum, "networkStatus", networkStatus);
            List<v> listD = sessionCenter.sessionPool.d();
            if (!listD.isEmpty()) {
                for (v vVar : listD) {
                    ALog.f(SessionCenter.TAG, "network change, try recreate session", sessionCenter.seqNum, new Object[0]);
                    vVar.t(networkStatus);
                }
            }
            sessionCenter.accsSessionManager.a();
        }
    }

    private SessionCenter(anet.channel.c cVar) {
        l lVar = new l();
        lVar.f3858a = new HashMap();
        lVar.f3859b = new ConcurrentHashMap();
        this.attributeManager = lVar;
        e eVar = new e();
        this.innerListener = eVar;
        this.lastTryCreateH3TimeMap = new HashMap();
        this.tryCreateH3FailCntMap = new HashMap();
        this.createH3MinInternals = new int[]{5000, 5000, 10000};
        this.tryCreateH3TaskMap = new ConcurrentHashMap();
        this.context = g.d();
        this.config = cVar;
        this.seqNum = cVar.a();
        eVar.b();
        anet.channel.a aVar = new anet.channel.a();
        aVar.f3742a = null;
        aVar.f3743b = Collections.EMPTY_SET;
        aVar.f3742a = this;
        this.accsSessionManager = aVar;
        if (cVar.a().equals("[default]")) {
            return;
        }
        r3.a.j(new a(cVar.a(), cVar.e()));
    }

    public static void checkAndStartAccsSession() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1247509541")) {
            iSurgeon.surgeon$dispatch("1247509541", new Object[0]);
            return;
        }
        Iterator<SessionCenter> it = instancesMap.values().iterator();
        while (it.hasNext()) {
            it.next().accsSessionManager.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAndUpdateStrategy(anet.channel.strategy.q.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-923767792")) {
            iSurgeon.surgeon$dispatch("-923767792", new Object[]{this, gVar});
            return;
        }
        try {
            anet.channel.strategy.q.d[] dVarArr = gVar.f4137c;
            if (dVarArr != null && dVarArr.length != 0) {
                for (anet.channel.strategy.q.d dVar : dVarArr) {
                    if (dVar.f4111g) {
                        handleEffectNowByDns(dVar);
                    }
                    String str = dVar.f4109e;
                    String str2 = dVar.f4105a;
                    String str3 = dVar.f4107c;
                    if (str != null) {
                        handleUnitChange(str3, str2, str);
                    }
                    if (dVar.f4113i) {
                        handleIPv6Reconnect(str3, str2);
                    }
                }
            }
        } catch (Exception e10) {
            ALog.d(TAG, "checkStrategy failed", this.seqNum, e10, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkStrategy(anet.channel.strategy.q.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2110236994")) {
            iSurgeon.surgeon$dispatch("-2110236994", new Object[]{this, gVar});
            return;
        }
        try {
            anet.channel.strategy.q.e[] eVarArr = gVar.f4136b;
            HashSet<String> hashSet = new HashSet<>();
            ALog.f(TAG, "checkStrategy", this.seqNum, "dnsInfosLength", Integer.valueOf(eVarArr.length));
            for (anet.channel.strategy.q.e eVar : eVarArr) {
                boolean z10 = eVar.f4127k;
                String str = eVar.f4120d;
                if (z10) {
                    handleEffectNow(eVar);
                }
                String str2 = eVar.f4117a;
                String str3 = eVar.f4119c;
                String str4 = eVar.f4121e;
                if (str4 != null) {
                    ALog.e(TAG, "checkStrategy has unit, handleUnitChange", this.seqNum, new Object[0]);
                    handleUnitChange(str3, str2, str4);
                }
                if (anet.channel.b.b0() && !TextUtils.isEmpty(str) && r3.g.f().e().contains(str)) {
                    hashSet.add(str);
                    ALog.e(TAG, "checkStrategy has cname ", this.seqNum, "cnameHosts", hashSet);
                }
                if (eVar.f4129m) {
                    handleIPv6Reconnect(str3, str2);
                }
            }
            if (hashSet.isEmpty()) {
                return;
            }
            handleCnameCDNChange(hashSet, eVarArr);
        } catch (Exception e10) {
            ALog.d(TAG, "checkStrategy failed", this.seqNum, e10, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean currSessionNeedTransAMDC(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1962437625")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1962437625", new Object[]{this, kVar})).booleanValue();
        }
        return (kVar == null || kVar.getConnType() == null || kVar.getConnStrategy() == null || !anet.channel.b.I0() || kVar.getConnStrategy().getIpSource() == 0) ? false : true;
    }

    public static synchronized SessionCenter getInstance(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "224706822")) {
            return (SessionCenter) iSurgeon.surgeon$dispatch("224706822", new Object[]{str});
        }
        anet.channel.c cVarC = anet.channel.c.c(str);
        if (cVarC == null) {
            throw new RuntimeException("tag not exist!");
        }
        return getInstance(cVarC);
    }

    private long getLastTryCreateH3Time(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1830915409")) {
            return ((Long) iSurgeon.surgeon$dispatch("1830915409", new Object[]{this, str})).longValue();
        }
        Long l10 = this.lastTryCreateH3TimeMap.get(str);
        if (l10 == null) {
            return 0L;
        }
        return l10.longValue();
    }

    private v getSessionRequestByUrl(u3.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1738619988")) {
            return (v) iSurgeon.surgeon$dispatch("1738619988", new Object[]{this, iVar});
        }
        String unionHostPathByUrl = getUnionHostPathByUrl(iVar);
        if (TextUtils.isEmpty(unionHostPathByUrl)) {
            String strB = anet.channel.strategy.n.a().b(iVar.f16356b);
            if (strB == null) {
                strB = iVar.f16356b;
            }
            String strI = iVar.f16355a;
            if (!iVar.f16362h) {
                strI = anet.channel.strategy.n.a().i(strB, strI);
            }
            return getSessionRequest(u3.q.b(strI, "://", strB));
        }
        String strB2 = anet.channel.strategy.n.a().b(iVar.f16356b + unionHostPathByUrl);
        String str = strB2 == null ? iVar.f16356b : strB2;
        String strI2 = iVar.f16355a;
        if (!iVar.f16362h) {
            strI2 = anet.channel.strategy.n.a().i(strB2 == null ? android.taobao.windvane.jsbridge.api.d.b(str, unionHostPathByUrl) : strB2, strI2);
        }
        String strB3 = u3.q.b(strI2, "://", str);
        if (TextUtils.isEmpty(strB2)) {
            return getSessionRequest(strB3, unionHostPathByUrl);
        }
        ALog.f(TAG, "getSessionRequestByUrl use cname", null, "host", a0.b(new StringBuilder(), iVar.f16356b, unionHostPathByUrl), "cname", strB2);
        return getSessionRequest(strB3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTryCreateH3FailCnt(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "290764146")) {
            return ((Integer) iSurgeon.surgeon$dispatch("290764146", new Object[]{this, str})).intValue();
        }
        Integer num = this.tryCreateH3FailCntMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    private int getTryH3MinInterval(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1017300855")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1017300855", new Object[]{this, Integer.valueOf(i10)})).intValue();
        }
        int[] iArr = this.createH3MinInternals;
        return i10 < iArr.length ? iArr[i10] : iArr[iArr.length - 1];
    }

    public static String getUnionHostAndPath(u3.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-771914127")) {
            return (String) iSurgeon.surgeon$dispatch("-771914127", new Object[]{iVar});
        }
        String unionHostPathByUrl = getUnionHostPathByUrl(iVar);
        return unionHostPathByUrl == null ? iVar.f16356b : a0.b(new StringBuilder(), iVar.f16356b, unionHostPathByUrl);
    }

    public static String getUnionHostPathByUrl(u3.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-629434438")) {
            return (String) iSurgeon.surgeon$dispatch("-629434438", new Object[]{iVar});
        }
        if (!anet.channel.b.p1()) {
            ALog.f(TAG, "isUnionHostPathEnable 开关关闭", null, new Object[0]);
            return null;
        }
        String str = iVar.f16356b;
        String str2 = iVar.f16357c;
        Set<String> setE = anet.channel.strategy.s.c().e(str);
        if (setE != null) {
            for (String str3 : setE) {
                if (str2 != null && str2.startsWith(str3)) {
                    ALog.f(TAG, "unionHostPath生效 ", null, "urlHost", str, "sessionPath", str3, "httpUrl", iVar);
                    return str3;
                }
            }
        }
        return null;
    }

    private void handleCnameCDNChange(HashSet<String> hashSet, anet.channel.strategy.q.e[] eVarArr) {
        HashSet hashSet2;
        String str;
        SessionCenter sessionCenter = this;
        int i10 = 6;
        int i11 = 4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2044185623")) {
            iSurgeon.surgeon$dispatch("2044185623", new Object[]{sessionCenter, hashSet, eVarArr});
            return;
        }
        int length = eVarArr.length;
        int i12 = 0;
        while (i12 < length) {
            anet.channel.strategy.q.e eVar = eVarArr[i12];
            String str2 = eVar.f4117a;
            if (hashSet.contains(str2)) {
                anet.channel.strategy.q.a[] aVarArr = eVar.f4124h;
                HashSet hashSet3 = new HashSet();
                for (anet.channel.strategy.q.j jVar : eVar.f4125i) {
                    if (!TextUtils.isEmpty(jVar.f4152b.f4090j)) {
                        hashSet3.add(jVar.f4152b.f4090j);
                    }
                }
                for (anet.channel.strategy.q.a aVar : aVarArr) {
                    if (!TextUtils.isEmpty(aVar.f4090j)) {
                        hashSet3.add(aVar.f4090j);
                    }
                }
                String str3 = eVar.f4119c;
                if (TextUtils.isEmpty(str3)) {
                    str3 = "https";
                }
                String str4 = str2;
                String strB = u3.q.b(str3, "://", str4);
                List<k> listH = sessionCenter.sessionPool.h(sessionCenter.getSessionRequest(u3.q.b(str3, "://", eVar.f4117a)));
                String str5 = sessionCenter.seqNum;
                Object[] objArr = new Object[i11];
                objArr[0] = "host";
                objArr[1] = str4;
                objArr[2] = "sessionList";
                objArr[3] = listH;
                ALog.f(TAG, "handleCnameCDNChange sessionPool.", str5, objArr);
                for (k kVar : listH) {
                    if (kVar.mConnStrategy == null || kVar.isDeprecated || kVar.mStatus >= i10) {
                        HashSet hashSet4 = hashSet3;
                        String str6 = str4;
                        ALog.f(TAG, "handleCnameCDNChange session not match", sessionCenter.seqNum, "hasStrategy", Boolean.valueOf(kVar.mConnStrategy == null), "isDeprecated", Boolean.valueOf(kVar.isDeprecated), AHEScrollableLayout.MSG_PROPERTY_status, Integer.valueOf(kVar.mStatus));
                        str4 = str6;
                        hashSet3 = hashSet4;
                        i10 = 6;
                        i11 = 4;
                    } else if (hashSet3.isEmpty() && TextUtils.isEmpty(kVar.mConnStrategy.getCdnType())) {
                        ALog.f(TAG, "strategy&session cname cdnType is empty.", kVar.mSeq, new Object[0]);
                    } else {
                        if (hashSet3.contains(kVar.mConnStrategy.getCdnType())) {
                            hashSet2 = hashSet3;
                            str = str4;
                            String str7 = kVar.mSeq;
                            String cdnType = kVar.mConnStrategy.getCdnType();
                            Object[] objArr2 = new Object[i11];
                            objArr2[0] = "currSessionCdnType";
                            objArr2[1] = cdnType;
                            objArr2[2] = ",strategyCdnTypes";
                            objArr2[3] = hashSet2;
                            ALog.f(TAG, "cname cdnType not change.", str7, objArr2);
                        } else {
                            String str8 = kVar.mSeq;
                            String cdnType2 = kVar.mConnStrategy.getCdnType();
                            Object[] objArr3 = new Object[i11];
                            objArr3[0] = "currSessionCdnType";
                            objArr3[1] = cdnType2;
                            objArr3[2] = ",strategyCdnTypes";
                            objArr3[3] = hashSet3;
                            ALog.e(TAG, "cname cdnType change.", str8, objArr3);
                            hashSet2 = hashSet3;
                            str = str4;
                            sessionCenter = this;
                            sessionCenter.handleSession(str, strB, kVar, "cdnType", true);
                        }
                        str4 = str;
                        hashSet3 = hashSet2;
                        i10 = 6;
                    }
                }
            }
            i12++;
            i10 = 6;
            i11 = 4;
        }
    }

    private void handleEffectNow(anet.channel.strategy.q.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-9850777")) {
            iSurgeon.surgeon$dispatch("-9850777", new Object[]{this, eVar});
            return;
        }
        ALog.f(TAG, "find effectNow", this.seqNum, "host", eVar.f4117a);
        String str = eVar.f4119c;
        if (TextUtils.isEmpty(str)) {
            str = "https";
        }
        for (k kVar : this.sessionPool.h(getSessionRequest(u3.q.b(str, "://", eVar.f4117a)))) {
            if (!kVar.getConnType().c()) {
                int i10 = 0;
                while (true) {
                    String[] strArr = eVar.f4122f;
                    if (i10 >= strArr.length) {
                        ALog.f(TAG, "ip not match", kVar.mSeq, "session ip", kVar.getIp(), "ips", Arrays.toString(strArr));
                        kVar.close(true, "ip_ConnStrategy_not_match");
                        break;
                    }
                    if (kVar.getIp().equals(strArr[i10])) {
                        int i11 = 0;
                        while (true) {
                            anet.channel.strategy.q.a[] aVarArr = eVar.f4124h;
                            if (i11 >= aVarArr.length) {
                                ALog.f(TAG, "aisle not match", kVar.mSeq, "port", Integer.valueOf(kVar.getPort()), "connType", kVar.getConnType(), "aisle", Arrays.toString(aVarArr));
                                kVar.close(true, "ip_ConnStrategy_not_match");
                                break;
                            } else if (kVar.getPort() == aVarArr[i11].f4081a && kVar.getConnType().equals(ConnType.e(ConnProtocol.valueOf(aVarArr[i11])))) {
                                break;
                            } else {
                                i11++;
                            }
                        }
                    } else {
                        i10++;
                    }
                }
            }
        }
    }

    private void handleEffectNowByDns(anet.channel.strategy.q.d dVar) {
        boolean z10;
        boolean z11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2000181441")) {
            iSurgeon.surgeon$dispatch("-2000181441", new Object[]{this, dVar});
            return;
        }
        ALog.f(TAG, "find effectNow by dns", this.seqNum, "host", dVar.f4105a);
        anet.channel.strategy.q.i[] iVarArr = dVar.f4115k;
        if (iVarArr == null || iVarArr.length == 0) {
            return;
        }
        String str = dVar.f4107c;
        if (TextUtils.isEmpty(str)) {
            str = "https";
        }
        for (k kVar : this.sessionPool.h(getSessionRequest(u3.q.b(str, "://", dVar.f4105a)))) {
            if (!kVar.getConnType().c()) {
                for (anet.channel.strategy.q.i iVar : iVarArr) {
                    anet.channel.strategy.q.b[] bVarArr = iVar.f4148a;
                    if (bVarArr != null && bVarArr.length != 0) {
                        for (anet.channel.strategy.q.b bVar : bVarArr) {
                            anet.channel.strategy.q.c[] cVarArr = bVar.f4094b;
                            String[] strArr = bVar.f4093a;
                            if (cVarArr != null && cVarArr.length != 0 && strArr != null && strArr.length != 0) {
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= strArr.length) {
                                        z10 = false;
                                        break;
                                    } else {
                                        if (kVar.getIp().equals(strArr[i10])) {
                                            z10 = true;
                                            break;
                                        }
                                        i10++;
                                    }
                                }
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= cVarArr.length) {
                                        z11 = false;
                                        break;
                                    } else {
                                        if (kVar.getPort() == cVarArr[i11].f4096a && kVar.getConnType().equals(ConnType.e(ConnProtocol.valueOf(cVarArr[i11])))) {
                                            z11 = true;
                                            break;
                                        }
                                        i11++;
                                    }
                                }
                                if (z10 & z11) {
                                    ALog.f(TAG, "ip & ConnStrategy match", kVar.mSeq, "ip", kVar.getIp(), "port", Integer.valueOf(kVar.getPort()), "connType", kVar.getConnType());
                                    return;
                                }
                            }
                        }
                    }
                }
                ALog.f(TAG, "ip & ConnStrategy not match", kVar.mSeq, "ip", kVar.getIp(), "port", Integer.valueOf(kVar.getPort()), "connType", kVar.getConnType());
                kVar.close(true, "ip_ConnStrategy_not_match");
            }
        }
    }

    private void handleIPv6Reconnect(String str, String str2) {
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-106890144")) {
            iSurgeon.surgeon$dispatch("-106890144", new Object[]{this, str, str2});
            return;
        }
        if (anet.channel.b.G0()) {
            if (TextUtils.isEmpty(str)) {
                str = "https";
            }
            String strB = u3.q.b(str, "://", str2);
            for (k kVar : this.sessionPool.h(getSessionRequest(strB))) {
                if (s3.b.d(kVar.mIp) || kVar.isComplex) {
                    str3 = str2;
                } else {
                    ALog.e(TAG, "reconnect to ipv6", kVar.mSeq, "session host", kVar.mHost, "ip", kVar.mIp);
                    str3 = str2;
                    handleSession(str3, strB, kVar, "ipv6", false);
                }
                str2 = str3;
            }
        }
    }

    private void handleSession(String str, String str2, k kVar, String str3, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1872832984")) {
            iSurgeon.surgeon$dispatch("1872832984", new Object[]{this, str, str2, kVar, str3, Boolean.valueOf(z10)});
            return;
        }
        SwitchFlowStat switchFlowStat = new SwitchFlowStat(str, str3);
        if ((anet.channel.b.e1() || z10) && kVar.isSupportSmoothReconnect()) {
            ALog.e(TAG, "[handleSession]smooth reconnect", kVar.mSeq, new Object[0]);
            switchFlowStat.smoothReconnect = 1;
            kVar.isDeprecated = true;
            get(u3.i.b(str2), kVar.getConnType().c() ? 2 : 1, 0L);
        } else {
            kVar.close(true, str3 + "_connect_change");
        }
        y2.a.f17057a.commitStat(switchFlowStat);
    }

    private void handleUnitChange(String str, String str2, String str3) {
        SessionCenter sessionCenter = this;
        String str4 = str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "913289016")) {
            iSurgeon.surgeon$dispatch("913289016", new Object[]{sessionCenter, str, str4, str3});
            return;
        }
        String strB = u3.q.b(TextUtils.isEmpty(str) ? "https" : str, "://", str4);
        List<k> listH = sessionCenter.sessionPool.h(sessionCenter.getSessionRequest(strB));
        ALog.f(TAG, "handleUnitChange sessionPool sessionList: ", sessionCenter.seqNum, "host", str4, "changedUnit", str3, "sessionList", listH);
        for (k kVar : listH) {
            String str5 = kVar.unit;
            if ((str5 == null && str3 == null) || (str5 != null && str5.equals(str3))) {
                ALog.f(TAG, "unit not change", kVar.mSeq, "currSessionUnit", kVar.unit, "unit", str3);
            } else {
                ALog.e(TAG, "unit change.", kVar.mSeq, "currSessionUnit", kVar.unit, "unit", str3);
                sessionCenter.handleSession(str4, strB, kVar, "unit", false);
            }
            sessionCenter = this;
            str4 = str2;
        }
    }

    public static synchronized void init(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "422004514")) {
            iSurgeon.surgeon$dispatch("422004514", new Object[]{context});
            return;
        }
        if (context == null) {
            ALog.e(TAG, "context is null!", null, new Object[0]);
            throw new NullPointerException("init failed. context is null");
        }
        g.s(context.getApplicationContext());
        if (!mInit) {
            ALog.f(TAG, "SessionCenter init start!", null, new Object[0]);
            Map<anet.channel.c, SessionCenter> map = instancesMap;
            anet.channel.c cVar = anet.channel.c.f3816f;
            map.put(cVar, new SessionCenter(cVar));
            u3.d.a();
            NetworkStatusHelper.h(context);
            if (!anet.channel.b.l1()) {
                anet.channel.strategy.n.a().initialize(g.d());
            }
            if (g.o()) {
                d3.o.a();
            }
            mInit = true;
        }
    }

    private void setLastTryCreateH3Time(String str, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1512408443")) {
            iSurgeon.surgeon$dispatch("1512408443", new Object[]{this, str, Long.valueOf(j10)});
        } else {
            this.lastTryCreateH3TimeMap.put(str, Long.valueOf(j10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTryCreateH3FailCnt(String str, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-665608592")) {
            iSurgeon.surgeon$dispatch("-665608592", new Object[]{this, str, Integer.valueOf(i10)});
        } else {
            this.tryCreateH3FailCntMap.put(str, Integer.valueOf(i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void submitTryCreateH3Task(v vVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2064286012")) {
            iSurgeon.surgeon$dispatch("-2064286012", new Object[]{this, vVar});
            return;
        }
        Future future = this.tryCreateH3TaskMap.get(vVar);
        if (future != null && !future.isDone()) {
            ALog.f(TAG, "submitTryCreateH3Task has scheduled task", this.seqNum, new Object[0]);
            return;
        }
        ScheduledFuture<?> scheduledFutureSchedule = t3.b.f16069a.schedule(new d(vVar), 10L, TimeUnit.SECONDS);
        ALog.f(TAG, "submitTryCreateH3Task submit scheduled task", this.seqNum, new Object[0]);
        this.tryCreateH3TaskMap.put(vVar, scheduledFutureSchedule);
    }

    public static synchronized void switchEnvironment(ENV env) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2067950188")) {
            iSurgeon.surgeon$dispatch("2067950188", new Object[]{env});
            return;
        }
        try {
            if (g.g() != env) {
                ALog.f(TAG, "switch env", null, "old", g.g(), "new", env);
                g.w(env);
                anet.channel.strategy.n.a().k();
                anet.channel.strategy.a.f4017g.k();
                SpdyAgent.getInstance(g.d(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION).switchAccsServer(env == ENV.TEST ? 0 : 1);
            }
            Iterator<Map.Entry<anet.channel.c, SessionCenter>> it = instancesMap.entrySet().iterator();
            while (it.hasNext()) {
                SessionCenter value = it.next().getValue();
                if (value.config.d() != env) {
                    ALog.f(TAG, "remove instance", value.seqNum, "ENVIRONMENT", value.config.d());
                    value.accsSessionManager.c(false);
                    value.innerListener.c();
                    it.remove();
                }
            }
        } catch (Throwable th2) {
            ALog.d(TAG, "switch env error.", null, th2, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x003d A[Catch: all -> 0x0027, TryCatch #0 {, blocks: (B:4:0x000e, B:6:0x0018, B:11:0x002a, B:13:0x0030, B:23:0x004b, B:27:0x005b, B:30:0x00b3, B:32:0x00b9, B:34:0x00bf, B:36:0x00cb, B:40:0x00d7, B:44:0x00e0, B:47:0x0118, B:18:0x003d, B:16:0x0037), top: B:52:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0047  */
    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x0055 A[ADDED_TO_REGION] */
    public synchronized void tryCreateH3Session(v vVar, k kVar) {
        boolean z10;
        boolean zF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-816431873")) {
            iSurgeon.surgeon$dispatch("-816431873", new Object[]{this, vVar, kVar});
            return;
        }
        if (!anet.channel.b.I0()) {
            if (!anet.channel.b.q0()) {
                if (anet.channel.b.p0(vVar.q())) {
                    z10 = false;
                }
            }
            zF = k3.a.f(vVar.q());
            if (z10) {
            }
            ALog.f(TAG, "tryCreateH3Session return", null, "globalHttp3Enable", Boolean.valueOf(z10), "currNetworkHttp3Enable", Boolean.valueOf(zF));
        }
        if (!anet.channel.b.r0()) {
            if (anet.channel.b.p0(vVar.q())) {
                z10 = false;
            }
            zF = k3.a.f(vVar.q());
            if (z10 || !zF) {
                ALog.f(TAG, "tryCreateH3Session return", null, "globalHttp3Enable", Boolean.valueOf(z10), "currNetworkHttp3Enable", Boolean.valueOf(zF));
            }
            String strQ = vVar.q();
            long lastTryCreateH3Time = getLastTryCreateH3Time(strQ);
            int tryCreateH3FailCnt = getTryCreateH3FailCnt(strQ);
            long jCurrentTimeMillis = System.currentTimeMillis() - lastTryCreateH3Time;
            long tryH3MinInterval = getTryH3MinInterval(tryCreateH3FailCnt);
            ALog.f(TAG, "tryCreateH3Session", this.seqNum, "host", strQ, "tryCreateH3FailCnt", Integer.valueOf(tryCreateH3FailCnt), "currInterval", Long.valueOf(jCurrentTimeMillis), "h3CreateMinInterval", Long.valueOf(tryH3MinInterval));
            if (jCurrentTimeMillis <= tryH3MinInterval || tryCreateH3FailCnt >= 20 || g.n()) {
                ALog.f(TAG, "tryCreateH3Session 未触发", this.seqNum, "host", strQ, "connType", kVar != null ? String.valueOf(kVar.getConnType()) : "no_session", "tryCreateH3Interval", Boolean.valueOf(jCurrentTimeMillis > tryH3MinInterval), "tryCreateH3FailCnt<20", Boolean.valueOf(tryCreateH3FailCnt < 20), "isFg", Boolean.valueOf(!g.n()));
            } else {
                tryCreateH3SessionInner(strQ, vVar, kVar);
            }
            return;
        }
        z10 = true;
        zF = k3.a.f(vVar.q());
        if (z10) {
        }
        ALog.f(TAG, "tryCreateH3Session return", null, "globalHttp3Enable", Boolean.valueOf(z10), "currNetworkHttp3Enable", Boolean.valueOf(zF));
    }

    private synchronized void tryCreateH3SessionInner(String str, v vVar, k kVar) throws Throwable {
        char c10;
        char c11;
        List listE;
        char c12;
        boolean z10;
        k next;
        try {
            try {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "491368421")) {
                    iSurgeon.surgeon$dispatch("491368421", new Object[]{this, str, vVar, kVar});
                    return;
                }
                boolean z11 = kVar != null && kVar.mSessionStat.sessionStrategyTransType == 1;
                boolean zCurrSessionNeedTransAMDC = currSessionNeedTransAMDC(kVar);
                setLastTryCreateH3Time(str, System.currentTimeMillis());
                if (zCurrSessionNeedTransAMDC) {
                    listE = anet.channel.strategy.n.a().e(str, k3.a.f14334k);
                    if (listE.isEmpty()) {
                        c10 = 5;
                        c11 = 3;
                        listE = null;
                        z10 = false;
                    } else {
                        c10 = 5;
                        c11 = 3;
                        ALog.f(TAG, "tryCreateH3SessionInner 兜底策略迁移到amdc", this.seqNum, "host", str, "transStrategyList", listE);
                        z10 = true;
                    }
                    c12 = 2;
                } else {
                    c10 = 5;
                    c11 = 3;
                    boolean z12 = NetworkStatusHelper.f3968a;
                    listE = (anet.channel.status.b.f3981j && anet.channel.b.t1()) ? anet.channel.strategy.n.a().e(str, z11 ? k3.a.f14333j : k3.a.f14332i) : anet.channel.strategy.n.a().l(str, z11 ? k3.a.f14333j : k3.a.f14332i);
                    if (!listE.isEmpty() || z11) {
                        c12 = 2;
                    } else {
                        listE = anet.channel.strategy.n.a().s(str, k3.a.f14332i);
                        String strValueOf = kVar != null ? String.valueOf(kVar.getConnType()) : "no_session";
                        if (listE.isEmpty()) {
                            ALog.f(TAG, "tryCreateH3SessionInner 无h3策略", this.seqNum, "host", str, "connType", strValueOf);
                            return;
                        } else {
                            c12 = 2;
                            ALog.f(TAG, "tryCreateH3SessionInner 使用localdns兜底策略", this.seqNum, "host", str, "当前connType", strValueOf);
                        }
                    }
                    z10 = false;
                }
                if (listE == null || listE.isEmpty()) {
                    String str2 = this.seqNum;
                    Boolean boolValueOf = Boolean.valueOf(zCurrSessionNeedTransAMDC);
                    Boolean boolValueOf2 = Boolean.valueOf(z11);
                    Object[] objArr = new Object[6];
                    objArr[0] = "host";
                    objArr[1] = str;
                    objArr[c12] = "currSessionNeedTransAMDC";
                    objArr[c11] = boolValueOf;
                    objArr[4] = "isOldSessionFromLocalStrategyTrans";
                    objArr[c10] = boolValueOf2;
                    ALog.f(TAG, "tryCreateH3SessionInner transStrategyList is empty", str2, objArr);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (anet.channel.strategy.d dVar : listE) {
                    ConnProtocol protocol = dVar.getProtocol();
                    try {
                        IPConnStrategy iPConnStrategyM96clone = ((IPConnStrategy) dVar).m96clone();
                        try {
                            if ("http3".equals(protocol.name)) {
                                try {
                                    iPConnStrategyM96clone.changeProtocol(ConnProtocol.valueOf("http3_1rtt", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT));
                                } catch (Throwable unused) {
                                }
                            }
                            arrayList.add(iPConnStrategyM96clone);
                        } catch (Throwable unused2) {
                        }
                    } catch (Throwable unused3) {
                    }
                }
                List list = arrayList.size() == listE.size() ? arrayList : listE;
                if (vVar.s()) {
                    try {
                        vVar.d(1000L);
                    } catch (Exception e10) {
                        ALog.d(TAG, "tryCreateH3SessionInner sessionRequest.await exception", null, e10, new Object[0]);
                    }
                }
                List<k> listH = this.sessionPool.h(vVar);
                HashSet hashSet = new HashSet();
                if (kVar != null) {
                    hashSet.add(kVar);
                }
                Iterator<k> it = listH.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        String strA = u3.o.a(this.seqNum);
                        c cVar = new c(hashSet, str, z10, strA, vVar);
                        boolean z13 = z10;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("tryCreateH3SessionInner 使用迁移策略建连 ");
                        sb2.append(zCurrSessionNeedTransAMDC ? "localdns连接迁移" : "h2连接迁移");
                        sb2.append(" start");
                        String string = sb2.toString();
                        Boolean boolValueOf3 = Boolean.valueOf(zCurrSessionNeedTransAMDC);
                        Boolean boolValueOf4 = Boolean.valueOf(z11);
                        String string2 = list.toString();
                        Object[] objArr2 = new Object[8];
                        objArr2[0] = "host";
                        objArr2[1] = str;
                        objArr2[c12] = "currSessionNeedTransAMDC";
                        objArr2[c11] = boolValueOf3;
                        objArr2[4] = "isOldSessionFromLocalStrategyTrans";
                        objArr2[c10] = boolValueOf4;
                        objArr2[6] = "h3StrategyList";
                        objArr2[7] = string2;
                        ALog.f(TAG, string, strA, objArr2);
                        vVar.x(this.context, 1, anet.channel.b.I0() ? e3.d.f13024a : 2, strA, cVar, 45000L, list);
                        H3TransOptStat h3TransOptStat = new H3TransOptStat();
                        h3TransOptStat.host = str;
                        h3TransOptStat.type = z13 ? "local_strategy_trans_create" : "h3_trans_create";
                        if (kVar != null) {
                            h3TransOptStat.xqcConnEnv = kVar.mSessionStat.xqcConnEnv;
                        }
                        y2.a.f17057a.commitStat(h3TransOptStat);
                        return;
                    }
                    next = it.next();
                    if ((!z10 && next.getConnType().b()) || (z10 && next.getConnStrategy().getIpSource() == 0)) {
                        break;
                    } else if (1 == next.getConnType().a()) {
                        hashSet.add(next);
                    }
                }
                ALog.f(TAG, z10 ? "tryCreateH3SessionInner amdc策略已存在" : "tryCreateH3SessionInner h3连接存在", next.mSeq, new Object[0]);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public void asyncGet(u3.i iVar, int i10, long j10, m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "656969808")) {
            iSurgeon.surgeon$dispatch("656969808", new Object[]{this, iVar, Integer.valueOf(i10), Long.valueOf(j10), mVar});
            return;
        }
        if (mVar == null) {
            throw new NullPointerException("cb is null");
        }
        if (j10 <= 0) {
            throw new InvalidParameterException("timeout must > 0");
        }
        try {
            getInternalAsync(iVar, i10, j10, mVar);
        } catch (Exception unused) {
            mVar.a();
        }
    }

    public void closeAndReCreateSession(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-534134570")) {
            iSurgeon.surgeon$dispatch("-534134570", new Object[]{this, str});
            return;
        }
        String strB = u3.q.b("https", "://", str);
        for (k kVar : this.sessionPool.h(getSessionRequest(strB))) {
            ALog.e("awcn.forceIp", "closeSession: ".concat(str), kVar.mSeq, new Object[0]);
            kVar.close(false, "closeAndReCreate");
        }
        get(u3.i.b(strB), 1, 0L);
        ALog.e("awcn.forceIp", android.taobao.windvane.embed.a.c("session get: ", strB), null, new Object[0]);
    }

    @Deprecated
    public void enterBackground() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1852110318")) {
            iSurgeon.surgeon$dispatch("1852110318", new Object[]{this});
        } else {
            u3.d.c();
        }
    }

    @Deprecated
    public void enterForeground() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1814696519")) {
            iSurgeon.surgeon$dispatch("-1814696519", new Object[]{this});
        } else {
            u3.d.d();
        }
    }

    public void forceRecreateAccsSession() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1959217900")) {
            iSurgeon.surgeon$dispatch("1959217900", new Object[]{this});
        } else {
            this.accsSessionManager.c(true);
        }
    }

    public k get(u3.i iVar, int i10, int i11, long j10) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "778628404")) {
            return (k) iSurgeon.surgeon$dispatch("778628404", new Object[]{this, iVar, Integer.valueOf(i10), Integer.valueOf(i11), Long.valueOf(j10)});
        }
        if (iVar == null || (str = iVar.f16361g) == null) {
            str = this.seqNum;
        }
        String str2 = str;
        try {
            return getInternal(iVar, i10, i11, j10, null);
        } catch (NoAvailStrategyException e10) {
            ALog.f(TAG, "[Get]" + e10.getMessage(), str2, null, "url", iVar.f16359e);
            return null;
        } catch (ConnectException e11) {
            ALog.e(TAG, "[Get]connect exception", str2, "errMsg", e11.getMessage(), "url", iVar.f16359e);
            return null;
        } catch (InvalidParameterException e12) {
            ALog.d(TAG, "[Get]param url is invalid", str2, e12, "url", iVar);
            return null;
        } catch (TimeoutException e13) {
            ALog.d(TAG, "[Get]timeout exception", str2, e13, "url", iVar.f16359e);
            return null;
        } catch (Exception e14) {
            ALog.d(TAG, ah1.d.a(e14, new StringBuilder("[Get]")), str2, null, "url", iVar.f16359e);
            return null;
        }
    }

    public List<k> getConnSessionList(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "244703129") ? (List) iSurgeon.surgeon$dispatch("244703129", new Object[]{this, str}) : this.sessionPool.h(getSessionRequest(u3.q.b("https", "://", str)));
    }

    public k getInternal(u3.i iVar, int i10, int i11, long j10, m mVar) throws Exception {
        String str;
        o oVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "201795598")) {
            return (k) iSurgeon.surgeon$dispatch("201795598", new Object[]{this, iVar, Integer.valueOf(i10), Integer.valueOf(i11), Long.valueOf(j10), mVar});
        }
        if (!mInit) {
            ALog.e(TAG, "getInternal not inited!", this.seqNum, new Object[0]);
            throw new IllegalStateException("getInternal not inited");
        }
        if (iVar == null) {
            throw new InvalidParameterException("httpUrl is null");
        }
        String str2 = iVar.f16361g;
        if (str2 == null) {
            str2 = this.seqNum;
        }
        String str3 = iVar.f16359e;
        String str4 = "ALL";
        int i12 = e3.e.f13025a;
        if (i10 == 1) {
            str = "LongLink";
        } else {
            str = i10 == i12 ? "ALL" : "ShortLink";
        }
        int i13 = e3.d.f13024a;
        if (i11 == 1) {
            str4 = "TCP";
        } else if (i11 != i13) {
            str4 = "UDP";
        }
        ALog.e(TAG, "getInternal", str2, "u", str3, "sessionType", str, "protocolType", str4, "timeout", Long.valueOf(j10));
        v sessionRequestByUrl = getSessionRequestByUrl(iVar);
        k kVarG = this.sessionPool.g(sessionRequestByUrl, i10, i11);
        if (kVarG != null) {
            ALog.f(TAG, "get internal hit cache session", str2, "host", iVar.f16356b, "session", kVarG);
            Set<String> setG = r3.g.f().g();
            if (anet.channel.b.I0()) {
                setG = r3.g.f().e();
            }
            if (setG.contains(kVarG.getRealHost()) && kVarG.getConnType() != null && ((!kVarG.getConnType().b() && u3.a.f16334o.booleanValue()) || currSessionNeedTransAMDC(kVarG))) {
                t3.b.f(1, new b(sessionRequestByUrl, kVarG, str2));
                return kVarG;
            }
        } else {
            if (this.config == anet.channel.c.f3816f && i10 != 2) {
                if (mVar == null) {
                    return null;
                }
                mVar.a();
                return null;
            }
            if (g.m() && i10 == 1 && anet.channel.b.w() && (oVarB = this.attributeManager.b(iVar.f16356b)) != null && oVarB.f3863c) {
                ALog.h(TAG, "app background, forbid to create accs session", str2, new Object[0]);
                throw new ConnectException("accs session connecting forbidden in background");
            }
            sessionRequestByUrl.w(this.context, i10, i11, u3.o.a(str2), mVar, j10);
            if (mVar == null && j10 > 0 && ((i10 == i12 || sessionRequestByUrl.o() == i10) && (i11 == i13 || sessionRequestByUrl.n() == i11))) {
                sessionRequestByUrl.d(j10);
                k kVarG2 = this.sessionPool.g(sessionRequestByUrl, i10, i11);
                if (kVarG2 != null) {
                    return kVarG2;
                }
                throw new ConnectException("session connecting failed or timeout");
            }
        }
        return kVarG;
    }

    public void getInternalAsync(u3.i iVar, int i10, long j10, m mVar) throws Exception {
        o oVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1248398945")) {
            iSurgeon.surgeon$dispatch("1248398945", new Object[]{this, iVar, Integer.valueOf(i10), Long.valueOf(j10), mVar});
            return;
        }
        if (!mInit) {
            ALog.e(TAG, "getInternal not inited!", this.seqNum, new Object[0]);
            throw new IllegalStateException("getInternal not inited");
        }
        if (iVar == null) {
            throw new InvalidParameterException("httpUrl is null");
        }
        if (mVar == null) {
            throw new InvalidParameterException("sessionGetCallback is null");
        }
        String str = iVar.f16361g;
        if (str == null) {
            str = this.seqNum;
        }
        ALog.c(TAG, "getInternal", str, "u", iVar.f16359e, "sessionType", i10 == 1 ? "LongLink" : "ShortLink", "timeout", Long.valueOf(j10));
        v sessionRequestByUrl = getSessionRequestByUrl(iVar);
        k kVarF = this.sessionPool.f(sessionRequestByUrl, i10);
        if (kVarF != null) {
            ALog.f(TAG, "get internal hit cache session", str, "host", iVar.f16356b, "session", kVarF);
            mVar.b(kVarF);
            return;
        }
        if (this.config == anet.channel.c.f3816f && i10 != 2) {
            mVar.a();
            return;
        }
        if (g.m() && i10 == 1 && anet.channel.b.w() && (oVarB = this.attributeManager.b(iVar.f16356b)) != null && oVarB.f3863c) {
            ALog.h(TAG, "app background, forbid to create accs session", str, new Object[0]);
            throw new ConnectException("accs session connecting forbidden in background");
        }
        sessionRequestByUrl.y(this.context, i10, u3.o.a(str), mVar, j10);
    }

    public k getSessionBySessionPool(String str, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-288483186") ? (k) iSurgeon.surgeon$dispatch("-288483186", new Object[]{this, str, Integer.valueOf(i10)}) : this.sessionPool.g(getSessionRequestByUrl(u3.i.b(u3.q.b("https", "://", str))), i10, e3.d.f13024a);
    }

    public String getSessionNotReuseReason(u3.i iVar) {
        String str;
        char c10;
        char c11;
        char c12;
        String strConcat;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1291211447")) {
            return (String) iSurgeon.surgeon$dispatch("-1291211447", new Object[]{this, iVar});
        }
        v sessionRequestByUrl = getSessionRequestByUrl(iVar);
        if (sessionRequestByUrl == null) {
            return null;
        }
        if (iVar == null || (str = iVar.f16361g) == null) {
            str = this.seqNum;
        }
        if (this.sessionPool.g(sessionRequestByUrl, 1, e3.d.f13024a) != null) {
            str2 = "allready_has_session";
            c10 = 5;
            c11 = 3;
            c12 = 4;
        } else {
            String str3 = sessionRequestByUrl.s() ? "session_connecting" : CodeInputView.EMPTY_TEXT;
            if (sessionRequestByUrl.f4178h == null || sessionRequestByUrl.f4178h == sessionRequestByUrl.f4177g || sessionRequestByUrl.f4178h.mStatus < 4 || sessionRequestByUrl.f4178h.getConnType().c() || sessionRequestByUrl.f4178h.mSessionStat == null) {
                c10 = 5;
                c11 = 3;
                c12 = 4;
                strConcat = TextUtils.isEmpty(str3) ? "no_last_session" : str3.concat("|no_last_session");
            } else {
                String str4 = "last_close_reason:" + sessionRequestByUrl.f4178h.mSessionStat.closeReason;
                c10 = 5;
                c11 = 3;
                c12 = 4;
                ALog.f(TAG, "getSessionNotReuseReason has last session", str, "host", iVar.f16356b, "last", sessionRequestByUrl.f4178h, "connecting", sessionRequestByUrl.f4177g, "lastStatus", Integer.valueOf(sessionRequestByUrl.f4178h.mStatus), "currReason", str4);
                if (TextUtils.isEmpty(str3)) {
                    str2 = str4;
                } else {
                    strConcat = com.aliexpress.framework.base.a.a(str3, "|", str4);
                }
            }
            str2 = strConcat;
        }
        String str5 = iVar.f16356b;
        String str6 = iVar.f16359e;
        Object[] objArr = new Object[6];
        objArr[0] = "host";
        objArr[1] = str5;
        objArr[2] = "reason";
        objArr[c11] = str2;
        objArr[c12] = "url";
        objArr[c10] = str6;
        ALog.f(TAG, "getSessionNotReuseReason", str, objArr);
        return str2;
    }

    public v getSessionRequest(String str, String str2) {
        v vVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2043736750")) {
            return (v) iSurgeon.surgeon$dispatch("-2043736750", new Object[]{this, str, str2});
        }
        String strB = android.taobao.windvane.jsbridge.api.d.b(str, str2);
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        synchronized (this.srCache) {
            try {
                vVar = this.srCache.get(strB);
                if (vVar == null) {
                    vVar = new v(str, str2, this);
                    this.srCache.put(strB, vVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return vVar;
    }

    public w getStandbySessionInstance(u3.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1188847836")) {
            return (w) iSurgeon.surgeon$dispatch("1188847836", new Object[]{this, iVar});
        }
        v sessionRequestByUrl = getSessionRequestByUrl(iVar);
        if (sessionRequestByUrl != null) {
            return w.h(sessionRequestByUrl);
        }
        return null;
    }

    public k getThrowsException(String str, long j10) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1294181598") ? (k) iSurgeon.surgeon$dispatch("1294181598", new Object[]{this, str, Long.valueOf(j10)}) : getInternal(u3.i.b(str), e3.e.f13025a, e3.d.f13024a, j10, null);
    }

    public void h3ConnectPreCreate(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-644295072")) {
            iSurgeon.surgeon$dispatch("-644295072", new Object[]{this, str});
            return;
        }
        String strB = u3.q.b("https", "://", str);
        H3PreHotStat h3PreHotStat = new H3PreHotStat();
        h3PreHotStat.host = str;
        v sessionRequest = getSessionRequest(strB);
        boolean zS = sessionRequest.s();
        if (zS) {
            try {
                sessionRequest.d(1000L);
            } catch (Exception e10) {
                ALog.d(TAG, "h3PreHotConnect sessionRequest.await exception", null, e10, new Object[0]);
            }
        }
        h3PreHotStat.hasConnectingSesison = zS ? "true" : "false";
        List<k> listH = this.sessionPool.h(sessionRequest);
        if (listH.isEmpty()) {
            ALog.f(TAG, "h3PreHotConnect 无长连，开始创建", null, new Object[0]);
            get(u3.i.b(strB), 1, 0L);
            h3PreHotStat.preHotType = "create";
            y2.a.f17057a.commitStat(h3PreHotStat);
            return;
        }
        for (k kVar : listH) {
            if (kVar.getConnType().b() || kVar.isStandby) {
                ALog.f(TAG, "h3PreHotConnect h3连接已创建, 或使用备用连接", kVar.mSeq, "isStandbyComplex", Boolean.valueOf(kVar.isStandby));
                h3PreHotStat.preHotType = "has_h3_session";
                break;
            } else {
                ALog.f(TAG, "h3PreHotConnect 废弃已存在长连", kVar.mSeq, new Object[0]);
                kVar.isDeprecated = true;
                h3PreHotStat.preHotType = "deprecated_and_create";
                h3PreHotStat.deprecatedCnt++;
            }
        }
        if (h3PreHotStat.deprecatedCnt > 0 && "deprecated_and_create".equals(h3PreHotStat.preHotType)) {
            ALog.f(TAG, "h3PreHotConnect 废弃已存在长连, 开始创建h3长连", null, new Object[0]);
            get(u3.i.b(strB), 1, 0L);
        }
        y2.a.f17057a.commitStat(h3PreHotStat);
    }

    public void registerAccsSessionListener(i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1439010754")) {
            iSurgeon.surgeon$dispatch("1439010754", new Object[]{this, iVar});
        } else {
            this.accsSessionManager.e(iVar);
        }
    }

    public void registerPublicKey(String str, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1559045256")) {
            iSurgeon.surgeon$dispatch("-1559045256", new Object[]{this, str, Integer.valueOf(i10)});
        } else {
            this.attributeManager.d(str, i10);
        }
    }

    public void registerSessionInfo(o oVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "726877373")) {
            iSurgeon.surgeon$dispatch("726877373", new Object[]{this, oVar});
            return;
        }
        ALog.f(TAG, "registerSessionInfo:" + oVar, null, new Object[0]);
        this.attributeManager.e(oVar);
        if (oVar.f3862b) {
            this.accsSessionManager.a();
        }
    }

    @Deprecated
    public synchronized void switchEnv(ENV env) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1956375738")) {
            iSurgeon.surgeon$dispatch("-1956375738", new Object[]{this, env});
        } else {
            switchEnvironment(env);
        }
    }

    public void unregisterAccsSessionListener(i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "922938249")) {
            iSurgeon.surgeon$dispatch("922938249", new Object[]{this, iVar});
        } else {
            this.accsSessionManager.f(iVar);
        }
    }

    public void unregisterSessionInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-341077546")) {
            iSurgeon.surgeon$dispatch("-341077546", new Object[]{this, str});
            return;
        }
        ALog.f(TAG, "unregisterSessionInfo", null, "host", str);
        o oVarF = this.attributeManager.f(str);
        if (oVarF == null || !oVarF.f3862b) {
            return;
        }
        this.accsSessionManager.a();
    }

    @Deprecated
    public k getThrowsException(String str, ConnType.TypeLevel typeLevel, long j10) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-692989004")) {
            return (k) iSurgeon.surgeon$dispatch("-692989004", new Object[]{this, str, typeLevel, Long.valueOf(j10)});
        }
        return getInternal(u3.i.b(str), typeLevel == ConnType.TypeLevel.SPDY ? 1 : 2, e3.d.f13024a, j10, null);
    }

    public k getThrowsException(u3.i iVar, int i10, long j10) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-643925329") ? (k) iSurgeon.surgeon$dispatch("-643925329", new Object[]{this, iVar, Integer.valueOf(i10), Long.valueOf(j10)}) : getInternal(iVar, i10, e3.d.f13024a, j10, null);
    }

    public k getSessionBySessionPool(u3.i iVar, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-281229670") ? (k) iSurgeon.surgeon$dispatch("-281229670", new Object[]{this, iVar, Integer.valueOf(i10)}) : this.sessionPool.g(getSessionRequestByUrl(iVar), i10, e3.d.f13024a);
    }

    @Deprecated
    public k getThrowsException(u3.i iVar, ConnType.TypeLevel typeLevel, long j10) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "611484670")) {
            return (k) iSurgeon.surgeon$dispatch("611484670", new Object[]{this, iVar, typeLevel, Long.valueOf(j10)});
        }
        return getInternal(iVar, typeLevel == ConnType.TypeLevel.SPDY ? 1 : 2, e3.d.f13024a, j10, null);
    }

    public static synchronized SessionCenter getInstance(anet.channel.c cVar) {
        Context contextA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "326102114")) {
            return (SessionCenter) iSurgeon.surgeon$dispatch("326102114", new Object[]{cVar});
        }
        if (cVar != null) {
            if (!mInit && (contextA = u3.s.a()) != null) {
                init(contextA);
            }
            SessionCenter sessionCenter = instancesMap.get(cVar);
            if (sessionCenter == null) {
                sessionCenter = new SessionCenter(cVar);
                instancesMap.put(cVar, sessionCenter);
            }
            return sessionCenter;
        }
        throw new NullPointerException("config is null!");
    }

    public void asyncGet(u3.i iVar, int i10, long j10, RequestStatistic requestStatistic, m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1322546530")) {
            iSurgeon.surgeon$dispatch("1322546530", new Object[]{this, iVar, Integer.valueOf(i10), Long.valueOf(j10), requestStatistic, mVar});
            return;
        }
        if (mVar == null) {
            throw new NullPointerException("cb is null");
        }
        if (j10 > 0) {
            try {
                getInternalAsync(iVar, i10, j10, mVar);
                return;
            } catch (Exception e10) {
                if (requestStatistic != null && iVar != null) {
                    if (e10 instanceof NoAvailStrategyException) {
                        requestStatistic.amdcMissType = anet.channel.strategy.o.f4058b.b(iVar.f16356b) ? 1 : 0;
                    } else if (!(e10 instanceof IllegalStateException) && !(e10 instanceof InvalidParameterException)) {
                        requestStatistic.amdcMissType = 2;
                    }
                }
                mVar.a();
                return;
            }
        }
        throw new InvalidParameterException("timeout must > 0");
    }

    public k getThrowsException(u3.i iVar, int i10, int i11, long j10) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "588535816") ? (k) iSurgeon.surgeon$dispatch("588535816", new Object[]{this, iVar, Integer.valueOf(i10), Integer.valueOf(i11), Long.valueOf(j10)}) : getInternal(iVar, i10, i11, j10, null);
    }

    public v getSessionRequest(String str) {
        v vVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1463843768")) {
            return (v) iSurgeon.surgeon$dispatch("-1463843768", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.srCache) {
            try {
                vVar = this.srCache.get(str);
                if (vVar == null) {
                    vVar = new v(this, str);
                    this.srCache.put(str, vVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return vVar;
    }

    @Deprecated
    public static synchronized SessionCenter getInstance() {
        Context contextA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1189669072")) {
            return (SessionCenter) iSurgeon.surgeon$dispatch("1189669072", new Object[0]);
        }
        if (!mInit && (contextA = u3.s.a()) != null) {
            init(contextA);
        }
        SessionCenter sessionCenter = null;
        for (Map.Entry<anet.channel.c, SessionCenter> entry : instancesMap.entrySet()) {
            SessionCenter value = entry.getValue();
            if (entry.getKey() != anet.channel.c.f3816f) {
                return value;
            }
            sessionCenter = value;
        }
        return sessionCenter;
    }

    @Deprecated
    public static synchronized void init(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-773215124")) {
            iSurgeon.surgeon$dispatch("-773215124", new Object[]{context, str});
        } else {
            init(context, str, g.g());
        }
    }

    public static synchronized void init(Context context, String str, ENV env) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "640997717")) {
            iSurgeon.surgeon$dispatch("640997717", new Object[]{context, str, env});
            return;
        }
        if (context != null) {
            anet.channel.c cVarB = anet.channel.c.b(str, env);
            if (cVarB == null) {
                cVarB = new anet.channel.c.a().c(str).e(env).a();
            }
            switchEnvironment(env);
            init(context, cVarB);
            return;
        }
        ALog.e(TAG, "context is null!", null, new Object[0]);
        throw new NullPointerException("init failed. context is null");
    }

    public k get(String str, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1196987186") ? (k) iSurgeon.surgeon$dispatch("1196987186", new Object[]{this, str, Long.valueOf(j10)}) : get(u3.i.b(str), e3.e.f13025a, j10);
    }

    @Deprecated
    public k get(String str, ConnType.TypeLevel typeLevel, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1720787448")) {
            return (k) iSurgeon.surgeon$dispatch("-1720787448", new Object[]{this, str, typeLevel, Long.valueOf(j10)});
        }
        return get(u3.i.b(str), typeLevel == ConnType.TypeLevel.SPDY ? 1 : 2, j10);
    }

    public static synchronized void init(Context context, anet.channel.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1343255806")) {
            iSurgeon.surgeon$dispatch("1343255806", new Object[]{context, cVar});
            return;
        }
        if (context == null) {
            ALog.e(TAG, "context is null!", null, new Object[0]);
            throw new NullPointerException("init failed. context is null");
        }
        if (cVar != null) {
            init(context);
            if (!instancesMap.containsKey(cVar)) {
                instancesMap.put(cVar, new SessionCenter(cVar));
            }
            return;
        }
        ALog.e(TAG, "paramter config is null!", null, new Object[0]);
        throw new NullPointerException("init failed. config is null");
    }

    @Deprecated
    public k get(u3.i iVar, ConnType.TypeLevel typeLevel, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "752474154")) {
            return (k) iSurgeon.surgeon$dispatch("752474154", new Object[]{this, iVar, typeLevel, Long.valueOf(j10)});
        }
        return get(iVar, typeLevel == ConnType.TypeLevel.SPDY ? 1 : 2, j10);
    }

    public k get(u3.i iVar, int i10, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "470585347") ? (k) iSurgeon.surgeon$dispatch("470585347", new Object[]{this, iVar, Integer.valueOf(i10), Long.valueOf(j10)}) : get(iVar, i10, e3.d.f13024a, j10);
    }
}
