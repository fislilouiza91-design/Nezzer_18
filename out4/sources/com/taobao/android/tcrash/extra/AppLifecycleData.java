package com.taobao.android.tcrash.extra;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.o;
import aq0.a0;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.analysis.v3.Constants;
import com.taobao.android.tcrash.log.Logger;
import com.taobao.android.tcrash.scheduler.Schedulers;
import com.taobao.android.tcrash.utils.MemReader;
import com.taobao.android.tcrash.utils.MemoryTracker;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AppLifecycleData implements Application.ActivityLifecycleCallbacks {
    private final DataListener mDataListener;
    private int mStartCount;

    public interface DataListener {
        void keyValue(String str, String str2);
    }

    public static class DataTask implements Runnable {
        private static final String KEY_PRE = "track";
        private static final int MAX_COUNT = 64;
        private static int sGlobalCount;
        private static int sGlobalIndex;
        private final Context context;
        private int index;
        private final String mHeader;
        private final DataListener mListener;
        private int myCount;

        public DataTask(Context context, String str, DataListener dataListener) {
            this.context = context;
            this.mHeader = str;
            this.mListener = dataListener;
            int i = sGlobalIndex;
            sGlobalIndex = i + 1;
            this.index = i & 63;
            int i2 = sGlobalCount;
            sGlobalCount = i2 + 1;
            this.myCount = i2;
        }

        @TargetApi(23)
        private String getMemoryInfoAbove23(Debug.MemoryInfo memoryInfo) {
            return memoryInfo != null ? String.format("totalPss:%d, dalvikPss:%d, nativePss:%d, graphics:%d", Integer.valueOf(memoryInfo.getTotalPss() >> 10), Integer.valueOf(memoryInfo.dalvikPss >> 10), Integer.valueOf(memoryInfo.nativePss >> 10), Integer.valueOf(Integer.parseInt(o.c(memoryInfo)) >> 10)) : "";
        }

        private String getMemoryInfoBelow23(Debug.MemoryInfo memoryInfo) {
            return memoryInfo != null ? String.format("totalPss:%d, dalvikPss:%d, nativePss:%d", Integer.valueOf(memoryInfo.getTotalPss() >> 10), Integer.valueOf(memoryInfo.dalvikPss >> 10), Integer.valueOf(memoryInfo.nativePss >> 10)) : "";
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Debug.MemoryInfo memoryInfo = MemoryTracker.getMemoryInfo(this.context);
                StringBuilder sb = new StringBuilder(this.mHeader);
                sb.append(" ");
                sb.append(Build.VERSION.SDK_INT >= 23 ? getMemoryInfoAbove23(memoryInfo) : getMemoryInfoBelow23(memoryInfo));
                sb.append(" ");
                sb.append(MemReader.readMemContent());
                String string = sb.toString();
                this.mListener.keyValue("track_" + this.index, this.myCount + Constants.Symbol.COLON + string);
            } catch (Throwable th) {
                Logger.printThrowable(th);
            }
        }
    }

    public AppLifecycleData(DataListener dataListener) {
        if (dataListener == null) {
            Logger.throwException(new IllegalArgumentException("caught is null"));
        }
        this.mDataListener = dataListener;
    }

    @TargetApi(14)
    private void appendActivityInfo(Activity activity, String str, String str2) {
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("hh:mm:ss");
        String simpleName = activity.getClass().getSimpleName();
        String str3 = simpleDateFormat.format(date);
        StringBuilder sb = new StringBuilder();
        sb.append(simpleName);
        sb.append("_");
        sb.append(str);
        sb.append(", data:");
        sb.append(str2);
        Schedulers.with(new DataTask(activity, a0.b(sb, AVFSCacheConstants.COMMA_SEP, str3), this.mDataListener)).workOn(Schedulers.sScheduler).schedule();
    }

    private String getIntentDataUrl(Intent intent) {
        String dataString = intent != null ? intent.getDataString() : null;
        return dataString != null ? dataString : "null";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        Logger.d("onActivityCreated：".concat(activity.getClass().getName()), new Object[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
        Logger.d("onActivityDestroyed：".concat(activity.getClass().getName()), new Object[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
        Logger.d("onActivityPaused：".concat(activity.getClass().getName()), new Object[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
        Logger.d("onActivityResumed：".concat(activity.getClass().getName()), new Object[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        Logger.d("onActivitySaveInstanceState：".concat(activity.getClass().getName()), new Object[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
        Logger.d("onActivityStarted：".concat(activity.getClass().getName()), new Object[0]);
        this.mStartCount++;
        String intentDataUrl = getIntentDataUrl(activity.getIntent());
        if (this.mStartCount == 1) {
            Logger.d("nativeSetForeground foreground", new Object[0]);
            this.mDataListener.keyValue(com.taobao.android.tcrash.config.Constants.FOREGROUND, String.valueOf(true));
            appendActivityInfo(activity, "onForeground", intentDataUrl);
        } else {
            appendActivityInfo(activity, "onStart", intentDataUrl);
        }
        this.mDataListener.keyValue(com.taobao.android.tcrash.config.Constants.CONTROLLER, activity.getClass().getName());
        this.mDataListener.keyValue("last_page_url", intentDataUrl);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
        Logger.d("onActivityStopped：".concat(activity.getClass().getName()), new Object[0]);
        this.mStartCount--;
        Intent intent = activity.getIntent();
        String dataString = intent != null ? intent.getDataString() : null;
        if (dataString == null) {
            dataString = "null";
        }
        if (this.mStartCount != 0) {
            appendActivityInfo(activity, "onStop", dataString);
            return;
        }
        Logger.d("nativeSetForeground background", new Object[0]);
        this.mDataListener.keyValue(com.taobao.android.tcrash.config.Constants.FOREGROUND, String.valueOf(false));
        appendActivityInfo(activity, "onBackground", dataString);
    }
}
