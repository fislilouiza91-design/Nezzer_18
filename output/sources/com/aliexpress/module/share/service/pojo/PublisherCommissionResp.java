package com.aliexpress.module.share.service.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class PublisherCommissionResp implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -7301596791239771888L;
    private double commissionRate;
    private Object errorMessage;
    private commissionBean estimatedCommission;
    private commissionBean newBuyerCommission;
    private boolean personalSharer;
    private boolean personalSharerCanPromote;
    private boolean success;
    private boolean validAffiProduct;
    private boolean validPublisher;

    public static class commissionBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 3301834342769922863L;
        private String priceInfo;
        private String priceLocalConfig;
        private String simplePrice;

        public String getPriceInfo() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1181508332") ? (String) iSurgeon.surgeon$dispatch("-1181508332", new Object[]{this}) : this.priceInfo;
        }

        public String getPriceLocalConfig() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1979637213") ? (String) iSurgeon.surgeon$dispatch("1979637213", new Object[]{this}) : this.priceLocalConfig;
        }

        public String getSimplePrice() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-881862220") ? (String) iSurgeon.surgeon$dispatch("-881862220", new Object[]{this}) : this.simplePrice;
        }

        public void setPriceInfo(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "62742498")) {
                iSurgeon.surgeon$dispatch("62742498", new Object[]{this, str});
            } else {
                this.priceInfo = str;
            }
        }

        public void setPriceLocalConfig(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "67416737")) {
                iSurgeon.surgeon$dispatch("67416737", new Object[]{this, str});
            } else {
                this.priceLocalConfig = str;
            }
        }

        public void setSimplePrice(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "427091010")) {
                iSurgeon.surgeon$dispatch("427091010", new Object[]{this, str});
            } else {
                this.simplePrice = str;
            }
        }
    }

    public double getCommissionRate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "545657851") ? ((Double) iSurgeon.surgeon$dispatch("545657851", new Object[]{this})).doubleValue() : this.commissionRate;
    }

    public Object getErrorMessage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-331443079") ? iSurgeon.surgeon$dispatch("-331443079", new Object[]{this}) : this.errorMessage;
    }

    public commissionBean getEstimatedCommission() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1051701031") ? (commissionBean) iSurgeon.surgeon$dispatch("1051701031", new Object[]{this}) : this.estimatedCommission;
    }

    public commissionBean getNewBuyerCommission() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1158915786") ? (commissionBean) iSurgeon.surgeon$dispatch("-1158915786", new Object[]{this}) : this.newBuyerCommission;
    }

    public boolean isPersonalSharer() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1680600835") ? ((Boolean) iSurgeon.surgeon$dispatch("1680600835", new Object[]{this})).booleanValue() : this.personalSharer;
    }

    public boolean isPersonalSharerCanPromote() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-694637933") ? ((Boolean) iSurgeon.surgeon$dispatch("-694637933", new Object[]{this})).booleanValue() : this.personalSharerCanPromote;
    }

    public boolean isSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1916044295") ? ((Boolean) iSurgeon.surgeon$dispatch("-1916044295", new Object[]{this})).booleanValue() : this.success;
    }

    public boolean isValidAffiProduct() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1479938315") ? ((Boolean) iSurgeon.surgeon$dispatch("1479938315", new Object[]{this})).booleanValue() : this.validAffiProduct;
    }

    public boolean isValidPublisher() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1313728854") ? ((Boolean) iSurgeon.surgeon$dispatch("1313728854", new Object[]{this})).booleanValue() : this.validPublisher;
    }

    public void setCommissionRate(double d12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2023206947")) {
            iSurgeon.surgeon$dispatch("-2023206947", new Object[]{this, Double.valueOf(d12)});
        } else {
            this.commissionRate = d12;
        }
    }

    public void setErrorMessage(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-882720791")) {
            iSurgeon.surgeon$dispatch("-882720791", new Object[]{this, obj});
        } else {
            this.errorMessage = obj;
        }
    }

    public void setEstimatedCommission(commissionBean commissionbean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-144877771")) {
            iSurgeon.surgeon$dispatch("-144877771", new Object[]{this, commissionbean});
        } else {
            this.estimatedCommission = commissionbean;
        }
    }

    public void setNewBuyerCommission(commissionBean commissionbean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "200848798")) {
            iSurgeon.surgeon$dispatch("200848798", new Object[]{this, commissionbean});
        } else {
            this.newBuyerCommission = commissionbean;
        }
    }

    public void setPersonalSharer(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "83324123")) {
            iSurgeon.surgeon$dispatch("83324123", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.personalSharer = z12;
        }
    }

    public void setPersonalSharerCanPromote(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1299016651")) {
            iSurgeon.surgeon$dispatch("1299016651", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.personalSharerCanPromote = z12;
        }
    }

    public void setSuccess(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-992785639")) {
            iSurgeon.surgeon$dispatch("-992785639", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.success = z12;
        }
    }

    public void setValidAffiProduct(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1008982611")) {
            iSurgeon.surgeon$dispatch("1008982611", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.validAffiProduct = z12;
        }
    }

    public void setValidPublisher(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1595194600")) {
            iSurgeon.surgeon$dispatch("1595194600", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.validPublisher = z12;
        }
    }
}
