package com.aliexpress.module.settings.safefilter;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class InputValidationRule implements Serializable {
    public static final String TYPE_LENGTH = "length";
    public static final String TYPE_REGEXP = "regexp";
    public static final String TYPE_REQUIRED = "required";
    private static final long serialVersionUID = 1;

    @JSONField(name = "errorCode")
    public String errorCode;

    @JSONField(name = "errorMsg")
    public String errorMsg;

    @JSONField(name = "maxLength")
    public int maxLength;

    @JSONField(name = "minLength")
    public int minLength;

    @JSONField(name = "pattern")
    public String pattern;

    @JSONField(name = "type")
    public String type;
}
