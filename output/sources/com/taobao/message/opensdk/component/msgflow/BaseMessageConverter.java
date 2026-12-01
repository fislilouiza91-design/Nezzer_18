package com.taobao.message.opensdk.component.msgflow;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.k;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.provider.MultiLanguageProvider;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.opensdk.component.msgflow.message.MessageContentConverter;
import com.taobao.message.uicommon.model.MessageDescVO;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.Map;
import mn1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseMessageConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String DEFAULT = "default";
    public static final String EXT_ONLY_FOR_SELF = "onlyForSelf";
    public static final String EXT_WARN = "warn";
    private final boolean mNeedName;

    public BaseMessageConverter(boolean z12) {
        this.mNeedName = z12;
    }

    public MessageVO convert(MessageDO messageDO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1370069946")) {
            return (MessageVO) iSurgeon.surgeon$dispatch("-1370069946", new Object[]{this, messageDO});
        }
        String cardType = messageDO.getCardType();
        if (TextUtils.isEmpty(cardType)) {
            cardType = "" + messageDO.messageDataType;
        }
        MessageVO messageVO = new MessageVO();
        convertMessageVO(messageVO, messageDO, cardType);
        convertContent(messageVO, messageDO, cardType);
        return messageVO;
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [Content, java.lang.Object] */
    public void convertContent(MessageVO messageVO, MessageDO messageDO, String str) {
        Map<String, Object> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1273796103")) {
            iSurgeon.surgeon$dispatch("-1273796103", new Object[]{this, messageVO, messageDO, str});
            return;
        }
        MessageContentConverter<?> messageContentConverterFindConverter = findConverter(str);
        if (messageContentConverterFindConverter == null || (map = messageDO.messageData) == null) {
            return;
        }
        messageVO.content = messageContentConverterFindConverter.convert(map, messageDO.localData);
    }

    public void convertMessageVO(MessageVO messageVO, MessageDO messageDO, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "110438546")) {
            iSurgeon.surgeon$dispatch("110438546", new Object[]{this, messageVO, messageDO, str});
            return;
        }
        messageVO.time = messageDO.sendTime;
        messageVO.tag = messageDO;
        messageVO.code = messageDO.messageCode;
        messageVO.senderId = messageDO.senderId;
        messageVO.read = messageDO.readStatus == 1;
        messageVO.onTop = false;
        messageVO.direction = !messageDO.direction ? 1 : 0;
        messageVO.templateData = messageDO.templateData;
        messageVO.templateInfo = messageDO.templateInfo;
        if (a.g().h(k.a(str)) != null) {
            messageVO.isAheCard = true;
        }
        Map<String, Object> map = messageDO.bodyExt;
        if (map != null && map.containsKey(EXT_WARN) && MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(messageDO.bodyExt.get(EXT_WARN))) {
            messageVO.status = 2;
        } else {
            int i12 = messageDO.messageStatus;
            if (11 == i12) {
                messageVO.status = 1;
            } else if (i12 == 0 || messageDO.isCMD()) {
                messageVO.status = 0;
            } else if (13 == messageDO.messageStatus) {
                messageVO.status = 2;
            } else if (messageDO.isBurnable() && 1 == messageDO.messageStatus) {
                messageVO.status = 3;
            }
        }
        Map<String, Object> map2 = messageDO.bodyExt;
        if (map2 != null && MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(String.valueOf(map2.get("hideAvatar")))) {
            messageVO.hideAvatar = true;
        }
        String string = ValueUtil.getString(messageDO.bodyExt, "avatarImageUrl");
        if (TextUtils.isEmpty(string)) {
            String string2 = ValueUtil.getString(messageDO.extendData, "avatarUrl");
            if (!TextUtils.isEmpty(string2)) {
                messageVO.headUrl = string2;
            }
        } else {
            messageVO.headUrl = string;
        }
        if (this.mNeedName) {
            String string3 = ValueUtil.getString(messageDO.extendData, "accountName");
            if (!TextUtils.isEmpty(string3)) {
                messageVO.name = string3;
            }
        }
        messageVO.type = str;
        messageVO.dataType = messageDO.messageDataType;
        if (TextUtils.isEmpty(messageDO.desc)) {
            Map<String, Object> map3 = messageDO.bodyExt;
            if ((map3 == null || !map3.containsKey(EXT_ONLY_FOR_SELF) || !MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(messageDO.bodyExt.get(EXT_ONLY_FOR_SELF))) && messageDO.toMessageReadStatus != 0) {
                MessageDescVO messageDescVO = new MessageDescVO();
                messageDescVO.type = 1;
                if (messageDO.toMessageReadStatus == 2) {
                    messageDescVO.content = ConfigManager.getInstance().getMultiLanguageProvider().getString("message_read", "Read");
                } else {
                    messageDescVO.content = ConfigManager.getInstance().getMultiLanguageProvider().getString(MultiLanguageProvider.MESSAGE_UN_READ, "Unread");
                }
                messageVO.contentDes = messageDescVO;
            }
        } else {
            MessageDescVO messageDescVO2 = (MessageDescVO) JSON.parseObject(messageDO.desc, MessageDescVO.class);
            messageDescVO2.type = 0;
            messageVO.contentDes = messageDescVO2;
        }
        messageVO.strTime = messageDO.formatTime;
        messageVO.officialMessageStrTime = messageDO.officialMessageFormatTime;
    }

    public abstract MessageContentConverter<?> findConverter(String str);
}
