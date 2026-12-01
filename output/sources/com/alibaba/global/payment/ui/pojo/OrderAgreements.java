package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class OrderAgreements implements Serializable {

    @JSONField(name = "content")
    public String content;

    @JSONField(name = "defaultSelected")
    public boolean defaultSelected;

    /* JADX INFO: renamed from: ut, reason: collision with root package name */
    public JSONObject f13447ut;
}
