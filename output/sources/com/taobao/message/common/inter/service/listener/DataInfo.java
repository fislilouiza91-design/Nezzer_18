package com.taobao.message.common.inter.service.listener;

import androidx.annotation.NonNull;
import androidx.collection.a;
import androidx.recyclerview.widget.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DataInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int SOURCE_LOCAL = 0;
    public static final int SOURCE_REMOTE = 1;
    public static final int SOURCE_UPDATE = 2;
    private final long cursorTime;
    private a<String, Object> extra;
    private final boolean hasMore;
    private final boolean onlyFromLocal;
    private int source;

    public DataInfo() {
        this(0);
    }

    public boolean getBooleanExtra(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1033556500") ? ((Boolean) iSurgeon.surgeon$dispatch("1033556500", new Object[]{this, str})).booleanValue() : getBooleanExtra(str, false);
    }

    public long getCursorTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1086847903") ? ((Long) iSurgeon.surgeon$dispatch("1086847903", new Object[]{this})).longValue() : this.cursorTime;
    }

    public Object getExtra(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-628001860")) {
            return iSurgeon.surgeon$dispatch("-628001860", new Object[]{this, str});
        }
        a<String, Object> aVar = this.extra;
        if (aVar == null) {
            return null;
        }
        return aVar.get(str);
    }

    public Map<String, Object> getExtras() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1122201600") ? (Map) iSurgeon.surgeon$dispatch("1122201600", new Object[]{this}) : this.extra;
    }

    public int getIntExtra(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "264968074") ? ((Integer) iSurgeon.surgeon$dispatch("264968074", new Object[]{this, str})).intValue() : getIntExtra(str, 0);
    }

    public long getLongExtra(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1737713082") ? ((Long) iSurgeon.surgeon$dispatch("-1737713082", new Object[]{this, str})).longValue() : getLongExtra(str, 0L);
    }

    public int getSource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "630069318") ? ((Integer) iSurgeon.surgeon$dispatch("630069318", new Object[]{this})).intValue() : this.source;
    }

    public String getStringExtra(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1692171879") ? (String) iSurgeon.surgeon$dispatch("-1692171879", new Object[]{this, str}) : getStringExtra(str, null);
    }

    public boolean hasMore() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "262352217") ? ((Boolean) iSurgeon.surgeon$dispatch("262352217", new Object[]{this})).booleanValue() : this.hasMore;
    }

    public boolean isOnlyFromLocal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-618870947") ? ((Boolean) iSurgeon.surgeon$dispatch("-618870947", new Object[]{this})).booleanValue() : this.onlyFromLocal;
    }

    public DataInfo putAllExtra(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1066166573")) {
            return (DataInfo) iSurgeon.surgeon$dispatch("-1066166573", new Object[]{this, map});
        }
        if (map == null) {
            return this;
        }
        if (this.extra == null) {
            this.extra = new a<>();
        }
        this.extra.putAll(map);
        return this;
    }

    public DataInfo putExtra(String str, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "885502271")) {
            return (DataInfo) iSurgeon.surgeon$dispatch("885502271", new Object[]{this, str, obj});
        }
        if (this.extra == null) {
            this.extra = new a<>();
        }
        this.extra.put(str, obj);
        return this;
    }

    public DataInfo setSource(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-117254576")) {
            return (DataInfo) iSurgeon.surgeon$dispatch("-117254576", new Object[]{this, Integer.valueOf(i12)});
        }
        this.source = i12;
        return this;
    }

    @NonNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1906956858")) {
            return (String) iSurgeon.surgeon$dispatch("-1906956858", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("DataInfo{source=");
        sb2.append(this.source);
        sb2.append(", hasMore=");
        sb2.append(this.hasMore);
        sb2.append(", cursorTime=");
        sb2.append(this.cursorTime);
        sb2.append(", onlyFromLocal=");
        return c.c(sb2, this.onlyFromLocal, '}');
    }

    public DataInfo(int i12) {
        this(i12, 0L, false, false);
    }

    public boolean getBooleanExtra(String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1975526088")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1975526088", new Object[]{this, str, Boolean.valueOf(z12)})).booleanValue();
        }
        a<String, Object> aVar = this.extra;
        if (aVar != null) {
            Object obj = aVar.get(str);
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
        }
        return z12;
    }

    public int getIntExtra(String str, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-375894465")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-375894465", new Object[]{this, str, Integer.valueOf(i12)})).intValue();
        }
        a<String, Object> aVar = this.extra;
        if (aVar != null) {
            Object obj = aVar.get(str);
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
        }
        return i12;
    }

    public long getLongExtra(String str, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1965500070")) {
            return ((Long) iSurgeon.surgeon$dispatch("1965500070", new Object[]{this, str, Long.valueOf(j12)})).longValue();
        }
        a<String, Object> aVar = this.extra;
        if (aVar != null) {
            Object obj = aVar.get(str);
            if (obj instanceof Long) {
                return ((Long) obj).longValue();
            }
        }
        return j12;
    }

    public String getStringExtra(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1019217713")) {
            return (String) iSurgeon.surgeon$dispatch("-1019217713", new Object[]{this, str, str2});
        }
        a<String, Object> aVar = this.extra;
        if (aVar != null) {
            Object obj = aVar.get(str);
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return str2;
    }

    public DataInfo(int i12, @NonNull DataInfo dataInfo) {
        this(i12, dataInfo.cursorTime, dataInfo.hasMore, dataInfo.onlyFromLocal);
        a<String, Object> aVar = dataInfo.extra;
        if (aVar != null) {
            this.extra = new a<>(aVar);
        }
    }

    public DataInfo(int i12, long j12, @NonNull DataInfo dataInfo) {
        this(i12, j12, dataInfo.hasMore, dataInfo.onlyFromLocal);
        a<String, Object> aVar = dataInfo.extra;
        if (aVar != null) {
            this.extra = new a<>(aVar);
        }
    }

    public DataInfo(int i12, long j12, boolean z12) {
        this(i12, j12, z12, false);
    }

    public DataInfo(int i12, long j12, boolean z12, boolean z13) {
        this.source = i12;
        this.cursorTime = j12;
        this.hasMore = z12;
        this.onlyFromLocal = z13;
    }
}
