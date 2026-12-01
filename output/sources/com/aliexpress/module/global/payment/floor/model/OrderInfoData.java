package com.aliexpress.module.global.payment.floor.model;

import com.alibaba.global.payment.ui.pojo.OperationButtonGroupData;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class OrderInfoData implements Serializable {
    public String addressDetail;
    public Orders orderInfo;
    public String title;

    public static class Orders implements Serializable {
        public List<OperationButtonGroupData.ButtonItemData> buttons;
        public List<Product> products;
        public String title;
    }

    public static class Product implements Serializable {
        public String icon;
    }
}
