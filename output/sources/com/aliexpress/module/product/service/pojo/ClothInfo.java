package com.aliexpress.module.product.service.pojo;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ClothInfo implements Serializable {
    public SizeChartReview sizeChartReview;

    public static class Details implements Serializable {
        public List<Feedbacks> feedbacks;
        public String subTitle;
        public String title;
    }

    public static class Feedbacks implements Serializable {
        public String count;
        public String ratio;
        public String type;
    }

    public static class SizeChartReview implements Serializable {
        public String action;
        public Details details;
        public String target;
        public String text;
    }
}
