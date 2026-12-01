package com.aliexpress.android.placeorder.types.ordertotal;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class UtParams implements Serializable {

    @Nullable
    public Map<String, String> args;

    @Nullable
    public String clickName;

    @Nullable
    public String expName;

    @Nullable
    @JSONField(name = "expired_dialog")
    public String expiredDialog;
}
