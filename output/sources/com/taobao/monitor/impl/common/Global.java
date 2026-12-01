package com.taobao.monitor.impl.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import androidx.core.app.a0;
import com.taobao.monitor.logger.DataLoggerUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Global {

    @SuppressLint({"StaticFieldLeak"})
    private static final Global instance = new Global();
    private Context context;
    private Handler frameMetricsHandler;
    private Handler handler;
    private Boolean isDebugPackage;
    private String namespace;
    private String publishType;
    private String ttid;

    private Global() {
    }

    public static Global instance() {
        return instance;
    }

    public Context context() {
        return this.context;
    }

    public Handler frameMetricsHandler() {
        if (this.frameMetricsHandler == null) {
            this.frameMetricsHandler = new Handler(a0.b("APM-FrameMetrics").getLooper());
        }
        return this.frameMetricsHandler;
    }

    public Handler getAsyncUiHandler() {
        return this.handler;
    }

    public String getNamespace() {
        return this.namespace;
    }

    public String getTtid() {
        Context context = this.context;
        if (context == null) {
            return "";
        }
        if (this.ttid == null) {
            int identifier = context.getResources().getIdentifier("ttid", com.ahe.jscore.sdk.render.common.Constants.DefType.DEF_TYPE_STRING, this.context.getPackageName());
            if (identifier <= 0) {
                DataLoggerUtils.log("Global", "can not find valid ttid");
                this.ttid = "";
            } else {
                this.ttid = this.context.getString(identifier);
            }
        }
        return this.ttid;
    }

    public Handler handler() {
        if (this.handler == null) {
            this.handler = new Handler(a0.b("APM-Monitor-Biz").getLooper());
        }
        return this.handler;
    }

    public boolean isDebug() {
        Context context = this.context;
        if (context == null) {
            return false;
        }
        if (this.isDebugPackage == null) {
            this.isDebugPackage = Boolean.valueOf((context.getApplicationInfo().flags & 2) != 0);
        }
        return this.isDebugPackage.booleanValue();
    }

    public boolean isGreyPackage() {
        Context context = this.context;
        if (context == null) {
            return false;
        }
        if (this.publishType == null) {
            int identifier = context.getResources().getIdentifier("publish_type", com.ahe.jscore.sdk.render.common.Constants.DefType.DEF_TYPE_STRING, this.context.getPackageName());
            if (identifier <= 0) {
                DataLoggerUtils.log("Global", "can not find valid publish_type");
                this.publishType = "";
            } else {
                this.publishType = this.context.getString(identifier);
            }
        }
        return "0".equals(this.publishType);
    }

    public Global setContext(Context context) {
        this.context = context;
        return this;
    }

    public void setHandler(Handler handler) {
        this.handler = handler;
    }

    public Global setNamespace(String str) {
        this.namespace = str;
        return this;
    }

    public void setTtid(String str) {
        this.ttid = str;
    }
}
