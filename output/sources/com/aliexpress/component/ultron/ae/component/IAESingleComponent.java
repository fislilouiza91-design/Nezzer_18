package com.aliexpress.component.ultron.ae.component;

import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface IAESingleComponent extends IAEComponent {
    JSONObject getFields();

    @NonNull
    IDMComponent getIDMComponent();

    void setFields(JSONObject jSONObject);
}
