package com.taobao.message.msgboxtree.engine;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExecutorStoreImpl implements ExecuteStore {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Map<Code, Map<String, Object>> mTreeValueMap;
    private Map<String, Object> mValueMap;

    @Override // com.taobao.message.msgboxtree.engine.ExecuteStore
    public <S> S get(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1609384970")) {
            return (S) iSurgeon.surgeon$dispatch("1609384970", new Object[]{this, str});
        }
        Map<String, Object> map = this.mValueMap;
        if (map == null) {
            return null;
        }
        return (S) map.get(str);
    }

    @Override // com.taobao.message.msgboxtree.engine.ExecuteStore
    public <S> void put(String str, S s12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1730473003")) {
            iSurgeon.surgeon$dispatch("1730473003", new Object[]{this, str, s12});
            return;
        }
        if (this.mValueMap == null) {
            this.mValueMap = new HashMap(4);
        }
        this.mValueMap.put(str, s12);
    }

    @Override // com.taobao.message.msgboxtree.engine.ExecuteStore
    public <S> S get(Code code, String str) {
        Map<String, Object> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "984727339")) {
            return (S) iSurgeon.surgeon$dispatch("984727339", new Object[]{this, code, str});
        }
        Map<Code, Map<String, Object>> map2 = this.mTreeValueMap;
        if (map2 == null || (map = map2.get(code)) == null) {
            return null;
        }
        return (S) map.get(str);
    }

    @Override // com.taobao.message.msgboxtree.engine.ExecuteStore
    public <S> void put(Code code, String str, S s12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1461496516")) {
            iSurgeon.surgeon$dispatch("-1461496516", new Object[]{this, code, str, s12});
            return;
        }
        if (this.mTreeValueMap == null) {
            this.mTreeValueMap = new HashMap(4);
        }
        Map<String, Object> map = this.mTreeValueMap.get(code);
        if (map == null) {
            map = new HashMap<>(4);
            this.mTreeValueMap.put(code, map);
        }
        map.put(str, s12);
    }
}
