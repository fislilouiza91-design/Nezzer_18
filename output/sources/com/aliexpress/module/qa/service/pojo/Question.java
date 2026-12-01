package com.aliexpress.module.qa.service.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Question {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public QAAnswer answer;
    public QuestionProduct product;
    public QuestionContent question;
    public QAUserInfo user;

    public boolean isAnonymous() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1618247283")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1618247283", new Object[]{this})).booleanValue();
        }
        QuestionContent questionContent = this.question;
        boolean z12 = questionContent != null ? questionContent.anonymous : false;
        QAAnswer qAAnswer = this.answer;
        if (qAAnswer != null) {
            return z12 || qAAnswer.anonymous;
        }
        return z12;
    }
}
