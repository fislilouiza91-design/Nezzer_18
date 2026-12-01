package com.lazada.msg.ui.component.messageflow.message.system;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SystemContentPlaceholder implements Serializable {
    private static final long serialVersionUID = 2295190291880212573L;
    public String actionUrlForAZ;
    public boolean bold;

    @JSONField(name = "clickUnknowTip")
    public String clickUnknownTip;
    public String contentForBuyer;
    public String fontColor;
    public JSONObject selectExtraInfo;
    public String selectType;
    public boolean underline;
}
