package com.taobao.message.sync.sdk.model.body;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CommandSyncMsgBody extends BaseSyncMsgBody {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Map<String, Long> typeAndIdMap;

    public CommandSyncMsgBody() {
    }

    public Map<String, Long> getTypeAndIdMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1228530104") ? (Map) iSurgeon.surgeon$dispatch("1228530104", new Object[]{this}) : this.typeAndIdMap;
    }

    public void setTypeAndIdMap(Map<String, Long> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1142895506")) {
            iSurgeon.surgeon$dispatch("-1142895506", new Object[]{this, map});
        } else {
            this.typeAndIdMap = map;
        }
    }

    @Override // com.taobao.message.sync.sdk.model.body.BaseSyncMsgBody
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1666232895")) {
            return (String) iSurgeon.surgeon$dispatch("1666232895", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("CommandSyncMsgBody{syncIds=");
        return m.b(sb2, this.typeAndIdMap, '}');
    }

    public CommandSyncMsgBody(int i12, String str, int i13, Map<String, Long> map) {
        super(i12, str, i13);
        this.typeAndIdMap = map;
    }
}
