package com.twitter.sdk.android.core.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MediaEntity extends UrlEntity {

    @SerializedName("ext_alt_text")
    public final String altText;

    @SerializedName("id")
    public final long id;

    @SerializedName("id_str")
    public final String idStr;

    @SerializedName("media_url")
    public final String mediaUrl;

    @SerializedName("media_url_https")
    public final String mediaUrlHttps;

    @SerializedName("sizes")
    public final Sizes sizes;

    @SerializedName("source_status_id")
    public final long sourceStatusId;

    @SerializedName("source_status_id_str")
    public final String sourceStatusIdStr;

    @SerializedName("type")
    public final String type;

    @SerializedName("video_info")
    public final VideoInfo videoInfo;

    public static class Size implements Serializable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @SerializedName("h")
        public final int f49114h;

        @SerializedName("resize")
        public final String resize;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        @SerializedName("w")
        public final int f49115w;

        public Size(int i12, int i13, String str) {
            this.f49115w = i12;
            this.f49114h = i13;
            this.resize = str;
        }
    }

    public static class Sizes implements Serializable {

        @SerializedName("large")
        public final Size large;

        @SerializedName("medium")
        public final Size medium;

        @SerializedName("small")
        public final Size small;

        @SerializedName("thumb")
        public final Size thumb;

        public Sizes(Size size, Size size2, Size size3, Size size4) {
            this.thumb = size;
            this.small = size2;
            this.medium = size3;
            this.large = size4;
        }
    }

    public MediaEntity(String str, String str2, String str3, int i12, int i13, long j12, String str4, String str5, String str6, Sizes sizes, long j13, String str7, String str8, VideoInfo videoInfo, String str9) {
        super(str, str2, str3, i12, i13);
        this.id = j12;
        this.idStr = str4;
        this.mediaUrl = str5;
        this.mediaUrlHttps = str6;
        this.sizes = sizes;
        this.sourceStatusId = j13;
        this.sourceStatusIdStr = str7;
        this.type = str8;
        this.videoInfo = videoInfo;
        this.altText = str9;
    }
}
