package com.aliexpress.module.feedback.service.pojo;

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
    public String sellerFeedback;
    public String sellerName;
    public String sellerReply;
    public String skuInfo;
    public String status;
    public int upVoteCount;
    public ArrayList<String> thumbnails = new ArrayList<>();
    public ArrayList<String> images = new ArrayList<>();
    public boolean isTranslated = true;

    public static int getVoteStatusInt(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "813736257")) {
            return ((Integer) iSurgeon.surgeon$dispatch("813736257", new Object[]{str})).intValue();
        }
        if (Constants.Event.PARAM_DIRECTION_UP.equals(str)) {
            return 1;
        }
        return Constants.Event.PARAM_DIRECTION_DOWN.equals(str) ? 2 : 0;
    }

    public static String getVoteStatusString(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-590203869")) {
            return (String) iSurgeon.surgeon$dispatch("-590203869", new Object[]{Integer.valueOf(i12)});
        }
        if (i12 == 1) {
            return Constants.Event.PARAM_DIRECTION_UP;
        }
        return i12 == 2 ? Constants.Event.PARAM_DIRECTION_DOWN : "";
    }

    public int getVoteStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "586856682") ? ((Integer) iSurgeon.surgeon$dispatch("586856682", new Object[]{this})).intValue() : getVoteStatusInt(this.myVoteStatus);
    }

    public void setVoteStatus(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "72564984")) {
            iSurgeon.surgeon$dispatch("72564984", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.myVoteStatus = getVoteStatusString(i12);
        }
    }
}
