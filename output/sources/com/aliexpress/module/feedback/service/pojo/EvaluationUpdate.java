package com.aliexpress.module.feedback.service.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class EvaluationUpdate implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int downVoteCount;
    public long evaluationId;
    public int upVoteCount;
    public int voteStatus;

    public EvaluationUpdate(ProductEvaluationItem productEvaluationItem) {
        this.evaluationId = productEvaluationItem.evaluationId;
        this.upVoteCount = productEvaluationItem.upVoteCount;
        this.downVoteCount = productEvaluationItem.downVoteCount;
        this.voteStatus = productEvaluationItem.getVoteStatus();
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1686428264")) {
            return (String) iSurgeon.surgeon$dispatch("1686428264", new Object[]{this});
        }
        return "EvaluationUpdate(id: " + this.evaluationId + ", Yes: " + this.upVoteCount + ", No: " + this.downVoteCount + ", status: " + ProductEvaluationItem.getVoteStatusString(this.voteStatus);
    }
}
