package com.aliexpress.module.feedback_v2.pojo;

import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ProductEvaluationItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int VOTE_NO = 2;
    public static final int VOTE_NONE = 0;
    public static final int VOTE_YES = 1;
    public String aigc;
    public boolean anonymous;
    public String buyerAddFbContent;
    public String buyerAddFbDate;
    public Integer buyerAddFbDays;
    public ArrayList<String> buyerAddFbImages;
    public String buyerAddFbSellerReplyContent;
    public String buyerAddFbSellerReplyDate;
    public String buyerAddFbSellerReplyTranslation;
    public ArrayList<String> buyerAddFbThumbnails;
    public String buyerAddFbTranslation;
    public String buyerCountry;
    public String buyerEval;
    public BuyerFbType buyerFbType;
    public String buyerFeedback;
    public String buyerGender;
    public String buyerHeadPortrait;
    public long buyerId;
    public String buyerName;
    public String buyerPersonInfo;
    public String buyerProductFeedBack;
    public String buyerProductFeedBackImg;
    public String buyerReply;
    public String buyerTranslationFeedback;
    public boolean copyFrom;
    public int downVoteCount;
    public String evalDate;
    public long evaluationId;
    public String myVoteStatus;
    public String reviewFrom;
    public String reviewLabel1;
    public String reviewLabel2;
    public String reviewLabel3;
    public String reviewLabelValue1;
    public String reviewLabelValue2;
    public String reviewLabelValue3;
    public String sellerFeedback;
    public String sellerName;
    public String sellerReply;
    public String skuInfo;
    public String status;
    public int upVoteCount;
    public ArrayList<String> thumbnails = new ArrayList<>();
    public ArrayList<String> images = new ArrayList<>();
    public boolean isTranslated = true;

    public static class BuyerFbType {
        public String crowdSourcingPersonName;
        public String sourceLang;
        public String typeTranslationAccepted;
    }

    public static int getVoteStatusInt(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1907024549")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1907024549", new Object[]{str})).intValue();
        }
        if (Constants.Event.PARAM_DIRECTION_UP.equals(str)) {
            return 1;
        }
        return Constants.Event.PARAM_DIRECTION_DOWN.equals(str) ? 2 : 0;
    }

    public static String getVoteStatusString(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "824297535")) {
            return (String) iSurgeon.surgeon$dispatch("824297535", new Object[]{Integer.valueOf(i12)});
        }
        if (i12 == 1) {
            return Constants.Event.PARAM_DIRECTION_UP;
        }
        return i12 == 2 ? Constants.Event.PARAM_DIRECTION_DOWN : "";
    }

    public int getVoteStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1023811322") ? ((Integer) iSurgeon.surgeon$dispatch("-1023811322", new Object[]{this})).intValue() : getVoteStatusInt(this.myVoteStatus);
    }

    public void setVoteStatus(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1681464412")) {
            iSurgeon.surgeon$dispatch("1681464412", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.myVoteStatus = getVoteStatusString(i12);
        }
    }
}
