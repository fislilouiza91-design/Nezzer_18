package com.alibaba.ut.abtest.push.model;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class WhitelistItem implements Serializable {
    public static final int TYPE_CROWD = 2;
    public static final int TYPE_USER = 1;
    private static final long serialVersionUID = -3649213610831745783L;

    @JSONField(name = "members")
    public Map<String, Map<String, Long>> data;

    @JSONField(name = "type")
    public int type;
}
