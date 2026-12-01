package com.twitter.sdk.android.core.models;

import com.google.gson.annotations.SerializedName;
import com.taobao.mtop.wvplugin.ANetBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UrlEntity extends Entity {

    @SerializedName("display_url")
    public final String displayUrl;

    @SerializedName("expanded_url")
    public final String expandedUrl;

    @SerializedName(ANetBridge.KEY_URL)
    public final String url;

    public UrlEntity(String str, String str2, String str3, int i, int i2) {
        super(i, i2);
        this.url = str;
        this.expandedUrl = str2;
        this.displayUrl = str3;
    }

    @Override // com.twitter.sdk.android.core.models.Entity
    public /* bridge */ /* synthetic */ int getEnd() {
        return super.getEnd();
    }

    @Override // com.twitter.sdk.android.core.models.Entity
    public /* bridge */ /* synthetic */ int getStart() {
        return super.getStart();
    }
}
