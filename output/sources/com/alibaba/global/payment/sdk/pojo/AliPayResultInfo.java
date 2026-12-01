package com.alibaba.global.payment.sdk.pojo;

import android.text.TextUtils;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.agoo.control.data.BaseDO;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AliPayResultInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String SUCCESS = "SUCCESS";

    @JSONField(name = BaseDO.JSON_ERRORCODE)
    public String resultCode;

    @JSONField(name = "resultCodeId")
    public String resultCodeId;

    @JSONField(name = "resultMsg")
    public String resultMsg;

    @JSONField(name = "resultStatus")
    public String resultStatus;

    @JSONField(deserialize = false, serialize = false)
    public boolean isSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-939400760") ? ((Boolean) iSurgeon.surgeon$dispatch("-939400760", new Object[]{this})).booleanValue() : TextUtils.equals(SUCCESS, this.resultCode);
    }
}
