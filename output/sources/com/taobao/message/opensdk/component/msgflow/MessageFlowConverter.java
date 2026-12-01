package com.taobao.message.opensdk.component.msgflow;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.opensdk.component.msgflow.message.MessageContentConverter;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageFlowConverter extends BaseMessageConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Map<String, MessageContentConverter> mConverterMap;

    public MessageFlowConverter(boolean z12) {
        super(z12);
        this.mConverterMap = new HashMap();
    }

    @Override // com.taobao.message.opensdk.component.msgflow.BaseMessageConverter
    public MessageContentConverter<?> findConverter(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2145709999") ? (MessageContentConverter) iSurgeon.surgeon$dispatch("2145709999", new Object[]{this, str}) : this.mConverterMap.get(str);
    }

    public void register(String str, MessageContentConverter messageContentConverter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2009780813")) {
            iSurgeon.surgeon$dispatch("2009780813", new Object[]{this, str, messageContentConverter});
        } else {
            this.mConverterMap.put(str, messageContentConverter);
        }
    }

    public void unregister(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "751637215")) {
            iSurgeon.surgeon$dispatch("751637215", new Object[]{this, str});
        } else {
            this.mConverterMap.remove(str);
        }
    }

    public void unregisterAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1470391948")) {
            iSurgeon.surgeon$dispatch("-1470391948", new Object[]{this});
        } else {
            this.mConverterMap.clear();
        }
    }
}
