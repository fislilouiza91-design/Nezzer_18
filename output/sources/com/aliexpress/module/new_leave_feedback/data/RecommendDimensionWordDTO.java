package com.aliexpress.module.new_leave_feedback.data;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class RecommendDimensionWordDTO implements Serializable {
    public ArrayList<String> dimensionWordList;
    public String recommendDimensionWordTip;

    @JSONField(name = "colon")
    public String reviewRecommendSuffix;
}
