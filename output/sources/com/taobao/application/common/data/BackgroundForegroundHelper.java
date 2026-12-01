package com.taobao.application.common.data;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BackgroundForegroundHelper extends AbstractHelper {
    public void setIsInBackground(boolean z12) {
        this.preferences.putBoolean("isInBackground", z12);
    }

    public void setIsInFullBackground(boolean z12) {
        this.preferences.putBoolean("isFullInBackground", z12);
    }
}
