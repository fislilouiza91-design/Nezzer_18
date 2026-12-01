package com.uc.webview.export;

import android.webkit.ValueCallback;
import com.uc.webview.base.annotations.Api;
import com.uc.webview.internal.h;
import com.uc.webview.internal.interfaces.IGeolocationPermissions;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class GeolocationPermissions implements IGeolocationPermissions {
    private static HashMap<Integer, GeolocationPermissions> sInstances;
    private IGeolocationPermissions mPermissions;

    @Api
    public interface Callback {
        void invoke(String str, boolean z, boolean z2);
    }

    private GeolocationPermissions(IGeolocationPermissions iGeolocationPermissions) {
        this.mPermissions = iGeolocationPermissions;
    }

    public static GeolocationPermissions getInstance() throws RuntimeException {
        h.a();
        return getInstance(h.b.get());
    }

    @Override // com.uc.webview.internal.interfaces.IGeolocationPermissions
    public void allow(String str) {
        this.mPermissions.allow(str);
    }

    @Override // com.uc.webview.internal.interfaces.IGeolocationPermissions
    public void clear(String str) {
        this.mPermissions.clear(str);
    }

    @Override // com.uc.webview.internal.interfaces.IGeolocationPermissions
    public void clearAll() {
        this.mPermissions.clearAll();
    }

    @Override // com.uc.webview.internal.interfaces.IGeolocationPermissions
    public void getAllowed(String str, ValueCallback<Boolean> valueCallback) {
        this.mPermissions.getAllowed(str, valueCallback);
    }

    @Override // com.uc.webview.internal.interfaces.IGeolocationPermissions
    public void getOrigins(ValueCallback<Set<String>> valueCallback) {
        this.mPermissions.getOrigins(valueCallback);
    }

    public String toString() {
        return "GeolocationPermissions@" + hashCode() + "[" + this.mPermissions + "]";
    }

    public static GeolocationPermissions getInstance(WebView webView) throws RuntimeException {
        return getInstance(webView.getCurrentViewCoreType());
    }

    private static synchronized GeolocationPermissions getInstance(int i) throws RuntimeException {
        GeolocationPermissions geolocationPermissions;
        IGeolocationPermissions geolocationPermissions2;
        try {
            if (sInstances == null) {
                sInstances = new HashMap<>();
            }
            geolocationPermissions = sInstances.get(Integer.valueOf(i));
            if (geolocationPermissions == null) {
                if (com.uc.webview.internal.c.a(i)) {
                    geolocationPermissions2 = new com.uc.webview.internal.android.b();
                } else {
                    geolocationPermissions2 = com.uc.webview.internal.c.a().getGeolocationPermissions();
                }
                geolocationPermissions = new GeolocationPermissions(geolocationPermissions2);
                sInstances.put(Integer.valueOf(i), geolocationPermissions);
            }
        } catch (Throwable th) {
            throw th;
        }
        return geolocationPermissions;
    }
}
