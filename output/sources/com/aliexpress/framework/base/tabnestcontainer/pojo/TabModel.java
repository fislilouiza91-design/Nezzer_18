package com.aliexpress.framework.base.tabnestcontainer.pojo;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class TabModel implements Parcelable, Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Parcelable.Creator<TabModel> CREATOR = new Parcelable.Creator<TabModel>() { // from class: com.aliexpress.framework.base.tabnestcontainer.pojo.TabModel.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TabModel createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1129783684") ? (TabModel) iSurgeon.surgeon$dispatch("-1129783684", new Object[]{this, parcel}) : new TabModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TabModel[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-992862439") ? (TabModel[]) iSurgeon.surgeon$dispatch("-992862439", new Object[]{this, Integer.valueOf(i12)}) : new TabModel[i12];
        }
    };
    public Map<String, Object> extras;
    public String originalUrl;
    public Map<String, String> paramsMap;
    public String pluginType;
    public String requestUrl;
    public String tabIconSelectedUrl;
    public String tabIconUrl;
    public String tabSubTitle;
    public String tabTitle;

    public TabModel() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "471310672")) {
            return ((Integer) iSurgeon.surgeon$dispatch("471310672", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-417239685")) {
            iSurgeon.surgeon$dispatch("-417239685", new Object[]{this, parcel, Integer.valueOf(i12)});
            return;
        }
        parcel.writeString(this.tabIconUrl);
        parcel.writeString(this.tabIconSelectedUrl);
        parcel.writeString(this.tabTitle);
        parcel.writeString(this.tabSubTitle);
        parcel.writeString(this.pluginType);
        parcel.writeString(this.requestUrl);
        parcel.writeString(this.originalUrl);
        parcel.writeMap(this.paramsMap);
        parcel.writeMap(this.extras);
    }

    public TabModel(Parcel parcel) {
        this.tabIconUrl = parcel.readString();
        this.tabIconSelectedUrl = parcel.readString();
        this.tabTitle = parcel.readString();
        this.tabSubTitle = parcel.readString();
        this.pluginType = parcel.readString();
        this.requestUrl = parcel.readString();
        this.originalUrl = parcel.readString();
        if (this.paramsMap == null) {
            this.paramsMap = new HashMap();
        }
        parcel.readMap(this.paramsMap, HashMap.class.getClassLoader());
        if (this.extras == null) {
            this.extras = new HashMap();
        }
        parcel.readMap(this.extras, HashMap.class.getClassLoader());
    }
}
