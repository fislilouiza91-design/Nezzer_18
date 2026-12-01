package com.aliexpress.android.aeaicart.types.choicebar;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ProgressInfo implements Serializable {

    @Nullable
    @JSONField(name = "currentMoney")
    public JSONObject currentMoney;

    @Nullable
    @JSONField(name = "endColor")
    public String endColor;

    @Nullable
    @JSONField(name = "points")
    public List<PointBean> points;

    @Nullable
    @JSONField(name = "preProgress")
    public String preProgress;

    @Nullable
    @JSONField(name = "progress")
    public String progress;

    @Nullable
    @JSONField(name = "progressBarBgColor")
    public String progressBarBgColor;

    @JSONField(name = "progressFinish")
    public boolean progressFinish;

    @Nullable
    @JSONField(name = "startColor")
    public String startColor;

    @Nullable
    @JSONField(name = "totalMoney")
    public JSONObject totalMoney;

    @Nullable
    @JSONField(name = "type")
    public String type;
}
