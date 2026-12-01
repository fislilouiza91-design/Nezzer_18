package com.aliexpress.module.feedback.service.pojo;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ProductEvaluationWithImageDTO implements Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Parcelable.Creator<ProductEvaluationWithImageDTO> CREATOR = new Parcelable.Creator<ProductEvaluationWithImageDTO>() { // from class: com.aliexpress.module.feedback.service.pojo.ProductEvaluationWithImageDTO.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProductEvaluationWithImageDTO createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1719283414") ? (ProductEvaluationWithImageDTO) iSurgeon.surgeon$dispatch("1719283414", new Object[]{this, parcel}) : new ProductEvaluationWithImageDTO(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProductEvaluationWithImageDTO[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1595914473") ? (ProductEvaluationWithImageDTO[]) iSurgeon.surgeon$dispatch("1595914473", new Object[]{this, Integer.valueOf(i12)}) : new ProductEvaluationWithImageDTO[i12];
        }
    };
    public ArrayList<String> buyerAddFbImages;
    public ArrayList<String> buyerAddFbThumbnails;
    public String buyerCountry;
    public String buyerName;
    public String evalContent;
    public String evalDate;
    public String evalId;
    public ArrayList<String> imageNames;
    public String multiContent;
    public String skuInfo;
    public String starLevel;
    public ArrayList<String> thumbnails;

    public ProductEvaluationWithImageDTO(ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3, ArrayList<String> arrayList4, String str, String str2) {
        this.imageNames = new ArrayList<>();
        this.thumbnails = new ArrayList<>();
        this.buyerAddFbImages = new ArrayList<>();
        new ArrayList();
        this.imageNames = arrayList;
        this.thumbnails = arrayList2;
        this.buyerAddFbImages = arrayList3;
        this.buyerAddFbThumbnails = arrayList4;
        this.evalContent = str;
        this.multiContent = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1152981400")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1152981400", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1616474573")) {
            iSurgeon.surgeon$dispatch("-1616474573", new Object[]{this, parcel, Integer.valueOf(i12)});
            return;
        }
        parcel.writeStringList(this.imageNames);
        parcel.writeStringList(this.thumbnails);
        parcel.writeStringList(this.buyerAddFbImages);
        parcel.writeStringList(this.buyerAddFbThumbnails);
        parcel.writeString(this.evalContent);
        parcel.writeString(this.multiContent);
        parcel.writeString(this.buyerCountry);
        parcel.writeString(this.buyerName);
        parcel.writeString(this.evalDate);
        parcel.writeString(this.skuInfo);
        parcel.writeString(this.starLevel);
        parcel.writeString(this.evalId);
    }

    public ProductEvaluationWithImageDTO(ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3, ArrayList<String> arrayList4, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.imageNames = new ArrayList<>();
        this.thumbnails = new ArrayList<>();
        this.buyerAddFbImages = new ArrayList<>();
        new ArrayList();
        this.imageNames = arrayList;
        this.thumbnails = arrayList2;
        this.buyerAddFbImages = arrayList3;
        this.buyerAddFbThumbnails = arrayList4;
        this.evalContent = str;
        this.multiContent = str2;
        this.starLevel = str3;
        this.buyerCountry = str4;
        this.buyerName = str5;
        this.evalDate = str6;
        this.skuInfo = str7;
        this.evalId = str8;
    }

    public ProductEvaluationWithImageDTO(Parcel parcel) {
        this.imageNames = new ArrayList<>();
        this.thumbnails = new ArrayList<>();
        this.buyerAddFbImages = new ArrayList<>();
        this.buyerAddFbThumbnails = new ArrayList<>();
        this.imageNames = parcel.createStringArrayList();
        this.thumbnails = parcel.createStringArrayList();
        this.buyerAddFbImages = parcel.createStringArrayList();
        this.buyerAddFbThumbnails = parcel.createStringArrayList();
        this.evalContent = parcel.readString();
        this.multiContent = parcel.readString();
        this.buyerCountry = parcel.readString();
        this.buyerName = parcel.readString();
        this.evalDate = parcel.readString();
        this.skuInfo = parcel.readString();
        this.starLevel = parcel.readString();
        this.evalId = parcel.readString();
    }
}
