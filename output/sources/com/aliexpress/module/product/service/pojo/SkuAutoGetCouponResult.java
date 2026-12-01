package com.aliexpress.module.product.service.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SkuAutoGetCouponResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<AssignFailListBean> assignFailList;
    private List<AssignSuccessListBean> assignSuccessList;
    private String resultCode;
    private String resultFlag;
    private String resultMSG;
    private String scenario;
    private String tips;

    public static class AssignFailListBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String activityId;
        private String count;
        private String sellerId;
        private String type;

        public String getActivityId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1591078119") ? (String) iSurgeon.surgeon$dispatch("1591078119", new Object[]{this}) : this.activityId;
        }

        public String getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1431716488") ? (String) iSurgeon.surgeon$dispatch("1431716488", new Object[]{this}) : this.count;
        }

        public String getSellerId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1412296233") ? (String) iSurgeon.surgeon$dispatch("-1412296233", new Object[]{this}) : this.sellerId;
        }

        public String getType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2128059113") ? (String) iSurgeon.surgeon$dispatch("-2128059113", new Object[]{this}) : this.type;
        }

        public void setActivityId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-31101993")) {
                iSurgeon.surgeon$dispatch("-31101993", new Object[]{this, str});
            } else {
                this.activityId = str;
            }
        }

        public void setCount(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-370061586")) {
                iSurgeon.surgeon$dispatch("-370061586", new Object[]{this, str});
            } else {
                this.count = str;
            }
        }

        public void setSellerId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-713838105")) {
                iSurgeon.surgeon$dispatch("-713838105", new Object[]{this, str});
            } else {
                this.sellerId = str;
            }
        }

        public void setType(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1838079833")) {
                iSurgeon.surgeon$dispatch("-1838079833", new Object[]{this, str});
            } else {
                this.type = str;
            }
        }
    }

    public static class AssignSuccessListBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String activityId;

        @Nullable
        public String assignCode;
        private String count;

        @Nullable
        public CouponDetailBean couponDetail;

        @Nullable
        public String oldPromotionId;
        private String sellerId;
        private String type;

        public String getActivityId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1786059664") ? (String) iSurgeon.surgeon$dispatch("1786059664", new Object[]{this}) : this.activityId;
        }

        public String getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "123522623") ? (String) iSurgeon.surgeon$dispatch("123522623", new Object[]{this}) : this.count;
        }

        public String getSellerId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1282484544") ? (String) iSurgeon.surgeon$dispatch("-1282484544", new Object[]{this}) : this.sellerId;
        }

        public String getType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1154877056") ? (String) iSurgeon.surgeon$dispatch("1154877056", new Object[]{this}) : this.type;
        }

        public void setActivityId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1718358606")) {
                iSurgeon.surgeon$dispatch("1718358606", new Object[]{this, str});
            } else {
                this.activityId = str;
            }
        }

        public void setCount(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2025601559")) {
                iSurgeon.surgeon$dispatch("2025601559", new Object[]{this, str});
            } else {
                this.count = str;
            }
        }

        public void setSellerId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-984643042")) {
                iSurgeon.surgeon$dispatch("-984643042", new Object[]{this, str});
            } else {
                this.sellerId = str;
            }
        }

        public void setType(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1148693598")) {
                iSurgeon.surgeon$dispatch("1148693598", new Object[]{this, str});
            } else {
                this.type = str;
            }
        }
    }

    public static class CouponDetailBean implements Serializable {
        private static final long serialVersionUID = -7413814827527877042L;

        @Nullable
        public String buffettParam;
        public boolean canUse;

        @Nullable
        public String couponCode;
        public long couponId;

        @Nullable
        public FeatureDTO feature;

        @Nullable
        public String promotionCode;

        @Nullable
        public String promotionName;
        public boolean rangeType;

        @Nullable
        public String title;

        public static class FeatureDTO implements Serializable {
            private static final long serialVersionUID = -5490649161132848833L;

            @Nullable
            public String codeScope;

            @Nullable
            public String couponCampaignStyle;

            @Nullable
            public String couponCode;

            @Nullable
            public String couponCodeTips;
        }
    }

    public List<AssignFailListBean> getAssignFailList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "943949814") ? (List) iSurgeon.surgeon$dispatch("943949814", new Object[]{this}) : this.assignFailList;
    }

    public List<AssignSuccessListBean> getAssignSuccessList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "227575371") ? (List) iSurgeon.surgeon$dispatch("227575371", new Object[]{this}) : this.assignSuccessList;
    }

    public String getResultCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "635013710") ? (String) iSurgeon.surgeon$dispatch("635013710", new Object[]{this}) : this.resultCode;
    }

    public String getResultFlag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1058396595") ? (String) iSurgeon.surgeon$dispatch("-1058396595", new Object[]{this}) : this.resultFlag;
    }

    public String getResultMSG() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "725888246") ? (String) iSurgeon.surgeon$dispatch("725888246", new Object[]{this}) : this.resultMSG;
    }

    public String getScenario() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-620552844") ? (String) iSurgeon.surgeon$dispatch("-620552844", new Object[]{this}) : this.scenario;
    }

    public String getTips() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1230867868") ? (String) iSurgeon.surgeon$dispatch("1230867868", new Object[]{this}) : this.tips;
    }

    public void setAssignFailList(List<AssignFailListBean> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "501100950")) {
            iSurgeon.surgeon$dispatch("501100950", new Object[]{this, list});
        } else {
            this.assignFailList = list;
        }
    }

    public void setAssignSuccessList(List<AssignSuccessListBean> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-347737991")) {
            iSurgeon.surgeon$dispatch("-347737991", new Object[]{this, list});
        } else {
            this.assignSuccessList = list;
        }
    }

    public void setResultCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "395672400")) {
            iSurgeon.surgeon$dispatch("395672400", new Object[]{this, str});
        } else {
            this.resultCode = str;
        }
    }

    public void setResultFlag(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-560439503")) {
            iSurgeon.surgeon$dispatch("-560439503", new Object[]{this, str});
        } else {
            this.resultFlag = str;
        }
    }

    public void setResultMSG(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-937505728")) {
            iSurgeon.surgeon$dispatch("-937505728", new Object[]{this, str});
        } else {
            this.resultMSG = str;
        }
    }

    public void setScenario(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1939596822")) {
            iSurgeon.surgeon$dispatch("-1939596822", new Object[]{this, str});
        } else {
            this.scenario = str;
        }
    }

    public void setTips(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-790558526")) {
            iSurgeon.surgeon$dispatch("-790558526", new Object[]{this, str});
        } else {
            this.tips = str;
        }
    }
}
