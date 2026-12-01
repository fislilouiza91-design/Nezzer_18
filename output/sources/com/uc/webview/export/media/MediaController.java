package com.uc.webview.export.media;

import android.view.Surface;
import android.view.View;
import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public interface MediaController {

    @Api
    public interface MediaPlayerControl {
        Object execute(String str, int i12, int i13, Object obj);

        void notify(String str, long j12, long j13, Object obj);

        void setSurface(Surface surface);
    }

    View asView();

    View getExtendView(int i12, Object obj);

    View getSuperToolbar();

    void onMessage(String str, long j12, long j13, Object obj);

    void setMediaPlayerControl(MediaPlayerControl mediaPlayerControl);
}
