package com.aliexpress.adc.manifest.model;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AppWorkerModel implements Serializable {
    public String source;
    public String src;
    public String url;
    public boolean prefetch = true;

    @JSONField(name = "enable_scroll_listener")
    public boolean enableScrollListener = false;
}
