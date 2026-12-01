package com.aliexpress.component.marketing.pojo;

import com.aliexpress.common.apibase.pojo.Amount;
import java.io.Serializable;
import java.util.Date;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class MobileCoupon implements Serializable {
    public boolean acquirable;
    public int acquirableNum;
    public long couponId;
    public Amount denomination;
    public String denominationString;
    public Date endDate;
    public String endTimestamp;
    public Date expireDate;
    public long expireTime;
    public boolean expired;
    public boolean mobileSpecial;
    public Amount orderAmountLimit;
    public String orderAmountLimitString;
    public Date startDate;
    public String startTimestamp;
    public String status;
}
