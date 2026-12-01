package com.aliexpress.android.globalhouyi.layermanager.config;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.recyclerview.widget.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ConfigItem implements Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Parcelable.Creator<ConfigItem> CREATOR = new a();
    public boolean enqueue;
    public boolean exclusive;
    public boolean forcePopRespectingPriority;
    public int level;
    public int priority;

    public class a implements Parcelable.Creator<ConfigItem> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.os.Parcelable.Creator
        public final ConfigItem createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-428575116") ? (ConfigItem) iSurgeon.surgeon$dispatch("-428575116", new Object[]{this, parcel}) : new ConfigItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final ConfigItem[] newArray(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "372184923") ? (ConfigItem[]) iSurgeon.surgeon$dispatch("372184923", new Object[]{this, Integer.valueOf(i)}) : new ConfigItem[i];
        }
    }

    public ConfigItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "750342306")) {
            return ((Integer) iSurgeon.surgeon$dispatch("750342306", new Object[]{this})).intValue();
        }
        return 0;
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1319147848")) {
            return (String) iSurgeon.surgeon$dispatch("-1319147848", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("{level=");
        sb.append(this.level);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(", enqueue=");
        sb.append(this.enqueue);
        sb.append(", force=");
        sb.append(this.forcePopRespectingPriority);
        sb.append(", exclusive=");
        return c.c(sb, this.exclusive, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1125249943")) {
            iSurgeon.surgeon$dispatch("-1125249943", new Object[]{this, parcel, Integer.valueOf(i)});
            return;
        }
        parcel.writeInt(this.level);
        parcel.writeInt(this.priority);
        parcel.writeByte(this.enqueue ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.forcePopRespectingPriority ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.exclusive ? (byte) 1 : (byte) 0);
    }

    public ConfigItem(Parcel parcel) {
        this.level = parcel.readInt();
        this.priority = parcel.readInt();
        this.enqueue = parcel.readByte() != 0;
        this.forcePopRespectingPriority = parcel.readByte() != 0;
        this.exclusive = parcel.readByte() != 0;
    }
}
