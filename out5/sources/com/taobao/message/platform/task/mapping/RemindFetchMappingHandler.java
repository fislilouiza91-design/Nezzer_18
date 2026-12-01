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
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemindFetchMappingHandler implements TaskHandler<Object, ContentNode> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class ContentObserver extends CountDownProcessObserver<ContentNode> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private CallContext callContext;
        private ExecuteContext executeContext;
        private Task task;

        public ContentObserver(Task task, TaskObserver<ContentNode> taskObserver, ExecuteContext executeContext, CallContext callContext) {
            super(task, taskObserver, executeContext, callContext);
            this.task = task;
            this.executeContext = executeContext;
            this.callContext = callContext;
        }

        @Override // com.taobao.message.msgboxtree.engine.helper.CountDownProcessObserver, com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1554070254")) {
                iSurgeon.surgeon$dispatch("1554070254", new Object[]{this});
            } else {
                super.onCompleted();
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.helper.CountDownProcessObserver, com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onError(String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1204155071")) {
                iSurgeon.surgeon$dispatch("-1204155071", new Object[]{this, str, str2, obj});
            } else {
                super.onError(str, str2, obj);
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onData(final ContentNode contentNode, final DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-265223484")) {
                iSurgeon.surgeon$dispatch("-265223484", new Object[]{this, contentNode, dataInfo});
                return;
            }
            if (contentNode != null) {
                Task taskObtain = Task.obtain(PlatformTaskType.EXTENT_COMPUTE_REMIND, this.task.getTree(), contentNode.getNodeCode());
                increment();
                this.executeContext.invoke(taskObtain, new TaskObserver<ComputeData<RemindData>>() { // from class: com.taobao.message.platform.task.mapping.RemindFetchMappingHandler.ContentObserver.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onCompleted() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-180107141")) {
                            iSurgeon2.surgeon$dispatch("-180107141", new Object[]{this});
                        } else {
                            ContentObserver.super.onData(contentNode, dataInfo);
                            ContentObserver.this.onCompleted();
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onError(String str, String str2, Object obj) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-144786034")) {
                            iSurgeon2.surgeon$dispatch("-144786034", new Object[]{this, str, str2, obj});
                        } else {
                            ContentObserver.super.onData(contentNode, dataInfo);
                            ContentObserver.this.onError(str, str2, obj);
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onData(ComputeData<RemindData> computeData, DataInfo dataInfo2) {
                        Map<String, String> propertyMap;
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-70559078")) {
                            iSurgeon2.surgeon$dispatch("-70559078", new Object[]{this, computeData, dataInfo2});
                            return;
                        }
                        if (computeData == null || computeData.getData() == null || (propertyMap = contentNode.getPropertyMap()) == null) {
                            return;
                        }
                        int transitiveType = computeData.getData().getTransitiveType();
                        propertyMap.put("nonReadNumber", String.valueOf(computeData.getData().getValue()));
                        if (transitiveType == 0) {
                            propertyMap.put(SessionViewMappingKey.VIEW_ATTR_SHOW_TYPE_KEY, String.valueOf(0));
                        } else {
                            propertyMap.put(SessionViewMappingKey.VIEW_ATTR_SHOW_TYPE_KEY, String.valueOf(1));
                        }
                    }
                }, this.callContext);
            }
            super.onData(contentNode, dataInfo);
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<Object> task, TaskObserver<ContentNode> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2009324214")) {
            iSurgeon.surgeon$dispatch("-2009324214", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new ContentObserver(task, taskObserver, executeContext, callContext));
        }
    }
}
