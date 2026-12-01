package com.aliexpress.module.aiqa.vote;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.aiqa.service.pojo.QAAnswer;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class EvaluationUpdate implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int downVoteCount;
    public long evaluationId;
    public int upVoteCount;
    public int voteStatus;

    public EvaluationUpdate(QAAnswer qAAnswer) {
        this.evaluationId = qAAnswer.evaluationId.longValue();
        this.upVoteCount = qAAnswer.upVoteCount;
        this.downVoteCount = qAAnswer.downVoteCount;
        this.voteStatus = qAAnswer.getVoteStatus();
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1942189998")) {
            return (String) iSurgeon.surgeon$dispatch("1942189998", new Object[]{this});
        }
        return "EvaluationUpdate(id: " + this.evaluationId + ", Yes: " + this.upVoteCount + ", No: " + this.downVoteCount + ", status: " + QAAnswer.getVoteStatusString(this.voteStatus);
    }
}
