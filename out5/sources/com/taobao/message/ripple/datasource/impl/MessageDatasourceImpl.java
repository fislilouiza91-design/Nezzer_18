package com.taobao.message.ripple.datasource.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.Coordinator;
import com.taobao.message.kit.provider.ConfigurableInfoProvider;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.kit.util.TimeStamp;
import com.taobao.message.orm_common.model.MessageModel;
import com.taobao.message.orm_common.model.MessageModelDao;
import com.taobao.message.ripple.datasource.MessageDatasource;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.MessageQueryResult;
import com.taobao.message.ripple.datasource.impl.sendmessage.action.NormalSendMessageAction;
import com.taobao.message.ripple.datasource.impl.sendmessage.action.ResendSendMessageAction;
import com.taobao.message.ripple.db.SessionIdWriteAccess;
import com.taobao.message.ripple.db.dao.MessageDaoWrapper;
import com.taobao.message.ripple.segment.helper.MixInboxHelper;
import com.taobao.message.ripple.udm.DirectionEnum;
import com.taobao.message.ripple.udm.condition.AndCondition;
import com.taobao.message.ripple.udm.condition.Condition;
import com.taobao.message.ripple.udm.condition.OperatorCondition;
import com.taobao.message.ripple.udm.condition.OperatorEnum;
import com.taobao.message.ripple.udm.condition.OrCondition;
import com.taobao.message.ripple.utils.MessageUtils;
import com.taobao.message.sync.constant.SyncConstants;
import com.taobao.message.sync.sdk.SessionIdSyncDataFilter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageDatasourceImpl implements MessageDatasource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "MessageDatasourceImpl";
    private List<IGetMessageCheck> mGetMessageCheckList;
    private String mIdentifier;
    private MessageDaoWrapper messageDao;
    private MixInboxHelper mixInboxHelper;
    private ReadWriteLock mReadWriteLock = new ReentrantReadWriteLock();
    private List<EventListener> messageEventListenerList = new ArrayList();

    public MessageDatasourceImpl(String str) {
        this.mIdentifier = str;
        this.messageDao = new MessageDaoWrapper(str);
        this.mixInboxHelper = new MixInboxHelper(this.mIdentifier);
        ArrayList arrayList = new ArrayList();
        this.mGetMessageCheckList = arrayList;
        arrayList.add(new GetMessageSendingStatusCheck(this.messageDao));
    }

    private static Condition getNotRemovedCondition() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-941552088")) {
            return (Condition) iSurgeon.surgeon$dispatch("-941552088", new Object[0]);
        }
        OrCondition orCondition = new OrCondition();
        orCondition.addCondition(new OperatorCondition(MessageModelDao.Properties.Status, OperatorEnum.NOT_EQUAL, 1));
        ConfigurableInfoProvider configurableInfoProvider = ConfigManager.getInstance().getConfigurableInfoProvider();
        if (configurableInfoProvider != null && configurableInfoProvider.isBurnableEnabled()) {
            orCondition.addCondition(new OperatorCondition(MessageModelDao.Properties.Burnable, OperatorEnum.EQUAL, 1));
        }
        if (configurableInfoProvider != null && configurableInfoProvider.isCMDMessageEnabled()) {
            orCondition.addCondition(new OperatorCondition(MessageModelDao.Properties.TemplateType, OperatorEnum.BETWEEN, new Integer[]{Integer.valueOf(SyncConstants.SMART_HEARTBEAT_INIT_TIME), 99999}));
        }
        return orCondition;
    }

    private List<Message> getUnReadMessageWithCodeList(Code code, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1021709000")) {
            return (List) iSurgeon.surgeon$dispatch("1021709000", new Object[]{this, code, callContext});
        }
        lockRead();
        try {
            String sessionId = SessionCodeConverter.getSessionId(code);
            MessageModel messageModel = new MessageModel();
            messageModel.setSessionId(sessionId);
            List<MessageModel> listQueryUnReadMessageList = this.messageDao.queryUnReadMessageList(messageModel, getNotRemovedCondition(), callContext);
            Iterator<IGetMessageCheck> it = this.mGetMessageCheckList.iterator();
            while (it.hasNext()) {
                listQueryUnReadMessageList = it.next().check(listQueryUnReadMessageList, callContext);
            }
            return MessageUtils.listParseMessageModelToMessageDo(listQueryUnReadMessageList);
        } finally {
            unlockRead();
        }
    }

    private void lockRead() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1041232864")) {
            iSurgeon.surgeon$dispatch("-1041232864", new Object[]{this});
        } else {
            this.mReadWriteLock.readLock().lock();
        }
    }

    private void lockWrite() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1103907157")) {
            iSurgeon.surgeon$dispatch("1103907157", new Object[]{this});
        } else {
            this.mReadWriteLock.writeLock().lock();
        }
    }

    private void unlockRead() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1585555225")) {
            iSurgeon.surgeon$dispatch("-1585555225", new Object[]{this});
        } else {
            this.mReadWriteLock.readLock().unlock();
        }
    }

    private void unlockWrite() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1409783150")) {
            iSurgeon.surgeon$dispatch("1409783150", new Object[]{this});
        } else {
            this.mReadWriteLock.writeLock().unlock();
        }
    }

    public void addEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1294857866")) {
            iSurgeon.surgeon$dispatch("1294857866", new Object[]{this, eventListener});
        } else {
            synchronized (this) {
                this.messageEventListenerList.add(eventListener);
            }
        }
    }

    @Override // com.taobao.message.ripple.datasource.MessageDatasource
    public void addMessages(final List<Message> list, final boolean z, final int i, final GetResultListener<List<Message>, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "632337731")) {
            iSurgeon.surgeon$dispatch("632337731", new Object[]{this, list, Boolean.valueOf(z), Integer.valueOf(i), getResultListener, callContext});
        } else {
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.ripple.datasource.impl.MessageDatasourceImpl.4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1262636924")) {
                        iSurgeon2.surgeon$dispatch("-1262636924", new Object[]{this});
                        return;
                    }
                    if (MessageDatasourceImpl.this.addMessages(list, z, i, callContext)) {
                        GetResultListener getResultListener2 = getResultListener;
                        if (getResultListener2 != null) {
                            getResultListener2.onSuccess(list, callContext);
                            return;
                        }
                        return;
                    }
                    GetResultListener getResultListener3 = getResultListener;
                    if (getResultListener3 != null) {
                        getResultListener3.onError("-1", "批量新增消息失败", callContext);
                    }
                }
            });
        }
    }

    @Override // com.taobao.message.ripple.datasource.MessageDatasource
    public boolean deleteMessagesByCodeList(List<Code> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "208446839")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("208446839", new Object[]{this, list, callContext})).booleanValue();
        }
        if (list == null || list.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Code code : list) {
            ChangedRecoder changedRecoder = new ChangedRecoder();
            changedRecoder.setEntryCode(code);
            changedRecoder.setChangedTime(TimeStamp.getCurrentTimeStamp());
            HashMap map = new HashMap();
            map.put("status", 1);
            changedRecoder.setChangedMap(map);
            arrayList.add(changedRecoder);
        }
        return updateMessages(arrayList, callContext);
    }

    @Override // com.taobao.message.ripple.datasource.MessageDatasource
    public void getMessages(final Code code, final Message message, final DirectionEnum directionEnum, final int i, final GetResultListener<MessageQueryResult, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1751958156")) {
            iSurgeon.surgeon$dispatch("1751958156", new Object[]{this, code, message, directionEnum, Integer.valueOf(i), getResultListener, callContext});
        } else {
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.ripple.datasource.impl.MessageDatasourceImpl.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-382427903")) {
                        iSurgeon2.surgeon$dispatch("-382427903", new Object[]{this});
                        return;
                    }
                    MessageQueryResult messages = MessageDatasourceImpl.this.getMessages(code, message, directionEnum, i, callContext);
                    List<Message> messages2 = messages.getMessages();
                    if (getResultListener != null) {
                        if (messages2 == null || messages2.size() <= 0) {
                            getResultListener.onError("-1", "数据为空", callContext);
                        } else {
                            getResultListener.onSuccess(messages, callContext);
                        }
                    }
                }
            });
        }
    }

    @Override // com.taobao.message.ripple.datasource.MessageDatasource
    public void getMessagesWithCodeList(final List<Code> list, final GetResultListener<List<Message>, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1527160584")) {
            iSurgeon.surgeon$dispatch("-1527160584", new Object[]{this, list, getResultListener, callContext});
        } else {
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.ripple.datasource.impl.MessageDatasourceImpl.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-675830910")) {
                        iSurgeon2.surgeon$dispatch("-675830910", new Object[]{this});
                        return;
                    }
                    List<Message> messagesWithCodeList = MessageDatasourceImpl.this.getMessagesWithCodeList(list, callContext);
                    if (getResultListener != null) {
                        if (messagesWithCodeList == null || messagesWithCodeList.size() <= 0) {
                            getResultListener.onError("-1", "数据为空", callContext);
                        } else {
                            getResultListener.onSuccess(messagesWithCodeList, callContext);
                        }
                    }
                }
            });
        }
    }

    @Override // com.taobao.message.ripple.datasource.MessageDatasource
    public void getUnReadMessageByCode(Code code, GetResultListener<List<Message>, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-764590017")) {
            iSurgeon.surgeon$dispatch("-764590017", new Object[]{this, code, getResultListener, callContext});
            return;
        }
        if (code.isNull()) {
            if (getResultListener != null) {
                getResultListener.onError("-1", "sessionCode 为空", callContext);
                return;
            }
            return;
        }
        List<Message> unReadMessageWithCodeList = getUnReadMessageWithCodeList(code, callContext);
        if (getResultListener != null) {
            if (unReadMessageWithCodeList == null || unReadMessageWithCodeList.size() <= 0) {
                getResultListener.onError("-1", "数据为空", callContext);
            } else {
                getResultListener.onSuccess(unReadMessageWithCodeList, callContext);
            }
        }
    }

    public void postEvent(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1567886013")) {
            iSurgeon.surgeon$dispatch("-1567886013", new Object[]{this, event});
            return;
        }
        synchronized (this) {
            try {
                Iterator<EventListener> it = this.messageEventListenerList.iterator();
                while (it.hasNext()) {
                    it.next().onEvent(event);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1235114847")) {
            iSurgeon.surgeon$dispatch("1235114847", new Object[]{this, eventListener});
        } else {
            synchronized (this) {
                this.messageEventListenerList.remove(eventListener);
            }
        }
    }

    @Override // com.taobao.message.ripple.datasource.MessageDatasource
    public boolean replaceMessages(List<Message> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1252633578")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1252633578", new Object[]{this, list, callContext})).booleanValue();
        }
        SessionIdWriteAccess.Permit permitMessages = SessionIdWriteAccess.messages(this.mIdentifier, list);
        if (!permitMessages.allowed) {
            return false;
        }
        lockWrite();
        try {
            return new ReplaceMessagesAction(this.messageDao, this.mixInboxHelper).action(list, 3, callContext);
        } finally {
            unlockWrite();
            permitMessages.close();
        }
    }

    @Override // com.taobao.message.ripple.datasource.MessageDatasource
    public void sendRippleMessage(@NonNull List<Message> list, int i, @Nullable GetResultListener<List<Message>, Object> getResultListener, @NonNull CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1179721895")) {
            iSurgeon.surgeon$dispatch("1179721895", new Object[]{this, list, Integer.valueOf(i), getResultListener, callContext});
        } else {
            (i == 1 ? new ResendSendMessageAction(this.messageDao, this) : new NormalSendMessageAction(this.messageDao)).action(list, getResultListener, callContext);
        }
    }

    @Override // com.taobao.message.ripple.datasource.MessageDatasource
    public boolean updateMessageItems(List<Message> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "567061248")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("567061248", new Object[]{this, list, callContext})).booleanValue();
        }
        if (list == null || list.isEmpty()) {
            return false;
        }
        SessionIdWriteAccess.Permit permitMessages = SessionIdWriteAccess.messages(this.mIdentifier, list);
        if (!permitMessages.allowed) {
            return false;
        }
        lockWrite();
        try {
            return new UpdateMessageAction(this.messageDao, this.mixInboxHelper).action(list, 1, callContext);
        } finally {
            unlockWrite();
            permitMessages.close();
        }
    }

    @Override // com.taobao.message.ripple.datasource.MessageDatasource
    public void updateMessages(final List<ChangedRecoder> list, final GetResultListener getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-620596254")) {
            iSurgeon.surgeon$dispatch("-620596254", new Object[]{this, list, getResultListener, callContext});
        } else {
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.ripple.datasource.impl.MessageDatasourceImpl.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-969233917")) {
                        iSurgeon2.surgeon$dispatch("-969233917", new Object[]{this});
                        return;
                    }
                    if (MessageDatasourceImpl.this.updateMessages(list, callContext)) {
                        GetResultListener getResultListener2 = getResultListener;
                        if (getResultListener2 != null) {
                            getResultListener2.onSuccess(Boolean.TRUE, callContext);
                            return;
                        }
                        return;
                    }
                    GetResultListener getResultListener3 = getResultListener;
                    if (getResultListener3 != null) {
                        getResultListener3.onError("-1", "更新失败", callContext);
                    }
                }
            });
        }
    }

    @Override // com.taobao.message.ripple.datasource.MessageDatasource
    public boolean updateMessagesLocalData(List<ChangedRecoder> list, CallContext callContext) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2036566026")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2036566026", new Object[]{this, list, callContext})).booleanValue();
        }
        SessionIdWriteAccess.Permit permitMessageChanges = SessionIdWriteAccess.messageChanges(this.mIdentifier, list);
        if (!permitMessageChanges.allowed) {
            return false;
        }
        lockWrite();
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<ChangedRecoder> it = list.iterator();
            while (it.hasNext()) {
                ChangedRecoder next = it.next();
                String clientId = null;
                String messageId = next == null ? null : MessageCodeConverter.getMessageId(next.getEntryCode());
                if (next != null) {
                    clientId = MessageCodeConverter.getClientId(next.getEntryCode());
                }
                if (next != null && (!TextUtils.isEmpty(messageId) || !TextUtils.isEmpty(clientId))) {
                    HashMap map = new HashMap();
                    if (next.getDbId() != null && (!SessionIdSwitch.isEnabled() || !SessionIdSyncDataFilter.isManaged())) {
                        map.put("id", next.getDbId());
                    }
                    if (messageId != null) {
                        map.put("messageId", messageId);
                    }
                    if (clientId != null) {
                        map.put("clientCode", clientId);
                    }
                    Map<String, Object> changedMap = next.getChangedMap();
                    if (changedMap != null && (obj = changedMap.get("localData")) != null) {
                        map.put("localData", obj);
                        MessageModel messageModel = new MessageModel();
                        if (next.getDbId() != null && (!SessionIdSwitch.isEnabled() || !SessionIdSyncDataFilter.isManaged())) {
                            messageModel.setId(next.getDbId());
                        }
                        if (!TextUtils.isEmpty(messageId)) {
                            messageModel.setMessageId(messageId);
                        }
                        if (!TextUtils.isEmpty(clientId)) {
                            messageModel.setClientCode(clientId);
                        }
                        messageModel.setStoreSenseableMap(map);
                        arrayList.add(messageModel);
                    }
                }
            }
            return this.messageDao.update(arrayList, callContext);
        } finally {
            unlockWrite();
            permitMessageChanges.close();
        }
    }

    @Override // com.taobao.message.ripple.datasource.MessageDatasource
    public List<Message> addMessages(List<Message> list, int i, CallContext callContext) {
        int size = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1161780081")) {
            return (List) iSurgeon.surgeon$dispatch("1161780081", new Object[]{this, list, Integer.valueOf(i), callContext});
        }
        SessionIdWriteAccess.Permit permitMessages = SessionIdWriteAccess.messages(this.mIdentifier, list);
        if (!permitMessages.allowed) {
            return null;
        }
        lockWrite();
        try {
            ReplaceMessagesAction replaceMessagesAction = new ReplaceMessagesAction(this.messageDao, this.mixInboxHelper);
            boolean zAction = replaceMessagesAction.action(list, i, callContext);
            String str = this.mIdentifier;
            if (list != null) {
                size = list.size();
            }
            SessionIdWriteAccess.result(str, "message", size, zAction);
            if (!zAction && SessionIdSwitch.isEnabled() && SessionIdSyncDataFilter.isManaged()) {
                return null;
            }
            if (zAction && list != null && !list.isEmpty()) {
                SessionIdWriteAccess.saved(this.mIdentifier, "message");
            }
            return replaceMessagesAction.getResultMessages();
        } finally {
            unlockWrite();
            permitMessages.close();
        }
    }

    @Override // com.taobao.message.ripple.datasource.MessageDatasource
    public MessageQueryResult getMessages(Code code, Message message, DirectionEnum directionEnum, int i, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1088424014")) {
            return (MessageQueryResult) iSurgeon.surgeon$dispatch("1088424014", new Object[]{this, code, message, directionEnum, Integer.valueOf(i), callContext});
        }
        lockRead();
        try {
            String sessionId = SessionCodeConverter.getSessionId(code);
            MessageModel messageModel = new MessageModel();
            messageModel.setSessionId(sessionId);
            messageModel.setQueryTime(message.getSendTime());
            List<MessageModel> listQuery = this.messageDao.query(messageModel, i, message.getSendTime() == -1 ? false : directionEnum.equals(DirectionEnum.NEW), null, getNotRemovedCondition(), callContext);
            Iterator<IGetMessageCheck> it = this.mGetMessageCheckList.iterator();
            while (it.hasNext()) {
                listQuery = it.next().check(listQuery, callContext);
            }
            return this.mixInboxHelper.selectMessageInSegment(sessionId, message.getSendTime(), MessageUtils.listParseMessageModelToMessageDo(listQuery), callContext);
        } finally {
            unlockRead();
        }
    }

    @Override // com.taobao.message.ripple.datasource.MessageDatasource
    public List<Message> getMessagesWithCodeList(List<Code> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1625132542")) {
            return (List) iSurgeon.surgeon$dispatch("-1625132542", new Object[]{this, list, callContext});
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        lockRead();
        try {
            AndCondition andCondition = new AndCondition();
            andCondition.addCondition(getNotRemovedCondition(), MessageCodeConditionBuilder.buildByCodeList(list));
            List<MessageModel> listQueryByCondition = this.messageDao.queryByCondition(andCondition, -1, callContext);
            Iterator<IGetMessageCheck> it = this.mGetMessageCheckList.iterator();
            while (it.hasNext()) {
                listQueryByCondition = it.next().check(listQueryByCondition, callContext);
            }
            return MessageUtils.listParseMessageModelToMessageDo(listQueryByCondition);
        } finally {
            unlockRead();
        }
    }

    @Override // com.taobao.message.ripple.datasource.MessageDatasource
    public boolean updateMessages(List<ChangedRecoder> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1336104557")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1336104557", new Object[]{this, list, callContext})).booleanValue();
        }
        SessionIdWriteAccess.Permit permitMessageChanges = SessionIdWriteAccess.messageChanges(this.mIdentifier, list);
        if (!permitMessageChanges.allowed) {
            return false;
        }
        lockWrite();
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<ChangedRecoder> it = list.iterator();
            while (it.hasNext()) {
                ChangedRecoder next = it.next();
                String clientId = null;
                String messageId = next == null ? null : MessageCodeConverter.getMessageId(next.getEntryCode());
                if (next != null) {
                    clientId = MessageCodeConverter.getClientId(next.getEntryCode());
                }
                if (next != null && (!TextUtils.isEmpty(messageId) || !TextUtils.isEmpty(clientId))) {
                    HashMap map = new HashMap();
                    if (next.getDbId() != null && (!SessionIdSwitch.isEnabled() || !SessionIdSyncDataFilter.isManaged())) {
                        map.put("id", next.getDbId());
                    }
                    map.put("messageId", messageId);
                    map.put("clientCode", clientId);
                    map.put("serverTime", Long.valueOf(next.getChangedTime()));
                    map.put("modifyTime", Long.valueOf(TimeStamp.getCurrentTimeStamp()));
                    map.putAll(next.getChangedMap());
                    if (SessionIdSwitch.isEnabled() && SessionIdSyncDataFilter.isManaged()) {
                        map.remove("id");
                    }
                    MessageModel messageModel = new MessageModel();
                    if (next.getDbId() != null && (!SessionIdSwitch.isEnabled() || !SessionIdSyncDataFilter.isManaged())) {
                        messageModel.setId(next.getDbId());
                    }
                    if (!TextUtils.isEmpty(messageId)) {
                        messageModel.setMessageId(messageId);
                    }
                    if (!TextUtils.isEmpty(clientId)) {
                        messageModel.setClientCode(clientId);
                    }
                    messageModel.setStoreSenseableMap(map);
                    arrayList.add(messageModel);
                }
            }
            return this.messageDao.update(arrayList, callContext);
        } finally {
            unlockWrite();
            permitMessageChanges.close();
        }
    }

    @Override // com.taobao.message.ripple.datasource.MessageDatasource
    public boolean addMessages(List<Message> list, boolean z, int i, CallContext callContext) {
        boolean zAction;
        int size = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1184648052")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1184648052", new Object[]{this, list, Boolean.valueOf(z), Integer.valueOf(i), callContext})).booleanValue();
        }
        SessionIdWriteAccess.Permit permitMessages = SessionIdWriteAccess.messages(this.mIdentifier, list);
        if (!permitMessages.allowed) {
            return false;
        }
        lockWrite();
        try {
            if (!z) {
                zAction = this.messageDao.addBatch(MessageUtils.listParseMessageDoToMessageModel(list), callContext);
                if (zAction) {
                    zAction = this.mixInboxHelper.saveMessageSegment(list, i, callContext);
                }
                if (zAction && list != null && !list.isEmpty()) {
                    SessionIdWriteAccess.saved(this.mIdentifier, "message");
                }
                String str = this.mIdentifier;
                if (list != null) {
                    size = list.size();
                }
                SessionIdWriteAccess.result(str, "message", size, zAction);
            } else {
                zAction = new ReplaceMessagesAction(this.messageDao, this.mixInboxHelper).action(list, i, callContext);
                if (zAction && list != null && !list.isEmpty()) {
                    SessionIdWriteAccess.saved(this.mIdentifier, "message");
                }
                String str2 = this.mIdentifier;
                if (list != null) {
                    size = list.size();
                }
                SessionIdWriteAccess.result(str2, "message", size, zAction);
            }
            unlockWrite();
            permitMessages.close();
            return zAction;
        } catch (Throwable th) {
            unlockWrite();
            permitMessages.close();
            throw th;
        }
    }
}
