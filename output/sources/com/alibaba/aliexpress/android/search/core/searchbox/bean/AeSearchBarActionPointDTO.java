package com.alibaba.aliexpress.android.search.core.searchbox.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class AeSearchBarActionPointDTO implements Serializable {
    public JSONObject carouselGroup;
    public String color;
    public String commandAction;
    public String discoverySearchAction;
    public ImageBean image;
    public String placeholder;
    public String protocolType;
    public String query;
    public String searchAction;
    public String searchQuery;

    @JSONField(name = "shading_text_style")
    public ShaddingTextStyle shaddingTextStyle;
    public CommonTraceInfo traceInfo;
    public boolean fromCache = true;
    public boolean fromMemoryCache = false;
    public DisplayFeature displayFeatures = new DisplayFeature();
}
