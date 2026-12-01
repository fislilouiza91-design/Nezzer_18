package com.uc.webview.internal.interfaces;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.uc.webview.base.annotations.Interface;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Interface
public interface IWebViewOverride {
    void coreComputeScroll();

    void coreDestroy();

    boolean coreDispatchTouchEvent(MotionEvent motionEvent);

    void coreDraw(Canvas canvas);

    void coreOnConfigurationChanged(Configuration configuration);

    void coreOnInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent);

    void coreOnInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo);

    void coreOnScrollChanged(int i12, int i13, int i14, int i15);

    void coreOnVisibilityChanged(View view, int i12);

    boolean coreOverScrollBy(int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, boolean z12);

    boolean corePerformAccessibilityAction(int i12, Bundle bundle);

    void coreRequestLayout();

    void coreSetVisibility(int i12);
}
