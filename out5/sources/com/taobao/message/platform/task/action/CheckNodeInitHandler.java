package com.taobao.message.platform.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.exception.NotSupportedException;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.repository.SessionRepository;
import com.taobao.message.msgboxtree.task.InitNodePageHelper;
import com.taobao.message.msgboxtree.task.action.data.ListData;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.util.SessionContainUtil;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CheckNodeInitHandler implements TaskHandler<ListData, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String identifier;
    private SessionRepository sessionRepository;

    public CheckNodeInitHandler(String str, SessionRepository sessionRepository) {
        this.identifier = str;
        this.sessionRepository = sessionRepository;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.taobao.message.kit.exception.NotSupportedException */
    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<ListData> task, final TaskObserver<Object> taskObserver, ExecuteContext executeContext, CallContext callContext) throws NotSupportedException {
        List<Session> tagsListByMergeTag;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1102702975")) {
            iSurgeon.surgeon$dispatch("-1102702975", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        if (!InitNodePageHelper.tryInit(this.identifier, task.getData().getCursor())) {
            taskObserver.onCompleted();
            return;
        }
        Node node = task.getTree().getNode(task.getTarget());
        if (node == null) {
            InitNodePageHelper.onCompleted();
            taskObserver.onCompleted();
            return;
        }
        long cursor = task.getData().getCursor();
        int pageSize = task.getData().getPageSize();
        int i = pageSize == 0 ? -1 : pageSize;
        boolean zIsOnlyOfficial = task.getData().isOnlyOfficial();
        boolean zIsOnlyUnread = task.getData().isOnlyUnread();
        boolean zIsOnlyStared = task.getData().isOnlyStared();
        if (zIsOnlyOfficial) {
            throw new NotSupportedException("isOnlyOfficial not support");
        }
        if (zIsOnlyUnread) {
            tagsListByMergeTag = this.sessionRepository.getNonReadListByMergeTag(node.getMergeTag(), i, cursor, false, false);
        } else if (zIsOnlyStared) {
            tagsListByMergeTag = this.sessionRepository.getStaredListByMergeTag(node.getMergeTag(), i, cursor, task.getData().getExtData(), false, false);
        } else {
            List<Session> listByMergeTag = this.sessionRepository.getListByMergeTag(node.getMergeTag(), i, cursor, false, false, false);
            tagsListByMergeTag = this.sessionRepository.getTagsListByMergeTag(node.getMergeTag(), i, cursor, false, false);
            if (tagsListByMergeTag == null || tagsListByMergeTag.isEmpty()) {
                tagsListByMergeTag = listByMergeTag;
            } else if (listByMergeTag != null) {
                for (int i2 = 0; i2 < tagsListByMergeTag.size(); i2++) {
                    if (!SessionContainUtil.isContain(listByMergeTag, tagsListByMergeTag.get(i2))) {
                        listByMergeTag.add(tagsListByMergeTag.get(i2));
                    }
                }
                tagsListByMergeTag = listByMergeTag;
            }
        }
        if (tagsListByMergeTag != null && tagsListByMergeTag.size() > 0 && tagsListByMergeTag.size() >= i) {
            long initNodeCursor = InitNodePageHelper.getInitNodeCursor(this.identifier, task.getTarget());
            long sortTime = tagsListByMergeTag.get(0).getSortTime();
            long sortTime2 = sortTime;
            for (Session session : tagsListByMergeTag) {
                if (session.getSortTime() < sortTime) {
                    sortTime = session.getSortTime();
                } else if (session.getSortTime() > sortTime2) {
                    sortTime2 = session.getSortTime();
                }
            }
            if (initNodeCursor < sortTime) {
                InitNodePageHelper.onCompleted();
                taskObserver.onCompleted();
                return;
            }
            task.getData().setCursor(initNodeCursor);
        }
        executeContext.next(new TaskObserver<Object>() { // from class: com.taobao.message.platform.task.action.CheckNodeInitHandler.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onCompleted() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1481383481")) {
                    iSurgeon2.surgeon$dispatch("-1481383481", new Object[]{this});
                } else {
                    InitNodePageHelper.onCompleted();
                    taskObserver.onCompleted();
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onData(Object obj, DataInfo dataInfo) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1328189510")) {
                    iSurgeon2.surgeon$dispatch("-1328189510", new Object[]{this, obj, dataInfo});
                } else {
                    taskObserver.onData(obj, dataInfo);
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-788304934")) {
                    iSurgeon2.surgeon$dispatch("-788304934", new Object[]{this, str, str2, obj});
                } else {
                    InitNodePageHelper.onCompleted();
                    taskObserver.onError(str, str2, obj);
                }
            }
        });
    }
}
