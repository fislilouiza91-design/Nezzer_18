package com.aliexpress.android.abtest.v2.model;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class NewExperimentItem implements Serializable {

    @Nullable
    @JSONField(name = "c")
    public String component;

    @Nullable
    @JSONField(name = "con")
    public List<NewExperimentCondition> conditions;
    public long id;

    @Nullable
    @JSONField(name = "m")
    public String module;

    @Nullable
    @JSONField(name = "t")
    public String operator;

    @Nullable
    @JSONField(name = "r")
    public NewExperimentResult result;
}
