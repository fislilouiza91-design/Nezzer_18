package com.alibaba.aliexpresshd.statusbar;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NotifyId implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String MAGIC_CODE = "0x11";
    private final int mId;

    @Nullable
    private final String mTag;

    public NotifyId(int i10) {
        this(null, i10);
    }

    public boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1314728051")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1314728051", new Object[]{this, obj})).booleanValue();
        }
        if (!(obj instanceof NotifyId)) {
            return super.equals(obj);
        }
        NotifyId notifyId = (NotifyId) obj;
        return this == notifyId || (TextUtils.equals(this.mTag, notifyId.mTag) && this.mId == notifyId.mId);
    }

    public int getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "739847962") ? ((Integer) iSurgeon.surgeon$dispatch("739847962", new Object[]{this})).intValue() : this.mId;
    }

    @Nullable
    public String getTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1318848978") ? (String) iSurgeon.surgeon$dispatch("1318848978", new Object[]{this}) : this.mTag;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "892756522")) {
            return ((Integer) iSurgeon.surgeon$dispatch("892756522", new Object[]{this})).intValue();
        }
        if (this.mTag == null) {
            return (MAGIC_CODE + this.mId).hashCode();
        }
        return (MAGIC_CODE + this.mTag + MAGIC_CODE + this.mId).hashCode();
    }

    public NotifyId(@Nullable String str, int i10) {
        this.mTag = str;
        this.mId = i10;
    }
}
