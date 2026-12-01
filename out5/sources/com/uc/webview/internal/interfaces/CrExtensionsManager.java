package com.uc.webview.internal.interfaces;

import android.webkit.ValueCallback;
import com.uc.webview.base.IExtender;
import com.uc.webview.base.Log;
import com.uc.webview.base.annotations.Api;
import com.uc.webview.base.annotations.Interface;
import com.uc.webview.export.WebView;
import com.uc.webview.export.extension.Sdk2CoreHost;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Interface
public class CrExtensionsManager implements IExtender {

    @Api
    public static final class Instance {
        private static volatile CrExtensionsManager sInstance;

        public static CrExtensionsManager get() {
            if (sInstance != null) {
                return sInstance;
            }
            synchronized (Instance.class) {
                if (sInstance != null) {
                    return sInstance;
                }
                try {
                    Object objInvoke = Sdk2CoreHost.impl().invoke(8, null);
                    if (objInvoke instanceof CrExtensionsManager) {
                        sInstance = (CrExtensionsManager) objInvoke;
                    } else {
                        sInstance = new CrExtensionsManager();
                    }
                } catch (Throwable th) {
                    Log.w("CrExtensionsManager", "get failed", th);
                }
                return sInstance;
            }
        }
    }

    public void doAction(String str, Map<String, Object> map) {
    }

    public CrExtensionInfo[] getAllExtensions(Map<String, Object> map) {
        return new CrExtensionInfo[0];
    }

    public void installCrxExtension(String str, Map<String, Object> map) {
    }

    @Override // com.uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }

    public boolean isEnabled() {
        return false;
    }

    public void notifyActiveWebViewChanged(WebView webView, Map<String, Object> map) {
    }

    public boolean supportFeature(int i) {
        Object objInvoke = invoke(1724422726, new Object[]{Integer.valueOf(i)});
        if (objInvoke == null || !(objInvoke instanceof Boolean)) {
            return false;
        }
        return ((Boolean) objInvoke).booleanValue();
    }

    public void uninstallExtension(String str, Map<String, Object> map) {
    }

    public void getAllExtensions(Map<String, Object> map, ValueCallback<CrExtensionInfo[]> valueCallback) {
        if (valueCallback != null) {
            valueCallback.onReceiveValue(new CrExtensionInfo[0]);
        }
    }
}
