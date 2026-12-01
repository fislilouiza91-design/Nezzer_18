package com.aliexpress.android.abtest.v2.model;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ExperimentServerTrackPO implements Serializable {
    private static final long serialVersionUID = -3300734741556496704L;

    @JSONField(name = "bucketId")
    public long bucketId;

    @JSONField(name = "component")
    public String component;

    @JSONField(name = "experimentId")
    public long experimentId;

    @JSONField(name = "module")
    public String module;

    @JSONField(name = "releaseId")
    public long releaseId;

    @JSONField(name = "trackConfigs")
    public String trackConfigs;

    @JSONField(name = "type")
    public String type;
}
