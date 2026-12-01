package com.taobao.message.platform.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.provider.LoginProvider;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.task.action.data.ReadSessionData;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.ripple.network.fetchofficialsessions.FetchOfficialSessionsUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialSessionReadSyncHandler extends ActionHandler<ReadSessionData, Boolean, Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private void syncByClient() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2087803273")) {
            iSurgeon.surgeon$dispatch("2087803273", new Object[]{this});
            return;
        }
        LoginProvider loginAdapter = ConfigManager.getInstance().getLoginAdapter();
        if (loginAdapter == null) {
            return;
        }
        FetchOfficialSessionsUtils.fetchOfficialSessions(loginAdapter.getIdentifier(), null);
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<Boolean, DataInfo> action(Task<ReadSessionData> task, ExecuteStore executeStore, Boolean bool, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1951335746")) {
            return (Pair) iSurgeon.surgeon$dispatch("1951335746", new Object[]{this, task, executeStore, bool, dataInfo, callContext});
        }
        if (bool == null || !bool.booleanValue()) {
            return new Pair<>(Boolean.FALSE, dataInfo);
        }
        syncByClient();
        return new Pair<>(Boolean.TRUE, dataInfo);
    }
}
