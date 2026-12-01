package com.ut.mini.mtop;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class UTMtopConfig implements Serializable {

    @JSONField(name = "k")
    public String key;

    @JSONField(name = "md")
    public String method;

    @JSONField(name = "n")
    public String name;

    @JSONField(name = "c")
    public List<UTMtopPageValue> pageValueList;

    @JSONField(name = "sp")
    public String separator;

    @JSONField(name = "t")
    public List<Integer> targetList;
}
