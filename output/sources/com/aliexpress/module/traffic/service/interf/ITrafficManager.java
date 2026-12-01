package com.aliexpress.module.traffic.service.interf;

import android.app.Activity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface ITrafficManager {

    public enum UriScope {
        OUTSIDE("OUTSIDE"),
        INSIDE("INSIDE");

        private String mText;

        UriScope(String str) {
            this.mText = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.mText;
        }
    }

    String getActivityReferrer(Activity activity);

    void getTrafficRulesFromServer();

    String getUrl(String str, UriScope uriScope);
}
