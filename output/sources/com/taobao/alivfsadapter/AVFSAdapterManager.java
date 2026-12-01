package com.taobao.alivfsadapter;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import com.taobao.alivfsadapter.appmonitor.AVFSSDKAppMonitorImpl;
import com.taobao.alivfsadapter.database.alidb.AVFSAliDBFactory;
import com.taobao.alivfsadapter.utils.AVFSApplicationUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AVFSAdapterManager {
    private static final String TAG = "AVFSAdapterManager";
    private static volatile AVFSAdapterManager sInstance;
    private Application mApplication;
    private AVFSDBFactory mDBFactory;
    private AVFSSDKAppMonitor mMonitor;
    private volatile boolean mInitialized = false;
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final Runnable mInitRunnable = new Runnable() { // from class: com.taobao.alivfsadapter.AVFSAdapterManager.1
        @Override // java.lang.Runnable
        public void run() {
            synchronized (AVFSAdapterManager.this.mInitRunnable) {
                AVFSAdapterManager.this.ensureInitialized(AVFSApplicationUtils.getApplication(), null, null);
                AVFSAdapterManager.this.mInitRunnable.notify();
            }
        }
    };

    public static synchronized AVFSAdapterManager getInstance() {
        try {
            if (sInstance == null && sInstance == null) {
                sInstance = new AVFSAdapterManager();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sInstance;
    }

    private void initialize(Application application, AVFSSDKAppMonitor aVFSSDKAppMonitor, AVFSDBFactory aVFSDBFactory) {
        this.mApplication = application;
        if (aVFSSDKAppMonitor == null) {
            try {
                this.mMonitor = new AVFSSDKAppMonitorImpl();
            } catch (ClassNotFoundException unused) {
            }
        } else {
            this.mMonitor = aVFSSDKAppMonitor;
        }
        if (aVFSDBFactory == null) {
            this.mDBFactory = new AVFSAliDBFactory();
        } else {
            this.mDBFactory = aVFSDBFactory;
        }
        this.mInitialized = this.mApplication != null;
    }

    public void ensureInitialized(Application application) {
        ensureInitialized(application, null, null);
    }

    public Application getApplication() {
        ensureInitialized();
        Application application = this.mApplication;
        if (application != null) {
            return application;
        }
        throw new RuntimeException("AVFSAdapterManager not initialized!");
    }

    public AVFSSDKAppMonitor getCacheMonitor() {
        ensureInitialized();
        return this.mMonitor;
    }

    public AVFSDBFactory getDBFactory() {
        ensureInitialized();
        AVFSDBFactory aVFSDBFactory = this.mDBFactory;
        if (aVFSDBFactory != null) {
            return aVFSDBFactory;
        }
        throw new RuntimeException("AVFSAdapterManager not initialized!");
    }

    public boolean isInitialized() {
        return this.mInitialized;
    }

    public void ensureInitialized() {
        if (this.mInitialized) {
            return;
        }
        new UnsupportedOperationException();
        ensureInitialized(AVFSApplicationUtils.getApplication(), null, null);
    }

    public synchronized void ensureInitialized(Application application, AVFSSDKAppMonitor aVFSSDKAppMonitor, AVFSDBFactory aVFSDBFactory) {
        if (this.mInitialized) {
            return;
        }
        initialize(application, aVFSSDKAppMonitor, aVFSDBFactory);
    }
}
