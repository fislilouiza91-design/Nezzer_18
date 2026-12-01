package com.aliexpress.module.myorder.pojo;

import com.aliexpress.module.qa.service.pojo.Question;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class FeedbackQARecData implements Serializable {
    public List<AwaitingAdditionalFeedbackOrder> awaitingAdditionalFeedbackEvaluations;
    public List<AwaitingFeedbackOrder> awaitingFeedbackChildOrders;
    public List<Question> awaitingQuestions;
    public EvaluationBenefitContext evaluationBenefitContext;
    public Map<String, String> extMap;
    public String message;
    public ShareContentDTO shareContentDTO;

    public class EvaluationBenefitContext {
        public String iconUrl;
        public String jumpTxt;
        public String jumpUrl;
        public String summaryTxt;
        public String title;
        public int value;

        public EvaluationBenefitContext() {
        }
    }

    public class ShareContentDTO {
        public String resourceIdentity;
        public String shareType;
        public String subject;

        public ShareContentDTO() {
        }
    }
}
