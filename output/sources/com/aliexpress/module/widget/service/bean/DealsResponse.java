package com.aliexpress.module.widget.service.bean;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class DealsResponse implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String appIcon;
    private String bizId;
    private BusinessDTO businessObjects;
    private String nextRefreshTimeMillis;

    public static class BusinessDTO implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String actionUrl;
        private String backgroundImage;
        private String buttonBGColor;
        private String buttonTitle;
        private String buttonTitleColor;
        private String itemImage;
        private String originalPrice;
        private String originalPriceColor;
        private String status;
        private String title;
        private String titleColor;

        public String getActionUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1726593580") ? (String) iSurgeon.surgeon$dispatch("-1726593580", new Object[]{this}) : this.actionUrl;
        }

        public String getBackgroundImage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1216525640") ? (String) iSurgeon.surgeon$dispatch("1216525640", new Object[]{this}) : this.backgroundImage;
        }

        public String getButtonBGColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1492386215") ? (String) iSurgeon.surgeon$dispatch("1492386215", new Object[]{this}) : this.buttonBGColor;
        }

        public String getButtonTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2009882559") ? (String) iSurgeon.surgeon$dispatch("-2009882559", new Object[]{this}) : this.buttonTitle;
        }

        public String getButtonTitleColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1312416552") ? (String) iSurgeon.surgeon$dispatch("-1312416552", new Object[]{this}) : this.buttonTitleColor;
        }

        public String getItemImage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1280618243") ? (String) iSurgeon.surgeon$dispatch("1280618243", new Object[]{this}) : this.itemImage;
        }

        public String getOriginalPrice() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1288158963") ? (String) iSurgeon.surgeon$dispatch("1288158963", new Object[]{this}) : this.originalPrice;
        }

        public String getOriginalPriceColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "181624166") ? (String) iSurgeon.surgeon$dispatch("181624166", new Object[]{this}) : this.originalPriceColor;
        }

        public String getStatus() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1093696627") ? (String) iSurgeon.surgeon$dispatch("-1093696627", new Object[]{this}) : this.status;
        }

        public String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1806340269") ? (String) iSurgeon.surgeon$dispatch("-1806340269", new Object[]{this}) : this.title;
        }

        public String getTitleColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1814358278") ? (String) iSurgeon.surgeon$dispatch("1814358278", new Object[]{this}) : this.titleColor;
        }

        public void setActionUrl(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "344968994")) {
                iSurgeon.surgeon$dispatch("344968994", new Object[]{this, str});
            } else {
                this.actionUrl = str;
            }
        }

        public void setBackgroundImage(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-660597458")) {
                iSurgeon.surgeon$dispatch("-660597458", new Object[]{this, str});
            } else {
                this.backgroundImage = str;
            }
        }

        public void setButtonBGColor(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1445636015")) {
                iSurgeon.surgeon$dispatch("1445636015", new Object[]{this, str});
            } else {
                this.buttonBGColor = str;
            }
        }

        public void setButtonTitle(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-181801131")) {
                iSurgeon.surgeon$dispatch("-181801131", new Object[]{this, str});
            } else {
                this.buttonTitle = str;
            }
        }

        public void setButtonTitleColor(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1092965126")) {
                iSurgeon.surgeon$dispatch("1092965126", new Object[]{this, str});
            } else {
                this.buttonTitleColor = str;
            }
        }

        public void setItemImage(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-920745005")) {
                iSurgeon.surgeon$dispatch("-920745005", new Object[]{this, str});
            } else {
                this.itemImage = str;
            }
        }

        public void setOriginalPrice(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-590441501")) {
                iSurgeon.surgeon$dispatch("-590441501", new Object[]{this, str});
            } else {
                this.originalPrice = str;
            }
        }

        public void setOriginalPriceColor(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1293375288")) {
                iSurgeon.surgeon$dispatch("1293375288", new Object[]{this, str});
            } else {
                this.originalPriceColor = str;
            }
        }

        public void setStatus(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-939949071")) {
                iSurgeon.surgeon$dispatch("-939949071", new Object[]{this, str});
            } else {
                this.status = str;
            }
        }

        public void setTitle(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1965573245")) {
                iSurgeon.surgeon$dispatch("-1965573245", new Object[]{this, str});
            } else {
                this.title = str;
            }
        }

        public void setTitleColor(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1699351656")) {
                iSurgeon.surgeon$dispatch("-1699351656", new Object[]{this, str});
            } else {
                this.titleColor = str;
            }
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "659370013")) {
                return (String) iSurgeon.surgeon$dispatch("659370013", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("BusinessDTO{status='");
            sb2.append(this.status);
            sb2.append("', title='");
            sb2.append(this.title);
            sb2.append("', titleColor='");
            sb2.append(this.titleColor);
            sb2.append("', backgroundImage='");
            sb2.append(this.backgroundImage);
            sb2.append("', buttonTitle='");
            sb2.append(this.buttonTitle);
            sb2.append("', buttonTitleColor='");
            sb2.append(this.buttonTitleColor);
            sb2.append("', actionUrl='");
            sb2.append(this.actionUrl);
            sb2.append("', itemImage='");
            sb2.append(this.itemImage);
            sb2.append("', originalPrice='");
            sb2.append(this.originalPrice);
            sb2.append("', originalPriceColor='");
            return a0.b(sb2, this.originalPriceColor, "'}");
        }
    }

    public String getAppIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "766821882") ? (String) iSurgeon.surgeon$dispatch("766821882", new Object[]{this}) : this.appIcon;
    }

    public String getBizId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1525573774") ? (String) iSurgeon.surgeon$dispatch("1525573774", new Object[]{this}) : this.bizId;
    }

    public BusinessDTO getBusinessObjects() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "843663592") ? (BusinessDTO) iSurgeon.surgeon$dispatch("843663592", new Object[]{this}) : this.businessObjects;
    }

    public String getNextRefreshTimeMillis() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1250662011") ? (String) iSurgeon.surgeon$dispatch("1250662011", new Object[]{this}) : this.nextRefreshTimeMillis;
    }

    public void setAppIcon(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "680388284")) {
            iSurgeon.surgeon$dispatch("680388284", new Object[]{this, str});
        } else {
            this.appIcon = str;
        }
    }

    public void setBizId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1755453016")) {
            iSurgeon.surgeon$dispatch("-1755453016", new Object[]{this, str});
        } else {
            this.bizId = str;
        }
    }

    public void setBusinessObjects(BusinessDTO businessDTO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "957740244")) {
            iSurgeon.surgeon$dispatch("957740244", new Object[]{this, businessDTO});
        } else {
            this.businessObjects = businessDTO;
        }
    }

    public void setNextRefreshTimeMillis(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-349118117")) {
            iSurgeon.surgeon$dispatch("-349118117", new Object[]{this, str});
        } else {
            this.nextRefreshTimeMillis = str;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-318540510")) {
            return (String) iSurgeon.surgeon$dispatch("-318540510", new Object[]{this});
        }
        return "DealsResponse{appIcon='" + this.appIcon + "', bizId='" + this.bizId + "', nextRefreshTimeMillis='" + this.nextRefreshTimeMillis + "', businessObjects=" + this.businessObjects + '}';
    }
}
