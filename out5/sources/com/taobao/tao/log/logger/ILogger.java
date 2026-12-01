package com.taobao.tao.log.logger;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;
import com.aliexpress.android.aeflash.monitor.b;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class ILogger {

    @JSONField(name = "data")
    protected Map<String, String> data = null;

    public Map<String, String> getData() {
        return this.data;
    }

    public abstract void log();

    public void log(Executor executor) {
        if (executor != null) {
            executor.execute(new b(this, 4));
        }
    }

    public String toString() {
        return JSON.toJSONString(this);
    }
}
