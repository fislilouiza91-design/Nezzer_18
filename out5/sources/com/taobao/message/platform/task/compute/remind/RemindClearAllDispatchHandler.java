package com.taobao.message.platform.task.compute.remind;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.monitor.ImMonitorTrackUtil;
import com.taobao.message.kit.monitor.MsgKitMonitor;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.task.action.data.ListSessionData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.platform.PlatformTaskType;
import com.taobao.message.ripple.network.clearallremind.ClearUnreadResult;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemindClearAllDispatchHandler implements TaskHandler<Object, List<ClearUnreadResult>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "RemindClearAllDispatchHandler";

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(final Task<Object> task, final TaskObserver<List<ClearUnreadResult>> taskObserver, final ExecuteContext executeContext, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-641737298")) {
            iSurgeon.surgeon$dispatch("-641737298", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new TaskObserver<List<ClearUnreadResult>>() { // from class: com.taobao.message.platform.task.compute.remind.RemindClearAllDispatchHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1953374732")) {
                        iSurgeon2.surgeon$dispatch("-1953374732", new Object[]{this});
                    } else {
                        taskObserver.onCompleted();
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1952359111")) {
                        iSurgeon2.surgeon$dispatch("1952359111", new Object[]{this, str, str2, obj});
                    } else {
                        taskObserver.onError(str, str2, obj);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(List<ClearUnreadResult> list, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1274096754")) {
                        iSurgeon2.surgeon$dispatch("1274096754", new Object[]{this, list, dataInfo});
                        return;
                    }
                    for (ClearUnreadResult clearUnreadResult : list) {
                        if (clearUnreadResult.success && (clearUnreadResult.isImba() || clearUnreadResult.isMsgBox())) {
                            ListSessionData listSessionData = new ListSessionData();
                            listSessionData.setCursor(-1L);
                            listSessionData.setPageSize(-2);
                            listSessionData.setFilterType(true);
                            listSessionData.setTargetType(1000);
                            final String chainId = MsgKitMonitor.getChainId();
                            MsgKitMonitor.putMonitorInCache(chainId);
                            TaskObserver<List<ContentNode>> taskObserver2 = new TaskObserver<List<ContentNode>>() { // from class: com.taobao.message.platform.task.compute.remind.RemindClearAllDispatchHandler.1.1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                                public void onCompleted() {
                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "714588673")) {
                                        iSurgeon3.surgeon$dispatch("714588673", new Object[]{this});
                                    } else {
                                        MessageLog.d(RemindClearAllDispatchHandler.TAG, "clearAllOfficialSessionsUnread end suc");
                                        ImMonitorTrackUtil.trackChainCostTime("constant_clear_official_conversation", chainId);
                                    }
                                }

                                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                                public void onData(List<ContentNode> list2, DataInfo dataInfo2) {
                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "-1609291073")) {
                                        iSurgeon3.surgeon$dispatch("-1609291073", new Object[]{this, list2, dataInfo2});
                                    }
                                }

                                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                                public void onError(String str, String str2, Object obj) {
                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "1018431892")) {
                                        iSurgeon3.surgeon$dispatch("1018431892", new Object[]{this, str, str2, obj});
                                        return;
                                    }
                                    MessageLog.d(RemindClearAllDispatchHandler.TAG, "clearAllOfficialSessionsUnread end onError, code:" + str + ",errMsg:" + str2);
                                    if (TextUtils.isEmpty(str2)) {
                                        str2 = "getNodeFail";
                                    }
                                    ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_clear_official_conversation", false, str, str2, chainId);
                                }
                            };
                            Task taskObtain = Task.obtain(PlatformTaskType.EXTENT_CLEAR_ALL_OFFICIAL_REMIND, task.getTree(), NodeConstant.IM_NODE_CODE, listSessionData);
                            taskObtain.setTaskId(chainId);
                            executeContext.invoke(taskObtain, taskObserver2, callContext);
                            break;
                        }
                    }
                    taskObserver.onData(list, dataInfo);
                }
            });
        }
    }
}
