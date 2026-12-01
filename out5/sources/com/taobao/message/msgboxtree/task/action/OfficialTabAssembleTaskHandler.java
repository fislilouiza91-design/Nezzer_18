package com.taobao.message.msgboxtree.task.action;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.ripple.datasource.dataobject.OfficialTab;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialTabAssembleTaskHandler extends ActionHandler<Object, List<Pair<OfficialTab, List<OfficialTab>>>, List<OfficialTab>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final Comparator<OfficialTab> mChildComparator = new Comparator<OfficialTab>() { // from class: com.taobao.message.msgboxtree.task.action.OfficialTabAssembleTaskHandler.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.Comparator
        public int compare(OfficialTab officialTab, OfficialTab officialTab2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "410900997")) {
                return ((Integer) iSurgeon.surgeon$dispatch("410900997", new Object[]{this, officialTab, officialTab2})).intValue();
            }
            if (officialTab == null || officialTab2 == null) {
                return 0;
            }
            return Integer.compare(officialTab.getOrder(), officialTab2.getOrder());
        }
    };
    private final Comparator<Pair<OfficialTab, List<OfficialTab>>> mParentComparator = new Comparator<Pair<OfficialTab, List<OfficialTab>>>() { // from class: com.taobao.message.msgboxtree.task.action.OfficialTabAssembleTaskHandler.2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.Comparator
        public int compare(Pair<OfficialTab, List<OfficialTab>> pair, Pair<OfficialTab, List<OfficialTab>> pair2) {
            OfficialTab officialTab;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "152938406")) {
                return ((Integer) iSurgeon.surgeon$dispatch("152938406", new Object[]{this, pair, pair2})).intValue();
            }
            if (pair == null || pair2 == null || (officialTab = pair.first) == null || pair2.first == null) {
                return 0;
            }
            return Integer.compare(officialTab.getOrder(), pair2.first.getOrder());
        }
    };

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<List<Pair<OfficialTab, List<OfficialTab>>>, DataInfo> action(Task<Object> task, ExecuteStore executeStore, List<OfficialTab> list, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2018861038")) {
            return (Pair) iSurgeon.surgeon$dispatch("-2018861038", new Object[]{this, task, executeStore, list, dataInfo, callContext});
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (OfficialTab officialTab : list) {
                if (officialTab != null && officialTab.getSessionCode() != null) {
                    String sessionId = SessionCodeConverter.getSessionId(officialTab.getParentSessionCode());
                    if (TextUtils.isEmpty(sessionId)) {
                        String sessionId2 = SessionCodeConverter.getSessionId(officialTab.getSessionCode());
                        map2.put(sessionId2, officialTab);
                        if (!map.containsKey(sessionId2)) {
                            map.put(sessionId2, new ArrayList());
                        }
                    } else {
                        List arrayList2 = (List) map.get(sessionId);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            map.put(sessionId, arrayList2);
                        }
                        arrayList2.add(officialTab);
                    }
                }
            }
            for (Map.Entry entry : map2.entrySet()) {
                String str = (String) entry.getKey();
                OfficialTab officialTab2 = (OfficialTab) entry.getValue();
                List arrayList3 = (List) map.get(str);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                }
                Collections.sort(arrayList3, this.mChildComparator);
                arrayList.add(new Pair(officialTab2, arrayList3));
            }
            Collections.sort(arrayList, this.mParentComparator);
        }
        return new Pair<>(arrayList, dataInfo);
    }
}
