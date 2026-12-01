package com.taobao.tlog.adapter;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.tao.log.TLog;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.statistics.ITLogStatistics;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.utils.TLogThreadPool;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTHitBuilders;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TLogDataStatistics implements ITLogStatistics {
    private static final String TAG = "TLogDataStatistics";
    private static final String TLOG_ERROR_EVENT = "TLOG_ERROR";
    private static final String TLOG_MODULE = "TLOG_STATISTICS";
    private Context mContext;

    public TLogDataStatistics(Context context) {
        this.mContext = context;
    }

    private void commitUploadEventToDP2(String str, Map<String, String> map) {
        try {
            if (str.startsWith("ut_tlog_file_upload_") || str.startsWith("ut_tlog_arup_")) {
                StringBuilder sb = new StringBuilder();
                sb.append("event=");
                sb.append(str);
                sb.append(";");
                sb.append("ts=");
                sb.append(System.currentTimeMillis());
                sb.append(";");
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        sb.append(entry.getKey());
                        sb.append("=");
                        sb.append(entry.getValue());
                        sb.append(";");
                    }
                }
                AppMonitor.Alarm.commitSuccess(TLOG_MODULE, "TLOG_UPLOAD", sb.toString());
            }
        } catch (Exception unused) {
        }
    }

    private void countErrorToDP2(@NonNull final String str, @Nullable Map<String, String> map) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("event=");
            sb.append(str);
            sb.append(";");
            sb.append("ts=");
            sb.append(System.currentTimeMillis());
            sb.append(";");
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    sb.append(entry.getKey());
                    sb.append("=");
                    sb.append(entry.getValue());
                    sb.append(";");
                }
            }
            final String string = sb.toString();
            TLogThreadPool.getInstance().execute(new Runnable() { // from class: com.taobao.tlog.adapter.TLogDataStatistics.1
                @Override // java.lang.Runnable
                public void run() {
                    AppMonitor.Counter.commit(TLogDataStatistics.TLOG_MODULE, TLogDataStatistics.TLOG_ERROR_EVENT, string, 1.0d);
                    TLog.loge(TLogConstant.MODEL, TLogDataStatistics.TAG, "TLOG_ERROR: event=" + str + ", content=" + string);
                }
            });
        } catch (Exception unused) {
        }
    }

    private void fileSizeEventToDP2(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(entry.getValue());
                sb.append(";");
            }
        }
        new StringBuilder("TLog fileSizeEventToDP2: data=").append(map != null ? sb.toString() : "");
        AppMonitor.Alarm.commitSuccess(TLOG_MODULE, "TLOG_FILE", sb.toString());
    }

    @Override // com.taobao.tao.log.statistics.ITLogStatistics
    public void event(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TLogEventConst.UT_TLOG_FILE_SIZE.equals(str)) {
            fileSizeEventToDP2(map);
            return;
        }
        if (TLogEventConst.isDP2Event(str)) {
            countErrorToDP2(str, map);
            return;
        }
        UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(str);
        uTCustomHitBuilder.setEventPage(TLOG_MODULE);
        uTCustomHitBuilder.setProperty("ts", String.valueOf(System.currentTimeMillis()));
        if (map != null) {
            uTCustomHitBuilder.setProperties(map);
        }
        UTAnalytics.getInstance().getDefaultTracker().send(uTCustomHitBuilder.build());
        String string = map == null ? "" : map.toString();
        StringBuilder sb = new StringBuilder("tlog_ut: eventName=");
        sb.append(str);
        sb.append(", data=");
        sb.append(string);
        commitUploadEventToDP2(str, map);
    }
}
