package com.taobao.application.common;

import android.app.Activity;
import androidx.annotation.Keep;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public interface IScrollListener {
    public static final int SCROLL_TYPE_FINGER = 1;
    public static final int SCROLL_TYPE_VIEW = 2;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ScrollType {
    }

    void onDoFrame(long j12);

    @Keep
    void onScrollEnd(Activity activity, int i12, String str);

    @Deprecated
    void onScrollEnd(Activity activity, String str);

    void onScrollStart(Activity activity, int i12);

    void onStopMonitorDoFrame();
}
