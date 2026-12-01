package com.taobao.alivfsadapter;

import android.app.Application;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class InitAVFS implements Serializable {
    public void init(Application application, HashMap<String, Object> map) {
        AVFSAdapterManager.getInstance().ensureInitialized(application);
    }
}
