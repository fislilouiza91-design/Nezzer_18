package com.taobao.message.platform.task.mapping;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.helper.CountDownProcessObserver;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.platform.PlatformTaskType;
import com.taobao.message.platform.task.compute.data.ComputeData;
import com.taobao.message.platform.task.compute.remind.data.RemindData;
import com.taobao.message.ripple.constant.SessionViewMappingKey;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemindListMappingHandler implements TaskHandler<Object, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class ContentListObserver extends CountDownProcessObserver<List<ContentNode>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private CallContext callContext;
        private ExecuteContext executeContext;
        private Task task;

        public ContentListObserver(Task task, TaskObserver<List<ContentNode>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
            super(task, taskObserver, executeContext, callContext);
            this.task = task;
            this.executeContext = executeContext;
            this.callContext = callContext;
        }

        @Override // com.taobao.message.msgboxtree.engine.helper.CountDownProcessObserver, com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "184792842")) {
                iSurgeon.surgeon$dispatch("184792842", new Object[]{this});
            } else {
                super.onCompleted();
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.helper.CountDownProcessObserver, com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onError(String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "264030813")) {
                iSurgeon.surgeon$dispatch("264030813", new Object[]{this, str, str2, obj});
            } else {
                super.onError(str, str2, obj);
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onData(final List<ContentNode> list, final DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "995470600")) {
                iSurgeon.surgeon$dispatch("995470600", new Object[]{this, list, dataInfo});
            } else if (list != null) {
                Task taskObtain = Task.obtain(PlatformTaskType.EXTENT_COMPUTE_REMIND, this.task.getTree(), this.task.getTarget());
                increment();
                this.executeContext.invoke(taskObtain, new TaskObserver<ComputeData<RemindData>>() { // from class: com.taobao.message.platform.task.mapping.RemindListMappingHandler.ContentListObserver.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onCompleted() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1795707497")) {
                            iSurgeon2.surgeon$dispatch("-1795707497", new Object[]{this});
                        } else {
                            ContentListObserver.super.onData(list, dataInfo);
                            ContentListObserver.this.onCompleted();
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onError(String str, String str2, Object obj) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "2032575402")) {
                            iSurgeon2.surgeon$dispatch("2032575402", new Object[]{this, str, str2, obj});
                        } else {
                            ContentListObserver.super.onData(list, dataInfo);
                            ContentListObserver.this.onError(str, str2, obj);
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onData(ComputeData<RemindData> computeData, DataInfo dataInfo2) {
                        Map<String, String> propertyMap;
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1497047294")) {
                            iSurgeon2.surgeon$dispatch("1497047294", new Object[]{this, computeData, dataInfo2});
                            return;
                        }
                        if (computeData == null || computeData.getDataMap() == null) {
                            return;
                        }
                        for (ContentNode contentNode : list) {
                            RemindData remindData = computeData.getDataMap().get(contentNode.getNodeCode());
                            if (remindData != null && (propertyMap = contentNode.getPropertyMap()) != null) {
                                int transitiveType = remindData.getTransitiveType();
                                propertyMap.put("nonReadNumber", String.valueOf(remindData.getValue()));
                                if (transitiveType == 0) {
                                    propertyMap.put(SessionViewMappingKey.VIEW_ATTR_SHOW_TYPE_KEY, String.valueOf(0));
                                } else {
                                    propertyMap.put(SessionViewMappingKey.VIEW_ATTR_SHOW_TYPE_KEY, String.valueOf(1));
                                }
                            }
                        }
                    }
                }, this.callContext);
            }
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<Object> task, TaskObserver<List<ContentNode>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1588817112")) {
            iSurgeon.surgeon$dispatch("-1588817112", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new ContentListObserver(task, taskObserver, executeContext, callContext));
        }
    }
}
