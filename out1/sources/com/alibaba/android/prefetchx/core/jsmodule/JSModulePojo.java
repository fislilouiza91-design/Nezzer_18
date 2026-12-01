package com.alibaba.android.prefetchx.core.jsmodule;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.io.Serializable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class JSModulePojo implements Serializable {
    public static final String LOAD = "load";
    public static final String UNLOAD = "unload";
    private static final long serialVersionUID = -8515422880909618195L;

    @Nullable
    public transient WeakReference<a> callback;
    public transient String cdnComobPrefix;
    public transient String cdnComobUrl;
    public String key = null;
    public String name = null;
    public String version = null;
    public String url = "https://h5.m.taobao.com/prefetchx_mock";

    @Nullable
    public String jsModuleUrl = null;

    @Nullable
    public String jsModule = null;
    public Long lastModified = null;
    public String action = LOAD;

    public interface a {
        void a();
    }

    public String getKey() {
        if (!TextUtils.isEmpty(this.key)) {
            return this.key;
        }
        return this.name + "@" + this.version;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("JSModulePojo [name:");
        sb2.append(this.name);
        sb2.append(" version:");
        sb2.append(this.version);
        sb2.append("] action:");
        sb2.append(this.action);
        sb2.append(" ");
        if (!TextUtils.isEmpty(this.jsModuleUrl)) {
            sb2.append(" jsModuleUrl:");
            sb2.append(this.jsModuleUrl);
        }
        return sb2.toString();
    }
}
