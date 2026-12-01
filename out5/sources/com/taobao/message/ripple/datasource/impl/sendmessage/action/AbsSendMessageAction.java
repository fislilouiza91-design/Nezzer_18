package com.taobao.message.ripple.datasource.impl.sendmessage.action;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.graphics.drawable.a;
import androidx.appcompat.view.menu.c;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.monitor.MsgKitTimeUtil;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IResultListener;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.kit.util.TimeStamp;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.orm_common.model.MessageModel;
import com.taobao.message.ripple.IMessageSummaryTransform;
import com.taobao.message.ripple.RippleMessageSummaryManager;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.impl.sendmessage.ISendMessageHook;
import com.taobao.message.ripple.datasource.impl.sendmessage.RippleMessageSendHookManager;
import com.taobao.message.ripple.db.dao.MessageDaoWrapper;
import com.taobao.message.ripple.listener.LocalGetResultListener;
import com.taobao.message.ripple.network.batchsendmessage.ImMessageBatchSendImMessageRequest;
import com.taobao.message.ripple.network.batchsendmessage.SendImMessageData;
import com.taobao.message.ripple.network.sendmessage.SendIMMessageResponseData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class AbsSendMessageAction {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String ERROR_CODE_DB = "error_sendMsg_DB";
    private static final String ERROR_CODE_MTOP = "error_sendMsg_Mtop";
    private static final String ERROR_CODE_SENDMSG = "error_sendMsg";
    private static final String TAG = "AbsSendMessageAction";
    protected MessageDaoWrapper messageDao;
    private List<SendImMessageData> sendImDatas;
    private long sendCost = 0;
    private Map<String, Message> messageIndex = new HashMap();
    private Map<String, MessageModel> messageModelIndex = new HashMap();

    public AbsSendMessageAction(MessageDaoWrapper messageDaoWrapper) {
        this.messageDao = messageDaoWrapper;
    }

    private boolean checkMessagesType(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "299548464")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("299548464", new Object[]{this, list})).booleanValue();
        }
        int templateType = -1;
        for (Message message : list) {
            if (message.getBody() != null && (message.getBody() instanceof ChatMessageBody)) {
                if (templateType == -1) {
                    templateType = ((ChatMessageBody) message.getBody()).getTemplateType();
                } else if (((ChatMessageBody) message.getBody()).getTemplateType() != templateType) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSendMessageError(String str, String str2, CallContext callContext, List<MessageModel> list, @Nullable GetResultListener<List<Message>, Object> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "252159366")) {
            iSurgeon.surgeon$dispatch("252159366", new Object[]{this, str, str2, callContext, list, getResultListener});
            return;
        }
        MessageLog.e(TAG, "handleMessageError(" + str + ", " + str2);
        Iterator<MessageModel> it = list.iterator();
        while (it.hasNext()) {
            it.next().setStatus(13);
        }
        this.messageDao.replaceBatch(list, callContext);
        if (getResultListener != null) {
            getResultListener.onError(str, str2, callContext);
        }
        MsgMonitor.commitFail("im", RippleMonitorConstants.MONITOR_POINT_SEND_MESSAGE, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void indexMessageModels(List<MessageModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-774487661")) {
            iSurgeon.surgeon$dispatch("-774487661", new Object[]{this, list});
            return;
        }
        for (MessageModel messageModel : list) {
            this.messageModelIndex.put(messageModel.getClientCode(), messageModel);
            messageModel.setStatus(13);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void indexMessages(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "80945852")) {
            iSurgeon.surgeon$dispatch("80945852", new Object[]{this, list});
            return;
        }
        for (Message message : list) {
            this.messageIndex.put(MessageCodeConverter.getClientId(message.getMessageCode()), message);
            message.setStatus(13);
        }
    }

    public void action(@NonNull List<Message> list, @Nullable final GetResultListener<List<Message>, Object> getResultListener, @NonNull final CallContext callContext) {
        char c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1480162781")) {
            iSurgeon.surgeon$dispatch("-1480162781", new Object[]{this, list, getResultListener, callContext});
            return;
        }
        MessageLog.i(TAG, "sendMessage");
        this.sendCost = System.currentTimeMillis();
        final long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
        final HashMap map = new HashMap();
        List<Message> listPrepareMessage = prepareMessage(list, getResultListener, callContext);
        if (listPrepareMessage == null || listPrepareMessage.isEmpty()) {
            return;
        }
        if (!checkMessagesType(listPrepareMessage)) {
            if (Env.isDebug()) {
                throw new IllegalStateException("checkMessagesType error, msgs = " + listPrepareMessage);
            }
            return;
        }
        for (Message message : listPrepareMessage) {
            IMessageSummaryTransform<Message, CallContext> messageSummaryTransform = RippleMessageSummaryManager.getMessageSummaryTransform(Integer.valueOf(((ChatMessageBody) message.getBody()).getTemplateType()));
            if (messageSummaryTransform != null) {
                String summary = messageSummaryTransform.getSummary(message, callContext);
                if (!TextUtils.isEmpty(summary)) {
                    message.setSummary(summary);
                }
            }
        }
        if (getResultListener != null && (getResultListener instanceof LocalGetResultListener)) {
            ((LocalGetResultListener) getResultListener).onLocalDataReady(Message.listClone(listPrepareMessage), callContext);
        }
        final int templateType = ((ChatMessageBody) listPrepareMessage.get(0).getBody()).getTemplateType();
        ISendMessageHook<List<Message>, CallContext> sendMessageHook = RippleMessageSendHookManager.getInstance().getSendMessageHook(Integer.valueOf(templateType));
        if (sendMessageHook != null && ((listPrepareMessage = sendMessageHook.hookBeforeSaveToLocalDB(listPrepareMessage, callContext, map)) == null || listPrepareMessage.isEmpty())) {
            if (getResultListener != null) {
                getResultListener.onError(ERROR_CODE_DB, "hookBeforeSaveToLocalDB return false", callContext);
                return;
            }
            return;
        }
        final List<MessageModel> listSaveLocalData = saveLocalData(listPrepareMessage, getResultListener, callContext);
        if (getResultListener == null || !(getResultListener instanceof LocalGetResultListener)) {
            c = 0;
        } else if (listSaveLocalData != null) {
            ((LocalGetResultListener) getResultListener).onLocalResultSuccess(Message.listClone(listPrepareMessage), callContext);
            c = 0;
        } else {
            c = 0;
            ((LocalGetResultListener) getResultListener).onLocalResultFailed(ERROR_CODE_DB, "Message save to DB error", callContext);
        }
        if (listSaveLocalData == null || listSaveLocalData.isEmpty()) {
            return;
        }
        if (ConfigManager.getInstance().getConfigurableInfoProvider().isDowngrade()) {
            handleSendMessageError(ERROR_CODE_SENDMSG, "send message is downgrade", callContext, listSaveLocalData, getResultListener);
            return;
        }
        if (sendMessageHook != null && ((listPrepareMessage = sendMessageHook.hookBeforeSendRemote(listPrepareMessage, callContext, map)) == null || listPrepareMessage.isEmpty())) {
            handleSendMessageError(ERROR_CODE_DB, "hookBeforeSendRemote return false", callContext, listSaveLocalData, getResultListener);
            return;
        }
        String str = (String) a.b("batch_send_message_api_key");
        if (TextUtils.isEmpty(str)) {
            if (Env.isDebug()) {
                throw new IllegalArgumentException("send_message_api_key api not registered");
            }
            return;
        }
        List<SendImMessageData> list2 = this.sendImDatas;
        if (list2 == null) {
            this.sendImDatas = new ArrayList();
        } else {
            list2.clear();
        }
        for (Message message2 : listPrepareMessage) {
            ChatMessageBody chatMessageBody = (ChatMessageBody) message2.getBody();
            SendImMessageData sendImMessageData = new SendImMessageData();
            sendImMessageData.sessionId = SessionCodeConverter.getSessionId(message2.getSessionCode());
            sendImMessageData.content = chatMessageBody.getTemplateData();
            sendImMessageData.templateId = chatMessageBody.getTemplateType();
            sendImMessageData.ext = message2.getExt();
            sendImMessageData.bizUnique = MessageCodeConverter.getClientId(message2.getMessageCode());
            this.sendImDatas.add(sendImMessageData);
            ConfigManager.getInstance().getLogAdapter().log(2, TAG, "prepare_send_message" + message2.toString());
        }
        ImMessageBatchSendImMessageRequest imMessageBatchSendImMessageRequest = new ImMessageBatchSendImMessageRequest();
        imMessageBatchSendImMessageRequest.setAPI_NAME(str);
        imMessageBatchSendImMessageRequest.setTemplateId(templateType);
        List<SendImMessageData> list3 = this.sendImDatas;
        SerializerFeature[] serializerFeatureArr = new SerializerFeature[1];
        serializerFeatureArr[c] = SerializerFeature.DisableCircularReferenceDetect;
        imMessageBatchSendImMessageRequest.setImMessages(JSON.toJSONString(list3, serializerFeatureArr));
        final List<Message> list4 = listPrepareMessage;
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(imMessageBatchSendImMessageRequest.toRequestMap(), new IResultListener() { // from class: com.taobao.message.ripple.datasource.impl.sendmessage.action.AbsSendMessageAction.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onResult(int i, Map<String, Object> map2) {
                List<SendIMMessageResponseData.ResponseItem> list5;
                double dDoubleValue;
                int i2 = 0;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-926470982")) {
                    iSurgeon2.surgeon$dispatch("-926470982", new Object[]{this, Integer.valueOf(i), map2});
                    return;
                }
                if (200 != i) {
                    if (ConfigManager.getInstance().getMessageUTTrackProvider() != null) {
                        for (int i3 = 0; i3 < AbsSendMessageAction.this.sendImDatas.size(); i3++) {
                            ConfigManager.getInstance().getMessageUTTrackProvider().onMessageSendFail(((SendImMessageData) AbsSendMessageAction.this.sendImDatas.get(i3)).bizUnique, c.a(i, ""), a50.a.d(new StringBuilder(), currentTimeStamp, ""));
                        }
                    }
                    ConfigManager.getInstance().getLogAdapter().log(4, AbsSendMessageAction.TAG, "Send message failed errorMsg:" + i);
                    AbsSendMessageAction.this.handleSendMessageError(String.valueOf(i), "Mtop send message failed errorMsg:", callContext, listSaveLocalData, getResultListener);
                    return;
                }
                long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
                ConfigManager.getInstance().getLogAdapter().log(3, AbsSendMessageAction.TAG, "Send message success 耗时：" + (System.currentTimeMillis() - AbsSendMessageAction.this.sendCost));
                AbsSendMessageAction.this.indexMessages(list4);
                AbsSendMessageAction.this.indexMessageModels(listSaveLocalData);
                if (map2 != null && !map2.isEmpty()) {
                    String str2 = (String) map2.get("responseData");
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            SendIMMessageResponseData sendIMMessageResponseData = (SendIMMessageResponseData) JSON.parseObject(str2, SendIMMessageResponseData.class);
                            if (sendIMMessageResponseData == null || (list5 = sendIMMessageResponseData.result) == null || list5.isEmpty()) {
                                return;
                            }
                            for (SendIMMessageResponseData.ResponseItem responseItem : sendIMMessageResponseData.result) {
                                Message message3 = (Message) AbsSendMessageAction.this.messageIndex.get(responseItem.bizUnique);
                                MessageModel messageModel = (MessageModel) AbsSendMessageAction.this.messageModelIndex.get(responseItem.bizUnique);
                                if (message3 != null && responseItem.success && messageModel != null) {
                                    message3.setMessageCode(new Code(responseItem.messageId, MessageCodeConverter.getClientId(message3.getMessageCode())));
                                    messageModel.setMessageId(responseItem.messageId);
                                    message3.setReceiverAccountType(responseItem.toAccountType);
                                    messageModel.setReceiverAccountType(responseItem.toAccountType);
                                    message3.setReceiverId(responseItem.toUserId);
                                    messageModel.setReceiverId(responseItem.toUserId);
                                    Long l = responseItem.currentTime;
                                    if (l != null) {
                                        message3.setSendTime(l.longValue());
                                        messageModel.setSendTime(responseItem.currentTime.longValue());
                                    }
                                    message3.setStatus(i2);
                                    messageModel.setStatus(i2);
                                    if (ConfigManager.getInstance().getMessageUTTrackProvider() != null) {
                                        String str3 = Env.isSeller() ? "sellerToBuyer" : "buyerToSeller";
                                        ConfigManager.getInstance().getMessageUTTrackProvider().onMessageSendSuccess(messageModel.getMessageId(), messageModel.getReceiverId(), messageModel.getSenderId(), currentTimeStamp + "", str3);
                                    }
                                }
                                i2 = 0;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            boolean zReplaceBatch = AbsSendMessageAction.this.messageDao.replaceBatch(listSaveLocalData, callContext);
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            GetResultListener getResultListener2 = getResultListener;
                            if (getResultListener2 != null) {
                                if (zReplaceBatch) {
                                    getResultListener2.onSuccess(Message.listClone(list4), callContext);
                                } else {
                                    ConfigManager.getInstance().getLogAdapter().log(4, AbsSendMessageAction.TAG, "Message save to DB error");
                                    getResultListener.onError(AbsSendMessageAction.ERROR_CODE_DB, "Message save to DB error", callContext);
                                }
                            }
                            if (!zReplaceBatch) {
                                ConfigManager.getInstance().getLogAdapter().log(4, AbsSendMessageAction.TAG, "send_message_failed save to DB error");
                                MsgMonitor.commitFail("im", RippleMonitorConstants.MONITOR_POINT_SEND_MESSAGE, "Send message failed errorMsg:", "save to DB error: " + listSaveLocalData);
                                return;
                            }
                            MsgMonitor.commitSuccess("im", RippleMonitorConstants.MONITOR_POINT_SEND_MESSAGE);
                            long currentTimeStamp3 = TimeStamp.getCurrentTimeStamp() - currentTimeStamp;
                            String string = ValueUtil.getString(map, "uploadSize");
                            try {
                                dDoubleValue = ((Double) map.get("uploadTime")).doubleValue();
                            } catch (Exception unused) {
                                dDoubleValue = -1.0d;
                            }
                            HashMap map3 = new HashMap();
                            map3.put(RippleMonitorConstants.MONITOR_DIMENSION_SEND_MESSAGE_COST_MESSAGETYPE, String.valueOf(templateType));
                            if (!TextUtils.isEmpty(string) && -1.0d != dDoubleValue) {
                                map3.put(RippleMonitorConstants.MONITOR_DIMENSION_SEND_MESSAGE_COST_ATTACHMENT_SIZE, string);
                            }
                            HashMap map4 = new HashMap();
                            map4.put("timeCost", Double.valueOf(currentTimeStamp3));
                            if (!TextUtils.isEmpty(string) && -1.0d != dDoubleValue) {
                                map4.put(RippleMonitorConstants.MONITOR_MEASURE_SEND_MESSAGE_COST_ATTACHMENT_TIME_COST, Double.valueOf(dDoubleValue));
                            }
                            map4.put("im_monitor_dimen_message_send_mtop", Double.valueOf(currentTimeStamp2));
                            map4.put("im_monitor_dimen_message_send_db", Double.valueOf(jCurrentTimeMillis2));
                            MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_SEND_MESSAGE_COST, map3, map4);
                            return;
                        } catch (Exception e) {
                            ConfigManager.getInstance().getLogAdapter().log(4, AbsSendMessageAction.TAG, "message解析error " + e.toString());
                            AbsSendMessageAction.this.handleSendMessageError(AbsSendMessageAction.ERROR_CODE_SENDMSG, "message解析error ", callContext, listSaveLocalData, getResultListener);
                            return;
                        }
                    }
                }
                ConfigManager.getInstance().getLogAdapter().log(4, AbsSendMessageAction.TAG, "Send message failed errorMsg:Network error");
                AbsSendMessageAction.this.handleSendMessageError(AbsSendMessageAction.ERROR_CODE_MTOP, "dataJson isEmpty", callContext, listSaveLocalData, getResultListener);
            }
        });
    }

    public abstract List<Message> prepareMessage(List<Message> list, GetResultListener<List<Message>, Object> getResultListener, CallContext callContext);

    public abstract List<MessageModel> saveLocalData(List<Message> list, GetResultListener<List<Message>, Object> getResultListener, CallContext callContext);
}
