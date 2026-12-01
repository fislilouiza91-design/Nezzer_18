package com.alibaba.global.payment.sdk.pojo;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SimpleInputFieldViewData implements Serializable {
    private static final long serialVersionUID = 8425034108416050905L;
    public String initValue;
    public String inputFormat;
    public String inputHint;
    public List<RegexItemData> regexItemDataList;
    public String validateMethod;
}
