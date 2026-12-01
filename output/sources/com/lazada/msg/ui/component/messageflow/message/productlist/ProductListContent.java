package com.lazada.msg.ui.component.messageflow.message.productlist;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import gn1.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ProductListContent implements i, Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String masterUserId;
    public List<ProductInfo> productList;
    public String productListJsonStr;
    public String productSize;
    public String sellerId;
    public String title;

    /* JADX INFO: renamed from: fromMap, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ i m157fromMap(Map map) {
        return fromMap((Map<String, Object>) map);
    }

    public HashMap<String, Object> toMap(HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1572354542")) {
            return (HashMap) iSurgeon.surgeon$dispatch("1572354542", new Object[]{this, map});
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("sellerId", this.sellerId);
        map.put("masterUserId", this.masterUserId);
        map.put("title", this.title);
        map.put("productSize", this.productSize);
        map.put("productListJsonStr", this.productListJsonStr);
        return map;
    }

    public ProductListContent fromMap(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1223276624")) {
            return (ProductListContent) iSurgeon.surgeon$dispatch("1223276624", new Object[]{this, map});
        }
        if (map == null) {
            return null;
        }
        this.sellerId = (String) map.get("sellerId");
        this.masterUserId = (String) map.get("masterUserId");
        this.title = (String) map.get("title");
        this.productSize = (String) map.get("productSize");
        String str = (String) map.get("productListJsonStr");
        this.productListJsonStr = str;
        try {
            if (!TextUtils.isEmpty(str)) {
                this.productList = JSON.parseArray(this.productListJsonStr, ProductInfo.class);
            }
        } catch (Exception unused) {
        }
        return this;
    }
}
