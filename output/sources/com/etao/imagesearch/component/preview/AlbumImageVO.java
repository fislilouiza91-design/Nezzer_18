package com.etao.imagesearch.component.preview;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AlbumImageVO implements Serializable {
    public Bitmap bitmap;
    public Uri imgUri;
    public String orientation;
    public String id = "";
    public String imgFilePath = "";
    public String imgName = "";
    public String imgSize = "";
    public String imgWidth = "-1";
    public String imgHeight = "-1";
    public String lastUpdateTime = "-1";
    public boolean needShow = false;

    public int getOrientation() {
        if (TextUtils.isEmpty(this.orientation)) {
            return 0;
        }
        try {
            return Integer.parseInt(this.orientation);
        } catch (Exception unused) {
            return 0;
        }
    }
}
