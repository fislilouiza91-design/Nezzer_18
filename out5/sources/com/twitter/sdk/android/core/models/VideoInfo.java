package com.twitter.sdk.android.core.models;

import com.google.gson.annotations.SerializedName;
import com.taobao.mtop.wvplugin.ANetBridge;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class VideoInfo implements Serializable {

    @SerializedName("aspect_ratio")
    public final List<Integer> aspectRatio;

    @SerializedName("duration_millis")
    public final long durationMillis;

    @SerializedName("variants")
    public final List<Variant> variants;

    public static class Variant implements Serializable {

        @SerializedName("bitrate")
        public final long bitrate;

        @SerializedName("content_type")
        public final String contentType;

        @SerializedName(ANetBridge.KEY_URL)
        public final String url;

        public Variant(long j, String str, String str2) {
            this.bitrate = j;
            this.contentType = str;
            this.url = str2;
        }
    }

    private VideoInfo() {
        this(null, 0L, null);
    }

    public VideoInfo(List<Integer> list, long j, List<Variant> list2) {
        this.aspectRatio = list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
        this.durationMillis = j;
        this.variants = list2 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list2);
    }
}
