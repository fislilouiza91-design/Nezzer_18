package com.ut.mini.internal;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.widget.k;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import com.ut.mini.module.appstatus.UTAppStatusCallbacks;
import fh.a;
import java.util.HashMap;
import java.util.Map;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RealtimeDebugSwitch implements UTAppStatusCallbacks {
    private static final String DEBUG_DATE = "debug_date";
    private static final String TAG = "RealtimeDebugSwitch";
    private static final String UTRTD_NAME = "UTRealTimeDebug";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int f50336i;

    private void storeRealTimeDebugSharePreference(Map<String, String> map, boolean z12) {
        try {
            SharedPreferences.Editor editorEdit = a.a().f52801a.getSharedPreferences(UTRTD_NAME, 0).edit();
            if (map == null || !z12) {
                editorEdit.putLong(DEBUG_DATE, 0L);
            } else {
                editorEdit.putString("debug_api_url", map.get("debug_api_url"));
                editorEdit.putString("debug_key", map.get("debug_key"));
                editorEdit.putLong(DEBUG_DATE, System.currentTimeMillis());
            }
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        String scheme;
        if (f50336i == 0) {
            Intent intent = activity.getIntent();
            if (intent == null) {
                e.m(TAG, "i", Integer.valueOf(f50336i));
                return;
            }
            Uri data = intent.getData();
            if (data == null || (scheme = data.getScheme()) == null || !scheme.startsWith("ut.")) {
                return;
            }
            e.m(TAG, "scheme", scheme);
            String queryParameter = data.getQueryParameter("debugkey");
            String queryParameter2 = data.getQueryParameter("from");
            if (scheme.startsWith("ut.")) {
                HashMap mapB = k.b("debug_api_url", "https://muvp.alibaba-inc.com/online/UploadRecords.do");
                if (queryParameter == null) {
                    mapB.put("debug_key", "");
                } else {
                    mapB.put("debug_key", queryParameter);
                }
                if (queryParameter2 == null) {
                    mapB.put("from", "");
                } else {
                    mapB.put("from", queryParameter2);
                }
                if (TextUtils.isEmpty(data.getQueryParameter("store"))) {
                    storeRealTimeDebugSharePreference(mapB, false);
                } else {
                    storeRealTimeDebugSharePreference(mapB, true);
                    mapB.put("debug_store", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                }
                mapB.put("debug_sampling_option", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                UTTeamWork.getInstance().turnOnRealTimeDebug(mapB);
            }
        }
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityPaused(Activity activity) {
        f50336i--;
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityResumed(Activity activity) {
        f50336i++;
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchBackground() {
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchForeground() {
    }
}
