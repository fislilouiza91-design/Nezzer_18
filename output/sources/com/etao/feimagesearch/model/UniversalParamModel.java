package com.etao.feimagesearch.model;

import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class UniversalParamModel {
    private long mPreloadKey;
    private String mPssource;
    private Uri mRawUrl;

    public UniversalParamModel() {
    }

    private final void insertUniversalParams(Uri.Builder builder) {
        builder.appendQueryParameter(ModelConstant.KEY_PSSOURCE, getPssource());
    }

    public Intent createJumpIntent() {
        Intent intentOnCreateBaseIntent = onCreateBaseIntent();
        Uri.Builder builderBuildUpon = onCreateBaseUri().buildUpon();
        insertUniversalParams(builderBuildUpon);
        onInsertParams(builderBuildUpon);
        intentOnCreateBaseIntent.setData(builderBuildUpon.build());
        return intentOnCreateBaseIntent;
    }

    public long getPreloadKey() {
        return this.mPreloadKey;
    }

    public String getPssource() {
        return this.mPssource;
    }

    public Uri getRawUrl() {
        return this.mRawUrl;
    }

    public abstract Intent onCreateBaseIntent();

    public abstract Uri onCreateBaseUri();

    public abstract void onInsertParams(Uri.Builder builder);

    public final void parseUniversalPrams(Uri uri) {
        this.mRawUrl = uri;
        setPssource(uri.getQueryParameter(ModelConstant.KEY_PSSOURCE));
    }

    public void setPreloadKey(long j12) {
        this.mPreloadKey = j12;
    }

    public void setPssource(String str) {
        this.mPssource = str;
    }

    public UniversalParamModel(UniversalParamModel universalParamModel) {
        this.mPssource = universalParamModel.getPssource();
        this.mPreloadKey = universalParamModel.getPreloadKey();
    }
}
