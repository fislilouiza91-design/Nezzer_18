package com.aliexpress.module.placeorder.biz.pickup;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ShippingPickupDTO implements Serializable {

    @Nullable
    public String addTimeTip;

    @JSONField(alternateNames = {"endTimeStamp"}, name = "endTime")
    public long endTime;

    @Nullable
    public String pickupTime;
    public JSONObject pickupTimePageVO;

    @JSONField(alternateNames = {"startTimeStamp"}, name = "startTime")
    public long startTime;

    @JSONField(alternateNames = {"selectTimeUrl"}, name = "timeURL")
    @Nullable
    public String timeURL;

    @Nullable
    public String title;
}
