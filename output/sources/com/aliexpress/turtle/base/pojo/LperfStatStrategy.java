package com.aliexpress.turtle.base.pojo;

import com.alibaba.fastjson.JSON;
import ie.a;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class LperfStatStrategy extends Switch {
    public List<OsStrategy> osStrategy;
    public VersionStrategyInfo versionStrategy;

    private OsStrategy getOsStrategy(int i12) {
        if (this.osStrategy == null) {
            return null;
        }
        for (int i13 = 0; i13 < this.osStrategy.size(); i13++) {
            OsStrategy osStrategy = this.osStrategy.get(i13);
            if (osStrategy != null && i12 == osStrategy.getSdkVersion()) {
                return osStrategy;
            }
        }
        return null;
    }

    public VersionStrategyInfo getVersionStrategy() {
        return this.versionStrategy;
    }

    public boolean isSdkVersionEnabled(int i12) {
        OsStrategy osStrategy;
        return isEnabled() && (osStrategy = getOsStrategy(i12)) != null && osStrategy.isEnabled();
    }

    public String toString() {
        try {
            int i12 = a.f55925a;
            return JSON.toJSONString(this);
        } catch (Throwable unused) {
            return "";
        }
    }
}
