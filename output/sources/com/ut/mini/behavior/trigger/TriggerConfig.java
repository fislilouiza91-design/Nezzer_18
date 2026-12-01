package com.ut.mini.behavior.trigger;

import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TriggerConfig implements Serializable {

    @JSONField(name = "ena")
    public int enableSample;

    @JSONField(name = "s")
    public List<Scene> sceneList;

    @JSONField(name = "t")
    public long timestamp;

    @JSONField(name = MtopJSBridge.MtopJSParam.V)
    public int version;
}
