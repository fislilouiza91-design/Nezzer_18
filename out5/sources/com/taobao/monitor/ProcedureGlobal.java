package com.taobao.monitor;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.procedure.ModelManager;
import com.taobao.monitor.procedure.ProcedureFactory;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ProcedureGlobal {
    private static final String TAG = "ProcedureGlobal";
    private String abTestTraceIds;
    private IAppLaunchInteractiveListener appLaunchInteractiveListener;
    private Context context;
    private final Handler handler;
    private final HandlerThread handlerThread;

    @SuppressLint({"StaticFieldLeak"})
    private static final ProcedureGlobal instance = new ProcedureGlobal();

    @Keep
    public static final ModelManager PROCEDURE_MANAGER = new ModelManager();

    @Keep
    public static final ProcedureFactory PROCEDURE_FACTORY = new ProcedureFactory();
    private final Map<String, Float> subTaskSample = new HashMap();
    private final Map<String, String> customInfo = new ConcurrentHashMap();

    public interface IAppLaunchInteractiveListener {
        void onLaunchInteractive(int i, int i2, long j, long j2, long j3, long j4);
    }

    private ProcedureGlobal() {
        HandlerThread handlerThread = new HandlerThread("APM-Procedure");
        this.handlerThread = handlerThread;
        handlerThread.start();
        this.handler = new Handler(handlerThread.getLooper());
    }

    public static ProcedureGlobal instance() {
        return instance;
    }

    private static float parseFloat(String str, float f) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return Float.parseFloat(str);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        return f;
    }

    public void addCustomInfo(String str, String str2) {
        this.customInfo.put(str, str2);
    }

    public Context context() {
        return this.context;
    }

    public String getAbTestTraceIds() {
        return this.abTestTraceIds;
    }

    public IAppLaunchInteractiveListener getAppLaunchInteractiveListener() {
        return this.appLaunchInteractiveListener;
    }

    public Map<String, String> getCustomInfo() {
        return this.customInfo;
    }

    public float getSubTaskSample(String str) {
        Float f;
        if (!TextUtils.isEmpty(str) && (f = this.subTaskSample.get(str)) != null && f.floatValue() >= 0.0f && f.floatValue() <= 1.0f) {
            return f.floatValue();
        }
        return 1.0f;
    }

    public Handler handler() {
        return this.handler;
    }

    public HandlerThread handlerThread() {
        return this.handlerThread;
    }

    public void onLaunchInteractive(final int i, final int i2, final long j, final long j2, final long j3, final long j4) {
        Handler handler = this.handler;
        final IAppLaunchInteractiveListener iAppLaunchInteractiveListener = this.appLaunchInteractiveListener;
        if (handler == null || iAppLaunchInteractiveListener == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.taobao.monitor.ProcedureGlobal.1
            @Override // java.lang.Runnable
            public void run() {
                iAppLaunchInteractiveListener.onLaunchInteractive(i, i2, j, j2, j3, j4);
            }
        });
    }

    public void removeCustomInfo(String str) {
        this.customInfo.remove(str);
    }

    public void setAbTestTraceIds(String str) {
        this.abTestTraceIds = str;
    }

    public void setAppLaunchInteractiveListener(IAppLaunchInteractiveListener iAppLaunchInteractiveListener) {
        this.appLaunchInteractiveListener = iAppLaunchInteractiveListener;
    }

    public ProcedureGlobal setContext(Context context) {
        this.context = context;
        return this;
    }

    public void setSubTaskSample(String str) {
        try {
            this.subTaskSample.clear();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String[] strArrSplit = str.split(",");
            if (strArrSplit.length > 0) {
                for (String str2 : strArrSplit) {
                    String[] strArrSplit2 = str2.split(":");
                    if (strArrSplit2.length == 2 && !TextUtils.isEmpty(strArrSplit2[0]) && !TextUtils.isEmpty(strArrSplit2[1])) {
                        this.subTaskSample.put(strArrSplit2[0], Float.valueOf(parseFloat(strArrSplit2[1], 1.0f)));
                        DataLoggerUtils.log(TAG, strArrSplit2[0], strArrSplit2[1]);
                    }
                }
            }
        } catch (Exception e) {
            DataLoggerUtils.log(TAG, "setSubTaskSample error", e.getMessage());
        }
    }
}
