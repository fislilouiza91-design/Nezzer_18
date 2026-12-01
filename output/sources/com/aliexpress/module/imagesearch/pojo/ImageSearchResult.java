package com.aliexpress.module.imagesearch.pojo;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ImageSearchResult {
    public ArrayList<Category> categorys;
    public ArrayList<ProductBriefInfo> items;
    public CropPos region;

    public static class Category {
        public Long id;
        public String name;
        public boolean selected;
    }

    public static class CropPos implements Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<CropPos> CREATOR = new Parcelable.Creator<CropPos>() { // from class: com.aliexpress.module.imagesearch.pojo.ImageSearchResult.CropPos.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public CropPos createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2069454359") ? (CropPos) iSurgeon.surgeon$dispatch("2069454359", new Object[]{this, parcel}) : new CropPos(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public CropPos[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-415691752") ? (CropPos[]) iSurgeon.surgeon$dispatch("-415691752", new Object[]{this, Integer.valueOf(i12)}) : new CropPos[i12];
            }
        };
        public int posBottomRightX;
        public int posBottomRightY;
        public int posTopLeftX;
        public int posTopLeftY;

        public CropPos() {
            this.posTopLeftX = -1;
            this.posTopLeftY = -1;
            this.posBottomRightX = -1;
            this.posBottomRightY = -1;
        }

        public static Rect toRect(CropPos cropPos) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1880817420")) {
                return (Rect) iSurgeon.surgeon$dispatch("-1880817420", new Object[]{cropPos});
            }
            if (cropPos == null) {
                return null;
            }
            return new Rect(cropPos.posTopLeftX, cropPos.posTopLeftY, cropPos.posBottomRightX, cropPos.posBottomRightY);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1684884994")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1684884994", new Object[]{this})).intValue();
            }
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1504702835")) {
                iSurgeon.surgeon$dispatch("-1504702835", new Object[]{this, parcel, Integer.valueOf(i12)});
                return;
            }
            parcel.writeLong(this.posTopLeftX);
            parcel.writeLong(this.posTopLeftY);
            parcel.writeLong(this.posBottomRightX);
            parcel.writeLong(this.posBottomRightY);
        }

        public CropPos(Parcel parcel) {
            this.posTopLeftX = -1;
            this.posTopLeftY = -1;
            this.posBottomRightX = -1;
            this.posBottomRightY = -1;
            this.posTopLeftX = parcel.readInt();
            this.posTopLeftY = parcel.readInt();
            this.posBottomRightX = parcel.readInt();
            this.posBottomRightY = parcel.readInt();
        }
    }
}
