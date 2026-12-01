package com.alibaba.aliexpress.android.search.image.similar;

import androidx.annotation.NonNull;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ImageSearchSimilarBeanV3 extends BaseSearchBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Evaluation evaluation;
    public Image image;
    public JSONObject p4p;
    public JSONObject prices;
    public String productId;
    public String shopNow;
    public String skuId;
    public Title title;
    public JSONObject trace;
    public Trade trade;
    public JSONObject union;

    public static class Evaluation implements Serializable {
        public String starHeight;
        public String starRating;
        public String starUrl;
        public String starWidth;
    }

    public static class Image implements Serializable {
        public String imgHeight;
        public String imgType;
        public String imgUrl;
        public String imgWidth;
        public String maskType;
    }

    public static class Title implements Serializable {
        public String displayTitle;
    }

    public static class Trade implements Serializable {
        public String tradeDesc;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NonNull
    public String getTypeName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2125219200") ? (String) iSurgeon.surgeon$dispatch("2125219200", new Object[]{this}) : CodeInputView.EMPTY_TEXT;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NonNull
    public <T extends w9.b> w9.a onParse(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull T t7) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-809957740")) {
            return (w9.a) iSurgeon.surgeon$dispatch("-809957740", new Object[]{this, jSONObject, jSONObject2, t7});
        }
        a aVar = new a();
        aVar.O0(this);
        return aVar;
    }
}
