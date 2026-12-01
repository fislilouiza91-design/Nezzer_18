package com.aliexpress.android.data;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ScriptModel implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String conditionSql;

    @Nullable
    public String eventId;

    @Nullable
    public String eventType;

    @Nullable
    public List<Trigger> triggers;

    public boolean isAlgorithm() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1413566893") ? ((Boolean) iSurgeon.surgeon$dispatch("1413566893", new Object[]{this})).booleanValue() : TextUtils.equals(this.eventType, "6");
    }
}
