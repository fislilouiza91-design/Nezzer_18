package com.aliexpress.module.dispute.api.pojo;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class DisputeDetailResult {
    public static final int VERSION = 1;
    public AppealResult appealResult;
    public String caiNiaoLP;
    public boolean canAppeal;
    public boolean canCancel;
    public boolean canGiveUpReturn;
    public boolean canPickup;
    public boolean canRespond;
    public String disputeBizType;
    public Solution finishedSolution;
    public String flowType;
    public String freeReturnTips;
    public Long id;
    public String initDate;
    public boolean isOverProtection;
    public String judgementResult;
    public List<LogisticsTraceDTO> logisticsTrackTraceDTOList;
    public boolean needCountDown;
    public boolean needReturn;
    public Long parentOrderId;
    public boolean paypalIssue;
    public String paypalReminder;
    public DisputePickupInfo pickupInfo;
    public List<Judgement> platformJudgementList;
    public Long proofCount;
    public List<Proof> proofTopList;
    public boolean reasonCanModify;
    public String reasonText;
    public String reminderAfter;
    public String reminderAfterNextProcess;
    public String reminderBefore;
    public String reminderExtraText;
    public Long reminderTriggerDate;
    public Address returnAddress;
    public String returnItemUrl;
    public LogisticsDTO returnLogisticsDTO;
    public Address returnToBuyerAddress;
    public ShippingInfoView returnToBuyerShippingInfoView;
    public Long sellerAdminId;
    public String sellerAdminName;
    public List<SolutionCard> solutionCardList;
    public String status;
    public String statusText;
    public Long subOrderId;

    public static class ShippingInfoView {
        public String logisticsCompanyName;
        public List<LogisticsTraceDTO> logisticsTrackTraceDTOList;
        public String trackNumber;
    }
}
