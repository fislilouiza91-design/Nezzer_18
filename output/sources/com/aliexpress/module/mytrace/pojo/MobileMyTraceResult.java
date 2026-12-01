package com.aliexpress.module.mytrace.pojo;

import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MobileMyTraceResult implements Serializable {

    @Nullable
    public List<MobileMyTraceOneDay> data;

    @Nullable
    public String queryStartRowKey;

    @Nullable
    public Boolean switchStatus;

    @Nullable
    public Integer totalItemNumber;
}
