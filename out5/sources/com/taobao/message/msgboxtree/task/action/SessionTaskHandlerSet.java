package com.taobao.message.msgboxtree.task.action;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.monitor.IMMonitorCacheManager;
import com.taobao.message.kit.monitor.IMMonitorInfo;
import com.taobao.message.kit.monitor.MsgKitTimeUtil;
import com.taobao.message.kit.monitor.trace.interf.IMStage;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.ErrorCode;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.SafeTaskObserver;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.engine.helper.NodeHelper;
import com.taobao.message.msgboxtree.repository.MessageRepository;
import com.taobao.message.msgboxtree.repository.SessionRepository;
import com.taobao.message.msgboxtree.task.action.data.AddMessageData;
import com.taobao.message.msgboxtree.task.action.data.ListData;
import com.taobao.message.msgboxtree.task.action.data.ListResult;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.impl.ContentNodeBuilder;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.ripple.constant.SessionViewMappingKey;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.MessageQueryResult;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.ripple.listener.LocalGetResultListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionTaskHandlerSet {
    private static final String TAG = "SessionTaskHandlerSet";

    public static class AddTaskHandler extends BaseTaskHandler implements TaskHandler<AddMessageData, List<ContentNode>>, NodeCheckable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private MessageRepository mMessageRepository;

        public AddTaskHandler(MessageRepository messageRepository) {
            super();
            this.mMessageRepository = messageRepository;
        }

        @Override // com.taobao.message.msgboxtree.task.action.SessionTaskHandlerSet.BaseTaskHandler, com.taobao.message.msgboxtree.engine.check.NodeCheckable
        public /* bridge */ /* synthetic */ boolean check(Node node) {
            return super.check(node);
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(Task<AddMessageData> task, TaskObserver<List<ContentNode>> taskObserver, ExecuteContext executeContext, final CallContext callContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "953383281")) {
                iSurgeon.surgeon$dispatch("953383281", new Object[]{this, task, taskObserver, executeContext, callContext});
                return;
            }
            final SafeTaskObserver safeTaskObserver = new SafeTaskObserver(taskObserver);
            final List<Message> messages = task.getData().getMessages();
            this.mMessageRepository.sendMessage(messages, task.getData().getType(), new LocalGetResultListener<List<Message>, Object>() { // from class: com.taobao.message.msgboxtree.task.action.SessionTaskHandlerSet.AddTaskHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "345809610")) {
                        iSurgeon2.surgeon$dispatch("345809610", new Object[]{this, str, str2, obj});
                        return;
                    }
                    Iterator it = messages.iterator();
                    while (it.hasNext()) {
                        ((Message) it.next()).setStatus(13);
                    }
                    safeTaskObserver.onData(ContentNodeBuilder.assembleMessageList(messages), new DataInfo(0));
                    safeTaskObserver.onError(str, str2, callContext);
                }

                @Override // com.taobao.message.ripple.listener.LocalGetResultListener
                public void onLocalResultFailed(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1475468755")) {
                        iSurgeon2.surgeon$dispatch("-1475468755", new Object[]{this, str, str2, obj});
                        return;
                    }
                    Iterator it = messages.iterator();
                    while (it.hasNext()) {
                        ((Message) it.next()).setStatus(13);
                    }
                    safeTaskObserver.onData(ContentNodeBuilder.assembleMessageList(messages), new DataInfo(0));
                    safeTaskObserver.onError(str, str2, callContext);
                }

                @Override // com.taobao.message.ripple.listener.LocalGetResultListener
                public void onLocalResultSuccess(List<Message> list, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2003160218")) {
                        iSurgeon2.surgeon$dispatch("2003160218", new Object[]{this, list, obj});
                    }
                }

                @Override // com.taobao.message.ripple.listener.LocalGetResultListener
                public void onLocalDataReady(List<Message> list, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1927248007")) {
                        iSurgeon2.surgeon$dispatch("1927248007", new Object[]{this, list, obj});
                        return;
                    }
                    Iterator<Message> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().setStatus(11);
                    }
                    safeTaskObserver.onData(ContentNodeBuilder.assembleMessageList(list), new DataInfo(0));
                }

                public void onSuccess(List<Message> list, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1050958348")) {
                        iSurgeon2.surgeon$dispatch("1050958348", new Object[]{this, list, obj});
                    } else {
                        safeTaskObserver.onData(ContentNodeBuilder.assembleMessageList(list), new DataInfo(1));
                        safeTaskObserver.onCompleted();
                    }
                }
            });
        }
    }

    public static class BaseTaskHandler implements NodeCheckable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        private BaseTaskHandler() {
        }

        @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
        public boolean check(Node node) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1873750072") ? ((Boolean) iSurgeon.surgeon$dispatch("1873750072", new Object[]{this, node})).booleanValue() : node.isSessionNode();
        }
    }

    public static class FetchTaskHandler extends BaseTaskHandler implements TaskHandler<Object, ContentNode> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private SessionRepository mSessionRepository;

        public FetchTaskHandler(SessionRepository sessionRepository) {
            super();
            this.mSessionRepository = sessionRepository;
        }

        @Override // com.taobao.message.msgboxtree.task.action.SessionTaskHandlerSet.BaseTaskHandler, com.taobao.message.msgboxtree.engine.check.NodeCheckable
        public /* bridge */ /* synthetic */ boolean check(Node node) {
            return super.check(node);
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(Task<Object> task, TaskObserver<ContentNode> taskObserver, ExecuteContext executeContext, CallContext callContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "500829176")) {
                iSurgeon.surgeon$dispatch("500829176", new Object[]{this, task, taskObserver, executeContext, callContext});
                return;
            }
            Node node = task.getTree().getNode(task.getTarget());
            if (node == null) {
                if (taskObserver != null) {
                    taskObserver.onError(ErrorCode.NOT_FIND_NODE, "node not find. task: visit, nodeId: " + task.getTarget(), null);
                    return;
                }
                return;
            }
            if (!node.isSessionNode()) {
                if (taskObserver != null) {
                    taskObserver.onCompleted();
                    return;
                }
                return;
            }
            Session session = this.mSessionRepository.get(node.getDataCode());
            if (session == null) {
                if (taskObserver != null) {
                    taskObserver.onError(ErrorCode.NOT_FIND_NODE_DATA, "node not find. task: visit, nodeId: " + task.getTarget(), null);
                    return;
                }
                return;
            }
            ContentNode contentNodeAssembleContent = ContentNodeBuilder.assembleContent(node, session);
            if (taskObserver != null) {
                taskObserver.onData(contentNodeAssembleContent, new DataInfo());
                taskObserver.onCompleted();
            }
        }
    }

    private SessionTaskHandlerSet() {
    }

    public static class LoadSessionMsgListTaskHandler extends BaseTaskHandler implements TaskHandler<ListData, ListResult>, NodeCheckable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private MessageRepository mMessageRepository;
        private NodeHelper mNodeHelper;
        private SessionRepository mSessionRepository;

        public LoadSessionMsgListTaskHandler(MessageRepository messageRepository, SessionRepository sessionRepository) {
            super();
            this.mNodeHelper = new NodeHelper();
            this.mMessageRepository = messageRepository;
            this.mSessionRepository = sessionRepository;
        }

        private Message createMessageFromSession(Session session) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1017019292")) {
                return (Message) iSurgeon.surgeon$dispatch("1017019292", new Object[]{this, session});
            }
            Map<String, String> sessionData = session.getSessionData();
            String string = ValueUtil.getString(sessionData, SessionViewMappingKey.VIEW_ATTR_LAST_MESSAGE_ID_KEY);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            String string2 = ValueUtil.getString(sessionData, "content");
            if (TextUtils.isEmpty(string2)) {
                return null;
            }
            String string3 = ValueUtil.getString(sessionData, "senderId");
            if (TextUtils.isEmpty(string3)) {
                return null;
            }
            String string4 = ValueUtil.getString(sessionData, "senderAccountType");
            if (TextUtils.isEmpty(string4)) {
                return null;
            }
            String str = sessionData.get(SessionViewMappingKey.VIEW_ATTR_LAST_MESSAGE_KEY);
            Message message = new Message();
            message.setMessageCode(new Code(string));
            message.setSessionCode(session.getSessionCode());
            message.setSummary(string2);
            message.setSendTime(ValueUtil.getLong(str));
            message.setStatus(20);
            message.setGenerateFromLocal(true);
            message.setCreateFromSession(true);
            ChatMessageBody chatMessageBody = new ChatMessageBody();
            chatMessageBody.setReadStatus(ValueUtil.getBoolean(sessionData, "isRead") ? 1 : 0);
            HashMap map = new HashMap();
            map.put("cardType", 1);
            chatMessageBody.setLayoutType(1);
            chatMessageBody.setLayoutData(map);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("txt", "${txt}");
            chatMessageBody.setTemplateInfo(jSONObject.toJSONString());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("txt", string2);
            chatMessageBody.setTemplateData(jSONObject2.toString());
            message.setBody(chatMessageBody);
            HashMap map2 = new HashMap();
            map2.put("avatarUrl", sessionData.get("headUrl"));
            message.setExt(map2);
            message.setSenderId(string3);
            message.setSenderAccountType(ValueUtil.getInteger(string4));
            return message;
        }

        @Override // com.taobao.message.msgboxtree.task.action.SessionTaskHandlerSet.BaseTaskHandler, com.taobao.message.msgboxtree.engine.check.NodeCheckable
        public /* bridge */ /* synthetic */ boolean check(Node node) {
            return super.check(node);
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskHandler
        public void execute(Task<ListData> task, TaskObserver<ListResult> taskObserver, ExecuteContext executeContext, CallContext callContext) {
            char c;
            Node node;
            Session session;
            Message messageCreateMessageFromSession;
            ContentNode<Message> contentNodeAssembleMessage;
            IMMonitorInfo monitor;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-691746069")) {
                iSurgeon.surgeon$dispatch("-691746069", new Object[]{this, task, taskObserver, executeContext, callContext});
                return;
            }
            IMStage iMStageCustomStage = executeContext.getSpan().customStage("local_load_db");
            iMStageCustomStage.start();
            ArrayList arrayList = new ArrayList();
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            ListData data = task.getData();
            Code target = task.getTarget();
            Code dataCode = task.getTree().getNode(target).getDataCode();
            MessageQueryResult messageList = this.mMessageRepository.getMessageList(dataCode, data.getCursor(), data.getFetchType(), data.getPageSize());
            ArrayList arrayList2 = new ArrayList();
            if (messageList == null || messageList.getMessages() == null || messageList.getMessages().size() <= 0) {
                c = 3;
                if (this.mSessionRepository != null && (node = task.getTree().getNode(target)) != null && !node.isVirtual() && node.getSyncMode() != 2 && data.isFirstLoad() && (session = this.mSessionRepository.get(dataCode)) != null && (messageCreateMessageFromSession = createMessageFromSession(session)) != null && (contentNodeAssembleMessage = ContentNodeBuilder.assembleMessage(messageCreateMessageFromSession)) != null) {
                    arrayList2.add(contentNodeAssembleMessage);
                }
            } else {
                arrayList2.addAll(ContentNodeBuilder.assembleMessageList(messageList.getMessages()));
                c = 3;
            }
            Object[] objArr = new Object[5];
            objArr[0] = Thread.currentThread().getName();
            objArr[1] = " nodeId: ";
            objArr[2] = target;
            objArr[c] = " data:";
            objArr[4] = arrayList2;
            MessageLog.d(SessionTaskHandlerSet.TAG, objArr);
            long cursor = data.getCursor();
            data.getFetchType();
            int pageSize = data.getPageSize();
            this.mNodeHelper.sort(task.getTree().getParentNode(target), arrayList2);
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(arrayList2);
            }
            ListResult listResult = new ListResult();
            listResult.setType(0);
            listResult.setData(arrayList);
            HashMap map = new HashMap(1);
            if (messageList == null || messageList.getSegmentStartTime() == -1) {
                if (messageList == null || data.isFirstPage() || cursor <= 0) {
                    map.put(1, -1L);
                } else {
                    map.put(1, Long.valueOf(cursor));
                }
            } else if (messageList.getMessages().size() < pageSize) {
                map.put(1, Long.valueOf(cursor));
            } else {
                Iterator<Message> it = messageList.getMessages().iterator();
                while (it.hasNext()) {
                    if (it.next().getSendTime() < messageList.getSegmentStartTime()) {
                        map.put(1, Long.valueOf(messageList.getSegmentStartTime()));
                        break;
                    }
                }
            }
            listResult.setCursorMap(map);
            iMStageCustomStage.finish();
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

        public LoadSessionMsgListTaskHandler(MessageRepository messageRepository) {
            super();
            this.mNodeHelper = new NodeHelper();
            this.mMessageRepository = messageRepository;
        }
    }
}
