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
        void invoke(String str, boolean z12, boolean z13);
    }

    private GeolocationPermissions(IGeolocationPermissions iGeolocationPermissions) {
        this.mPermissions = iGeolocationPermissions;
    }

    public static GeolocationPermissions getInstance() throws RuntimeException {
        h.a();
        return getInstance(h.f49405b.get());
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

    private static synchronized GeolocationPermissions getInstance(int i12) throws RuntimeException {
        GeolocationPermissions geolocationPermissions;
        IGeolocationPermissions geolocationPermissions2;
        try {
            if (sInstances == null) {
                sInstances = new HashMap<>();
            }
            geolocationPermissions = sInstances.get(Integer.valueOf(i12));
            if (geolocationPermissions == null) {
                if (com.uc.webview.internal.c.a(i12)) {
                    geolocationPermissions2 = new com.uc.webview.internal.android.b();
                } else {
                    geolocationPermissions2 = com.uc.webview.internal.c.a().getGeolocationPermissions();
                }
                geolocationPermissions = new GeolocationPermissions(geolocationPermissions2);
                sInstances.put(Integer.valueOf(i12), geolocationPermissions);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return geolocationPermissions;
    }
}
