package com.aliexpress.turtle.base.pojo;

import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class VersionStrategyInfo extends Switch {
    public List<VersionStrategy> versions;

    public VersionStrategy getVersionStrategy(String str) {
        VersionStrategy versionStrategy;
        VersionStrategy versionStrategy2 = null;
        if (TextUtils.isEmpty(str) || this.versions == null) {
            return null;
        }
        int i12 = 0;
        while (true) {
            if (i12 >= this.versions.size()) {
                versionStrategy = null;
                break;
            }
            versionStrategy = this.versions.get(i12);
            if (versionStrategy != null && str.equals(versionStrategy.versionName)) {
                break;
            }
            i12++;
        }
        if (versionStrategy == null) {
            for (int i13 = 0; i13 < this.versions.size(); i13++) {
                VersionStrategy versionStrategy3 = this.versions.get(i13);
                if (versionStrategy3 != null && "*".equals(versionStrategy3.versionName)) {
                    versionStrategy2 = versionStrategy3;
                    break;
                }
            }
            if (versionStrategy2 != null) {
                return versionStrategy2;
            }
        }
        return versionStrategy;
    }
}
