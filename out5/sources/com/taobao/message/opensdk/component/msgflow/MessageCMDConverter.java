package com.taobao.message.opensdk.component.msgflow;

import bn1.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.opensdk.component.msgflow.message.MessageContentConverter;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageCMDConverter extends BaseMessageConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private MessageContentConverter<?> mConverter;

    public MessageCMDConverter() {
        super(false);
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [Content, java.lang.Object] */
    @Override // com.taobao.message.opensdk.component.msgflow.BaseMessageConverter
    public void convertContent(MessageVO messageVO, MessageDO messageDO, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1291632902")) {
            iSurgeon.surgeon$dispatch("1291632902", new Object[]{this, messageVO, messageDO, str});
            return;
        }
        MessageContentConverter<?> messageContentConverterFindConverter = findConverter(str);
        Map<String, Object> mapA = g.a(messageDO);
        if (messageContentConverterFindConverter == null || mapA == null) {
            return;
        }
        messageVO.content = messageContentConverterFindConverter.convert(mapA, messageDO.localData);
    }

    @Override // com.taobao.message.opensdk.component.msgflow.BaseMessageConverter
    public MessageContentConverter<?> findConverter(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416356445")) {
            return (MessageContentConverter) iSurgeon.surgeon$dispatch("1416356445", new Object[]{this, str});
        }
        try {
            int i = Integer.parseInt(str);
            if (i >= 90000 && i <= 99999) {
                return this.mConverter;
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    public void register(MessageContentConverter<?> messageContentConverter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1196061361")) {
            iSurgeon.surgeon$dispatch("1196061361", new Object[]{this, messageContentConverter});
        } else {
            this.mConverter = messageContentConverter;
        }
    }

    public void unregister() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1959191171")) {
            iSurgeon.surgeon$dispatch("1959191171", new Object[]{this});
        } else {
            this.mConverter = null;
        }
    }
}
