package com.aliexpress.adc.manifest.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SandboxResourceConfigModel implements Serializable {

    @JSONField(name = "enable")
    public Boolean enable;

    @JSONField(name = OfficialTabModelKey.NAMESPACE)
    public String namespace;
}
