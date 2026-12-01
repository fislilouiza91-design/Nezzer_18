package com.aliexpress.turtle.base.pojo;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class VersionStrategy extends Switch {
    public List<String> blackPageList;
    public List<String> calculateBlackList;
    public String versionName;
    public List<String> whitePageList;

    public List<String> getBlackPageList() {
        return this.blackPageList;
    }

    public List<String> getCalculateBlackPageList() {
        return this.calculateBlackList;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public List<String> getWhitePageList() {
        return this.whitePageList;
    }
}
