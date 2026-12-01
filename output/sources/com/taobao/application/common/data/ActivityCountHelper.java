package com.taobao.application.common.data;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ActivityCountHelper extends AbstractHelper {
    public void setActivityCount(int i12) {
        this.preferences.putInt("aliveActivityCount", i12);
    }
}
