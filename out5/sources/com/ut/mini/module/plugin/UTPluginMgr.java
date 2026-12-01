package com.ut.mini.module.plugin;

import android.text.TextUtils;
import java.util.List;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTPluginMgr {
    private static final String TAG = "UTPluginMgr";
    private static UTPluginMgr mInstance;
    private UTPluginConfigMgr mUTPluginConfigMgr = new UTPluginConfigMgr();

    private UTPluginMgr() {
    }

    public static UTPluginMgr getInstance() {
        if (mInstance == null) {
            synchronized (UTPluginMgr.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new UTPluginMgr();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    @Deprecated
    public UTPluginConfigMgr getUTPluginConfigMgr() {
        return this.mUTPluginConfigMgr;
    }

    @Deprecated
    public synchronized void registerPlugin(UTPlugin uTPlugin) {
        this.mUTPluginConfigMgr.registerPlugin(uTPlugin);
    }

    public synchronized void unregisterPlugin(UTPlugin uTPlugin) {
        this.mUTPluginConfigMgr.unregisterPlugin(uTPlugin);
    }

    public synchronized void registerPlugin(UTPlugin uTPlugin, boolean z, List<String> list, List<String> list2) {
        try {
            if (uTPlugin == null) {
                e.i(TAG, new Object[]{"registerPlugin listener is null"});
            } else if (TextUtils.isEmpty(uTPlugin.getPluginName())) {
                e.i(TAG, new Object[]{"registerPlugin listenerName is null"});
            } else {
                uTPlugin.setUTPluginParam(false, z, list, list2);
                registerPlugin(uTPlugin);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
