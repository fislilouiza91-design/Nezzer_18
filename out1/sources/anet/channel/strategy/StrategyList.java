package anet.channel.strategy;

import anet.channel.statist.AmdcResultStat;
import anet.channel.strategy.utils.SerialLruCache;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class StrategyList implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "awcn.StrategyList";
    private static final long serialVersionUID = -258058881561327174L;
    private transient AmdcResultStat amdcResultStat;
    private boolean containsStaticIp;
    private transient Comparator<IPConnStrategy> defaultComparator;
    private Map<Integer, ConnHistoryItem> historyItemMap;
    private List<IPConnStrategy> ipStrategyList;

    public class a implements c<IPConnStrategy> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ q.a f4013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f4014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ConnProtocol f4015c;

        public a(q.a aVar, String str, ConnProtocol connProtocol) {
            this.f4013a = aVar;
            this.f4014b = str;
            this.f4015c = connProtocol;
        }

        public final boolean a(Object obj) {
            IPConnStrategy iPConnStrategy = (IPConnStrategy) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "897263396")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("897263396", new Object[]{this, iPConnStrategy})).booleanValue();
            }
            return iPConnStrategy.getPort() == this.f4013a.f4081a && iPConnStrategy.getIp().equals(this.f4014b) && iPConnStrategy.protocol.equals(this.f4015c) && iPConnStrategy.supportMultiPath == this.f4013a.f4089i;
        }
    }

    public class b implements Comparator<IPConnStrategy> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // java.util.Comparator
        public final int compare(IPConnStrategy iPConnStrategy, IPConnStrategy iPConnStrategy2) {
            String str;
            String str2;
            String str3;
            String str4;
            IPConnStrategy iPConnStrategy3 = iPConnStrategy;
            IPConnStrategy iPConnStrategy4 = iPConnStrategy2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-728072471")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-728072471", new Object[]{this, iPConnStrategy3, iPConnStrategy4})).intValue();
            }
            ConnHistoryItem connHistoryItem = (ConnHistoryItem) StrategyList.this.historyItemMap.get(Integer.valueOf(iPConnStrategy3.getUniqueId()));
            ConnHistoryItem connHistoryItem2 = (ConnHistoryItem) StrategyList.this.historyItemMap.get(Integer.valueOf(iPConnStrategy4.getUniqueId()));
            if (connHistoryItem == null) {
                connHistoryItem = new ConnHistoryItem();
                StrategyList.this.historyItemMap.put(Integer.valueOf(iPConnStrategy3.getUniqueId()), connHistoryItem);
            }
            if (connHistoryItem2 == null) {
                connHistoryItem2 = new ConnHistoryItem();
                StrategyList.this.historyItemMap.put(Integer.valueOf(iPConnStrategy4.getUniqueId()), connHistoryItem2);
            }
            int iCountFail = connHistoryItem.countFail();
            int iCountFail2 = connHistoryItem2.countFail();
            String strValueOf = String.valueOf(iPConnStrategy3.protocol);
            String strValueOf2 = String.valueOf(iPConnStrategy4.protocol);
            if (anet.channel.b.m0() && ((!strValueOf.startsWith("http3") || !strValueOf2.startsWith("http3")) && !"h2_cdn".equalsIgnoreCase(iPConnStrategy3.protocol.protocol) && !"h2_cdn".equalsIgnoreCase(iPConnStrategy4.protocol.protocol) && (((str3 = iPConnStrategy3.protocol.protocol) != null && str3.startsWith("http3")) || ((str4 = iPConnStrategy4.protocol.protocol) != null && str4.startsWith("http3"))))) {
                return iPConnStrategy3.protocol.protocol.startsWith("http3") ? -1 : 1;
            }
            double competeScore = connHistoryItem.getCompeteScore();
            double competeScore2 = connHistoryItem2.getCompeteScore();
            if (iCountFail != iCountFail2) {
                if (iCountFail > 0) {
                    StrategyList.this.setIpSortType(iPConnStrategy3, "fail_cnt");
                }
                if (iCountFail2 > 0) {
                    StrategyList.this.setIpSortType(iPConnStrategy4, "fail_cnt");
                }
                return iCountFail - iCountFail2;
            }
            if (competeScore > 0.0d && competeScore2 > 0.0d && Math.abs(competeScore - competeScore2) > anet.channel.session.j.g() && (str = iPConnStrategy3.protocol.protocol) != null && str.startsWith("http3") && (str2 = iPConnStrategy4.protocol.protocol) != null && str2.startsWith("http3")) {
                StrategyList.this.setIpSortType(iPConnStrategy3, "comp_score");
                StrategyList.this.setIpSortType(iPConnStrategy4, "comp_score");
                ALog.f(StrategyList.TAG, "compete_score ", null, "cs1", Double.valueOf(competeScore), "cs2", Double.valueOf(competeScore2), "t1", iPConnStrategy3.ip, "t2", iPConnStrategy4.ip);
                return Double.compare(competeScore2, competeScore);
            }
            if (iPConnStrategy3.ipType != iPConnStrategy4.ipType) {
                StrategyList.this.setIpSortType(iPConnStrategy3, "ip_type");
                StrategyList.this.setIpSortType(iPConnStrategy4, "ip_type");
                return iPConnStrategy3.ipType - iPConnStrategy4.ipType;
            }
            if (iPConnStrategy3.protocol.isHttp == iPConnStrategy4.protocol.isHttp) {
                return 0;
            }
            StrategyList.this.setIpSortType(iPConnStrategy3, "protocol_type");
            StrategyList.this.setIpSortType(iPConnStrategy4, "protocol_type");
            return iPConnStrategy3.protocol.isHttp - iPConnStrategy4.protocol.isHttp;
        }
    }

    public interface c<T> {
    }

    public StrategyList() {
        this.ipStrategyList = new ArrayList();
        this.historyItemMap = new SerialLruCache(40);
        this.containsStaticIp = false;
        this.defaultComparator = null;
        this.amdcResultStat = new AmdcResultStat();
    }

    private static <T> int find(Collection<T> collection, c<T> cVar) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1786962126")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1786962126", new Object[]{collection, cVar})).intValue();
        }
        if (collection == null) {
            return -1;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext() && !((a) cVar).a(it.next())) {
            i10++;
        }
        if (i10 == collection.size()) {
            return -1;
        }
        return i10;
    }

    private Comparator getDefaultComparator() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-460589221")) {
            return (Comparator) iSurgeon.surgeon$dispatch("-460589221", new Object[]{this});
        }
        if (this.defaultComparator == null) {
            this.defaultComparator = new b();
        }
        return this.defaultComparator;
    }

    private void handleUpdate(String str, int i10, q.a aVar, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "120559471")) {
            iSurgeon.surgeon$dispatch("120559471", new Object[]{this, str, Integer.valueOf(i10), aVar, str2});
            return;
        }
        ConnProtocol connProtocolValueOf = ConnProtocol.valueOf(aVar);
        int iFind = find(this.ipStrategyList, new a(aVar, str, connProtocolValueOf));
        if (iFind != -1) {
            IPConnStrategy iPConnStrategy = this.ipStrategyList.get(iFind);
            iPConnStrategy.cto = aVar.f4083c;
            iPConnStrategy.rto = aVar.f4084d;
            iPConnStrategy.heartbeat = aVar.f4086f;
            iPConnStrategy.ipType = i10;
            iPConnStrategy.ipSource = 0;
            iPConnStrategy.cdnType = aVar.f4090j;
            iPConnStrategy.addonHeaders = aVar.f4091k;
            setIpSortType(iPConnStrategy, str2);
            iPConnStrategy.isToRemove = false;
            iPConnStrategy.supportMultiPath = aVar.f4089i;
            iPConnStrategy.unit = aVar.f4092l;
            if (this.historyItemMap.containsKey(Integer.valueOf(iPConnStrategy.getUniqueId()))) {
                return;
            }
            this.historyItemMap.put(Integer.valueOf(iPConnStrategy.getUniqueId()), new ConnHistoryItem());
            return;
        }
        IPConnStrategy iPConnStrategyCreate = IPConnStrategy.create(str, aVar);
        if (iPConnStrategyCreate != null) {
            iPConnStrategyCreate.ipType = i10;
            iPConnStrategyCreate.ipSource = 0;
            iPConnStrategyCreate.cdnType = aVar.f4090j;
            iPConnStrategyCreate.addonHeaders = aVar.f4091k;
            setIpSortType(iPConnStrategyCreate, str2);
            iPConnStrategyCreate.supportMultiPath = aVar.f4089i;
            if (!this.historyItemMap.containsKey(Integer.valueOf(iPConnStrategyCreate.getUniqueId()))) {
                this.historyItemMap.put(Integer.valueOf(iPConnStrategyCreate.getUniqueId()), new ConnHistoryItem());
            }
            iPConnStrategyCreate.unit = aVar.f4092l;
            this.ipStrategyList.add(iPConnStrategyCreate);
        }
        if (s3.b.d(str)) {
            this.amdcResultStat.isContainIpv6 = true;
        }
        if ("http3".equals(connProtocolValueOf.protocol) || "http3plain".equals(connProtocolValueOf.protocol) || "http3_1rtt".equals(connProtocolValueOf.protocol)) {
            this.amdcResultStat.isContainHttp3 = true;
        }
    }

    private void printIpOrder() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1374078555")) {
            iSurgeon.surgeon$dispatch("1374078555", new Object[]{this});
            return;
        }
        AmdcResultStat amdcResultStat = this.amdcResultStat;
        String str = amdcResultStat != null ? amdcResultStat.host : null;
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            sb2.append(str);
            sb2.append("->");
        }
        sb2.append("当前ip策略表:");
        for (IPConnStrategy iPConnStrategy : this.ipStrategyList) {
            if (this.historyItemMap.containsKey(Integer.valueOf(iPConnStrategy.getUniqueId()))) {
                ConnHistoryItem connHistoryItem = this.historyItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId()));
                double competeScore = connHistoryItem != null ? connHistoryItem.getCompeteScore() : -1.0d;
                String ip = iPConnStrategy.getIp();
                int port = iPConnStrategy.getPort();
                String str2 = iPConnStrategy.getProtocol().name;
                int iCountFail = this.historyItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId())).countFail();
                sb2.append("\n");
                sb2.append(ip);
                sb2.append(":");
                sb2.append(port);
                sb2.append(" ");
                sb2.append(str2);
                sb2.append(", failCount:");
                sb2.append(iCountFail);
                sb2.append(", competeScore:");
                sb2.append(String.format("%.4f", Double.valueOf(competeScore)));
            }
        }
        ALog.f(TAG, sb2.toString(), null, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIpSortType(IPConnStrategy iPConnStrategy, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1138136234")) {
            iSurgeon.surgeon$dispatch("1138136234", new Object[]{this, iPConnStrategy, str});
        } else {
            iPConnStrategy.setIpSortType(str);
        }
    }

    public void checkInit() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1951047139")) {
            iSurgeon.surgeon$dispatch("-1951047139", new Object[]{this});
            return;
        }
        if (this.ipStrategyList == null) {
            this.ipStrategyList = new ArrayList();
        }
        if (this.historyItemMap == null) {
            this.historyItemMap = new SerialLruCache(40);
        }
        Iterator<Map.Entry<Integer, ConnHistoryItem>> it = this.historyItemMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, ConnHistoryItem> next = it.next();
            if (next.getValue().isExpire()) {
                it.remove();
            } else {
                next.getValue().clearCompeteScoreIfNeed();
            }
        }
        for (IPConnStrategy iPConnStrategy : this.ipStrategyList) {
            if (!this.historyItemMap.containsKey(Integer.valueOf(iPConnStrategy.getUniqueId()))) {
                this.historyItemMap.put(Integer.valueOf(iPConnStrategy.getUniqueId()), new ConnHistoryItem());
            }
        }
        ALog.c(TAG, "ipList sort checkInit", null, new Object[0]);
        Collections.sort(this.ipStrategyList, getDefaultComparator());
    }

    public Map<Integer, ConnHistoryItem> getHistoryItemMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2028245279") ? (Map) iSurgeon.surgeon$dispatch("2028245279", new Object[]{this}) : this.historyItemMap;
    }

    public List<IPConnStrategy> getIpStrategyList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1576380096") ? (List) iSurgeon.surgeon$dispatch("-1576380096", new Object[]{this}) : this.ipStrategyList;
    }

    public List<d> getStrategyList() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1154880583")) {
            return (List) iSurgeon.surgeon$dispatch("-1154880583", new Object[]{this});
        }
        if (this.ipStrategyList.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        LinkedList linkedList = null;
        for (IPConnStrategy iPConnStrategy : this.ipStrategyList) {
            ConnHistoryItem connHistoryItem = this.historyItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId()));
            if (connHistoryItem == null || !connHistoryItem.shouldBan()) {
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                linkedList.add(iPConnStrategy);
            } else {
                ALog.f(TAG, "strategy ban!", null, "strategy", iPConnStrategy);
            }
        }
        return linkedList == null ? Collections.EMPTY_LIST : linkedList;
    }

    public List<d> getStrategyListWithoutBan() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-988129920")) {
            return (List) iSurgeon.surgeon$dispatch("-988129920", new Object[]{this});
        }
        if (this.ipStrategyList.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        LinkedList linkedList = new LinkedList();
        Iterator<IPConnStrategy> it = this.ipStrategyList.iterator();
        while (it.hasNext()) {
            linkedList.add(it.next());
        }
        return linkedList;
    }

    public boolean isContainsStaticIp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1548373531") ? ((Boolean) iSurgeon.surgeon$dispatch("1548373531", new Object[]{this})).booleanValue() : this.containsStaticIp;
    }

    public void notifyConnEvent(d dVar, anet.channel.strategy.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-955486550")) {
            iSurgeon.surgeon$dispatch("-955486550", new Object[]{this, dVar, bVar});
            return;
        }
        try {
            if (!(dVar instanceof IPConnStrategy) || this.ipStrategyList.indexOf(dVar) == -1) {
                return;
            }
            IPConnStrategy iPConnStrategy = (IPConnStrategy) dVar;
            iPConnStrategy.status = bVar.f4029a ? 1 : 0;
            this.historyItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId())).update(bVar.f4029a);
            ALog.f(TAG, "ipList sort notifyConnEvent", null, "isSuccess", Boolean.valueOf(bVar.f4029a));
            Collections.sort(this.ipStrategyList, this.defaultComparator);
        } catch (Exception unused) {
        }
    }

    public boolean shouldRefresh() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2011799729")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2011799729", new Object[]{this})).booleanValue();
        }
        boolean z10 = true;
        boolean z11 = true;
        for (IPConnStrategy iPConnStrategy : this.ipStrategyList) {
            if (!this.historyItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId())).latestFail()) {
                if (iPConnStrategy.ipType == 0) {
                    z10 = false;
                }
                z11 = false;
            }
        }
        return (this.containsStaticIp && z10) || z11;
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1183923689") ? (String) iSurgeon.surgeon$dispatch("-1183923689", new Object[]{this}) : new ArrayList(this.ipStrategyList).toString();
    }

    public void update(q.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-178102372")) {
            iSurgeon.surgeon$dispatch("-178102372", new Object[]{this, eVar});
            return;
        }
        Iterator<IPConnStrategy> it = this.ipStrategyList.iterator();
        while (it.hasNext()) {
            it.next().isToRemove = true;
        }
        this.amdcResultStat = new AmdcResultStat();
        for (int i10 = 0; i10 < eVar.f4124h.length; i10++) {
            int i11 = 0;
            while (true) {
                String[] strArr = eVar.f4122f;
                if (i11 >= strArr.length) {
                    break;
                }
                handleUpdate(strArr[i11], 1, eVar.f4124h[i10], eVar.f4132p);
                i11++;
            }
            if (eVar.f4123g != null) {
                this.containsStaticIp = true;
                int i12 = 0;
                while (true) {
                    String[] strArr2 = eVar.f4123g;
                    if (i12 < strArr2.length) {
                        handleUpdate(strArr2[i12], 0, eVar.f4124h[i10], eVar.f4132p);
                        i12++;
                    }
                }
            } else {
                this.containsStaticIp = false;
            }
        }
        if (eVar.f4125i != null) {
            int i13 = 0;
            while (true) {
                q.j[] jVarArr = eVar.f4125i;
                if (i13 >= jVarArr.length) {
                    break;
                }
                q.j jVar = jVarArr[i13];
                String str = jVar.f4151a;
                handleUpdate(str, s3.b.a(str) ? -1 : 1, jVar.f4152b, eVar.f4132p);
                i13++;
            }
        }
        if (r3.c.d(eVar.f4117a)) {
            anet.channel.strategy.a.f4017g.l(this.ipStrategyList);
        }
        ListIterator<IPConnStrategy> listIterator = this.ipStrategyList.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.next().isToRemove) {
                listIterator.remove();
            }
        }
        try {
            Collections.sort(this.ipStrategyList, getDefaultComparator());
        } catch (Exception e10) {
            this.amdcResultStat.code = -100;
            ALog.d(TAG, "strategy sort error!", null, e10, new Object[0]);
        }
        AmdcResultStat amdcResultStat = this.amdcResultStat;
        amdcResultStat.host = eVar.f4117a;
        amdcResultStat.trace = TAG;
        ALog.c(TAG, amdcResultStat.toString(), null, new Object[0]);
        y2.a.f17057a.commitStat(this.amdcResultStat);
    }

    public void updateCompeteScore(Map<Integer, Double> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-467828636")) {
            iSurgeon.surgeon$dispatch("-467828636", new Object[]{this, map});
            return;
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        try {
            for (Map.Entry<Integer, Double> entry : map.entrySet()) {
                Integer key = entry.getKey();
                int iIntValue = key.intValue();
                double dDoubleValue = entry.getValue().doubleValue();
                if (iIntValue != 0 && dDoubleValue >= 0.0d) {
                    ConnHistoryItem connHistoryItem = this.historyItemMap.get(key);
                    if (connHistoryItem != null) {
                        connHistoryItem.updateCompeteScore(dDoubleValue);
                    } else {
                        ALog.e(TAG, "updateCompeteScore historyItem不存在.", null, new Object[0]);
                    }
                }
            }
        } catch (Exception e10) {
            ALog.d(TAG, "updateCompeteScore error!", null, e10, new Object[0]);
        }
        ALog.f(TAG, "updateCompeteScore historyItem分数更新完成.", null, new Object[0]);
        printIpOrder();
        Collections.sort(this.ipStrategyList, getDefaultComparator());
        ALog.f(TAG, "updateCompeteScore ipStrategyList排序完成.", null, new Object[0]);
        printIpOrder();
    }

    public StrategyList(List<IPConnStrategy> list) {
        this.ipStrategyList = new ArrayList();
        this.historyItemMap = new SerialLruCache(40);
        this.containsStaticIp = false;
        this.defaultComparator = null;
        this.amdcResultStat = new AmdcResultStat();
        this.ipStrategyList = list;
    }

    public StrategyList(List<IPConnStrategy> list, Map<Integer, ConnHistoryItem> map, boolean z10) {
        this.ipStrategyList = new ArrayList();
        this.historyItemMap = new SerialLruCache(40);
        this.containsStaticIp = false;
        this.defaultComparator = null;
        this.amdcResultStat = new AmdcResultStat();
        this.ipStrategyList = list;
        this.historyItemMap = map;
        this.containsStaticIp = z10;
    }
}
