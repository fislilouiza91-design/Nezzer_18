package com.uc.webview.export.extension;

import android.graphics.Bitmap;
import android.view.View;
import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public interface IEmbedView {
    Bitmap getSnapShot();

    View getView();
}
