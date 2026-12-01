package com.taobao.message.platform.task.compute.remind.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemindClearData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Map<Integer, Object> cursorMap;

    public Map<Integer, Object> getCursorMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1739980689") ? (Map) iSurgeon.surgeon$dispatch("1739980689", new Object[]{this}) : this.cursorMap;
    }

    public void setCursorMap(Map<Integer, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1897683683")) {
            iSurgeon.surgeon$dispatch("-1897683683", new Object[]{this, map});
        } else {
            this.cursorMap = map;
        }
    }
}
