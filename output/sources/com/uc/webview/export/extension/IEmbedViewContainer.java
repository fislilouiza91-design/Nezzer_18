package com.uc.webview.export.extension;

import android.view.Surface;
import android.webkit.ValueCallback;
import com.uc.webview.base.IExtender;
import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public abstract class IEmbedViewContainer implements IExtender {

    @Api
    public static abstract class EmbedViewContainerWrapper extends IEmbedViewContainer {
    }

    @Api
    public interface OnParamChangedListener {
        void onParamChanged(String[] strArr, String[] strArr2);
    }

    @Api
    public interface OnStateChangedListener {
        void onAttachedToWebView();

        void onDestroy();

        void onDetachedFromWebView();
    }

    @Api
    public interface OnVisibilityChangedListener {
        void onVisibilityChanged(int i12);
    }

    @Api
    public interface SurfaceListener {
        void onSurfaceAvailable(Surface surface, int i12, int i13, ValueCallback<Integer> valueCallback);

        boolean onSurfaceDestroyed(Surface surface);

        void onSurfaceSizeChanged(Surface surface, int i12, int i13);
    }

    public abstract void changeViewSize(int i12, int i13);

    @Override // com.uc.webview.base.IExtender
    public Object invoke(int i12, Object[] objArr) {
        return null;
    }

    public abstract void notifyEnterFullScreen();

    public abstract void notifyExitFullScreen();

    public abstract void sendViewData(String str);

    public abstract void setOnParamChangedListener(OnParamChangedListener onParamChangedListener);

    public abstract void setOnStateChangedListener(OnStateChangedListener onStateChangedListener);

    public abstract void setOnVisibilityChangedListener(OnVisibilityChangedListener onVisibilityChangedListener);

    public abstract void setPosterUrl(String str);

    public abstract void setSurfaceListener(SurfaceListener surfaceListener);
}
