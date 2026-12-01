package com.aliexpress.android.globalhouyi.layermanager.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.Constants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class BizConfig implements Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Parcelable.Creator<BizConfig> CREATOR = new a();
    Map<String, ConfigItem> mConfigs = new HashMap();

    public class a implements Parcelable.Creator<BizConfig> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.os.Parcelable.Creator
        public final BizConfig createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1837769710") ? (BizConfig) iSurgeon.surgeon$dispatch("1837769710", new Object[]{this, parcel}) : new BizConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final BizConfig[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1476979003") ? (BizConfig[]) iSurgeon.surgeon$dispatch("1476979003", new Object[]{this, Integer.valueOf(i12)}) : new BizConfig[i12];
        }
    }

    public BizConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "123193144")) {
            return ((Integer) iSurgeon.surgeon$dispatch("123193144", new Object[]{this})).intValue();
        }
        return 0;
    }

    public ConfigItem findConfig(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1768238312") ? (ConfigItem) iSurgeon.surgeon$dispatch("-1768238312", new Object[]{this, str}) : this.mConfigs.get(str);
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-441583390")) {
            return (String) iSurgeon.surgeon$dispatch("-441583390", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("{");
        for (String str : this.mConfigs.keySet()) {
            ah0.a.a("{", str, Constants.Symbol.COLON, sb2);
            sb2.append(this.mConfigs.get(str).toString());
            sb2.append("}");
        }
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "499438739")) {
            iSurgeon.surgeon$dispatch("499438739", new Object[]{this, parcel, Integer.valueOf(i12)});
            return;
        }
        parcel.writeInt(this.mConfigs.size());
        for (Map.Entry<String, ConfigItem> entry : this.mConfigs.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeParcelable(entry.getValue(), i12);
        }
    }

    public BizConfig(Parcel parcel) {
        int i12 = parcel.readInt();
        for (int i13 = 0; i13 < i12; i13++) {
            this.mConfigs.put(parcel.readString(), (ConfigItem) parcel.readParcelable(ConfigItem.class.getClassLoader()));
        }
    }
}
