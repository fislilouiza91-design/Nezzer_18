package com.alibaba.global.format.model;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class OrangeInitParam {
    private String appKey;
    private String appVersion;
    private Context context;
    private String orangeConfigName;

    public static class Builder {
        private String appKey;
        private String appVersion;
        private Context context;
        private String orangeConfigName;

        public Builder(Context context, String str, String str2, String str3) {
            this.context = context;
            this.appKey = str;
            this.appVersion = str2;
            this.orangeConfigName = str3;
        }

        public OrangeInitParam build() {
            return new OrangeInitParam(this);
        }

        public void setAppKey(String str) {
            this.appKey = str;
        }

        public void setAppVersion(String str) {
            this.appVersion = str;
        }

        public void setContext(Context context) {
            this.context = context;
        }

        public void setOrangeConfigName(String str) {
            this.orangeConfigName = str;
        }
    }

    public String getAppKey() {
        return this.appKey;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public Context getContext() {
        return this.context;
    }

    public String getOrangeConfigName() {
        return this.orangeConfigName;
    }

    private OrangeInitParam(Builder builder) {
        this.context = builder.context;
        this.appKey = builder.appKey;
        this.appVersion = builder.appVersion;
        this.orangeConfigName = builder.orangeConfigName;
    }
}
