package com.aliexpress.module.product.service.pojo;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ProductEvaluationWithImage implements Serializable {
    public ArrayList<EvaluationWithImageData> data = new ArrayList<>();
    public long itemCount;
    public String message;
    public int pageCount;
    public int pageNo;
    public int pageSize;

    public static class EvaluationWithImageData implements Serializable {
        public String buyerCountry;
        public String buyerEval;
        public String buyerName;
        public String evalAfbContent;
        public String evalContent;
        public String evalDate;
        public String evalId;
        public String evalMultiAfbContent;
        public String language;
        public String multiContent;
        public String skuInfo;
        public ArrayList<String> imageNames = new ArrayList<>();
        public ArrayList<String> evalAfbImageNames = new ArrayList<>();
    }
}
