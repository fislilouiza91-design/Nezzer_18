package com.taobao.message.orm_common.convert;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.orm_common.model.ChatMessageBody;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageBodyConvert {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public String convertToDatabaseValue(ChatMessageBody chatMessageBody) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1161739065")) {
            return (String) iSurgeon.surgeon$dispatch("1161739065", new Object[]{this, chatMessageBody});
        }
        if (chatMessageBody == null) {
            return null;
        }
        return JSON.toJSONString(chatMessageBody);
    }

    public ChatMessageBody convertToEntityProperty(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "578474429")) {
            return (ChatMessageBody) iSurgeon.surgeon$dispatch("578474429", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (ChatMessageBody) JSON.parseObject(str, ChatMessageBody.class);
    }
}
