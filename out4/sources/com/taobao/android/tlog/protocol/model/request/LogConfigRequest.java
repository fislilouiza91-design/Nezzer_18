package com.taobao.android.tlog.protocol.model.request;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.facebook.AuthenticationTokenClaims;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.android.tlog.protocol.Constants;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.request.base.Logger;
import com.taobao.android.tlog.protocol.model.request.base.RollingFileAppender;
import com.taobao.android.tlog.protocol.model.request.base.RollingPolicy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class LogConfigRequest {
    private String TAG = "TLOG.Protocol.LogConfigRequest";
    public Map<String, RollingFileAppender> appenders;
    public Boolean destroy;
    public Boolean enable;
    public String level;
    public Map<String, Logger> loggers;
    public String module;

    private Map<String, RollingFileAppender> appendersParse(JSONObject jSONObject) {
        HashMap map = new HashMap();
        for (Map.Entry entry : jSONObject.entrySet()) {
            String str = (String) entry.getKey();
            JSONObject jSONObject2 = (JSONObject) entry.getValue();
            RollingFileAppender rollingFileAppender = new RollingFileAppender();
            if (jSONObject2 != null) {
                if (jSONObject2.containsKey(Constants.KEY_FILE_NAME)) {
                    rollingFileAppender.fileName = jSONObject2.getString(Constants.KEY_FILE_NAME);
                }
                if (jSONObject2.containsKey("filePattern")) {
                    rollingFileAppender.filePattern = jSONObject2.getString("filePattern");
                }
                if (jSONObject2.containsKey(FirebaseAnalytics.Param.LEVEL)) {
                    rollingFileAppender.level = jSONObject2.getString(FirebaseAnalytics.Param.LEVEL);
                }
                if (jSONObject2.containsKey(AuthenticationTokenClaims.JSON_KEY_NAME)) {
                    rollingFileAppender.name = jSONObject2.getString(AuthenticationTokenClaims.JSON_KEY_NAME);
                }
                if (jSONObject2.containsKey("pattern")) {
                    rollingFileAppender.pattern = jSONObject2.getString("pattern");
                }
                if (jSONObject2.containsKey("rollingPolicy")) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("rollingPolicy");
                    RollingPolicy rollingPolicy = new RollingPolicy();
                    if (jSONObject3.containsKey("maxHistory")) {
                        rollingPolicy.maxHistory = jSONObject3.getInteger("maxHistory").intValue();
                    }
                    if (jSONObject3.containsKey("totalSizeCap")) {
                        rollingPolicy.totalSizeCap = jSONObject3.getString("totalSizeCap");
                    }
                    rollingFileAppender.rollingPolicy = rollingPolicy;
                }
                map.put(str, rollingFileAppender);
            }
        }
        return map;
    }

    private Map<String, Logger> loggerParse(JSONObject jSONObject) {
        HashMap map = new HashMap();
        for (Map.Entry entry : jSONObject.entrySet()) {
            String str = (String) entry.getKey();
            JSONObject jSONObject2 = (JSONObject) entry.getValue();
            Logger logger = new Logger();
            if (jSONObject2 != null) {
                if (jSONObject2.containsKey("appender")) {
                    logger.appender = jSONObject2.getString("appender");
                }
                if (jSONObject2.containsKey(FirebaseAnalytics.Param.LEVEL)) {
                    logger.level = jSONObject2.getString(FirebaseAnalytics.Param.LEVEL);
                }
                if (jSONObject2.containsKey("module")) {
                    logger.module = jSONObject2.getString("module");
                }
                if (jSONObject2.containsKey("tag")) {
                    logger.tag = jSONObject2.getString("tag");
                }
            }
            map.put(str, logger);
        }
        return map;
    }

    public void parse(JSON json, CommandInfo commandInfo) throws Exception {
        JSONObject jSONObject = (JSONObject) json;
        if (jSONObject.containsKey("enable")) {
            this.enable = jSONObject.getBoolean("enable");
        }
        if (jSONObject.containsKey("destroy")) {
            this.destroy = jSONObject.getBoolean("destroy");
        }
        if (jSONObject.containsKey(FirebaseAnalytics.Param.LEVEL)) {
            this.level = jSONObject.getString(FirebaseAnalytics.Param.LEVEL);
        }
        if (jSONObject.containsKey("module")) {
            this.module = jSONObject.getString("module");
        }
        if (jSONObject.containsKey("appenders")) {
            this.appenders = appendersParse(jSONObject.getJSONObject("appenders"));
        }
        if (jSONObject.containsKey("loggers")) {
            this.loggers = loggerParse(jSONObject.getJSONObject("loggers"));
        }
    }
}
