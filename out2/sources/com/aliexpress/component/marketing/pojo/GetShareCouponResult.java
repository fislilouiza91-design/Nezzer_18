package com.aliexpress.component.marketing.pojo;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class GetShareCouponResult implements Serializable {
    public int code;
    public resultData data;
    public String success;
    public String text;

    public static class resultData {
        public List<ShareCouon> respondRewards;
        public String totalRespondAmount;

        public static class ShareCouon {
            public ConsumeEffectivePeriod consumeEffectivePeriod;
            public String denomination;
            public String id;
            public String minimumOrderAmount;
            public String type;

            public class ConsumeEffectivePeriod {
                public String begin;
                public String end;
                public String originBegin;
                public String originEnd;

                public ConsumeEffectivePeriod() {
                }
            }
        }
    }
}
