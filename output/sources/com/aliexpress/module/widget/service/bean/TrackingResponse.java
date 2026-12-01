package com.aliexpress.module.widget.service.bean;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class TrackingResponse implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String appIcon;
    private String bizId;
    private BusinessDTO business;
    private String nextRefreshTimeMillis;

    public static class BusinessDTO implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String actionUrl;
        private String arrowImage;
        private String backgroundImage;
        private String buttonBGColor;
        private String itemImage;
        private String nextRefreshTimeMillis;
        private String productImage;
        private String signinText;
        private String signinTextColor;
        private String status;
        private String statusTitle;
        private String statusTitleColor;
        private String title;
        private String titleColor;

        public String getActionUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "943885856") ? (String) iSurgeon.surgeon$dispatch("943885856", new Object[]{this}) : this.actionUrl;
        }

        public String getArrowImage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "505659297") ? (String) iSurgeon.surgeon$dispatch("505659297", new Object[]{this}) : this.arrowImage;
        }

        public String getBackgroundImage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1269994644") ? (String) iSurgeon.surgeon$dispatch("1269994644", new Object[]{this}) : this.backgroundImage;
        }

        public String getButtonBGColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2095793139") ? (String) iSurgeon.surgeon$dispatch("2095793139", new Object[]{this}) : this.buttonBGColor;
        }

        public String getItemImage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-343869617") ? (String) iSurgeon.surgeon$dispatch("-343869617", new Object[]{this}) : this.itemImage;
        }

        public String getNextRefreshTimeMillis() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "982790594") ? (String) iSurgeon.surgeon$dispatch("982790594", new Object[]{this}) : this.nextRefreshTimeMillis;
        }

        public String getProductImage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2122065019") ? (String) iSurgeon.surgeon$dispatch("2122065019", new Object[]{this}) : this.productImage;
        }

        public String getSigninText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1572615230") ? (String) iSurgeon.surgeon$dispatch("1572615230", new Object[]{this}) : this.signinText;
        }

        public String getSigninTextColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1722056965") ? (String) iSurgeon.surgeon$dispatch("-1722056965", new Object[]{this}) : this.signinTextColor;
        }

        public String getStatus() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1618673983") ? (String) iSurgeon.surgeon$dispatch("-1618673983", new Object[]{this}) : this.status;
        }

        public String getStatusTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1066486579") ? (String) iSurgeon.surgeon$dispatch("-1066486579", new Object[]{this}) : this.statusTitle;
        }

        public String getStatusTitleColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1983774668") ? (String) iSurgeon.surgeon$dispatch("1983774668", new Object[]{this}) : this.statusTitleColor;
        }

        public String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-299254369") ? (String) iSurgeon.surgeon$dispatch("-299254369", new Object[]{this}) : this.title;
        }

        public String getTitleColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1300125126") ? (String) iSurgeon.surgeon$dispatch("-1300125126", new Object[]{this}) : this.titleColor;
        }

        public void setActionUrl(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1525452886")) {
                iSurgeon.surgeon$dispatch("1525452886", new Object[]{this, str});
            } else {
                this.actionUrl = str;
            }
        }

        public void setArrowImage(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "680652893")) {
                iSurgeon.surgeon$dispatch("680652893", new Object[]{this, str});
            } else {
                this.arrowImage = str;
            }
        }

        public void setBackgroundImage(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "996941666")) {
                iSurgeon.surgeon$dispatch("996941666", new Object[]{this, str});
            } else {
                this.backgroundImage = str;
            }
        }

        public void setButtonBGColor(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1323585821")) {
                iSurgeon.surgeon$dispatch("-1323585821", new Object[]{this, str});
            } else {
                this.buttonBGColor = str;
            }
        }

        public void setItemImage(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "259738887")) {
                iSurgeon.surgeon$dispatch("259738887", new Object[]{this, str});
            } else {
                this.itemImage = str;
            }
        }

        public void setNextRefreshTimeMillis(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-63197452")) {
                iSurgeon.surgeon$dispatch("-63197452", new Object[]{this, str});
            } else {
                this.nextRefreshTimeMillis = str;
            }
        }

        public void setProductImage(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1757387203")) {
                iSurgeon.surgeon$dispatch("1757387203", new Object[]{this, str});
            } else {
                this.productImage = str;
            }
        }

        public void setSigninText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-603451552")) {
                iSurgeon.surgeon$dispatch("-603451552", new Object[]{this, str});
            } else {
                this.signinText = str;
            }
        }

        public void setSigninTextColor(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1562344997")) {
                iSurgeon.surgeon$dispatch("-1562344997", new Object[]{this, str});
            } else {
                this.signinTextColor = str;
            }
        }

        public void setStatus(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-34377923")) {
                iSurgeon.surgeon$dispatch("-34377923", new Object[]{this, str});
            } else {
                this.status = str;
            }
        }

        public void setStatusTitle(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1001296823")) {
                iSurgeon.surgeon$dispatch("-1001296823", new Object[]{this, str});
            } else {
                this.statusTitle = str;
            }
        }

        public void setStatusTitleColor(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "195677842")) {
                iSurgeon.surgeon$dispatch("195677842", new Object[]{this, str});
            } else {
                this.statusTitleColor = str;
            }
        }

        public void setTitle(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1804416695")) {
                iSurgeon.surgeon$dispatch("1804416695", new Object[]{this, str});
            } else {
                this.title = str;
            }
        }

        public void setTitleColor(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "535910628")) {
                iSurgeon.surgeon$dispatch("535910628", new Object[]{this, str});
            } else {
                this.titleColor = str;
            }
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2128511383")) {
                return (String) iSurgeon.surgeon$dispatch("-2128511383", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("BusinessDTO{status='");
            sb2.append(this.status);
            sb2.append("', title='");
            sb2.append(this.title);
            sb2.append("', titleColor='");
            sb2.append(this.titleColor);
            sb2.append("', signinText='");
            sb2.append(this.signinText);
            sb2.append("', backgroundImage='");
            sb2.append(this.backgroundImage);
            sb2.append("', actionUrl='");
            sb2.append(this.actionUrl);
            sb2.append("', itemImage='");
            return a0.b(sb2, this.itemImage, "'}");
        }
    }

    public String getAppIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2099004230") ? (String) iSurgeon.surgeon$dispatch("2099004230", new Object[]{this}) : this.appIcon;
    }

    public String getBizId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "275564762") ? (String) iSurgeon.surgeon$dispatch("275564762", new Object[]{this}) : this.bizId;
    }

    public BusinessDTO getBusiness() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1432106802") ? (BusinessDTO) iSurgeon.surgeon$dispatch("-1432106802", new Object[]{this}) : this.business;
    }

    public String getNextRefreshTimeMillis() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-373825849") ? (String) iSurgeon.surgeon$dispatch("-373825849", new Object[]{this}) : this.nextRefreshTimeMillis;
    }

    public void setAppIcon(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-971631888")) {
            iSurgeon.surgeon$dispatch("-971631888", new Object[]{this, str});
        } else {
            this.appIcon = str;
        }
    }

    public void setBizId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1851026724")) {
            iSurgeon.surgeon$dispatch("-1851026724", new Object[]{this, str});
        } else {
            this.bizId = str;
        }
    }

    public void setBusiness(BusinessDTO businessDTO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "37069656")) {
            iSurgeon.surgeon$dispatch("37069656", new Object[]{this, businessDTO});
        } else {
            this.business = businessDTO;
        }
    }

    public void setNextRefreshTimeMillis(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "831365775")) {
            iSurgeon.surgeon$dispatch("831365775", new Object[]{this, str});
        } else {
            this.nextRefreshTimeMillis = str;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1568549522")) {
            return (String) iSurgeon.surgeon$dispatch("-1568549522", new Object[]{this});
        }
        return "DealsResponse{appIcon='" + this.appIcon + "', bizId='" + this.bizId + "', nextRefreshTimeMillis='" + this.nextRefreshTimeMillis + "', business=" + this.business + '}';
    }
}
