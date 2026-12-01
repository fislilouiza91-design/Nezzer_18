package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class VerifyPasswordFieldData implements Serializable {

    @JSONField(name = "ConfirmButton")
    public ConfirmButton confirmButton;

    @JSONField(name = "content")
    public String content;

    @JSONField(name = "errorMessage")
    public String errorMessage;

    @JSONField(name = "keyboardType")
    public String keyboardType;

    @JSONField(name = "pmntId")
    public String pmntId;

    @JSONField(name = ExchangeTokenInfoV2.REQUIRED_KEY_RSA_PUBLIC_KEY)
    public String rsaPublicKey;

    @JSONField(name = "salt")
    public String salt;

    @JSONField(name = "title")
    public String title;

    @JSONField(name = "ut")
    public JSONObject ut;

    public static class ConfirmButton implements Serializable {

        @JSONField(name = "safeIcon")
        public String safeIcon;

        @JSONField(name = "safeText")
        public String safeText;

        @JSONField(name = "style")
        public String style;

        @JSONField(name = "text")
        public String text;
    }
}
