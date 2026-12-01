package com.aliexpress.module.feedback_v2.pojo;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ProductEvaluation implements Serializable {
    public int currentPage;
    public String detailReviewSubTitle;
    public String detailReviewTips;
    public String detailReviewTitle;
    public ArrayList<ProductEvaluationItem> evaViewList = new ArrayList<>();
    public int pageSize;
    public int totalNum;
    public int totalPage;
}
