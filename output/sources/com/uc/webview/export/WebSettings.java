package com.uc.webview.export;

import android.annotation.TargetApi;
import android.content.Context;
import com.uc.webview.base.Log;
import com.uc.webview.base.annotations.Api;
import com.uc.webview.base.t;
import com.uc.webview.export.extension.Sdk2CoreHost;
import com.uc.webview.internal.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public abstract class WebSettings {

    @Deprecated
    public static final int COOKIE_TYPE_HYBRID = 4;
    public static final int COOKIE_TYPE_SYSTEM = 1;
    public static final int COOKIE_TYPE_UC = 2;
    public static final int COOKIE_TYPE_UC_ENCRYPT = 3;
    public static final int FORCE_DARK_AUTO = 1;
    public static final int FORCE_DARK_OFF = 0;
    public static final int FORCE_DARK_ON = 2;
    public static final int LOAD_CACHE_ELSE_NETWORK = 1;
    public static final int LOAD_CACHE_ONLY = 3;
    public static final int LOAD_DEFAULT = -1;

    @Deprecated
    public static final int LOAD_NORMAL = 0;
    public static final int LOAD_NO_CACHE = 2;
    public static final int MENU_ITEM_NONE = 0;
    public static final int MENU_ITEM_PROCESS_TEXT = 4;
    public static final int MENU_ITEM_SHARE = 1;
    public static final int MENU_ITEM_WEB_SEARCH = 2;
    public static final int MIXED_CONTENT_ALWAYS_ALLOW = 0;
    public static final int MIXED_CONTENT_COMPATIBILITY_MODE = 2;
    public static final int MIXED_CONTENT_NEVER_ALLOW = 1;
    private static final String TAG = "WebSettings";
    protected android.webkit.WebSettings mSettings = null;

    @Api
    public enum LayoutAlgorithm {
        NORMAL,
        SINGLE_COLUMN,
        NARROW_COLUMNS,
        TEXT_AUTOSIZING
    }

    @Api
    public enum PluginState {
        ON,
        ON_DEMAND,
        OFF
    }

    @Api
    public enum RenderPriority {
        NORMAL,
        HIGH,
        LOW
    }

    @Api
    public enum TextSize {
        SMALLEST(50),
        SMALLER(75),
        NORMAL(100),
        LARGER(150),
        LARGEST(200);

        public int value;

        TextSize(int i12) {
            this.value = i12;
        }
    }

    @Api
    public enum ZoomDensity {
        FAR(150),
        MEDIUM(100),
        CLOSE(75);

        int value;

        ZoomDensity(int i12) {
            this.value = i12;
        }

        public int getValue() {
            return this.value;
        }
    }

    public static String getDefaultUserAgent(Context context) {
        try {
            if (!h.c()) {
                return Sdk2CoreHost.impl().getDefaultUserAgent(context);
            }
            Class[] clsArr = {Context.class};
            Object[] objArr = {context};
            ClassLoader classLoader = t.f49238a;
            Object objA = null;
            try {
                objA = t.a(null, Class.forName("android.webkit.WebSettings", true, t.f49238a), "getDefaultUserAgent", clsArr, objArr);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            return (String) objA;
        } catch (Exception e13) {
            Log.w(TAG, "getDefaultUserAgent failed", e13);
            return "";
        }
    }

    @TargetApi(11)
    public boolean getAllowContentAccess() {
        return this.mSettings.getAllowContentAccess();
    }

    public boolean getAllowFileAccess() {
        return this.mSettings.getAllowFileAccess();
    }

    public boolean getAllowFileAccessFromFileURLs() {
        Boolean bool = (Boolean) t.a(this.mSettings, "getAllowFileAccessFromFileURLs");
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean getAllowUniversalAccessFromFileURLs() {
        Boolean bool = (Boolean) t.a(this.mSettings, "getAllowUniversalAccessFromFileURLs");
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public synchronized boolean getBlockNetworkImage() {
        return this.mSettings.getBlockNetworkImage();
    }

    public synchronized boolean getBlockNetworkLoads() {
        return this.mSettings.getBlockNetworkLoads();
    }

    public boolean getBuiltInZoomControls() {
        return this.mSettings.getBuiltInZoomControls();
    }

    public int getCacheMode() {
        return this.mSettings.getCacheMode();
    }

    public synchronized String getCursiveFontFamily() {
        return this.mSettings.getCursiveFontFamily();
    }

    public synchronized boolean getDatabaseEnabled() {
        return this.mSettings.getDatabaseEnabled();
    }

    public synchronized int getDefaultFixedFontSize() {
        return this.mSettings.getDefaultFixedFontSize();
    }

    public synchronized int getDefaultFontSize() {
        return this.mSettings.getDefaultFontSize();
    }

    public synchronized String getDefaultTextEncodingName() {
        return this.mSettings.getDefaultTextEncodingName();
    }

    @TargetApi(24)
    public int getDisabledActionModeMenuItems() {
        Integer num;
        if (android.os.Build.VERSION.SDK_INT < 24 || (num = (Integer) t.a(this.mSettings, "getDisabledActionModeMenuItems")) == null) {
            return 0;
        }
        return num.intValue();
    }

    @TargetApi(11)
    public boolean getDisplayZoomControls() {
        return false;
    }

    public synchronized boolean getDomStorageEnabled() {
        return this.mSettings.getDomStorageEnabled();
    }

    public synchronized String getFantasyFontFamily() {
        return this.mSettings.getFantasyFontFamily();
    }

    public synchronized String getFixedFontFamily() {
        return this.mSettings.getFixedFontFamily();
    }

    public int getForceDark() {
        return 1;
    }

    public synchronized boolean getJavaScriptCanOpenWindowsAutomatically() {
        return this.mSettings.getJavaScriptCanOpenWindowsAutomatically();
    }

    public synchronized boolean getJavaScriptEnabled() {
        return this.mSettings.getJavaScriptEnabled();
    }

    public synchronized LayoutAlgorithm getLayoutAlgorithm() {
        return LayoutAlgorithm.valueOf(this.mSettings.getLayoutAlgorithm().name());
    }

    public boolean getLoadWithOverviewMode() {
        return this.mSettings.getLoadWithOverviewMode();
    }

    public synchronized boolean getLoadsImagesAutomatically() {
        return this.mSettings.getLoadsImagesAutomatically();
    }

    public boolean getMediaPlaybackRequiresUserGesture() {
        Boolean bool = (Boolean) t.a(this.mSettings, "getMediaPlaybackRequiresUserGesture");
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public synchronized int getMinimumFontSize() {
        return this.mSettings.getMinimumFontSize();
    }

    public synchronized int getMinimumLogicalFontSize() {
        return this.mSettings.getMinimumLogicalFontSize();
    }

    public int getMixedContentMode() {
        Integer num = (Integer) t.a(this.mSettings, "getMixedContentMode");
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @TargetApi(23)
    public boolean getOffscreenPreRaster() {
        Boolean bool;
        if (android.os.Build.VERSION.SDK_INT < 23 || (bool = (Boolean) t.a(this.mSettings, "getOffscreenPreRaster")) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public synchronized String getSansSerifFontFamily() {
        return this.mSettings.getSansSerifFontFamily();
    }

    public boolean getSaveFormData() {
        return this.mSettings.getSaveFormData();
    }

    @Deprecated
    public boolean getSavePassword() {
        Boolean bool = (Boolean) t.a(this.mSettings, "getSavePassword");
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public synchronized String getSerifFontFamily() {
        return this.mSettings.getSerifFontFamily();
    }

    public synchronized String getStandardFontFamily() {
        return this.mSettings.getStandardFontFamily();
    }

    @TargetApi(14)
    public synchronized int getTextZoom() {
        return this.mSettings.getTextZoom();
    }

    @Deprecated
    public boolean getUseWebViewBackgroundForOverscrollBackground() {
        Boolean bool = (Boolean) t.a(this.mSettings, "getUseWebViewBackgroundForOverscrollBackground");
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public synchronized boolean getUseWideViewPort() {
        return this.mSettings.getUseWideViewPort();
    }

    public synchronized String getUserAgentString() {
        return this.mSettings.getUserAgentString();
    }

    @TargetApi(11)
    public void setAllowContentAccess(boolean z12) {
        this.mSettings.setAllowContentAccess(z12);
    }

    public void setAllowFileAccess(boolean z12) {
        this.mSettings.setAllowFileAccess(z12);
    }

    public void setAllowFileAccessFromFileURLs(boolean z12) {
        t.a(this.mSettings, "setAllowFileAccessFromFileURLs", new Class[]{Boolean.TYPE}, new Object[]{Boolean.valueOf(z12)});
    }

    public void setAllowUniversalAccessFromFileURLs(boolean z12) {
        t.a(this.mSettings, "setAllowUniversalAccessFromFileURLs", new Class[]{Boolean.TYPE}, new Object[]{Boolean.valueOf(z12)});
    }

    @Deprecated
    public synchronized void setAppCacheEnabled(boolean z12) {
        Log.w(TAG, "setAppCacheEnabled Deprecated");
    }

    @Deprecated
    public synchronized void setAppCacheMaxSize(long j12) {
        Log.w(TAG, "setAppCacheMaxSize Deprecated");
    }

    @Deprecated
    public synchronized void setAppCachePath(String str) {
        Log.w(TAG, "setAppCachePath Deprecated");
    }

    public synchronized void setBlockNetworkImage(boolean z12) {
        this.mSettings.setBlockNetworkImage(z12);
    }

    public synchronized void setBlockNetworkLoads(boolean z12) {
        this.mSettings.setBlockNetworkLoads(z12);
    }

    public void setBuiltInZoomControls(boolean z12) {
        this.mSettings.setBuiltInZoomControls(z12);
    }

    public void setCacheMode(int i12) {
        this.mSettings.setCacheMode(i12);
    }

    public synchronized void setCursiveFontFamily(String str) {
        this.mSettings.setCursiveFontFamily(str);
    }

    public synchronized void setDatabaseEnabled(boolean z12) {
        this.mSettings.setDatabaseEnabled(z12);
    }

    public synchronized void setDatabasePath(String str) {
        t.a(this.mSettings, "setDatabasePath", new Class[]{String.class}, new Object[]{str});
    }

    public synchronized void setDefaultFixedFontSize(int i12) {
        this.mSettings.setDefaultFixedFontSize(i12);
    }

    public synchronized void setDefaultFontSize(int i12) {
        this.mSettings.setDefaultFontSize(i12);
    }

    public synchronized void setDefaultTextEncodingName(String str) {
        this.mSettings.setDefaultTextEncodingName(str);
    }

    @TargetApi(24)
    public void setDisabledActionModeMenuItems(int i12) {
        if (android.os.Build.VERSION.SDK_INT >= 24) {
            t.a(this.mSettings, "setDisabledActionModeMenuItems", new Class[]{Integer.TYPE}, new Object[]{Integer.valueOf(i12)});
        }
    }

    @TargetApi(11)
    public void setDisplayZoomControls(boolean z12) {
    }

    public synchronized void setDomStorageEnabled(boolean z12) {
        this.mSettings.setDomStorageEnabled(z12);
    }

    public synchronized void setFantasyFontFamily(String str) {
        this.mSettings.setFantasyFontFamily(str);
    }

    public synchronized void setFixedFontFamily(String str) {
        this.mSettings.setFixedFontFamily(str);
    }

    public void setForceDark(int i12) {
    }

    public synchronized void setGeolocationDatabasePath(String str) {
        this.mSettings.setGeolocationDatabasePath(str);
    }

    public synchronized void setGeolocationEnabled(boolean z12) {
        this.mSettings.setGeolocationEnabled(z12);
    }

    public void setHighPriWpkBid(String str) {
        t.a(this.mSettings, "setHighPriWpkBid", new Class[]{String.class}, new Object[]{str});
    }

    public synchronized void setJavaScriptCanOpenWindowsAutomatically(boolean z12) {
        this.mSettings.setJavaScriptCanOpenWindowsAutomatically(z12);
    }

    public synchronized void setJavaScriptEnabled(boolean z12) {
        this.mSettings.setJavaScriptEnabled(z12);
    }

    public synchronized void setLayoutAlgorithm(LayoutAlgorithm layoutAlgorithm) {
        this.mSettings.setLayoutAlgorithm(android.webkit.WebSettings.LayoutAlgorithm.valueOf(layoutAlgorithm.name()));
    }

    public void setLoadWithOverviewMode(boolean z12) {
        this.mSettings.setLoadWithOverviewMode(z12);
    }

    public synchronized void setLoadsImagesAutomatically(boolean z12) {
        this.mSettings.setLoadsImagesAutomatically(z12);
    }

    public void setLowPriWpkBid(String str) {
        t.a(this.mSettings, "setLowPriWpkBid", new Class[]{String.class}, new Object[]{str});
    }

    public void setMediaPlaybackRequiresUserGesture(boolean z12) {
        t.a(this.mSettings, "setMediaPlaybackRequiresUserGesture", new Class[]{Boolean.TYPE}, new Object[]{Boolean.valueOf(z12)});
    }

    public synchronized void setMinimumFontSize(int i12) {
        this.mSettings.setMinimumFontSize(i12);
    }

    public synchronized void setMinimumLogicalFontSize(int i12) {
        this.mSettings.setMinimumLogicalFontSize(i12);
    }

    public void setMixedContentMode(int i12) {
        t.a(this.mSettings, "setMixedContentMode", new Class[]{Integer.TYPE}, new Object[]{Integer.valueOf(i12)});
    }

    public void setNeedInitialFocus(boolean z12) {
        this.mSettings.setNeedInitialFocus(z12);
    }

    @TargetApi(23)
    public void setOffscreenPreRaster(boolean z12) {
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            t.a(this.mSettings, "setOffscreenPreRaster", new Class[]{Boolean.TYPE}, new Object[]{Boolean.valueOf(z12)});
        }
    }

    @Deprecated
    public synchronized void setPluginState(PluginState pluginState) {
        t.a(this.mSettings, "setPluginState", new Class[]{android.webkit.WebSettings.PluginState.class}, new Object[]{android.webkit.WebSettings.PluginState.valueOf(pluginState.name())});
    }

    @Deprecated
    public synchronized void setRenderPriority(RenderPriority renderPriority) {
        Log.w(TAG, "setRenderPriority Deprecated");
    }

    public synchronized void setSansSerifFontFamily(String str) {
        this.mSettings.setSansSerifFontFamily(str);
    }

    public void setSaveFormData(boolean z12) {
        this.mSettings.setSaveFormData(z12);
    }

    @Deprecated
    public void setSavePassword(boolean z12) {
        t.a(this.mSettings, "setSavePassword", new Class[]{Boolean.class}, new Object[]{Boolean.valueOf(z12)});
    }

    public synchronized void setSerifFontFamily(String str) {
        this.mSettings.setSerifFontFamily(str);
    }

    public synchronized void setStandardFontFamily(String str) {
        this.mSettings.setStandardFontFamily(str);
    }

    public synchronized void setSupportMultipleWindows(boolean z12) {
        this.mSettings.setSupportMultipleWindows(z12);
    }

    public void setSupportZoom(boolean z12) {
        this.mSettings.setSupportZoom(z12);
    }

    @TargetApi(14)
    public synchronized void setTextZoom(int i12) {
    }

    @Deprecated
    public void setUseWebViewBackgroundForOverscrollBackground(boolean z12) {
        t.a(this.mSettings, "setUseWebViewBackgroundForOverscrollBackground", new Class[]{Boolean.TYPE}, new Object[]{Boolean.valueOf(z12)});
    }

    public synchronized void setUseWideViewPort(boolean z12) {
        this.mSettings.setUseWideViewPort(z12);
    }

    public synchronized void setUserAgentString(String str) {
        this.mSettings.setUserAgentString(str);
    }

    public synchronized boolean supportMultipleWindows() {
        return this.mSettings.supportMultipleWindows();
    }

    public boolean supportZoom() {
        return this.mSettings.supportZoom();
    }
}
