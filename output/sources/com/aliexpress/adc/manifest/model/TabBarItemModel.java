package com.aliexpress.adc.manifest.model;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class TabBarItemModel implements Serializable {

    @JSONField(name = "active_icon")
    public String activeIcon;
    public String icon;
    public String name;

    @JSONField(name = "path")
    public String pagePath;
}
