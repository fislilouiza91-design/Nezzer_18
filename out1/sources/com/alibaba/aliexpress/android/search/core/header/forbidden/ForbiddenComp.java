package com.alibaba.aliexpress.android.search.core.header.forbidden;

import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ForbiddenComp implements Serializable {
    public ForbiddenResourceBean resource;
    public String tppTrace;

    public static class ForbiddenAction implements Serializable {
        public String action;
        public String apiname;
        public String apiversion;
        public Map<String, String> params;
        public String title;
    }

    public static class ForbiddenResourceBean implements Serializable {
        public String message;
        public ForbiddenAction negativeAction;
        public JSONObject passThroughInfo;
        public ForbiddenAction positiveAction;
        public String sourceType;
        public String title;
    }
}
