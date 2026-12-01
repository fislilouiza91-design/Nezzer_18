package com.taobao.message.msgboxtree.engine;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.msgboxtree.util.TaskHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ChainBuilder implements ChainConfigSupport {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Map<Integer, List<Pair<TaskHandler, Config>>> mListMap = new HashMap();

    public List<TaskHandler> builder(int i, FullExecuteInfo fullExecuteInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "65265261")) {
            return (List) iSurgeon.surgeon$dispatch("65265261", new Object[]{this, Integer.valueOf(i), fullExecuteInfo});
        }
        ArrayList arrayList = new ArrayList();
        for (Pair<TaskHandler, Config> pair : this.mListMap.get(Integer.valueOf(i))) {
            Config config = pair.second;
            if (config == null || !config.isOnlyFirst() || fullExecuteInfo.isFirstFlag()) {
                arrayList.add(pair.first);
            }
        }
        return arrayList;
    }

    @Override // com.taobao.message.msgboxtree.engine.ChainConfigSupport
    public final void setHandlerList(int i, Map<TaskHandler, Config> map, List<TaskHandler> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1735404137")) {
            iSurgeon.surgeon$dispatch("-1735404137", new Object[]{this, Integer.valueOf(i), map, list});
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (TaskHandler taskHandler : list) {
            arrayList.add(new Pair(taskHandler, map == null ? null : map.get(taskHandler)));
        }
        this.mListMap.put(Integer.valueOf(i), arrayList);
    }

    @Override // com.taobao.message.msgboxtree.engine.ChainConfigSupport
    public void setHandlerList(int i, String str, Map<TaskHandler, Config> map, List<TaskHandler> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1611215795")) {
            iSurgeon.surgeon$dispatch("-1611215795", new Object[]{this, Integer.valueOf(i), str, map, list});
        } else {
            setHandlerList(i, map, list);
            TaskHelper.setTaskInfo(i, str);
        }
    }
}
