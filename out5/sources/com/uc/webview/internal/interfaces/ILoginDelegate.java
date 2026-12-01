package com.uc.webview.internal.interfaces;

import android.webkit.ValueCallback;
import com.uc.webview.base.IExtender;
import com.uc.webview.base.Log;
import com.uc.webview.base.annotations.Api;
import com.uc.webview.export.extension.Sdk2CoreHost;
import java.util.HashMap;
import java.util.Vector;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class ILoginDelegate implements IExtender {

    @Api
    public static final class Instance {
        private static volatile ILoginDelegate sInstance;

        public static ILoginDelegate get() {
            return sInstance;
        }

        public static void set(ILoginDelegate iLoginDelegate) {
            try {
                Sdk2CoreHost.impl().setLoginDelegate(iLoginDelegate);
                sInstance = iLoginDelegate;
            } catch (Throwable th) {
                Log.w("LoginDelegate", "set failed", th);
            }
        }
    }

    @Override // com.uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }

    public void onAddLogin(HashMap map) {
    }

    public void onGetLogins(HashMap map, ValueCallback<Vector<HashMap<String, String>>> valueCallback) {
        valueCallback.onReceiveValue(null);
    }

    public void onRemoveLogin(HashMap map) {
    }

    public void onUpdateLogin(HashMap map) {
    }
}
