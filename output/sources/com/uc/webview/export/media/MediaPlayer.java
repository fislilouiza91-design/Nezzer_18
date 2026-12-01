package com.uc.webview.export.media;

import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public interface MediaPlayer {
    Object execute(String str, int i12, int i13, Object obj);

    void setListener(MediaPlayerListener mediaPlayerListener);
}
