package com.etao.imagesearch.adapter.Share;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ShareContentVO implements Parcelable {
    public static final Parcelable.Creator<ShareContentVO> CREATOR = new a();
    public Map<String, String> activityParams;
    public String businessId = "19";
    public String description;
    public Map<String, String> extraParams;
    public String imageUrl;
    public String shareId;
    public String shareScene;
    public String title;
    public String url;
    public String weixinMsgType;

    public static class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ShareContentVO shareContentVO = new ShareContentVO();
            shareContentVO.businessId = parcel.readString();
            shareContentVO.shareId = parcel.readString();
            shareContentVO.title = parcel.readString();
            shareContentVO.description = parcel.readString();
            shareContentVO.imageUrl = parcel.readString();
            shareContentVO.url = parcel.readString();
            shareContentVO.shareScene = parcel.readString();
            shareContentVO.weixinMsgType = parcel.readString();
            parcel.readMap(shareContentVO.activityParams, Map.class.getClassLoader());
            parcel.readMap(shareContentVO.extraParams, Map.class.getClassLoader());
            return shareContentVO;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i12) {
            return new ShareContentVO[i12];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        parcel.writeString(this.businessId);
        parcel.writeString(this.shareId);
        parcel.writeString(this.title);
        parcel.writeString(this.description);
        parcel.writeString(this.imageUrl);
        parcel.writeString(this.url);
        parcel.writeString(this.shareScene);
        parcel.writeString(this.weixinMsgType);
        parcel.writeMap(this.activityParams);
        parcel.writeMap(this.extraParams);
    }
}
