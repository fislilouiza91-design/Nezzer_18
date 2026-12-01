package com.aliexpress.module.feedback.pojo;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import com.aliexpress.module.feedback.service.pojo.EvaluationImpression;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ProductEvaluation implements Serializable {
    public int currentPage;

    @Nullable
    public String detailReviewTips;

    @Nullable
    public String detailReviewTipsUrl;
    public AiSummaryInfo evaSummaryInfo;
    public ArrayList<ProductEvaluationItem> evaViewList = new ArrayList<>();
    public FilterInfo filterInfo;

    @JSONField(name = "impressionDTOList")
    public List<EvaluationImpression> impressions;
    public int pageSize;
    public ProductEvaluationStatistic productEvaluationStatistic;
    public String productType;
    public List<ReviewStructuredLabelDTOItem> reviewStructuredLabelDTOList;
    public int totalNum;
    public int totalPage;

    public static class AiSummaryInfo implements Serializable {
        public String description;
        public List<String> infoList;
        public AiSummaryItem summary;
        public String titleIconV2;
        public String titleV2;
    }

    public static class AiSummaryItem implements Serializable {
        public String bgColor;
        public List<String> contents;
        public String description;
        public Integer maxNumOfLines;
        public String title;
        public String titleIcon;
    }

    public static class CategoryReviewLabelDTOItem implements Serializable {
        public String labelName;
        public List<LabelValueOptionsItem> labelValueOptions;
    }

    public static class FilterInfo implements Serializable {
        public String currentFilter;
        public ArrayList<com.aliexpress.module.feedback.service.pojo.ProductEvaluation.FilterStatistic> filterStatistic;
    }

    public static class LabelValueOptionsItem implements Serializable {
        public String countPercentage;
        public String labelValueName;
    }

    public static class ProductEvaluationStatistic implements Serializable {
        public String evarageStar;
        public String evarageStarRage;
        public int fiveStarNum;
        public String fiveStarRate;
        public int fourStarNum;
        public String fourStarRate;
        public int negativeNum;
        public String negativeRate;
        public int neutralNum;
        public String neutralRate;
        public int oneStarNum;
        public String oneStarRate;
        public int positiveNum;
        public String positiveRate;
        public int threeStarNum;
        public String threeStarRate;
        public String totalNum;
        public int twoStarNum;
        public String twoStarRate;
    }

    public static class ReviewStructuredLabelDTOItem implements Serializable {
        public List<CategoryReviewLabelDTOItem> categoryReviewLabelDTOList;
        public int count;
        public boolean highlight;
        public String labelId;
        public float processBar;
        public String translateContent;
        public String valueId;
    }
}
