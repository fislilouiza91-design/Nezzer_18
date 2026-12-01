package com.alibaba.aliexpress.android.search.activate.bean;

import androidx.annotation.Keep;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.ActivateTypedBean;
import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class ActivateNativeCellBean extends ActivateTypedBean {
    public Action action;
    public List<JSONObject> activateItems;
    public String demo_String;
    public String guide_trace;
    public String modName;
    public JSONObject nativeName;
    public boolean needExtraTop;
    public String osf;
    public List<JSONObject> querys;
    public String sellerId;
    public JSONObject template;
    public String title;
    public String tppTrace;
    public JSONObject utLogMap;
    public int packUpMaxNumOfRow = 3;
    public int expandMaxNumOfRow = 10;
    public boolean fromCache = true;

    public static class Action implements Serializable {
        public String content;
    }
}
