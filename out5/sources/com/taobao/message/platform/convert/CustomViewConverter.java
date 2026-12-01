package com.taobao.message.platform.convert;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.WrapperCodeConverter;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.MessageWrapper;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.common.inter.service.model.pdo.CustomViewDO;
import com.taobao.message.common.inter.service.type.MessageType;
import com.taobao.message.msgboxtree.model.Folder;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.ripple.constant.SessionViewMappingKey;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CustomViewConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TAG = "CustomViewConverter";

    public static MessageWrapper convert(ContentNode contentNode, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1354941173")) {
            return (MessageWrapper) iSurgeon.surgeon$dispatch("-1354941173", new Object[]{contentNode, callContext});
        }
        Folder folder = (Folder) contentNode.getEntityData();
        MessageWrapper messageWrapper = new MessageWrapper();
        messageWrapper.setWrapperCode(WrapperCodeConverter.fromFolder(folder.getFolderId()));
        messageWrapper.setMessageType(MessageType.CustomView);
        messageWrapper.setEntityCode(new Code(folder.getFolderId()));
        CustomViewDO customViewDO = new CustomViewDO();
        customViewDO.customId = folder.getFolderId();
        ((ConversationDO) customViewDO).code = contentNode.getNodeCode();
        ((ConversationDO) customViewDO).localData = folder.getLocalData();
        try {
            Map<String, String> viewData = folder.getViewData();
            customViewDO.viewData = viewData;
            ((ConversationDO) customViewDO).title = viewData.get(SessionViewMappingKey.VIEW_ATTR_TITLE);
            ((ConversationDO) customViewDO).latestMessageId = viewData.get(SessionViewMappingKey.VIEW_ATTR_LAST_MESSAGE_ID_KEY);
            ((ConversationDO) customViewDO).latestMessageContent = viewData.get("content");
            ((ConversationDO) customViewDO).latestMessageTitle = viewData.get("lastMessageTitle");
            ((ConversationDO) customViewDO).latestMessageFullContent = viewData.get("lastMessageContent");
            ((ConversationDO) customViewDO).latestMessageIcon = viewData.get("lastMessageIcon");
            ((ConversationDO) customViewDO).lastMessageUrl = viewData.get("lastMessageUrl");
            ((ConversationDO) customViewDO).iconUrl = viewData.get("iconUrl");
            ((ConversationDO) customViewDO).nonReadNumber = safeParseInt(viewData.get("nonReadNumber"));
            ((ConversationDO) customViewDO).remindType = safeParseInt(viewData.get(SessionViewMappingKey.VIEW_ATTR_SHOW_TYPE_KEY));
            ((ConversationDO) customViewDO).lastMessageStyle = safeParseInt(viewData.get("lastMessageStyle"));
            ((ConversationDO) customViewDO).latestMessageTime = safeParseLong(viewData.get(SessionViewMappingKey.VIEW_ATTR_LAST_MESSAGE_KEY));
        } catch (Exception unused) {
        }
        messageWrapper.setData(customViewDO);
        return messageWrapper;
    }

    private static int safeParseInt(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1457144502")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1457144502", new Object[]{str})).intValue();
        }
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    private static long safeParseLong(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1643775472")) {
            return ((Long) iSurgeon.surgeon$dispatch("1643775472", new Object[]{str})).longValue();
        }
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }
}
