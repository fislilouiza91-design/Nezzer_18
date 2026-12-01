package anet.channel.strategy;

import android.util.Pair;
import anet.channel.statist.AmdcReqStrategySortStat;
import anet.channel.statist.PolicyVersionStat;
import anet.channel.util.ALog;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class StrategyCollection implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long MAX_AVAILABLE_PERIOD = 172800000;
    private static final String TAG = "awcn.StrategyCollection";
    private static final int UPDATE_MODE_DEFAULT = 0;
    private static final int UPDATE_MODE_LAZY = 2;
    private static final int UPDATE_MODE_ONCE = 3;
    private static final int UPDATE_MODE_PRE = 1;
    private static transient boolean isStrategyUpgrade = anet.channel.b.k1();
    private static final long serialVersionUID = 1454976454894208229L;
    Map<String, Boolean> abStrategy;
    volatile String cname;
    String host;
    private transient boolean isFirstUsed;
    boolean isFixed;
    private transient boolean isUpdated;
    private transient long lastAmdcRequestSend;
    private StrategyEntity strategyEntity;
    private StrategyList strategyList;
    volatile long ttl;
    int updateMode;
    long version;

    public StrategyCollection() {
        this.strategyList = null;
        this.strategyEntity = null;
        this.ttl = 0L;
        this.cname = null;
        this.isFixed = false;
        this.version = 0L;
        this.updateMode = 0;
        this.lastAmdcRequestSend = 0L;
        this.isFirstUsed = true;
        this.isUpdated = false;
    }

    private void checkAmdcRequestOptimize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-709052292")) {
            iSurgeon.surgeon$dispatch("-709052292", new Object[]{this});
            return;
        }
        if (this.strategyList != null && anet.channel.b.F() && r3.c.d(this.host)) {
            List<IPConnStrategy> ipStrategyList = this.strategyList.getIpStrategyList();
            ArrayList arrayList = new ArrayList();
            for (IPConnStrategy iPConnStrategy : ipStrategyList) {
                ConnHistoryItem connHistoryItem = this.strategyList.getHistoryItemMap().get(Integer.valueOf(iPConnStrategy.getUniqueId()));
                if (connHistoryItem != null) {
                    arrayList.add(new Pair(iPConnStrategy, connHistoryItem));
                }
            }
            a.f4017g.f(arrayList);
        }
    }

    private void reportAmdcStrategyChange(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1955517741")) {
            iSurgeon.surgeon$dispatch("-1955517741", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        StrategyList strategyList = this.strategyList;
        if (strategyList == null || strategyList.getStrategyList() == null || !r3.c.d(this.host)) {
            return;
        }
        AmdcReqStrategySortStat amdcReqStrategySortStat = new AmdcReqStrategySortStat();
        amdcReqStrategySortStat.host = this.host;
        amdcReqStrategySortStat.strategyRefer = i11;
        amdcReqStrategySortStat.scene = i10;
        amdcReqStrategySortStat.expireType = System.currentTimeMillis() - this.ttl <= MAX_AVAILABLE_PERIOD ? isExpired() ? 1 : 0 : 2;
        amdcReqStrategySortStat.strategySortList = new JSONArray();
        Map<Integer, ConnHistoryItem> historyItemMap = this.strategyList.getHistoryItemMap();
        for (IPConnStrategy iPConnStrategy : this.strategyList.getIpStrategyList()) {
            if (historyItemMap.containsKey(Integer.valueOf(iPConnStrategy.getUniqueId()))) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ip", (Object) iPConnStrategy.getIp());
                jSONObject.put("failCount", (Object) Integer.valueOf(historyItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId())).countFail()));
                jSONObject.put("latestFail", (Object) Boolean.valueOf(historyItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId())).latestFail()));
                amdcReqStrategySortStat.strategySortList.add(jSONObject);
            }
        }
        y2.a.f17057a.commitStat(amdcReqStrategySortStat);
    }

    public synchronized void checkInit() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1737305949")) {
            iSurgeon.surgeon$dispatch("1737305949", new Object[]{this});
            return;
        }
        if (System.currentTimeMillis() - this.ttl > MAX_AVAILABLE_PERIOD) {
            this.strategyList = null;
            this.strategyEntity = null;
            o.f4058b.a(this.host);
            return;
        }
        o.f4058b.c(this.host);
        if (isStrategyUpgrade) {
            StrategyEntity strategyEntity = this.strategyEntity;
            if (strategyEntity != null) {
                strategyEntity.checkInit();
            }
        } else {
            StrategyList strategyList = this.strategyList;
            if (strategyList != null) {
                strategyList.checkInit();
                checkAmdcRequestOptimize();
                reportAmdcStrategyChange(0, 0);
            }
        }
    }

    public synchronized boolean getAbStrategyStatus(String str) {
        synchronized (this) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-653620889")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-653620889", new Object[]{this, str})).booleanValue();
            }
            Map<String, Boolean> map = this.abStrategy;
            if (map == null) {
                return false;
            }
            Boolean bool = map.get(str);
            return bool != null ? bool.booleanValue() : false;
        }
    }

    public synchronized String getStrategyListPrint() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-770714191")) {
            return (String) iSurgeon.surgeon$dispatch("-770714191", new Object[]{this});
        }
        boolean z10 = isStrategyUpgrade;
        if (z10) {
            if (this.strategyEntity == null) {
                return CodeInputView.EMPTY_TEXT;
            }
        } else if (this.strategyList == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        return (z10 ? this.strategyEntity.getStrategyList() : this.strategyList.getStrategyList()).toString();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    public boolean isAllowUpdate(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "173061835")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("173061835", new Object[]{this, Boolean.valueOf(z10)})).booleanValue();
        }
        if (!r3.a.f()) {
            return true;
        }
        int i10 = this.updateMode;
        if (i10 == 0 || i10 == 1) {
            z10 = true;
        } else if (i10 != 2) {
            if (i10 != 3) {
                z10 = true;
            } else {
                z10 = !this.isUpdated;
            }
        }
        ALog.f(TAG, "[isAllowUpdate]", null, "host", this.host, "updateMode", Integer.valueOf(i10), AHEScrollableLayout.MSG_PROPERTY_status, Boolean.valueOf(z10));
        return z10;
    }

    public boolean isExpired() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1186642974")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1186642974", new Object[]{this})).booleanValue();
        }
        return System.currentTimeMillis() > this.ttl;
    }

    public boolean isSupportUpdateMode(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1746443325")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1746443325", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        return i10 == 1 || i10 == 2 || i10 == 3;
    }

    public synchronized void notifyConnEvent(d dVar, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-279946262")) {
            iSurgeon.surgeon$dispatch("-279946262", new Object[]{this, dVar, bVar});
            return;
        }
        if (isStrategyUpgrade) {
            StrategyEntity strategyEntity = this.strategyEntity;
            if (strategyEntity != null) {
                strategyEntity.notifyConnEvent(dVar, bVar);
                if (!bVar.f4029a && this.strategyEntity.shouldRefresh()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - this.lastAmdcRequestSend > FelinCountDownView.MIN_MILL) {
                        n.a().f(this.host);
                        this.lastAmdcRequestSend = jCurrentTimeMillis;
                    }
                }
            }
        } else {
            StrategyList strategyList = this.strategyList;
            if (strategyList != null) {
                strategyList.notifyConnEvent(dVar, bVar);
                reportAmdcStrategyChange(2, 0);
                if (!bVar.f4029a && this.strategyList.shouldRefresh()) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (jCurrentTimeMillis2 - this.lastAmdcRequestSend > FelinCountDownView.MIN_MILL) {
                        n.a().f(this.host);
                        this.lastAmdcRequestSend = jCurrentTimeMillis2;
                    }
                }
            }
        }
    }

    public boolean parseStrategyData() {
        StrategyEntity strategyEntity;
        StrategyList strategyList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1770517879")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1770517879", new Object[]{this})).booleanValue();
        }
        boolean z10 = isStrategyUpgrade;
        if (z10 && this.strategyEntity == null && (strategyList = this.strategyList) != null) {
            this.strategyEntity = parseToStrategyEntity(strategyList);
            this.strategyList = null;
            ALog.e(TAG, "parseStrategyData to strategyEntity success.", null, new Object[0]);
            return true;
        }
        if (z10 || (strategyEntity = this.strategyEntity) == null || this.strategyList != null) {
            return false;
        }
        this.strategyList = parseToStrategyList(strategyEntity);
        this.strategyEntity = null;
        ALog.e(TAG, "parseStrategyData to strategyList success.", null, new Object[0]);
        return true;
    }

    public StrategyEntity parseToStrategyEntity(StrategyList strategyList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1414773824")) {
            return (StrategyEntity) iSurgeon.surgeon$dispatch("-1414773824", new Object[]{this, strategyList});
        }
        try {
            return new StrategyEntity(strategyList.getIpStrategyList(), strategyList.getHistoryItemMap(), strategyList.isContainsStaticIp());
        } catch (Exception e10) {
            ALog.d(TAG, "parseToStrategyEntity error!", null, e10, new Object[0]);
            return null;
        }
    }

    public StrategyList parseToStrategyList(StrategyEntity strategyEntity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "613515877")) {
            return (StrategyList) iSurgeon.surgeon$dispatch("613515877", new Object[]{this, strategyEntity});
        }
        try {
            return new StrategyList(strategyEntity.getIpStrategyList(), strategyEntity.getHistoryItemMap(), strategyEntity.isContainsStaticIp());
        } catch (Exception e10) {
            ALog.d(TAG, "parseToStrategyList error!", null, e10, new Object[0]);
            return null;
        }
    }

    public synchronized List<d> queryStrategyList() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1495751573")) {
            return (List) iSurgeon.surgeon$dispatch("-1495751573", new Object[]{this});
        }
        if (isStrategyUpgrade) {
            if (this.strategyEntity == null) {
                return Collections.EMPTY_LIST;
            }
        } else if (this.strategyList == null) {
            return Collections.EMPTY_LIST;
        }
        if (this.isFirstUsed) {
            this.isFirstUsed = false;
            PolicyVersionStat policyVersionStat = new PolicyVersionStat(this.host, this.version);
            policyVersionStat.reportType = 0;
            y2.a.f17057a.commitStat(policyVersionStat);
        }
        return isStrategyUpgrade ? this.strategyEntity.getStrategyList() : this.strategyList.getStrategyList();
    }

    public synchronized List<d> queryStrategyListWithoutBan() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1455904690")) {
            return (List) iSurgeon.surgeon$dispatch("1455904690", new Object[]{this});
        }
        if (isStrategyUpgrade) {
            if (this.strategyEntity == null) {
                return Collections.EMPTY_LIST;
            }
        } else if (this.strategyList == null) {
            return Collections.EMPTY_LIST;
        }
        if (this.isFirstUsed) {
            this.isFirstUsed = false;
            PolicyVersionStat policyVersionStat = new PolicyVersionStat(this.host, this.version);
            policyVersionStat.reportType = 0;
            y2.a.f17057a.commitStat(policyVersionStat);
        }
        return isStrategyUpgrade ? this.strategyEntity.getStrategyListWithoutBan() : this.strategyList.getStrategyListWithoutBan();
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "948178775")) {
            return (String) iSurgeon.surgeon$dispatch("948178775", new Object[]{this});
        }
        StringBuilder sbA = androidx.fragment.app.a.a(32, "\nStrategyCollection = ");
        sbA.append(this.ttl);
        if (this.strategyList != null) {
            sbA.append("\nStrategyList = ");
            sbA.append(this.strategyList.toString());
        } else if (this.strategyEntity != null) {
            sbA.append("\nstrategyEntity = ");
            sbA.append(this.strategyEntity.toString());
        } else if (this.cname != null) {
            sbA.append('[');
            sbA.append(this.host);
            sbA.append("=>");
            sbA.append(this.cname);
            sbA.append(']');
        } else {
            sbA.append("[]");
        }
        return sbA.toString();
    }

    public synchronized void update(q.e eVar) {
        q.j[] jVarArr;
        q.a[] aVarArr;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1121696348")) {
            iSurgeon.surgeon$dispatch("1121696348", new Object[]{this, eVar});
            return;
        }
        this.ttl = (((long) eVar.f4118b) * 1000) + System.currentTimeMillis();
        if (!eVar.f4117a.equalsIgnoreCase(this.host)) {
            ALog.e(TAG, "update error!", null, "host", this.host, "dnsInfo.host", eVar.f4117a);
            return;
        }
        long j10 = this.version;
        long j11 = eVar.f4128l;
        if (j10 != j11) {
            this.version = j11;
            PolicyVersionStat policyVersionStat = new PolicyVersionStat(this.host, j11);
            policyVersionStat.reportType = 1;
            y2.a.f17057a.commitStat(policyVersionStat);
        }
        this.cname = eVar.f4120d;
        HashMap<String, Boolean> map = eVar.f4130n;
        if (map != null && map.size() > 0) {
            if (this.abStrategy == null) {
                this.abStrategy = new ConcurrentHashMap();
            }
            this.abStrategy.putAll(eVar.f4130n);
        }
        if (isSupportUpdateMode(eVar.f4131o)) {
            this.updateMode = eVar.f4131o;
        }
        this.isUpdated = true;
        String[] strArr = eVar.f4122f;
        if ((strArr != null && strArr.length != 0 && (aVarArr = eVar.f4124h) != null && aVarArr.length != 0) || ((jVarArr = eVar.f4125i) != null && jVarArr.length != 0)) {
            if (this.strategyList == null) {
                this.strategyList = new StrategyList();
            }
            o.f4058b.c(this.host);
            this.strategyList.update(eVar);
            reportAmdcStrategyChange(1, 1);
            return;
        }
        this.strategyList = null;
    }

    public synchronized void updateCompeteScore(Map<Integer, Double> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "615615908")) {
            iSurgeon.surgeon$dispatch("615615908", new Object[]{this, map});
            return;
        }
        if (this.strategyList == null) {
            ALog.e(TAG, "当前没有该 host:" + this.host + " 对应的strategyList，不更新 competeScore", null, new Object[0]);
            return;
        }
        ALog.e(TAG, "执行updateCompeteScore host:" + this.host, null, new Object[0]);
        this.strategyList.updateCompeteScore(map);
        reportAmdcStrategyChange(3, 1);
    }

    public synchronized void updateStrategy(q.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-310467209")) {
            iSurgeon.surgeon$dispatch("-310467209", new Object[]{this, dVar});
            return;
        }
        this.ttl = (((long) dVar.f4106b) * 1000) + System.currentTimeMillis();
        if (!dVar.f4105a.equalsIgnoreCase(this.host)) {
            ALog.e(TAG, "update error!", null, "host", this.host, "dnsInfo.host", dVar.f4105a);
            return;
        }
        long j10 = this.version;
        long j11 = dVar.f4112h;
        if (j10 != j11) {
            this.version = j11;
            PolicyVersionStat policyVersionStat = new PolicyVersionStat(this.host, j11);
            policyVersionStat.reportType = 1;
            y2.a.f17057a.commitStat(policyVersionStat);
        }
        this.cname = dVar.f4108d;
        HashMap<String, Boolean> map = dVar.f4114j;
        if (map != null && map.size() > 0) {
            if (this.abStrategy == null) {
                this.abStrategy = new ConcurrentHashMap();
            }
            this.abStrategy.putAll(dVar.f4114j);
        }
        if (isSupportUpdateMode(dVar.f4116l)) {
            this.updateMode = dVar.f4116l;
        }
        this.isUpdated = true;
        q.i[] iVarArr = dVar.f4115k;
        if (iVarArr != null && iVarArr.length != 0) {
            if (this.strategyEntity == null) {
                this.strategyEntity = new StrategyEntity();
            }
            this.strategyEntity.update(dVar);
            return;
        }
        this.strategyEntity = null;
    }

    public StrategyCollection(String str) {
        this.strategyList = null;
        this.strategyEntity = null;
        this.ttl = 0L;
        this.cname = null;
        this.isFixed = false;
        this.version = 0L;
        this.updateMode = 0;
        this.lastAmdcRequestSend = 0L;
        this.isFirstUsed = true;
        this.isUpdated = false;
        this.host = str;
        this.isFixed = r3.c.d(str);
    }
}
