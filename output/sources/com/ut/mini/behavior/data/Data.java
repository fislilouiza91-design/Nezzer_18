package com.ut.mini.behavior.data;

import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Data implements Serializable {

    @JSONField(name = "d")
    public List<Data> dataList;

    @JSONField(name = "k")
    public String key;

    @JSONField(name = "op")
    public String operator;

    @JSONField(name = MtopJSBridge.MtopJSParam.V)
    public Object value;
}
