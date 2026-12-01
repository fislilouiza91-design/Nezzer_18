package anet.channel.strategy;

import android.text.TextUtils;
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
public class StrategyEntity implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "awcn.StrategyEntity";
    private static final long serialVersionUID = 5740869364580937958L;
    private transient AmdcResultStat amdcResultStat;
    private boolean containsStaticIp;
    private transient Comparator<IPConnStrategy> defaultComparator;
    private Map<Integer, ConnHistoryItem> historyItemMap;
    private List<IPConnStrategy> ipStrategyList;

    public class a implements c<IPConnStrategy> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ q.c f3994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f3995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ConnProtocol f3996c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ List f3997d;

        public a(q.c cVar, String str, ConnProtocol connProtocol, List list) {
            this.f3994a = cVar;
            this.f3995b = str;
            this.f3996c = connProtocol;
            this.f3997d = list;
        }

        public final boolean a(Object obj) {
            List list;
            IPConnStrategy iPConnStrategy = (IPConnStrategy) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-93643031")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-93643031", new Object[]{this, iPConnStrategy})).booleanValue();
            }
            boolean z10 = iPConnStrategy.getPort() == this.f3994a.f4096a && iPConnStrategy.getIp().equals(this.f3995b) && iPConnStrategy.protocol.equals(this.f3996c);
            if (iPConnStrategy.proxyStrategies == null || iPConnStrategy.proxyStrategies.isEmpty() ? !(!z10 || ((list = this.f3997d) != null && !list.isEmpty())) : !(!z10 || !iPConnStrategy.proxyStrategies.equals(this.f3997d))) {
                if (iPConnStrategy.supportMultiPath == iPConnStrategy.supportMultiPath) {
                    return true;
                }
            }
            return false;
        }
    }

    public class b implements Comparator<IPConnStrategy> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // java.util.Comparator
        public final int compare(IPConnStrategy iPConnStrategy, IPConnStrategy iPConnStrategy2) {
            IPConnStrategy iPConnStrategy3 = iPConnStrategy;
            IPConnStrategy iPConnStrategy4 = iPConnStrategy2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2135461294")) {
                return ((Integer) iSurgeon.surgeon$dispatch("2135461294", new Object[]{this, iPConnStrategy3, iPConnStrategy4})).intValue();
            }
            ConnHistoryItem connHistoryItem = (ConnHistoryItem) StrategyEntity.this.historyItemMap.get(Integer.valueOf(iPConnStrategy3.getUniqueId()));
            ConnHistoryItem connHistoryItem2 = (ConnHistoryItem) StrategyEntity.this.historyItemMap.get(Integer.valueOf(iPConnStrategy4.getUniqueId()));
            if (connHistoryItem == null) {
                connHistoryItem = new ConnHistoryItem();
                StrategyEntity.this.historyItemMap.put(Integer.valueOf(iPConnStrategy3.getUniqueId()), connHistoryItem);
            }
            if (connHistoryItem2 == null) {
                connHistoryItem2 = new ConnHistoryItem();
                StrategyEntity.this.historyItemMap.put(Integer.valueOf(iPConnStrategy4.getUniqueId()), connHistoryItem2);
            }
            int iCountFail = connHistoryItem.countFail();
            int iCountFail2 = connHistoryItem2.countFail();
            if (iCountFail != iCountFail2) {
                return iCountFail - iCountFail2;
            }
            return iPConnStrategy3.ipType != iPConnStrategy4.ipType ? iPConnStrategy3.ipType - iPConnStrategy4.ipType : iPConnStrategy3.protocol.isHttp - iPConnStrategy4.protocol.isHttp;
        }
    }

    public interface c<T> {
    }

    public StrategyEntity() {
        this.ipStrategyList = new ArrayList();
        this.historyItemMap = new SerialLruCache(40);
        this.containsStaticIp = false;
        this.defaultComparator = null;
        this.amdcResultStat = new AmdcResultStat();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    private List<ProxyStrategy> convertProxyStrategy(q.h[] hVarArr) {
        q.h[] hVarArr2 = hVarArr;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-171937314")) {
            return (List) iSurgeon.surgeon$dispatch("-171937314", new Object[]{this, hVarArr2});
        }
        if (hVarArr2 == null || hVarArr2.length <= 0) {
            return Collections.EMPTY_LIST;
        }
        try {
            ArrayList arrayList = new ArrayList();
            int length = hVarArr2.length;
            int i10 = 0;
            while (i10 < length) {
                q.b[] bVarArr = hVarArr2[i10].f4147a;
                if (bVarArr != null && bVarArr.length > 0) {
                    for (q.b bVar : bVarArr) {
                        String[] strArr = bVar.f4093a;
                        q.c[] cVarArr = bVar.f4094b;
                        if (cVarArr != null && cVarArr.length != 0 && strArr != null && strArr.length != 0) {
                            for (q.c cVar : cVarArr) {
                                if (cVar != null) {
                                    String str = cVar.f4097b;
                                    if (!TextUtils.isEmpty(str)) {
                                        for (String str2 : strArr) {
                                            if (!TextUtils.isEmpty(str2)) {
                                                arrayList.add(ProxyStrategy.create(str2, cVar.f4096a, str));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                i10++;
                hVarArr2 = hVarArr;
            }
            return arrayList;
        } catch (Exception unused) {
            ALog.e(TAG, "[convertProxyStrategy]error", null, new Object[0]);
            return Collections.EMPTY_LIST;
        }
    }

    private static <T> int find(Collection<T> collection, c<T> cVar) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1395539716")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1395539716", new Object[]{collection, cVar})).intValue();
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
        if (InstrumentAPI.support(iSurgeon, "2094045600")) {
            return (Comparator) iSurgeon.surgeon$dispatch("2094045600", new Object[]{this});
        }
        if (this.defaultComparator == null) {
            this.defaultComparator = new b();
        }
        return this.defaultComparator;
    }

    private void handleUpdate(String str, int i10, q.c cVar, q.h[] hVarArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2113002709")) {
            iSurgeon.surgeon$dispatch("2113002709", new Object[]{this, str, Integer.valueOf(i10), cVar, hVarArr});
            return;
        }
        ConnProtocol connProtocolValueOf = ConnProtocol.valueOf(cVar);
        List<ProxyStrategy> listConvertProxyStrategy = convertProxyStrategy(hVarArr);
        int iFind = find(this.ipStrategyList, new a(cVar, str, connProtocolValueOf, listConvertProxyStrategy));
        if (iFind != -1) {
            IPConnStrategy iPConnStrategy = this.ipStrategyList.get(iFind);
            iPConnStrategy.cto = cVar.f4098c;
            iPConnStrategy.rto = cVar.f4099d;
            iPConnStrategy.heartbeat = cVar.f4101f;
            iPConnStrategy.ipType = i10;
            iPConnStrategy.ipSource = 0;
            iPConnStrategy.isToRemove = false;
            iPConnStrategy.proxyStrategies = listConvertProxyStrategy;
            iPConnStrategy.supportMultiPath = cVar.f4104i;
            if (this.historyItemMap.containsKey(Integer.valueOf(iPConnStrategy.getUniqueId()))) {
                return;
            }
            this.historyItemMap.put(Integer.valueOf(iPConnStrategy.getUniqueId()), new ConnHistoryItem());
            return;
        }
        IPConnStrategy iPConnStrategyCreate = IPConnStrategy.create(str, cVar);
        if (iPConnStrategyCreate != null) {
            iPConnStrategyCreate.ipType = i10;
            iPConnStrategyCreate.ipSource = 0;
            iPConnStrategyCreate.proxyStrategies = listConvertProxyStrategy;
            iPConnStrategyCreate.supportMultiPath = cVar.f4104i;
            if (!this.historyItemMap.containsKey(Integer.valueOf(iPConnStrategyCreate.getUniqueId()))) {
                this.historyItemMap.put(Integer.valueOf(iPConnStrategyCreate.getUniqueId()), new ConnHistoryItem());
            }
            this.ipStrategyList.add(iPConnStrategyCreate);
        }
        if (s3.b.d(str)) {
            this.amdcResultStat.isContainIpv6 = true;
        }
        if ("http3".equals(connProtocolValueOf.protocol) || "http3plain".equals(connProtocolValueOf.protocol) || "http3_1rtt".equals(connProtocolValueOf.protocol)) {
            this.amdcResultStat.isContainHttp3 = true;
        }
    }

    public void checkInit() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1110202466")) {
            iSurgeon.surgeon$dispatch("1110202466", new Object[]{this});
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
            ConnHistoryItem value = it.next().getValue();
            if (value.isExpire()) {
                it.remove();
            } else {
                value.clearCompeteScoreIfNeed();
            }
        }
        for (IPConnStrategy iPConnStrategy : this.ipStrategyList) {
            if (!this.historyItemMap.containsKey(Integer.valueOf(iPConnStrategy.getUniqueId()))) {
                this.historyItemMap.put(Integer.valueOf(iPConnStrategy.getUniqueId()), new ConnHistoryItem());
            }
        }
        Collections.sort(this.ipStrategyList, getDefaultComparator());
    }

    public Map<Integer, ConnHistoryItem> getHistoryItemMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-75672156") ? (Map) iSurgeon.surgeon$dispatch("-75672156", new Object[]{this}) : this.historyItemMap;
    }

    public List<IPConnStrategy> getIpStrategyList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1921656155") ? (List) iSurgeon.surgeon$dispatch("1921656155", new Object[]{this}) : this.ipStrategyList;
    }

    public List<d> getStrategyList() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1915485548")) {
            return (List) iSurgeon.surgeon$dispatch("-1915485548", new Object[]{this});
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
        if (InstrumentAPI.support(iSurgeon, "-767175013")) {
            return (List) iSurgeon.surgeon$dispatch("-767175013", new Object[]{this});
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
        return InstrumentAPI.support(iSurgeon, "-183265930") ? ((Boolean) iSurgeon.surgeon$dispatch("-183265930", new Object[]{this})).booleanValue() : this.containsStaticIp;
    }

    public void notifyConnEvent(d dVar, anet.channel.strategy.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1908047215")) {
            iSurgeon.surgeon$dispatch("1908047215", new Object[]{this, dVar, bVar});
            return;
        }
        try {
            if (!(dVar instanceof IPConnStrategy) || this.ipStrategyList.indexOf(dVar) == -1) {
                return;
            }
            IPConnStrategy iPConnStrategy = (IPConnStrategy) dVar;
            iPConnStrategy.status = bVar.f4029a ? 1 : 0;
            this.historyItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId())).update(bVar.f4029a);
            Collections.sort(this.ipStrategyList, this.defaultComparator);
        } catch (Exception unused) {
        }
    }

    public boolean shouldRefresh() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1849561994")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1849561994", new Object[]{this})).booleanValue();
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
        return InstrumentAPI.support(iSurgeon, "-1123905956") ? (String) iSurgeon.surgeon$dispatch("-1123905956", new Object[]{this}) : new ArrayList(this.ipStrategyList).toString();
    }

    public void update(q.d dVar) {
        int i10;
        int i11 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1735133701")) {
            iSurgeon.surgeon$dispatch("1735133701", new Object[]{this, dVar});
            return;
        }
        Iterator<IPConnStrategy> it = this.ipStrategyList.iterator();
        while (it.hasNext()) {
            it.next().isToRemove = true;
        }
        this.amdcResultStat = new AmdcResultStat();
        int i12 = 0;
        while (true) {
            q.i[] iVarArr = dVar.f4115k;
            if (i12 >= iVarArr.length) {
                break;
            }
            q.i iVar = iVarArr[i12];
            boolean z10 = iVar.f4150c;
            q.b[] bVarArr = iVar.f4148a;
            q.h[] hVarArr = iVar.f4149b;
            if (bVarArr != null && bVarArr.length != 0) {
                for (q.b bVar : bVarArr) {
                    q.c[] cVarArr = bVar.f4094b;
                    String[] strArr = bVar.f4093a;
                    if (cVarArr != null && cVarArr.length != 0 && strArr != null && strArr.length != 0) {
                        for (q.c cVar : cVarArr) {
                            int i13 = 0;
                            for (int length = strArr.length; i13 < length; length = length) {
                                int i14 = i13;
                                handleUpdate(strArr[i14], !z10 ? 1 : 0, cVar, hVarArr);
                                i13 = i14 + 1;
                            }
                        }
                    }
                }
                i11 = 1;
                if (z10) {
                    this.containsStaticIp = true;
                }
            }
            i12 += i11;
        }
        ListIterator<IPConnStrategy> listIterator = this.ipStrategyList.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.next().isToRemove) {
                listIterator.remove();
            }
        }
        try {
            Collections.sort(this.ipStrategyList, getDefaultComparator());
            i10 = 0;
        } catch (Exception e10) {
            this.amdcResultStat.code = -100;
            i10 = 0;
            ALog.d(TAG, "strategy sort error!", null, e10, new Object[0]);
        }
        AmdcResultStat amdcResultStat = this.amdcResultStat;
        amdcResultStat.host = dVar.f4105a;
        amdcResultStat.trace = TAG;
        ALog.c(TAG, amdcResultStat.toString(), null, new Object[i10]);
        y2.a.f17057a.commitStat(this.amdcResultStat);
    }

    public StrategyEntity(List<IPConnStrategy> list) {
        this.ipStrategyList = new ArrayList();
        this.historyItemMap = new SerialLruCache(40);
        this.containsStaticIp = false;
        this.defaultComparator = null;
        this.amdcResultStat = new AmdcResultStat();
        this.ipStrategyList = list;
    }

    public StrategyEntity(List<IPConnStrategy> list, Map<Integer, ConnHistoryItem> map, boolean z10) {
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
