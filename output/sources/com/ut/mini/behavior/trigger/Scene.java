package com.ut.mini.behavior.trigger;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Scene implements Serializable {

    @JSONField(name = "c")
    public String condition;

    @JSONField(name = "ena")
    public int enableSample;

    @JSONField(name = "e")
    public Event event;

    @JSONField(name = "n")
    public String name;
}
