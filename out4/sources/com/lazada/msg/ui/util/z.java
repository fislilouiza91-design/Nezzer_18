package com.lazada.msg.ui.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.constant.EventConstants;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public static HashMap<String, String> a(@Nullable MessageDO messageDO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-856225205")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-856225205", new Object[]{messageDO});
        }
        HashMap<String, String> map = new HashMap<>();
        b(messageDO, map);
        return map;
    }

    @NonNull
    public static void b(@Nullable MessageDO messageDO, @NonNull Map map) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1361286382")) {
            return;
        }
        if (messageDO != null) {
            String strE = h.e(messageDO.conversationCode);
            if (strE != null) {
                map.put("conversationId", strE);
            }
            String strE2 = h.e(messageDO.messageCode);
            if (strE2 != null) {
                map.put(EventConstants.EVENT_KEY_MESSAGE_CODE, strE2);
            }
            map.put("tempId", String.valueOf(messageDO.messageDataType));
            map.put("readStatus", String.valueOf(messageDO.toMessageReadStatus));
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-481915032")) {
                str = (String) iSurgeon2.surgeon$dispatch("-481915032", new Object[]{messageDO});
            } else {
                str = messageDO.direction ? messageDO.receiverId : messageDO.senderId;
            }
            if (str != null) {
                map.put("sellerId", str);
            }
        }
    }

    @Nullable
    public static String c(@Nullable MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-640752009")) {
            return (String) iSurgeon.surgeon$dispatch("-640752009", new Object[]{messageVO});
        }
        Object obj = messageVO.tag;
        if (obj instanceof MessageDO) {
            return String.valueOf(((MessageDO) obj).messageDataType);
        }
        return null;
    }

    public static boolean d(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1427972142")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1427972142", new Object[]{obj})).booleanValue();
        }
        if (obj instanceof String) {
            return Boolean.valueOf((String) obj).booleanValue();
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return !(obj instanceof Integer) || ((Integer) obj).intValue() > 0;
    }

    public static boolean e(@Nullable Message message) {
        Map ext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "678708158")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("678708158", new Object[]{message})).booleanValue();
        }
        if (message.getBody() != null && (message.getBody() instanceof ChatMessageBody) && (ext = ((ChatMessageBody) message.getBody()).getExt()) != null) {
            if (ext.containsKey("inAppPush")) {
                return d(ext.get("inAppPush"));
            }
            if (ext.containsKey("isPush")) {
                return d(ext.get("isPush"));
            }
        }
        return true;
    }
}
