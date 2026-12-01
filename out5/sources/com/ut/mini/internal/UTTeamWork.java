package com.ut.mini.internal;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.analytics.IAnalytics;
import com.ta.utdid2.device.UTDevice;
import com.ut.mini.UTAnalytics;
import com.ut.mini.exposure.ExposureUtils;
import com.ut.mini.exposure.TrackerManager;
import fh.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ph.e;
import ph.l;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTTeamWork {
    private static final String TAG = "UTTeamWork";
    private static UTTeamWork s_instance;
    private List<H5JSCallback> callbacks = new ArrayList();

    public interface H5JSCallback {
        void onH5JSCall(Object obj, Map<String, String> map);
    }

    public static synchronized UTTeamWork getInstance() {
        try {
            if (s_instance == null) {
                s_instance = new UTTeamWork();
            }
        } catch (Throwable th) {
            throw th;
        }
        return s_instance;
    }

    public void clearHost4Https(Context context) {
        if (context == null) {
            return;
        }
        l.b(context, "utanalytics_https_host", (String) null);
    }

    public void clearHost4TimeAdjustService(Context context) {
        if (context == null) {
            return;
        }
        l.b(context, "time_adjust_host", (String) null);
    }

    public void clearHostPort4Http(Context context) {
        if (context == null) {
            return;
        }
        l.b(context, "http_host", (String) null);
    }

    public void clearHostPort4Tnet(Context context) {
        if (context == null) {
            return;
        }
        l.b(context, "utanalytics_tnet_host_port", (String) null);
    }

    public void clearHostPort4TnetIpv6(Context context) {
        if (context == null) {
            return;
        }
        l.b(context, "utanalytics_tnet_host_port_ipv6", (String) null);
    }

    public void clearIgnoreTagForExposureView(View view) {
        ExposureUtils.clearIgnoreTagForExposureView(view);
    }

    public void clearStaticHostPort4Tnet(Context context) {
        if (context == null) {
            return;
        }
        l.b(context, "utanalytics_static_tnet_host_port", (String) null);
    }

    public void clearViewGroupTagForExposureView(View view) {
        ExposureUtils.clearViewGroupTagForExposureView(view);
    }

    public void closeAuto1010Track() {
        a.a().b = true;
    }

    public void dispatchH5JSCall(Object obj, Map<String, String> map) {
        int size = this.callbacks.size();
        for (int i = 0; i < size; i++) {
            this.callbacks.get(i).onH5JSCall(obj, map);
        }
    }

    public void dispatchLocalHits() {
        UTAnalytics.getInstance().dispatchLocalHits();
    }

    public ExposureViewHandle getExposureViewHandler(Activity activity) {
        return TrackerManager.getInstance().getExposureViewHandle();
    }

    public String getUtsid() {
        String value;
        Context context = a.a().a;
        if (context != null) {
            try {
                IAnalytics iAnalytics = AnalyticsMgr.b;
                if (iAnalytics == null) {
                    value = null;
                } else {
                    try {
                        value = iAnalytics.getValue("session_timestamp");
                    } catch (Exception unused) {
                        value = null;
                    }
                }
                if (!m.e(value)) {
                    long j = Long.parseLong(value);
                    String str = a.a().c;
                    String utdid = UTDevice.getUtdid(context);
                    if (!m.e(str) && !m.e(utdid)) {
                        return utdid + "_" + str + "_" + j;
                    }
                }
            } catch (Exception e) {
                e.l("", e, new Object[0]);
            }
        }
        return null;
    }

    public void initialized() {
    }

    public void registerExposureViewHandler(ExposureViewHandle exposureViewHandle) {
        TrackerManager.getInstance().registerExposureViewHandler(exposureViewHandle);
    }

    public void registerH5JSCallback(H5JSCallback h5JSCallback) {
        if (h5JSCallback == null || this.callbacks.contains(h5JSCallback)) {
            return;
        }
        this.callbacks.add(h5JSCallback);
    }

    public void saveCacheDataToLocal() {
        UTAnalytics.getInstance().saveCacheDataToLocal();
    }

    public void setExposureTagForWeex(View view) {
        ExposureUtils.setExposureForWeex(view);
    }

    public void setHost4Https(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        l.b(context, "utanalytics_https_host", str);
    }

    public void setHost4TimeAdjustService(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        l.b(context, "time_adjust_host", str);
    }

    public void setHostPort4Http(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        l.b(context, "http_host", str);
    }

    public void setHostPort4Tnet(Context context, String str, int i) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        l.b(context, "utanalytics_tnet_host_port", str + ":" + i);
    }

    public void setHostPort4TnetIpv6(Context context, String str, int i) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        l.b(context, "utanalytics_tnet_host_port_ipv6", str + ":" + i);
    }

    public void setIgnoreTagForExposureView(View view) {
        ExposureUtils.setIgnoreTagForExposureView(view);
    }

    public void setStaticHostPort4Tnet(Context context, String str, int i) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        l.b(context, "utanalytics_static_tnet_host_port", str + ":" + i);
    }

    public void setToAliyunOsPlatform() {
        UTAnalytics.getInstance().setToAliyunOsPlatform();
    }

    public void setViewGroupTagForExposureView(View view) {
        ExposureUtils.setViewGroupTagForExposureView(view);
    }

    public boolean startExpoTrack(Activity activity) {
        return TrackerManager.getInstance().addToTrack(activity);
    }

    public boolean stopExpoTrack(Activity activity) {
        return TrackerManager.getInstance().removeToTrack(activity);
    }

    public void turnOffRealTimeDebug() {
        e.g();
        UTAnalytics.getInstance().turnOffRealTimeDebug();
    }

    public void turnOnRealTimeDebug(Map<String, String> map) {
        e.f(TAG, new Object[]{"", map.entrySet().toArray()});
        UTAnalytics.getInstance().turnOnRealTimeDebug(map);
    }

    public void unRegisterExposureViewHandler(ExposureViewHandle exposureViewHandle) {
        TrackerManager.getInstance().unRegisterExposureViewHandler(exposureViewHandle);
    }

    public void unRegisterH5JSCallback(H5JSCallback h5JSCallback) {
        if (h5JSCallback == null) {
            return;
        }
        this.callbacks.remove(h5JSCallback);
    }
}
