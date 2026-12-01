package com.ut.mini.behavior.module;

import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ModulesConfig implements Serializable {

    @JSONField(name = "m")
    public List<Module> moduleList;

    @JSONField(name = "t")
    public long timestamp;

    @JSONField(name = MtopJSBridge.MtopJSParam.V)
    public int version;
}
