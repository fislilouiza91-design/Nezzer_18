package com.alibaba.ut.abtest.push;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ABPushConfigData implements Serializable {

    @JSONField(name = "expFile")
    public String expFile;

    @JSONField(name = "expFileMd5")
    public String expFileMd5;

    @JSONField(name = "expVersion")
    public long expVersion;
}
