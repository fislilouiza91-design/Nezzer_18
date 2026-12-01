package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.abilitykit.ability.ModalAbility;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class VerifyOtpFieldData implements Serializable {

    @JSONField(name = "canRetry")
    public boolean canRetry;

    @JSONField(name = ModalAbility.API_CONFIRM)
    public String confirm;

    @JSONField(name = "ConfirmButton")
    public ConfirmButton confirmButton;

    @JSONField(name = "content")
    public String content;

    @JSONField(name = "countDown")
    public int countDown;

    @JSONField(name = "errorMessage")
    public String errorMessage;

    @JSONField(name = "otpTxtInput")
    public String otpTxtInput;

    @JSONField(name = "pmntId")
    public String pmntId;

    @JSONField(name = "title")
    public String title;

    /* JADX INFO: renamed from: ut, reason: collision with root package name */
    @JSONField(name = "ut")
    public JSONObject f13450ut;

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
