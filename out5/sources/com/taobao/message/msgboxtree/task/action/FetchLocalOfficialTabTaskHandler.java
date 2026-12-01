package com.taobao.message.msgboxtree.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.repository.OfficialTabRepository;
import com.taobao.message.ripple.datasource.dataobject.OfficialTab;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FetchLocalOfficialTabTaskHandler implements TaskHandler<Object, List<OfficialTab>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private OfficialTabRepository mOfficialTabRepository;

    public FetchLocalOfficialTabTaskHandler(OfficialTabRepository officialTabRepository) {
        this.mOfficialTabRepository = officialTabRepository;
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<Object> task, final TaskObserver<List<OfficialTab>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "792547880")) {
            iSurgeon.surgeon$dispatch("792547880", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new TaskObserver<List<OfficialTab>>() { // from class: com.taobao.message.msgboxtree.task.action.FetchLocalOfficialTabTaskHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1837966226")) {
                        iSurgeon2.surgeon$dispatch("-1837966226", new Object[]{this});
                    } else {
                        taskObserver.onCompleted();
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "990924481")) {
                        iSurgeon2.surgeon$dispatch("990924481", new Object[]{this, str, str2, obj});
                        return;
                    }
                    List<OfficialTab> officialTabs = FetchLocalOfficialTabTaskHandler.this.mOfficialTabRepository.getOfficialTabs();
                    if (officialTabs == null || officialTabs.isEmpty()) {
                        taskObserver.onError(str, str2, obj);
                    } else {
                        taskObserver.onData(officialTabs, new DataInfo(0));
                        taskObserver.onCompleted();
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(List<OfficialTab> list, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1233065836")) {
                        iSurgeon2.surgeon$dispatch("1233065836", new Object[]{this, list, dataInfo});
                    } else {
                        taskObserver.onData(list, dataInfo);
                    }
                }
            });
        }
    }
}
