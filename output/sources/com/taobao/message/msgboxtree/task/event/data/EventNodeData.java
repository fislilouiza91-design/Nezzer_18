package com.taobao.message.msgboxtree.task.event.data;

import androidx.collection.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class EventNodeData<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<T> contentList;
    private Map<String, Object> extra;
    private int type;

    public void addExtra(String str, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1566687848")) {
            iSurgeon.surgeon$dispatch("1566687848", new Object[]{this, str, obj});
        } else if (str != null) {
            if (this.extra == null) {
                this.extra = new a();
            }
            this.extra.put(str, obj);
        }
    }

    public boolean getBooleanExtra(String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "719592851")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("719592851", new Object[]{this, str, Boolean.valueOf(z12)})).booleanValue();
        }
        Object extra = getExtra(str);
        return extra instanceof Boolean ? ((Boolean) extra).booleanValue() : z12;
    }

    public List<T> getContentList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1200194089") ? (List) iSurgeon.surgeon$dispatch("-1200194089", new Object[]{this}) : this.contentList;
    }

    public Object getExtra(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1417450159")) {
            return iSurgeon.surgeon$dispatch("-1417450159", new Object[]{this, str});
        }
        Map<String, Object> map = this.extra;
        if (map == null || str == null) {
            return null;
        }
        return map.get(str);
    }

    public String getStringExtra(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-319342738")) {
            return (String) iSurgeon.surgeon$dispatch("-319342738", new Object[]{this, str});
        }
        Object extra = getExtra(str);
        if (extra instanceof String) {
            return (String) extra;
        }
        return null;
    }

    public int getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1644833564") ? ((Integer) iSurgeon.surgeon$dispatch("1644833564", new Object[]{this})).intValue() : this.type;
    }

    public void setContentList(List<T> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "389030765")) {
            iSurgeon.surgeon$dispatch("389030765", new Object[]{this, list});
        } else {
            this.contentList = list;
        }
    }

    public void setType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-638317050")) {
            iSurgeon.surgeon$dispatch("-638317050", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.type = i12;
        }
    }
}
