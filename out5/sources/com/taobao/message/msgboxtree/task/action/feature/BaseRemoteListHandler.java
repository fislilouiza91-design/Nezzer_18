package com.taobao.message.msgboxtree.task.action.feature;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.a;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.kit.monitor.IMMonitorCacheManager;
import com.taobao.message.kit.monitor.IMMonitorInfo;
import com.taobao.message.kit.monitor.MsgKitTimeUtil;
import com.taobao.message.kit.monitor.trace.impl.Tracer;
import com.taobao.message.kit.monitor.trace.interf.IMStage;
import com.taobao.message.kit.result.Result;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.repository.MessageRepository;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.repository.QueryPageResult;
import com.taobao.message.msgboxtree.repository.SessionRepository;
import com.taobao.message.msgboxtree.task.action.data.ListData;
import com.taobao.message.msgboxtree.task.action.data.ListResult;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.Tree;
import com.taobao.message.msgboxtree.tree.impl.ContentNodeBuilder;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseRemoteListHandler implements TaskHandler<ListData, ListResult>, NodeCheckable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "BaseRemoteListHandler";
    private FolderRepository mFolderRepository;
    private MessageRepository mMessageRepository;
    private NodeRepository mNodeRepository;
    private SessionRepository mSessionRepository;

    public class ListResultTaskObserver implements TaskObserver<ListResult> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private final CallContext callContext;
        private ListResult callbackData;
        private ExecuteContext executeContext;
        private final TaskObserver<ListResult> observer;
        private final Task<ListData> task;

        public ListResultTaskObserver(TaskObserver<ListResult> taskObserver, Task<ListData> task, CallContext callContext, ExecuteContext executeContext) {
            this.observer = taskObserver;
            this.task = task;
            this.callContext = callContext;
            this.executeContext = executeContext;
        }

        private void process(boolean z) {
            DataInfo dataInfo;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1159428059")) {
                iSurgeon.surgeon$dispatch("-1159428059", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            System.currentTimeMillis();
            Code target = this.task.getTarget();
            ListData data = this.task.getData();
            long cursor = data.getCursor();
            FetchType fetchType = data.getFetchType();
            int pageSize = data.getPageSize();
            String extData = data.getExtData();
            this.task.getTree().getNode(target);
            ArrayList arrayList = new ArrayList();
            ListResult listResult = this.callbackData;
            if (listResult != null) {
                arrayList.addAll(listResult.getContentNode());
            }
            boolean zIsNeedRemoteData = BaseRemoteListHandler.this.isNeedRemoteData(this.task.getTree(), target, cursor, fetchType, pageSize, this.callbackData, z);
            MessageLog.d(BaseRemoteListHandler.TAG, new Object[]{Thread.currentThread().getName(), "isNeedRequestNetwork: ", Boolean.valueOf(zIsNeedRemoteData)});
            trackStatis(zIsNeedRemoteData);
            if (!zIsNeedRemoteData) {
                if (this.observer != null) {
                    MessageLog.d(BaseRemoteListHandler.TAG, new Object[]{Thread.currentThread().getName(), "listContent onSuccess. resultDataSize: " + arrayList.size()});
                    ListResult listResult2 = new ListResult();
                    listResult2.setData(arrayList);
                    listResult2.setType(1);
                    this.observer.onData(listResult2, new DataInfo(1, 0L, true, true));
                    this.observer.onCompleted();
                    return;
                }
                return;
            }
            IMStage iMStageCustomStage = this.executeContext.getSpan().customStage("remote_handle");
            iMStageCustomStage.start();
            Result resultMergeNetwordData = BaseRemoteListHandler.this.mergeNetwordData(this.task.getTree(), target, BaseRemoteListHandler.this.getRemoteCursor(this.task.getTree(), target, cursor, fetchType, pageSize, this.callbackData, z), fetchType, pageSize, BaseRemoteListHandler.this.getRemoteNodeSaveMode(this.task.getTree(), target, cursor, fetchType, pageSize, this.callbackData, z), this.task.getTaskId(), arrayList, this.callContext, extData);
            List<ContentNode> list = (List) resultMergeNetwordData.getData();
            if (!resultMergeNetwordData.isSuccess()) {
                iMStageCustomStage.finish(Long.valueOf(Tracer.nowMicros()), "FAIL");
                if (this.observer != null) {
                    MessageLog.e(BaseRemoteListHandler.TAG, new Object[]{Thread.currentThread().getName(), "listContent onChildError. errorCode: ", resultMergeNetwordData.getErrorCode(), " errorMsg: ", resultMergeNetwordData.getErrorMsg()});
                    this.observer.onError(resultMergeNetwordData.getErrorCode(), resultMergeNetwordData.getErrorMsg(), list);
                    return;
                }
                return;
            }
            iMStageCustomStage.finish();
            if (this.observer != null) {
                String name = Thread.currentThread().getName();
                StringBuilder sb = new StringBuilder("listContent onSuccess. resultDataSize: ");
                sb.append(list == null ? 0 : list.size());
                MessageLog.d(BaseRemoteListHandler.TAG, new Object[]{name, sb.toString()});
                ListResult listResult3 = new ListResult();
                listResult3.setData(list);
                listResult3.setType(1);
                QueryPageResult queryPageResult = (QueryPageResult) resultMergeNetwordData.getExtra();
                if (queryPageResult != null) {
                    List<? extends Node> originRemoteNodeList = queryPageResult.getOriginRemoteNodeList();
                    dataInfo = new DataInfo(1, queryPageResult.getStartCursorTime(), originRemoteNodeList != null && originRemoteNodeList.size() >= pageSize);
                } else {
                    dataInfo = new DataInfo(1);
                }
                this.observer.onData(listResult3, dataInfo);
                this.observer.onCompleted();
            }
        }

        private void trackStatis(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-75034401")) {
                iSurgeon.surgeon$dispatch("-75034401", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            String str = z ? "hasRemote" : "localOnly";
            IMMonitorInfo monitor = IMMonitorCacheManager.getInstance().getMonitor(this.task.getTaskId());
            if (monitor != null) {
                String str2 = (String) monitor.getDimensionMap().get("costScene");
                if (TextUtils.isEmpty(str2)) {
                    monitor.getDimensionMap().put("costScene", str);
                } else {
                    monitor.getDimensionMap().put("costScene", a.a(str2, "_", str));
                }
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskObserver
        public void onCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-844499406")) {
                iSurgeon.surgeon$dispatch("-844499406", new Object[]{this});
            } else {
                process(false);
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskObserver
        public void onError(String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1727131525")) {
                iSurgeon.surgeon$dispatch("1727131525", new Object[]{this, str, str2, obj});
            } else {
                process(true);
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskObserver
        public void onData(ListResult listResult, DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "429910635")) {
                iSurgeon.surgeon$dispatch("429910635", new Object[]{this, listResult, dataInfo});
            } else if (this.observer != null) {
                this.callbackData = listResult.m2clone();
                this.observer.onData(listResult, dataInfo);
            }
        }
    }

    public BaseRemoteListHandler(NodeRepository nodeRepository, MessageRepository messageRepository, SessionRepository sessionRepository, FolderRepository folderRepository) {
        this.mNodeRepository = nodeRepository;
        this.mMessageRepository = messageRepository;
        this.mSessionRepository = sessionRepository;
        this.mFolderRepository = folderRepository;
    }

    private boolean isEmpty(List<ContentNode> list) {
        ContentNode contentNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-893128262")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-893128262", new Object[]{this, list})).booleanValue();
        }
        if (list == null || list.isEmpty()) {
            return true;
        }
        if (list.size() <= 1 && (contentNode = list.get(0)) != null && (contentNode.getEntityData() instanceof Message)) {
            return ((Message) contentNode.getEntityData()).isCreateFromSession();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Result<List<ContentNode>> mergeNetwordData(Tree tree, Code code, long j, FetchType fetchType, int i, int i2, String str, @Nullable List<ContentNode> list, CallContext callContext, String str2) {
        IMMonitorInfo monitor;
        IMMonitorInfo monitor2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1945692071")) {
            return (Result) iSurgeon.surgeon$dispatch("1945692071", new Object[]{this, tree, code, Long.valueOf(j), fetchType, Integer.valueOf(i), Integer.valueOf(i2), str, list, callContext, str2});
        }
        long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
        QueryPageResult queryPageResultListNodeContentLocationMessageId = !TextUtils.isEmpty(str2) ? this.mNodeRepository.listNodeContentLocationMessageId(tree.getTreeVersion(), code, j, fetchType, i, i2, str2, callContext) : this.mNodeRepository.listNodeContent(tree.getTreeVersion(), code, j, fetchType, i, i2, callContext);
        if (!TextUtils.isEmpty(str) && (monitor2 = IMMonitorCacheManager.getInstance().getMonitor(str)) != null) {
            monitor2.setMtopStartTime(currentTimeStamp);
            monitor2.setMtopTime(MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp);
        }
        if (queryPageResultListNodeContentLocationMessageId == null) {
            return Result.obtain(list);
        }
        if (queryPageResultListNodeContentLocationMessageId.getPageNodeList() != null) {
            MessageLog.i(TAG, "net data size = " + queryPageResultListNodeContentLocationMessageId.getPageNodeList().size());
        }
        if (queryPageResultListNodeContentLocationMessageId.getPageNodeList() == null || queryPageResultListNodeContentLocationMessageId.getPageNodeList().isEmpty()) {
            return Result.obtain(list).setExtra(queryPageResultListNodeContentLocationMessageId);
        }
        ArrayList arrayList = new ArrayList();
        long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp();
        List<ContentNode> listAssembleNodeList = ContentNodeBuilder.assembleNodeList(queryPageResultListNodeContentLocationMessageId.getPageNodeList(), this.mMessageRepository, this.mSessionRepository, this.mFolderRepository);
        if (!TextUtils.isEmpty(str) && (monitor = IMMonitorCacheManager.getInstance().getMonitor(str)) != null) {
            monitor.setDbTime((MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp2) + monitor.getDbTime());
        }
        if (isEmpty(list)) {
            return Result.obtain(listAssembleNodeList).setExtra(queryPageResultListNodeContentLocationMessageId);
        }
        HashSet hashSet = new HashSet();
        if (listAssembleNodeList != null) {
            Iterator<ContentNode> it = listAssembleNodeList.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().getNodeCode());
            }
            arrayList.addAll(listAssembleNodeList);
        }
        for (ContentNode contentNode : list) {
            if (!hashSet.contains(contentNode.getNodeCode())) {
                arrayList.add(contentNode);
            }
        }
        return Result.obtain(arrayList).setExtra(queryPageResultListNodeContentLocationMessageId);
    }

    public abstract int applySyncMode();

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public final boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-156854242")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-156854242", new Object[]{this, node})).booleanValue();
        }
        return node.getSyncMode() == applySyncMode();
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public final void execute(Task<ListData> task, TaskObserver<ListResult> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "869432451")) {
            iSurgeon.surgeon$dispatch("869432451", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new ListResultTaskObserver(taskObserver, task, callContext, executeContext));
        }
    }

    public long getRemoteCursor(Tree tree, Code code, long j, FetchType fetchType, int i, ListResult listResult, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-898741404") ? ((Long) iSurgeon.surgeon$dispatch("-898741404", new Object[]{this, tree, code, Long.valueOf(j), fetchType, Integer.valueOf(i), listResult, Boolean.valueOf(z)})).longValue() : j;
    }

    public abstract int getRemoteNodeSaveMode(Tree tree, Code code, long j, FetchType fetchType, int i, ListResult listResult, boolean z);

    public abstract boolean isNeedRemoteData(Tree tree, Code code, long j, FetchType fetchType, int i, ListResult listResult, boolean z);
}
