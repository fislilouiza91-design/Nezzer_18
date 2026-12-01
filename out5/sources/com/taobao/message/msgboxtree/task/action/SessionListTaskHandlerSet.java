package com.taobao.message.msgboxtree.task.action;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.kit.monitor.IMMonitorCacheManager;
import com.taobao.message.kit.monitor.IMMonitorInfo;
import com.taobao.message.kit.monitor.MsgKitTimeUtil;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.repository.SessionRepository;
import com.taobao.message.msgboxtree.task.action.data.ListData;
import com.taobao.message.msgboxtree.task.action.data.ListResult;
import com.taobao.message.msgboxtree.task.action.data.ListSessionData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.impl.ContentNodeBuilder;
import com.taobao.message.orm_common.model.SessionModel;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionListTaskHandlerSet {
    private static final String TAG = "SessionListTaskHandlerSet";

    public static class BaseTaskHandler implements NodeCheckable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        private BaseTaskHandler() {
        }

        @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
        public boolean check(Node node) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-746566470")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-746566470", new Object[]{this, node})).booleanValue();
            }
            return (node.getMergeTag() == null || node.getMergeTag().isEmpty()) ? false : true;
        }
    }

    public static class ListTaskHandler extends BaseTaskHandler implements TaskHandler<ListData, ListResult>, NodeCheckable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private SessionListHelper mSessionListHelper;
        private SessionRepository mSessionRepository;

        public ListTaskHandler(SessionRepository sessionRepository) {
            super();
            this.mSessionRepository = sessionRepository;
            this.mSessionListHelper = new SessionListHelper(sessionRepository, SessionListTaskHandlerSet.TAG);
        }

        @Override // com.taobao.message.msgboxtree.task.action.SessionListTaskHandlerSet.BaseTaskHandler, com.taobao.message.msgboxtree.engine.check.NodeCheckable
        public boolean check(Node node) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1396695609")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1396695609", new Object[]{this, node})).booleanValue();
            }
            return (node.getMergeTag() == null || node.getMergeTag().isEmpty()) ? false : true;
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(Task<ListData> task, TaskObserver<ListResult> taskObserver, ExecuteContext executeContext, CallContext callContext) {
            long cursor;
            IMMonitorInfo monitor;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-156833094")) {
                iSurgeon.surgeon$dispatch("-156833094", new Object[]{this, task, taskObserver, executeContext, callContext});
                return;
            }
            Node node = task.getTree().getNode(task.getTarget());
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            ListData data = task.getData();
            int i = -1;
            if (data.isAllPage()) {
                cursor = -1;
            } else {
                int pageSize = task.getData().getPageSize();
                cursor = task.getData().getCursor();
                if (pageSize != 0) {
                    i = pageSize;
                }
            }
            boolean z = cursor == -1 || data.getFetchType() == FetchType.FetchTypeNew;
            ListData data2 = task.getData();
            List<ContentNode> listFindChildNodeWithOfficial = data2.isOnlyOfficial() ? this.mSessionListHelper.findChildNodeWithOfficial(task.getTree(), node) : data2.isOnlyStared() ? this.mSessionListHelper.findChildNodeWithStared(task.getTree(), node, i, cursor, data2.getExtData(), z) : this.mSessionListHelper.findChildNode(task.getTree(), node, i, cursor, false, data.isOnlyUnread(), z);
            ArrayList arrayList = new ArrayList();
            for (ContentNode contentNode : listFindChildNodeWithOfficial) {
                if (!contentNode.isVirtual()) {
                    arrayList.add(contentNode);
                }
            }
            ListResult listResult = new ListResult();
            listResult.setCursorMap(new HashMap(1));
            listResult.setType(0);
            listResult.setData(arrayList);
            if (taskObserver != null) {
                taskObserver.onData(listResult, new DataInfo());
                taskObserver.onCompleted();
            }
            if (TextUtils.isEmpty(task.getTaskId()) || (monitor = IMMonitorCacheManager.getInstance().getMonitor(task.getTaskId())) == null) {
                return;
            }
            monitor.setDbStartTime(currentTimeStamp);
            monitor.setDbTime(MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp);
        }
    }

    public static class MountTaskHandler extends BaseTaskHandler implements TaskHandler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String mIdentifier;
        private SessionListHelper mSessionListHelper;
        private SessionRepository mSessionRepository;

        public MountTaskHandler(String str, SessionRepository sessionRepository) {
            super();
            this.mIdentifier = str;
            this.mSessionRepository = sessionRepository;
            this.mSessionListHelper = new SessionListHelper(sessionRepository, SessionListTaskHandlerSet.TAG);
        }

        @Override // com.taobao.message.msgboxtree.task.action.SessionListTaskHandlerSet.BaseTaskHandler, com.taobao.message.msgboxtree.engine.check.NodeCheckable
        public /* bridge */ /* synthetic */ boolean check(Node node) {
            return super.check(node);
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(Task task, TaskObserver taskObserver, ExecuteContext executeContext, CallContext callContext) {
            ContentNode contentNodeConvertSessionToNode;
            int size = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "662657147")) {
                iSurgeon.surgeon$dispatch("662657147", new Object[]{this, task, taskObserver, executeContext, callContext});
                return;
            }
            synchronized (task.getTree()) {
                try {
                    Node node = task.getTree().getNode(task.getTarget());
                    MessageLog.d(SessionListTaskHandlerSet.TAG, "mount node. code: " + node.getNodeCode());
                    List<Session> listByMergeTag = this.mSessionRepository.getListByMergeTag(node.getMergeTag(), -1, -1L, false, true, false);
                    List<Session> tagsListByMergeTag = this.mSessionRepository.getTagsListByMergeTag(node.getMergeTag(), -1, -1L, true, false);
                    List<Session> mergeAccountListByMergeTag = this.mSessionRepository.getMergeAccountListByMergeTag(node.getMergeTag());
                    int size2 = (listByMergeTag == null ? 0 : listByMergeTag.size()) + (tagsListByMergeTag == null ? 0 : tagsListByMergeTag.size());
                    if (mergeAccountListByMergeTag != null) {
                        size = mergeAccountListByMergeTag.size();
                    }
                    ArrayList<Session> arrayList = new ArrayList(size2 + size);
                    HashSet hashSet = new HashSet();
                    if (listByMergeTag != null) {
                        for (Session session : listByMergeTag) {
                            arrayList.add(session);
                            hashSet.add(session.getEntityId());
                        }
                    }
                    if (tagsListByMergeTag != null) {
                        for (Session session2 : tagsListByMergeTag) {
                            if (!hashSet.contains(session2.getEntityId())) {
                                arrayList.add(session2);
                            }
                        }
                    }
                    if (mergeAccountListByMergeTag != null) {
                        arrayList.addAll(mergeAccountListByMergeTag);
                    }
                    if (!arrayList.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Session session3 : arrayList) {
                            Code codeBuildNodeCodeWithSession = ContentNodeBuilder.buildNodeCodeWithSession(session3.getSessionCode());
                            if (task.getTree().getNode(codeBuildNodeCodeWithSession) == null && (contentNodeConvertSessionToNode = this.mSessionListHelper.convertSessionToNode(task.getTree(), node, codeBuildNodeCodeWithSession, session3)) != null) {
                                contentNodeConvertSessionToNode.setEntityData(null);
                                arrayList2.add(contentNodeConvertSessionToNode);
                            }
                        }
                        task.getTree().addNode(arrayList2);
                    }
                    if (taskObserver != null) {
                        taskObserver.onCompleted();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static class TargetSessionTypeListTaskHandler extends BaseTaskHandler implements TaskHandler<ListSessionData, ListResult>, NodeCheckable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private SessionListHelper mSessionListHelper;
        private SessionRepository mSessionRepository;

        public TargetSessionTypeListTaskHandler(SessionRepository sessionRepository) {
            super();
            this.mSessionRepository = sessionRepository;
            this.mSessionListHelper = new SessionListHelper(sessionRepository, SessionListTaskHandlerSet.TAG);
        }

        @Override // com.taobao.message.msgboxtree.task.action.SessionListTaskHandlerSet.BaseTaskHandler, com.taobao.message.msgboxtree.engine.check.NodeCheckable
        public boolean check(Node node) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1953116694")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1953116694", new Object[]{this, node})).booleanValue();
            }
            return (node.getMergeTag() == null || node.getMergeTag().isEmpty()) ? false : true;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0070  */
        /* JADX WARN: Code duplicated, block: B:19:0x008a  */
        /* JADX WARN: Code duplicated, block: B:22:0x0094  */
        /* JADX WARN: Code duplicated, block: B:27:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:35:0x00ae A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:37:0x008e A[SYNTHETIC] */
        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(Task<ListSessionData> task, TaskObserver<ListResult> taskObserver, ExecuteContext executeContext, CallContext callContext) {
            long cursor;
            int i;
            long j;
            SessionModel sessionModel;
            List<Session> listQueryTargetSessionTypeList;
            ArrayList arrayList;
            ListResult listResult;
            IMMonitorInfo monitor;
            ContentNode contentNodeConvertSessionToNode;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-214017737")) {
                iSurgeon.surgeon$dispatch("-214017737", new Object[]{this, task, taskObserver, executeContext, callContext});
                return;
            }
            Node node = task.getTree().getNode(task.getTarget());
            ListSessionData data = task.getData();
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            if (!task.getData().isAllPage()) {
                int pageSize = task.getData().getPageSize();
                cursor = task.getData().getCursor();
                if (pageSize != 0) {
                    i = pageSize;
                    j = cursor;
                }
                sessionModel = new SessionModel();
                if (data.isFilterType()) {
                    sessionModel.setType(data.getTargetType());
                }
                listQueryTargetSessionTypeList = this.mSessionRepository.queryTargetSessionTypeList(sessionModel, i, j, false, null, callContext);
                arrayList = new ArrayList();
                if (listQueryTargetSessionTypeList != null) {
                    for (Session session : listQueryTargetSessionTypeList) {
                        contentNodeConvertSessionToNode = this.mSessionListHelper.convertSessionToNode(task.getTree(), node, ContentNodeBuilder.buildNodeCodeWithSession(session.getSessionCode()), session);
                        if (contentNodeConvertSessionToNode != null) {
                            arrayList.add(contentNodeConvertSessionToNode);
                        }
                    }
                }
                listResult = new ListResult();
                listResult.setCursorMap(new HashMap(1));
                listResult.setType(0);
                listResult.setData(arrayList);
                if (taskObserver != null) {
                    taskObserver.onData(listResult, new DataInfo());
                    taskObserver.onCompleted();
                }
                if (!TextUtils.isEmpty(task.getTaskId()) || (monitor = IMMonitorCacheManager.getInstance().getMonitor(task.getTaskId())) == null) {
                }
                monitor.setDbStartTime(currentTimeStamp);
                monitor.setDbTime(MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp);
                return;
            }
            cursor = -1;
            j = cursor;
            i = -1;
            sessionModel = new SessionModel();
            if (data.isFilterType()) {
                sessionModel.setType(data.getTargetType());
            }
            listQueryTargetSessionTypeList = this.mSessionRepository.queryTargetSessionTypeList(sessionModel, i, j, false, null, callContext);
            arrayList = new ArrayList();
            if (listQueryTargetSessionTypeList != null) {
                while (r5.hasNext()) {
                    contentNodeConvertSessionToNode = this.mSessionListHelper.convertSessionToNode(task.getTree(), node, ContentNodeBuilder.buildNodeCodeWithSession(session.getSessionCode()), session);
                    if (contentNodeConvertSessionToNode != null) {
                        arrayList.add(contentNodeConvertSessionToNode);
                    }
                }
            }
            listResult = new ListResult();
            listResult.setCursorMap(new HashMap(1));
            listResult.setType(0);
            listResult.setData(arrayList);
            if (taskObserver != null) {
                taskObserver.onData(listResult, new DataInfo());
                taskObserver.onCompleted();
            }
            if (TextUtils.isEmpty(task.getTaskId())) {
            }
        }
    }

    private SessionListTaskHandlerSet() {
    }
}
