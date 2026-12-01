package com.ut.mini.behavior.trigger;

import com.alibaba.fastjson.annotation.JSONField;
import com.ut.mini.behavior.data.Data;
import com.ut.mini.behavior.data.DataType;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Event implements Serializable {

    @JSONField(name = "ds")
    public Data data;

    @JSONField(name = "t")
    public String type = DataType.Event.getValue();
}
