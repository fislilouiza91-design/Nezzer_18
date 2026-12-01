package com.aliexpress.android.abtest.v2.model;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.aliexpress.android.abtest.v2.track.NewExperimentTrack;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class NewExperimentResult implements Serializable {

    @JSONField(name = "bt")
    public long beginTime;

    @JSONField(name = "bid")
    public long bucketId;

    @JSONField(name = "et")
    public long endTime;

    @JSONField(name = "rid")
    public long releaseId;

    @Nullable
    @JSONField(name = "t")
    public NewExperimentTrack track;

    @Nullable
    @JSONField(name = MtopJSBridge.MtopJSParam.V)
    public JSONObject variations;
}
