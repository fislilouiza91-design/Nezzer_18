package com.aliexpress.turtle.base.pojo;

import com.alibaba.fastjson.JSON;
import ie.a;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class LperfStatStrategy extends Switch {
    public List<OsStrategy> osStrategy;
    public VersionStrategyInfo versionStrategy;

    private OsStrategy getOsStrategy(int i) {
        if (this.osStrategy == null) {
            return null;
        }
        for (int i2 = 0; i2 < this.osStrategy.size(); i2++) {
            OsStrategy osStrategy = this.osStrategy.get(i2);
            if (osStrategy != null && i == osStrategy.getSdkVersion()) {
                return osStrategy;
            }
        }
        return null;
    }

    public VersionStrategyInfo getVersionStrategy() {
        return this.versionStrategy;
    }

    public boolean isSdkVersionEnabled(int i) {
        OsStrategy osStrategy;
        return isEnabled() && (osStrategy = getOsStrategy(i)) != null && osStrategy.isEnabled();
    }

    public String toString() {
        try {
            int i = a.a;
            return JSON.toJSONString(this);
        } catch (Throwable unused) {
            return "";
        }
    }
}
