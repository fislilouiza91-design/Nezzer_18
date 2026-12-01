package com.aliexpress.module.feedback.service.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Deprecated
public class ProductEvaluationFromTaobao implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ArrayList<ProductEvaluationItemFromTaobao> additionalDataList;
    public int currentPage;
    public ArrayList<ProductEvaluationItemFromTaobao> dataList;
    public int pageSize;
    public Map<String, Integer> statMap;
    public int totalItem;
    public int totalPage;

    public static ProductEvaluationFromTaobao buildEmptyEvaluation() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-575080790")) {
            return (ProductEvaluationFromTaobao) iSurgeon.surgeon$dispatch("-575080790", new Object[0]);
        }
        ProductEvaluationFromTaobao productEvaluationFromTaobao = new ProductEvaluationFromTaobao();
        productEvaluationFromTaobao.currentPage = 1;
        productEvaluationFromTaobao.totalItem = 0;
        productEvaluationFromTaobao.totalPage = 0;
        return productEvaluationFromTaobao;
    }

    public int getAllItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1444253649")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1444253649", new Object[]{this})).intValue();
        }
        Map<String, Integer> map = this.statMap;
        if (map == null || !map.containsKey("all_status")) {
            return 0;
        }
        return this.statMap.get("all_status").intValue();
    }

    public int getTotalImageItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "193637153")) {
            return ((Integer) iSurgeon.surgeon$dispatch("193637153", new Object[]{this})).intValue();
        }
        Map<String, Integer> map = this.statMap;
        if (map == null || !map.containsKey("has_image_item_count")) {
            return 0;
        }
        return this.statMap.get("has_image_item_count").intValue();
    }
}
