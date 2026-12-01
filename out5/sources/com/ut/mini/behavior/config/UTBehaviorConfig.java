package com.ut.mini.behavior.config;

import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import com.ut.mini.behavior.module.ModulesConfig;
import com.ut.mini.behavior.trigger.TriggerConfig;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTBehaviorConfig implements Serializable {

    @JSONField(name = "module")
    public ModulesConfig modulesConfig;

    @JSONField(name = "t")
    public long timestamp;

    @JSONField(name = "trigger")
    public TriggerConfig triggerConfig;

    @JSONField(name = MtopJSBridge.MtopJSParam.V)
    public int v;
}
