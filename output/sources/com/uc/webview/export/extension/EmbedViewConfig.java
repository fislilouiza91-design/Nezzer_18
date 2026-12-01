package com.uc.webview.export.extension;

import com.uc.webview.base.annotations.Api;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class EmbedViewConfig {
    public int mEmbedViewID;
    public int mHeight;
    public boolean mIsCurrentPage;
    public Map mObjectParam = new HashMap();
    public String mType;
    public int mWidth;

    public EmbedViewConfig(int i12, int i13, int i14, String str, String[] strArr, String[] strArr2, boolean z12) {
        this.mType = str;
        this.mHeight = i12;
        this.mWidth = i13;
        this.mEmbedViewID = i14;
        for (int i15 = 0; i15 < strArr.length; i15++) {
            if (i15 < strArr2.length) {
                this.mObjectParam.put(strArr[i15], strArr2[i15]);
            }
        }
        this.mIsCurrentPage = z12;
    }

    public String toString() {
        return "height=" + this.mHeight + ", width=" + this.mWidth + ", id=" + this.mEmbedViewID + ", type = " + this.mType + ", mIsCurrentPage = " + this.mIsCurrentPage;
    }
}
