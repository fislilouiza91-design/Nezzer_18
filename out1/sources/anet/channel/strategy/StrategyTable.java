package anet.channel.strategy;

import android.text.TextUtils;
import androidx.p004work.WorkRequest;
import anet.channel.entity.ConnType;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.utils.SerialLruCache;
import anet.channel.util.ALog;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class StrategyTable implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int FRESH_TTL = 30000;
    private static final int MAX_HOST_COUNT_IN_ONCE_UPDATE = 40;
    private static final int MAX_HOST_SIZE = 256;
    private static final String TAG = "awcn.StrategyTable";
    private static final long serialVersionUID = 6044722613437834958L;
    protected volatile String clientIp;
    private volatile transient int configVersion;
    private HostLruCache hostStrategyMap;
    Map<String, Long> ipv6BlackList;
    protected transient boolean isChanged = false;
    private boolean policyRace;
    protected String uniqueId;
    private static transient boolean isStrategyUpgrade = anet.channel.b.k1();
    protected static Comparator<StrategyCollection> comparator = new a();

    public static class HostLruCache extends SerialLruCache<String, StrategyCollection> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = -4001655685948369525L;

        public HostLruCache(int i10) {
            super(i10);
        }

        @Override // anet.channel.strategy.utils.SerialLruCache
        public boolean entryRemoved(Map.Entry<String, StrategyCollection> entry) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1718096665")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1718096665", new Object[]{this, entry})).booleanValue();
            }
            if (!entry.getValue().isFixed) {
                return true;
            }
            Iterator<Map.Entry<String, StrategyCollection>> it = entrySet().iterator();
            while (it.hasNext()) {
                if (!it.next().getValue().isFixed) {
                    it.remove();
                    break;
                }
            }
            return false;
        }
    }

    public static final class a implements Comparator<StrategyCollection> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.Comparator
        public final int compare(StrategyCollection strategyCollection, StrategyCollection strategyCollection2) {
            StrategyCollection strategyCollection3 = strategyCollection;
            StrategyCollection strategyCollection4 = strategyCollection2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1618857984")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1618857984", new Object[]{this, strategyCollection3, strategyCollection4})).intValue();
            }
            if (strategyCollection3.ttl != strategyCollection4.ttl) {
                return strategyCollection3.ttl - strategyCollection4.ttl > 0 ? 1 : -1;
            }
            return strategyCollection3.host.compareTo(strategyCollection4.host);
        }
    }

    public StrategyTable(String str) {
        this.uniqueId = str;
        checkInit();
    }

    private void checkInitHost() {
        TreeSet treeSet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2024338813")) {
            iSurgeon.surgeon$dispatch("-2024338813", new Object[]{this});
            return;
        }
        try {
            if (r3.g.f().h(this.uniqueId)) {
                synchronized (this.hostStrategyMap) {
                    try {
                        treeSet = null;
                        for (String str : r3.g.f().e()) {
                            if (!this.hostStrategyMap.containsKey(str)) {
                                this.hostStrategyMap.put(str, new StrategyCollection(str));
                                if (treeSet == null) {
                                    treeSet = new TreeSet();
                                }
                                treeSet.add(str);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (treeSet != null) {
                    sendAmdcRequest(treeSet);
                }
            }
        } catch (Exception e10) {
            ALog.d(TAG, "checkInitHost failed", this.uniqueId, e10, new Object[0]);
        }
    }

    private void fillUpdateHosts(Set<String> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-567046501")) {
            iSurgeon.surgeon$dispatch("-567046501", new Object[]{this, set});
            return;
        }
        TreeSet<StrategyCollection> treeSet = new TreeSet(comparator);
        synchronized (this.hostStrategyMap) {
            treeSet.addAll(this.hostStrategyMap.values());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (StrategyCollection strategyCollection : treeSet) {
            if (!strategyCollection.isExpired() || set.size() >= MAX_HOST_COUNT_IN_ONCE_UPDATE) {
                return;
            }
            if (strategyCollection.isAllowUpdate(false)) {
                strategyCollection.ttl = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS + jCurrentTimeMillis;
                set.add(strategyCollection.host);
            }
        }
    }

    private void initStrategy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1759692580")) {
            iSurgeon.surgeon$dispatch("1759692580", new Object[]{this});
        } else if (r3.g.f().h(this.uniqueId)) {
            for (String str : r3.g.f().e()) {
                this.hostStrategyMap.put(str, new StrategyCollection(str));
            }
        }
    }

    private void sendAmdcRequest(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1898657327")) {
            iSurgeon.surgeon$dispatch("-1898657327", new Object[]{this, str});
            return;
        }
        TreeSet treeSet = new TreeSet();
        treeSet.add(str);
        sendAmdcRequest(treeSet);
    }

    private void updateDns(q.g gVar) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-368322936")) {
            iSurgeon.surgeon$dispatch("-368322936", new Object[]{this, gVar});
            return;
        }
        q.d[] dVarArr = gVar.f4137c;
        if (dVarArr == null) {
            return;
        }
        synchronized (this.hostStrategyMap) {
            for (q.d dVar : dVarArr) {
                try {
                    if (dVar != null && (str = dVar.f4105a) != null) {
                        if (dVar.f4110f) {
                            this.hostStrategyMap.remove(str);
                        } else {
                            StrategyCollection strategyCollection = this.hostStrategyMap.get(str);
                            if (strategyCollection == null) {
                                strategyCollection = new StrategyCollection(dVar.f4105a);
                                this.hostStrategyMap.put(dVar.f4105a, strategyCollection);
                            }
                            strategyCollection.updateStrategy(dVar);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private void updateDnsInfo(q.g gVar) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "295613690")) {
            iSurgeon.surgeon$dispatch("295613690", new Object[]{this, gVar});
            return;
        }
        q.e[] eVarArr = gVar.f4136b;
        if (eVarArr == null) {
            return;
        }
        synchronized (this.hostStrategyMap) {
            try {
                boolean z10 = gVar.f4146l;
                if (z10 != this.policyRace) {
                    this.policyRace = z10;
                }
                for (q.e eVar : eVarArr) {
                    if (eVar != null && (str = eVar.f4117a) != null) {
                        if (eVar.f4126j) {
                            this.hostStrategyMap.remove(str);
                        } else {
                            StrategyCollection strategyCollection = this.hostStrategyMap.get(str);
                            if (strategyCollection == null) {
                                strategyCollection = new StrategyCollection(eVar.f4117a);
                                this.hostStrategyMap.put(eVar.f4117a, strategyCollection);
                            }
                            strategyCollection.update(eVar);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void checkInit() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "143623243")) {
            iSurgeon.surgeon$dispatch("143623243", new Object[]{this});
            return;
        }
        if (this.hostStrategyMap == null) {
            this.hostStrategyMap = new HostLruCache(256);
            initStrategy();
        }
        Iterator<StrategyCollection> it = this.hostStrategyMap.values().iterator();
        while (it.hasNext()) {
            it.next().checkInit();
        }
        ALog.c(TAG, "strategy map", null, "size", Integer.valueOf(this.hostStrategyMap.size()));
        this.configVersion = anet.channel.g.o() ? 0 : -1;
        if (this.ipv6BlackList == null) {
            this.ipv6BlackList = new ConcurrentHashMap();
        }
    }

    public boolean getAbStrategyStatusByHost(String str, String str2) {
        StrategyCollection strategyCollection;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-273360960")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-273360960", new Object[]{this, str, str2})).booleanValue();
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        synchronized (this.hostStrategyMap) {
            strategyCollection = this.hostStrategyMap.get(str);
        }
        if (strategyCollection != null && strategyCollection.isExpired() && r3.a.a() == 0) {
            ALog.f(TAG, "getAbStrategyStatusByHost sc.isExpired", this.uniqueId, "host", str);
            sendAmdcRequest(str);
        }
        if (strategyCollection != null) {
            return strategyCollection.getAbStrategyStatus(str2);
        }
        return false;
    }

    public String getCnameByHost(String str) {
        StrategyCollection strategyCollection;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1061256250")) {
            return (String) iSurgeon.surgeon$dispatch("-1061256250", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.hostStrategyMap) {
            strategyCollection = this.hostStrategyMap.get(str);
        }
        if (strategyCollection != null && strategyCollection.isExpired() && r3.a.a() == 0) {
            ALog.f(TAG, "getCnameByHost sc.isExpired", this.uniqueId, "host", str);
            sendAmdcRequest(str);
        }
        String str2 = strategyCollection != null ? strategyCollection.cname : null;
        if (TextUtils.isEmpty(str2) && anet.channel.b.S()) {
            String strB = s.c().b(str);
            if (!TextUtils.isEmpty(strB)) {
                ALog.f(TAG, "use default cname", this.uniqueId, "host", str, "cname", strB, "country", anet.channel.g.e());
                return strB;
            }
        }
        return str2;
    }

    public boolean isHostInIpv6BlackList(String str, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1022791366")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1022791366", new Object[]{this, str, Long.valueOf(j10)})).booleanValue();
        }
        Long l10 = this.ipv6BlackList.get(str);
        if (l10 == null) {
            return false;
        }
        if (l10.longValue() + j10 >= System.currentTimeMillis()) {
            return true;
        }
        this.ipv6BlackList.remove(str);
        return false;
    }

    public boolean isPolicyRace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1804758942") ? ((Boolean) iSurgeon.surgeon$dispatch("1804758942", new Object[]{this})).booleanValue() : this.policyRace;
    }

    public void notifyConnEvent(String str, d dVar, b bVar) {
        StrategyCollection strategyCollection;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-623383902")) {
            iSurgeon.surgeon$dispatch("-623383902", new Object[]{this, str, dVar, bVar});
            return;
        }
        ALog.c(TAG, "[notifyConnEvent]", null, "Host", str, "IConnStrategy", dVar, "ConnEvent", bVar);
        if (!bVar.f4029a && s3.b.d(dVar.getIp())) {
            this.ipv6BlackList.put(str, Long.valueOf(System.currentTimeMillis()));
            ALog.e(TAG, "disable ipv6", null, "uniqueId", this.uniqueId, "host", str);
        }
        synchronized (this.hostStrategyMap) {
            strategyCollection = this.hostStrategyMap.get(str);
        }
        if (strategyCollection != null) {
            ConnType connTypeE = ConnType.e(dVar.getProtocol());
            if (!anet.channel.g.m() || connTypeE == null || !connTypeE.b() || bVar.f4029a) {
                strategyCollection.notifyConnEvent(dVar, bVar);
            }
        }
    }

    public void parseStrategyData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1636143475")) {
            iSurgeon.surgeon$dispatch("1636143475", new Object[]{this});
            return;
        }
        try {
            HostLruCache hostLruCache = this.hostStrategyMap;
            if (hostLruCache != null) {
                Iterator<Map.Entry<String, StrategyCollection>> it = hostLruCache.entrySet().iterator();
                while (it.hasNext()) {
                    StrategyCollection value = it.next().getValue();
                    if (value != null && value.parseStrategyData()) {
                        this.isChanged = true;
                    }
                }
            }
        } catch (Exception e10) {
            ALog.d(TAG, "parseStrategyData error !", null, e10, new Object[0]);
        }
    }

    public void printCurrStrategyTable(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1512733739")) {
            iSurgeon.surgeon$dispatch("-1512733739", new Object[]{this, str});
            return;
        }
        if (this.hostStrategyMap != null) {
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append(" 当前StrategyTable:");
            for (Map.Entry<String, StrategyCollection> entry : this.hostStrategyMap.entrySet()) {
                sb2.append("\n" + entry.getKey());
                sb2.append(": ");
                StrategyCollection value = entry.getValue();
                if (value != null) {
                    sb2.append(value.getStrategyListPrint());
                }
            }
            ALog.f(TAG, sb2.toString(), null, new Object[0]);
        }
    }

    public List<d> queryByHost(String str) {
        StrategyCollection strategyCollection;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1858440287")) {
            return (List) iSurgeon.surgeon$dispatch("-1858440287", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str) || !s3.b.a(str)) {
            return Collections.EMPTY_LIST;
        }
        checkInitHost();
        synchronized (this.hostStrategyMap) {
            try {
                strategyCollection = this.hostStrategyMap.get(str);
                if (strategyCollection == null) {
                    strategyCollection = new StrategyCollection(str);
                    this.hostStrategyMap.put(str, strategyCollection);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (strategyCollection.ttl == 0 || (strategyCollection.isExpired() && r3.a.a() == 0)) {
            ALog.f(TAG, "queryByHost ttl is 0 or sc.isExpired", this.uniqueId, "host", str);
            sendAmdcRequest(str);
        }
        List<d> listQueryStrategyList = strategyCollection.queryStrategyList();
        if (anet.channel.b.D()) {
            Set<String> setE = r3.g.f().e();
            if (listQueryStrategyList.isEmpty() && setE.contains(str)) {
                ALog.f(TAG, "queryByHost strategies is empty, sendAmdcRequest", this.uniqueId, "host", str);
                sendAmdcRequest(str);
            }
        }
        return listQueryStrategyList;
    }

    public List<d> queryByHostWithoutBan(String str) {
        StrategyCollection strategyCollection;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1146916056")) {
            return (List) iSurgeon.surgeon$dispatch("-1146916056", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str) || !s3.b.a(str)) {
            return Collections.EMPTY_LIST;
        }
        checkInitHost();
        synchronized (this.hostStrategyMap) {
            try {
                strategyCollection = this.hostStrategyMap.get(str);
                if (strategyCollection == null) {
                    strategyCollection = new StrategyCollection(str);
                    this.hostStrategyMap.put(str, strategyCollection);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strategyCollection.queryStrategyListWithoutBan();
    }

    public void update(q.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1428795619")) {
            iSurgeon.surgeon$dispatch("1428795619", new Object[]{this, gVar});
            return;
        }
        ALog.f(TAG, "update strategyTable with httpDns response", this.uniqueId, new Object[0]);
        try {
            if (!TextUtils.isEmpty(gVar.f4135a) && !gVar.f4135a.equalsIgnoreCase(this.clientIp)) {
                g3.a.f13434b.b("Client_IP", gVar.f4135a);
            }
            this.clientIp = gVar.f4135a;
            this.configVersion = gVar.f4139e;
            if (isStrategyUpgrade) {
                updateDns(gVar);
            } else {
                updateDnsInfo(gVar);
            }
        } catch (Throwable th2) {
            ALog.d(TAG, "fail to update strategyTable", this.uniqueId, th2, new Object[0]);
        }
        this.isChanged = true;
        StringBuilder sb2 = new StringBuilder("uniqueId : ");
        ALog.c(TAG, a0.b(sb2, this.uniqueId, "\n-------------------------domains:------------------------------------"), null, new Object[0]);
        synchronized (this.hostStrategyMap) {
            try {
                for (Map.Entry<String, StrategyCollection> entry : this.hostStrategyMap.entrySet()) {
                    sb2.setLength(0);
                    sb2.append(entry.getKey());
                    sb2.append(" = ");
                    sb2.append(entry.getValue().toString());
                    ALog.e(TAG, sb2.toString(), null, new Object[0]);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public void updateCompeteScore(String str, Map<Integer, Double> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-126486456")) {
            iSurgeon.surgeon$dispatch("-126486456", new Object[]{this, str, map});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.hostStrategyMap) {
            try {
                StrategyCollection strategyCollection = this.hostStrategyMap.get(str);
                if (strategyCollection == null) {
                    strategyCollection = new StrategyCollection(str);
                    this.hostStrategyMap.put(str, strategyCollection);
                }
                strategyCollection.updateCompeteScore(map);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void sendAmdcRequest(String str, boolean z10) {
        StrategyCollection strategyCollection;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1271210787")) {
            iSurgeon.surgeon$dispatch("1271210787", new Object[]{this, str, Boolean.valueOf(z10)});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.hostStrategyMap) {
            try {
                strategyCollection = this.hostStrategyMap.get(str);
                if (strategyCollection == null) {
                    strategyCollection = new StrategyCollection(str);
                    this.hostStrategyMap.put(str, strategyCollection);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10 || strategyCollection.ttl == 0 || (strategyCollection.isExpired() && r3.a.a() == 0)) {
            ALog.f(TAG, "sendAmdcRequest forceSend or ttl is 0 or sc.isExpired", null, "host", str, "forceSend", Boolean.valueOf(z10), "ttlIs0", Boolean.valueOf(strategyCollection.ttl == 0), "isExpired", Boolean.valueOf(strategyCollection.isExpired()));
            sendAmdcRequest(str);
        }
    }

    public void sendAmdcRequest(Set<String> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-316025832")) {
            iSurgeon.surgeon$dispatch("-316025832", new Object[]{this, set});
        } else {
            sendAmdcRequest(set, null, null);
        }
    }

    public void sendAmdcRequest(Set<String> set, String str, String str2) {
        long j10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1877925164")) {
            iSurgeon.surgeon$dispatch("1877925164", new Object[]{this, set, str, str2});
            return;
        }
        if (set != null && !set.isEmpty()) {
            long j11 = 0;
            if ((anet.channel.g.m() && u3.d.f16347b > 0) || !NetworkStatusHelper.d()) {
                ALog.f(TAG, "sendAmdcRequest app in background or no network", this.uniqueId, new Object[0]);
                return;
            }
            int iA = r3.a.a();
            if (iA == 3) {
                ALog.f(TAG, "sendAmdcRequest amdcLimitLevel is 3", this.uniqueId, new Object[0]);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashSet hashSet = new HashSet();
            synchronized (this.hostStrategyMap) {
                try {
                    Iterator<String> it = set.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        StrategyCollection strategyCollection = this.hostStrategyMap.get(next);
                        if (strategyCollection == null) {
                            hashSet.add(next);
                        } else {
                            if (strategyCollection.queryStrategyList().isEmpty()) {
                                hashSet.add(next);
                            }
                            if (!strategyCollection.isAllowUpdate(true)) {
                                it.remove();
                            } else {
                                strategyCollection.ttl = jCurrentTimeMillis + WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
                                j11 = j11;
                            }
                        }
                    }
                    j10 = j11;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (anet.channel.b.E() && anet.channel.g.m() && u3.d.f16347b == j10 && !r3.g.f().e().isEmpty()) {
                Set<String> setE = r3.g.f().e();
                Iterator it2 = hashSet.iterator();
                do {
                    if (!it2.hasNext()) {
                        ALog.f(TAG, "sendAmdcRequest return", this.uniqueId, "noStrategyHosts", Arrays.toString(hashSet.toArray()));
                        return;
                    }
                } while (!setE.contains((String) it2.next()));
                ALog.f(TAG, "sendAmdcRequest noStrategyHosts has initHost", this.uniqueId, "noStrategyHosts", Arrays.toString(hashSet.toArray()));
            } else {
                ALog.f(TAG, "sendAmdcRequest", this.uniqueId, "amdcRequestCntOpt", Boolean.valueOf(anet.channel.b.E()), "isFg", Boolean.valueOf(!anet.channel.g.m()), "hasEnterBackground", Boolean.valueOf(u3.d.f16347b > j10), "noStrategyHosts", Arrays.toString(hashSet.toArray()));
            }
            if (iA == 0) {
                fillUpdateHosts(set);
            }
            r3.g.f().j(set, this.configVersion, str, str2 != null ? androidx.appcompat.widget.k.b("source", str2) : null);
            return;
        }
        ALog.f(TAG, "sendAmdcRequest host is empty", this.uniqueId, new Object[0]);
    }
}
