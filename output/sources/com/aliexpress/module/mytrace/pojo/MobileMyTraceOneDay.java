package com.aliexpress.module.mytrace.pojo;

import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MobileMyTraceOneDay implements Serializable {
    public Integer itemNumber;

    @Nullable
    public List<MobileMyTraceItemVo> myTraceItemList;

    @Nullable
    public String strViewDate;
}
