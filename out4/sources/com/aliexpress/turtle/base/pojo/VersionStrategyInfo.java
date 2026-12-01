package com.aliexpress.turtle.base.pojo;

import android.text.TextUtils;
import com.aliexpress.w.library.widget.CodeInputView;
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
        int i = 0;
        while (true) {
            if (i >= this.versions.size()) {
                versionStrategy = null;
                break;
            }
            versionStrategy = this.versions.get(i);
            if (versionStrategy != null && str.equals(versionStrategy.versionName)) {
                break;
            }
            i++;
        }
        if (versionStrategy == null) {
            for (int i2 = 0; i2 < this.versions.size(); i2++) {
                VersionStrategy versionStrategy3 = this.versions.get(i2);
                if (versionStrategy3 != null && CodeInputView.MASK_TEXT.equals(versionStrategy3.versionName)) {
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
