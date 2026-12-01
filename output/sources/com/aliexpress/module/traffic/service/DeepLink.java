package com.aliexpress.module.traffic.service;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class DeepLink {

    public enum DdlRequestType {
        ddl,
        NewDDL
    }

    public interface OnGetDeepLinkUrlCallback {
        public static final int TYPE_AE_DEEP_LINK = 1;
        public static final int TYPE_FACEBOOK_DEEP_LINK = 2;

        void onGetDeepLinkUrlFailed(int i12, String str);

        void onGetDeepLinkUrlSuccess(int i12, String str);
    }

    public abstract void getDeferredDeepLinkUrl(Context context, OnGetDeepLinkUrlCallback onGetDeepLinkUrlCallback, boolean z12);

    public abstract void getDeferredDeepLinkUrl(Context context, OnGetDeepLinkUrlCallback onGetDeepLinkUrlCallback, boolean z12, DdlRequestType ddlRequestType);

    public abstract void initialize(Context context);
}
