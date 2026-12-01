package com.aliexpress.module.dispute.api.pojo;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class QueryModifyReasonResult {
    public boolean canFree;
    public boolean canItalyLocalFreeReturn;
    public String canShowReceivedOrders;
    public String errorCode;
    public String proofGuideUrl;
    public long reasonIdOld;
    public List<ReasonTypeAndReason> reasonMap;
    public List<ReasonType> reasonTypeListNotReceived;
    public List<ReasonType> reasonTypeListReceived;
    public String refundAmountMaxValue;
    public String refundAmountMinValue;
    public String refundCurrencyCode;
}
