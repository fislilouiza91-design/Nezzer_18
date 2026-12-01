package com.aliexpress.detailbase.data.pojo;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class TagItem implements Serializable {

    @Nullable
    public String actionTarget;

    @Nullable
    public String backgroundColor;

    @Nullable
    public List<IconItem> elementList;

    @Nullable
    public JSONObject extInfo;
}
