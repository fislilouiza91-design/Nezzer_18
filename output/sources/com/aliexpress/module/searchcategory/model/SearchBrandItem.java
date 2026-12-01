package com.aliexpress.module.searchcategory.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SearchBrandItem implements Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Parcelable.Creator<SearchBrandItem> CREATOR = new Parcelable.Creator<SearchBrandItem>() { // from class: com.aliexpress.module.searchcategory.model.SearchBrandItem.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchBrandItem createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "330538801") ? (SearchBrandItem) iSurgeon.surgeon$dispatch("330538801", new Object[]{this, parcel}) : new SearchBrandItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchBrandItem[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1677970938") ? (SearchBrandItem[]) iSurgeon.surgeon$dispatch("1677970938", new Object[]{this, Integer.valueOf(i12)}) : new SearchBrandItem[i12];
        }
    };
    public Long categoryId;
    public String id;
    public String logo;
    public String name;

    public SearchBrandItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-797393350")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-797393350", new Object[]{this})).intValue();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1539709267")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1539709267", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchBrandItem)) {
            return false;
        }
        SearchBrandItem searchBrandItem = (SearchBrandItem) obj;
        String str = this.id;
        if (str == null ? searchBrandItem.id != null : !str.equals(searchBrandItem.id)) {
            return false;
        }
        String str2 = this.name;
        if (str2 == null ? searchBrandItem.name != null : !str2.equals(searchBrandItem.name)) {
            return false;
        }
        Long l12 = this.categoryId;
        if (l12 == null ? searchBrandItem.categoryId != null : !l12.equals(searchBrandItem.categoryId)) {
            return false;
        }
        String str3 = this.logo;
        String str4 = searchBrandItem.logo;
        if (str3 != null) {
            return str3.equals(str4);
        }
        return str4 == null;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "666555492")) {
            return ((Integer) iSurgeon.surgeon$dispatch("666555492", new Object[]{this})).intValue();
        }
        String str = this.id;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Long l12 = this.categoryId;
        int iHashCode3 = (iHashCode2 + (l12 != null ? l12.hashCode() : 0)) * 31;
        String str3 = this.logo;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "49578449")) {
            iSurgeon.surgeon$dispatch("49578449", new Object[]{this, parcel, Integer.valueOf(i12)});
            return;
        }
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeLong(this.categoryId.longValue());
        parcel.writeString(this.logo);
    }

    public SearchBrandItem(Parcel parcel) {
        this.id = parcel.readString();
        this.name = parcel.readString();
        this.categoryId = Long.valueOf(parcel.readLong());
        this.logo = parcel.readString();
    }
}
