package com.taobao.application.common.data;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BackgroundForegroundHelper extends AbstractHelper {
    public void setIsInBackground(boolean z) {
        this.preferences.putBoolean("isInBackground", z);
    }

    public void setIsInFullBackground(boolean z) {
        this.preferences.putBoolean("isFullInBackground", z);
    }
}
