package com.taobao.process.interaction.ipc;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.util.Log;
import com.taobao.process.interaction.utils.ProcessUtils;
import com.taobao.process.interaction.utils.log.PLogger;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class IpcCallClientHelper {
    private static final String TAG = "IpcCallClientHelper";
    private ServiceConnection conn;
    private Class serviceClass;
    private Context context = ProcessUtils.getContext();
    private boolean bound = false;
    private int retryTimes = 0;

    public IpcCallClientHelper(Class cls, ServiceConnection serviceConnection) {
        this.serviceClass = cls;
        this.conn = serviceConnection;
    }

    public synchronized boolean bind() {
        if (isBind()) {
            return true;
        }
        PLogger.d(TAG, this.serviceClass.getSimpleName().concat(" bind"));
        Intent intent = new Intent(this.context, (Class<?>) this.serviceClass);
        intent.putExtra(IpcMessageConstants.EXTRA_LPID, ProcessUtils.getLpid());
        intent.putExtra(IpcMessageConstants.EXTRA_PID, ProcessUtils.getPid());
        intent.putExtra(IpcMessageConstants.REQUEST_BIND, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        try {
            try {
                PLogger.d(TAG, "IpcCallClientHelper start service begin!");
                this.context.startService(intent);
                PLogger.d(TAG, "IpcCallClientHelper start service end!");
                this.context.bindService(intent, this.conn, 0);
                return true;
            } catch (Throwable th2) {
                PLogger.e(TAG, "IpcCallClientHelper start service failed!", th2);
                return false;
            }
        } catch (Throwable th3) {
            PLogger.e(TAG, Log.getStackTraceString(th3));
            return false;
        }
    }

    public boolean isBind() {
        return this.bound;
    }

    public void rebind() {
        unbind();
        if (this.retryTimes < 3) {
            PLogger.d(TAG, this.serviceClass.getSimpleName() + " retry bind " + this.retryTimes);
            this.retryTimes = this.retryTimes + 1;
            bind();
        }
    }

    public void setBind(boolean z12) {
        this.bound = z12;
    }

    public void unbind() {
        if (this.bound) {
            this.context.unbindService(this.conn);
            this.bound = false;
        }
    }
}
