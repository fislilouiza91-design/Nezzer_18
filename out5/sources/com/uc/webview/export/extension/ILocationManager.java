package com.uc.webview.export.extension;

import android.location.LocationListener;
import com.uc.webview.base.Log;
import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public interface ILocationManager {

    @Api
    public static final class Instance {
        public static void set(ILocationManager iLocationManager) {
            try {
                Sdk2CoreHost.impl().setLocationManager(iLocationManager);
            } catch (Throwable th) {
                Log.w("ILocationManager", "set failed", th);
            }
        }
    }

    void removeUpdates(LocationListener locationListener);

    void requestLocationUpdates(String str, long j, float f, LocationListener locationListener);

    void requestLocationUpdatesWithUrl(String str, long j, float f, LocationListener locationListener, String str2);
}
