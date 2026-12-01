package com.aliexpress.module.myorder.service.pojo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class OrderStatistics {
    public AccountBanner bottomBanner;
    public Entrances entrances;
    public OrderStatusNum orderStatusNum;
    public AccountBanner topBanner;

    public static class Entrances {
        public Boolean allowTempUserLogout;
        public Boolean creditCardEntrance;
        public Boolean giftCardRecordEntrance;
        public Boolean phoneRechargeOrderEntrance;
        public Boolean voucherOrderEntrance;
    }

    public static class OrderStatusNum {
        public Integer aeCompletedOrders;
        public Integer aeFrozenOrders;
        public Integer aeGroupOrders;
        public Integer aeInCancelOrders;
        public Integer aeIssueOrders;
        public Integer aePartSendGoodsOrders;
        public Integer aeUnconfirmedPaymentOrders;
        public Integer aeVerifyingOrders;
        public Integer aeWaitBuyerAcceptGoodsOrders;
        public Integer aeWaitBuyerFeedbackOrders;
        public Integer aeWaitPaymentOrders;
        public Integer aeWaitSellerSendGoodsOrders;
        public Integer aerActiveFmcgOrders;
        public Integer aerFmcgOrders;
        public String fmcgOrdersUrl;
    }
}
