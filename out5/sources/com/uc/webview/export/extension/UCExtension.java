package com.uc.webview.export.extension;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.webkit.ValueCallback;
import androidx.core.app.q;
import com.uc.webview.base.Log;
import com.uc.webview.base.annotations.Api;
import com.uc.webview.export.WebChromeClient;
import com.uc.webview.export.devtools.DevTools;
import com.uc.webview.internal.interfaces.IWebView;
import com.uc.webview.internal.interfaces.IWebViewExtension;
import com.uc.webview.internal.stats.j;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class UCExtension {
    public static final int COORDINATE_BASE_MAIN_DOCUMENT = 1;
    public static final int COORDINATE_BASE_WEBVIEW = 0;

    @Deprecated(forRemoval = true, since = "u4 5.0")
    public static final int CORE_STATUS_CHILD_PROCESS_INFO = 2;

    @Deprecated(forRemoval = true, since = "u4 5.0")
    public static final int CORE_STATUS_PROCESS_MODE = 1;
    public static final int EXTEND_INPUT_TYPE_DIGIT = 16777216;
    public static final int EXTEND_INPUT_TYPE_IDCARD = 33554432;
    public static final int EXTEND_INPUT_TYPE_MASK = -16777216;
    public static final int LAYOUT_STYLE_ADAPT_SCREEN = 2;
    public static final int LAYOUT_STYLE_MOBILE_OPTIMUM = 4;
    public static final int LAYOUT_STYLE_ZOOM_OPTIMUM = 1;
    public static final String MOVE_CURSOR_KEY_NEXT_ENABLE = "next_enable";
    public static final String MOVE_CURSOR_KEY_PREVIOUS_ENABLE = "previous_enable";
    public static final String MOVE_CURSOR_KEY_SUCCEED = "succeed";
    public static final int PERFORMANCE_TIMINGS_DATAFORMAT_JSON = 1;
    public static final int PERFORMANCE_TIMINGS_DATAFORMAT_KEY_VALUE = 0;
    public static final int PERFORMANCE_TIMINGS_TYPE_FIRST_SCREEN = 2;
    public static final int PERFORMANCE_TIMINGS_TYPE_STARTUP = 1;
    private static final String TAG = "UCExtension";
    public static final int TYPE_PAGE_STORAGE_ALL = 2;
    public static final int TYPE_PAGE_STORAGE_MHTML = 3;
    public static final int TYPE_PAGE_STORAGE_ONLY_HTML = 0;
    public static final int TYPE_PAGE_STORAGE_PDF = 4;
    public static final int TYPE_PAGE_STORAGE_TEXT = 1;
    public static final int WEB_VIEW_TYPE_EMBEDDED = 1;
    public static final int WEB_VIEW_TYPE_HIDDEN = 5;
    public static final int WEB_VIEW_TYPE_HOME_PAGE = 2;
    public static final int WEB_VIEW_TYPE_NORMAL = 0;
    public static final int WEB_VIEW_TYPE_POPLAYER = 6;
    public static final int WEB_VIEW_TYPE_WEB_WINDOW_PAGE = 4;
    private IWebViewExtension mImpl;
    private PrerenderHandler mPrerenderHandler;
    private TextSelectionExtension mTextSelectionExtension;
    private UCSettings mUCSettings;

    @Api
    public interface InjectJSProvider {
        public static final int TYPE_HEAD_START = 1;
        public static final int TYPE_HEAD_START_NODES = 16;

        String getJS(int i, String str);
    }

    @Api
    @Deprecated
    public interface OnSoftKeyboardListener {
        boolean displaySoftKeyboard(String str, int i, ValueCallback<String> valueCallback);

        boolean hideSoftKeyboard();

        boolean onFinishComposingText();
    }

    @Api
    public interface TnOptions {
        public static final int BIZ_COMMIT_PRERENDER = 8;
        public static final int BIZ_IS_PRERENDERING = 4;
        public static final int BIZ_NORMAL_LOADING = 16;
        public static final int FIX_START = 32;
        public static final int FIX_T1 = 1;
        public static final int FIX_URL = 2;
        public static final int NONE = 0;
    }

    public UCExtension(IWebView iWebView) {
        IWebViewExtension extension = iWebView.getExtension();
        this.mImpl = extension;
        this.mUCSettings = new UCSettings(extension.getSettingsExtension());
        this.mTextSelectionExtension = new TextSelectionExtension(this.mImpl);
        this.mPrerenderHandler = new PrerenderHandler(this.mImpl);
    }

    private void releasesharedHandles(JSInterface.SharedMemoryHandle[] sharedMemoryHandleArr) {
        for (JSInterface.SharedMemoryHandle sharedMemoryHandle : sharedMemoryHandleArr) {
            sharedMemoryHandle.release();
        }
    }

    public void createContextSnapshot(ValueCallback<Boolean> valueCallback) {
        try {
            this.mImpl.invoke(1, new Object[]{valueCallback});
        } catch (Exception e) {
            Log.e("v8snapshot", "createContextSnapshot", e);
        }
    }

    public void evaluateJavascriptInAllFrame(String str, ValueCallback<String> valueCallback) {
        this.mImpl.evaluateJavascriptInAllFrame(str, valueCallback);
    }

    public boolean evaluateJavascriptWithSharedMemory(String str, JSInterface.SharedMemoryHandle[] sharedMemoryHandleArr, ValueCallback<String> valueCallback) {
        try {
            return ((Boolean) this.mImpl.invoke(21501987, new Object[]{str, sharedMemoryHandleArr, valueCallback})).booleanValue();
        } catch (Exception e) {
            Log.e("js_shared_memory", "EvaluateJavascriptWithSharedMemory: ", e);
            releasesharedHandles(sharedMemoryHandleArr);
            return false;
        }
    }

    @Deprecated(forRemoval = true, since = "u4 5.0")
    public void getCoreStatus(int i, ValueCallback<Object> valueCallback) {
    }

    public boolean getCurrentPageFullSnapshot(Bitmap.Config config, int i, int i2, ValueCallback<Bitmap> valueCallback) {
        return this.mImpl.getCurrentPageFullSnapshot(config, i, i2, valueCallback);
    }

    public int getCurrentPageId() {
        try {
            Integer num = (Integer) this.mImpl.invoke(1347459292, null);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public boolean getCurrentPageSnapshot(Rect rect, Rect rect2, Bitmap bitmap, boolean z, int i) {
        return this.mImpl.getCurrentPageSnapshot(rect, rect2, bitmap, z, i);
    }

    public DevTools getDevTools() {
        try {
            return (DevTools) this.mImpl.invoke(2, new Object[0]);
        } catch (Exception e) {
            Log.e("u4 devtools", "getDevTools", e);
            return null;
        }
    }

    public boolean getDomSnapshot(String str, Bitmap.Config config, ValueCallback<Bitmap> valueCallback) {
        return this.mImpl.getDomSnapshot(str, config, valueCallback);
    }

    public int getPageBizMode() {
        try {
            Integer num = (Integer) this.mImpl.invoke(-1693655082, null);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public PrerenderHandler getPrerenderHandler() {
        return this.mPrerenderHandler;
    }

    public int[] getRenderPidAndRouteId() {
        try {
            return (int[]) this.mImpl.invoke(45365773, new Object[0]);
        } catch (Exception e) {
            Log.e("background_inject", "getRenderPidAndRouteId: ", e);
            return null;
        }
    }

    @Deprecated
    public void getStartupPerformanceStatistics(ValueCallback<String> valueCallback) {
        serializePerformanceTimings(3, 0, valueCallback);
    }

    public TextSelectionExtension getTextSelectionExtension() {
        return this.mTextSelectionExtension;
    }

    public UCSettings getUCSettings() {
        return this.mUCSettings;
    }

    public WebChromeClient getWebChromeClient() {
        return this.mImpl.getWebChromeClient();
    }

    public IWebViewExtension impl() {
        return this.mImpl;
    }

    public boolean isLoadFromCachedPage() {
        return this.mImpl.isLoadFromCachedPage();
    }

    public void markTnStart(long j, int i) {
        if (j < 0 || i < 0) {
            return;
        }
        HashMap map = new HashMap();
        if (j > 0) {
            map.put("FIX_START", String.valueOf(j));
        }
        setStatOptions(i, map);
    }

    public void notifyPreRenderLoadStart() {
        this.mImpl.notifyPreRenderLoadStart();
    }

    public boolean saveWebPage(int i, boolean z, int i2, int i3, ValueCallback<byte[]> valueCallback) {
        if (i == 4) {
            return this.mImpl.saveWebPage(i, z, i2, i3, valueCallback);
        }
        return false;
    }

    public void serializePerformanceTimings(int i, int i2, ValueCallback<String> valueCallback) {
        if (valueCallback == null) {
            return;
        }
        AtomicBoolean atomicBoolean = j.a;
        boolean z = i2 == 0;
        boolean z2 = (i & 1) != 0;
        boolean z3 = z2 && (i ^ 1) == 0;
        com.uc.webview.internal.stats.c cVar = new com.uc.webview.internal.stats.c(valueCallback, z);
        if (z3) {
            new com.uc.webview.internal.stats.h("cmsus", cVar).a(0L);
        } else {
            impl().serializeFirstScreenTimings(new com.uc.webview.internal.stats.d(valueCallback, cVar, z2));
        }
    }

    public void setClient(UCClient uCClient) {
        this.mImpl.setClient(uCClient);
    }

    public void setInjectJSProvider(InjectJSProvider injectJSProvider, int i) {
        StringBuilder sbA = q.a(i, "UCExtension#setInjectJSProvider, type=", ", provider=");
        sbA.append(injectJSProvider != null ? injectJSProvider.hashCode() : -1);
        Log.i("U4_INJECT_JS", sbA.toString());
        this.mImpl.setInjectJSProvider(injectJSProvider, i);
    }

    public void setIsPreRender(boolean z) {
        this.mImpl.setIsPreRender(z);
    }

    public void setPageBizMode(int i, int i2) {
        this.mImpl.invoke(1661159394, new Object[]{Integer.valueOf(i), Integer.valueOf(i2)});
    }

    public void setSoftKeyboardListener(ISoftKeyboardListener iSoftKeyboardListener) {
        this.mImpl.setSoftKeyboardListener(iSoftKeyboardListener);
    }

    public void setStatOptions(int i, Map<String, String> map) {
        long jCurrentTimeMillis;
        if (i < 0) {
            return;
        }
        if (map == null) {
            try {
                map = new HashMap<>();
            } catch (Exception e) {
                Log.e("stat", "setStatOptions", e);
                return;
            }
        }
        if (this.mImpl.invoke(4, new Object[]{Integer.valueOf(i), map}) == null) {
            if (map.containsKey("FIX_START")) {
                try {
                    jCurrentTimeMillis = Long.parseLong(map.get("FIX_START"));
                } catch (NumberFormatException unused) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            if ((i & 16) != 0 && (i & 8) == 0) {
                i |= 8;
            }
            this.mImpl.markTnStart(jCurrentTimeMillis, i);
        }
    }

    public boolean getCurrentPageFullSnapshot(Bitmap.Config config, ValueCallback<Bitmap> valueCallback) {
        return this.mImpl.getCurrentPageFullSnapshot(config, -1, 40000, valueCallback);
    }

    public boolean saveWebPage(int i, boolean z, int i2, int i3, int i4, int i5, ValueCallback<byte[]> valueCallback) {
        if (i == 4) {
            try {
                return ((Boolean) this.mImpl.invoke(6, new Object[]{Integer.valueOf(i), Boolean.valueOf(z), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), valueCallback})).booleanValue();
            } catch (Exception e) {
                Log.e(TAG, "saveWebPage", e);
            }
        }
        return false;
    }

    @Deprecated
    public void setSoftKeyboardListener(OnSoftKeyboardListener onSoftKeyboardListener) {
        setSoftKeyboardListener(new h(onSoftKeyboardListener));
    }

    public boolean getCurrentPageFullSnapshot(Bitmap.Config config, int i, int i2, int i3, int i4, ValueCallback<Bitmap> valueCallback) {
        try {
            return ((Boolean) this.mImpl.invoke(5, new Object[]{config, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), valueCallback})).booleanValue();
        } catch (Exception e) {
            Log.e(TAG, "getCurrentPageFullSnapshot", e);
            return false;
        }
    }

    @Deprecated
    public void setSoftKeyboardListener(com.uc.webview.export.extension.OnSoftKeyboardListener onSoftKeyboardListener) {
        setSoftKeyboardListener(new i(onSoftKeyboardListener));
    }
}
