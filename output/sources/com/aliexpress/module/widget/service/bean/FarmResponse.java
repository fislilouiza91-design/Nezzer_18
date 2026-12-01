package com.aliexpress.module.widget.service.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class FarmResponse implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String appIcon;
    private String bizId;
    private BusinessDTO business;
    private String nextRefreshTimeMillis;

    public static class BusinessDTO implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String actionUrl;
        private String backgroundImage;
        private String buttonImage;
        private String buttonTitle;
        private String buttonTitleColor;
        private String content;
        private String contentColor;
        private String contentIcon;
        private String countdownText;
        private String countdownTextColor;
        private String countdownTextSuffix;
        private String itemBottomImage;
        private String itemImage;
        private String popImage;
        private String popText;
        private String popText1;
        private String priceBGImage;
        private String priceValue;
        private String status;
        private String text;
        private String textColor;

        public String getActionUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1351645535") ? (String) iSurgeon.surgeon$dispatch("1351645535", new Object[]{this}) : this.actionUrl;
        }

        public String getBackgroundImage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1823681389") ? (String) iSurgeon.surgeon$dispatch("-1823681389", new Object[]{this}) : this.backgroundImage;
        }

        public String getButtonImage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1771504783") ? (String) iSurgeon.surgeon$dispatch("1771504783", new Object[]{this}) : this.buttonImage;
        }

        public String getButtonTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1240407308") ? (String) iSurgeon.surgeon$dispatch("1240407308", new Object[]{this}) : this.buttonTitle;
        }

        public String getButtonTitleColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1069553939") ? (String) iSurgeon.surgeon$dispatch("-1069553939", new Object[]{this}) : this.buttonTitleColor;
        }

        public String getContent() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1450068673") ? (String) iSurgeon.surgeon$dispatch("-1450068673", new Object[]{this}) : this.content;
        }

        public String getContentColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1920764262") ? (String) iSurgeon.surgeon$dispatch("-1920764262", new Object[]{this}) : this.contentColor;
        }

        public String getContentIcon() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1128285528") ? (String) iSurgeon.surgeon$dispatch("1128285528", new Object[]{this}) : this.contentIcon;
        }

        public String getCountdownText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "909660932") ? (String) iSurgeon.surgeon$dispatch("909660932", new Object[]{this}) : this.countdownText;
        }

        public String getCountdownTextColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "832678901") ? (String) iSurgeon.surgeon$dispatch("832678901", new Object[]{this}) : this.countdownTextColor;
        }

        public String getCountdownTextSuffix() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1346274613") ? (String) iSurgeon.surgeon$dispatch("1346274613", new Object[]{this}) : this.countdownTextSuffix;
        }

        public String getItemBottomImage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "414060707") ? (String) iSurgeon.surgeon$dispatch("414060707", new Object[]{this}) : this.itemBottomImage;
        }

        public String getItemImage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "63890062") ? (String) iSurgeon.surgeon$dispatch("63890062", new Object[]{this}) : this.itemImage;
        }

        public String getPopImage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1068106810") ? (String) iSurgeon.surgeon$dispatch("1068106810", new Object[]{this}) : this.popImage;
        }

        public String getPopText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1545049956") ? (String) iSurgeon.surgeon$dispatch("1545049956", new Object[]{this}) : this.popText;
        }

        public String getPopText1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-35767037") ? (String) iSurgeon.surgeon$dispatch("-35767037", new Object[]{this}) : this.popText1;
        }

        public String getPriceBGImage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-521414819") ? (String) iSurgeon.surgeon$dispatch("-521414819", new Object[]{this}) : this.priceBGImage;
        }

        public String getPriceValue() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1125541912") ? (String) iSurgeon.surgeon$dispatch("1125541912", new Object[]{this}) : this.priceValue;
        }

        public String getStatus() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1566182430") ? (String) iSurgeon.surgeon$dispatch("-1566182430", new Object[]{this}) : this.status;
        }

        public String getText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1561197859") ? (String) iSurgeon.surgeon$dispatch("-1561197859", new Object[]{this}) : this.text;
        }

        public String getTextColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-488047684") ? (String) iSurgeon.surgeon$dispatch("-488047684", new Object[]{this}) : this.textColor;
        }

        public void setActionUrl(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1281101047")) {
                iSurgeon.surgeon$dispatch("1281101047", new Object[]{this, str});
            } else {
                this.actionUrl = str;
            }
        }

        public void setBackgroundImage(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-417734845")) {
                iSurgeon.surgeon$dispatch("-417734845", new Object[]{this, str});
            } else {
                this.backgroundImage = str;
            }
        }

        public void setButtonImage(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1077089479")) {
                iSurgeon.surgeon$dispatch("1077089479", new Object[]{this, str});
            } else {
                this.buttonImage = str;
            }
        }

        public void setButtonTitle(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1792936938")) {
                iSurgeon.surgeon$dispatch("1792936938", new Object[]{this, str});
            } else {
                this.buttonTitle = str;
            }
        }

        public void setButtonTitleColor(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "31771537")) {
                iSurgeon.surgeon$dispatch("31771537", new Object[]{this, str});
            } else {
                this.buttonTitleColor = str;
            }
        }

        public void setContent(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "676257815")) {
                iSurgeon.surgeon$dispatch("676257815", new Object[]{this, str});
            } else {
                this.content = str;
            }
        }

        public void setContentColor(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "983731076")) {
                iSurgeon.surgeon$dispatch("983731076", new Object[]{this, str});
            } else {
                this.contentColor = str;
            }
        }

        public void setContentIcon(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1682838242")) {
                iSurgeon.surgeon$dispatch("-1682838242", new Object[]{this, str});
            } else {
                this.contentIcon = str;
            }
        }

        public void setCountdownText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "561021426")) {
                iSurgeon.surgeon$dispatch("561021426", new Object[]{this, str});
            } else {
                this.countdownText = str;
            }
        }

        public void setCountdownTextColor(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1235593")) {
                iSurgeon.surgeon$dispatch("1235593", new Object[]{this, str});
            } else {
                this.countdownTextColor = str;
            }
        }

        public void setCountdownTextSuffix(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "459529441")) {
                iSurgeon.surgeon$dispatch("459529441", new Object[]{this, str});
            } else {
                this.countdownTextSuffix = str;
            }
        }

        public void setItemBottomImage(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "232793395")) {
                iSurgeon.surgeon$dispatch("232793395", new Object[]{this, str});
            } else {
                this.itemBottomImage = str;
            }
        }

        public void setItemImage(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "15387048")) {
                iSurgeon.surgeon$dispatch("15387048", new Object[]{this, str});
            } else {
                this.itemImage = str;
            }
        }

        public void setPopImage(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1130755100")) {
                iSurgeon.surgeon$dispatch("-1130755100", new Object[]{this, str});
            } else {
                this.popImage = str;
            }
        }

        public void setPopText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-964345198")) {
                iSurgeon.surgeon$dispatch("-964345198", new Object[]{this, str});
            } else {
                this.popText = str;
            }
        }

        public void setPopText1(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-991105989")) {
                iSurgeon.surgeon$dispatch("-991105989", new Object[]{this, str});
            } else {
                this.popText1 = str;
            }
        }

        public void setPriceBGImage(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1413890849")) {
                iSurgeon.surgeon$dispatch("1413890849", new Object[]{this, str});
            } else {
                this.priceBGImage = str;
            }
        }

        public void setPriceValue(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1577822522")) {
                iSurgeon.surgeon$dispatch("-1577822522", new Object[]{this, str});
            } else {
                this.priceValue = str;
            }
        }

        public void setStatus(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1592860220")) {
                iSurgeon.surgeon$dispatch("1592860220", new Object[]{this, str});
            } else {
                this.status = str;
            }
        }

        public void setText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1445250143")) {
                iSurgeon.surgeon$dispatch("-1445250143", new Object[]{this, str});
            } else {
                this.text = str;
            }
        }

        public void setTextColor(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "85186106")) {
                iSurgeon.surgeon$dispatch("85186106", new Object[]{this, str});
            } else {
                this.textColor = str;
            }
        }
    }

    public String getAppIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "736180421") ? (String) iSurgeon.surgeon$dispatch("736180421", new Object[]{this}) : this.appIcon;
    }

    public String getBizId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2103504359") ? (String) iSurgeon.surgeon$dispatch("-2103504359", new Object[]{this}) : this.bizId;
    }

    public BusinessDTO getBusiness() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1980991536") ? (BusinessDTO) iSurgeon.surgeon$dispatch("-1980991536", new Object[]{this}) : this.business;
    }

    public String getNextRefreshTimeMillis() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "33933830") ? (String) iSurgeon.surgeon$dispatch("33933830", new Object[]{this}) : this.nextRefreshTimeMillis;
    }

    public void setAppIcon(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-269497007")) {
            iSurgeon.surgeon$dispatch("-269497007", new Object[]{this, str});
        } else {
            this.appIcon = str;
        }
    }

    public void setBizId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1707241853")) {
            iSurgeon.surgeon$dispatch("1707241853", new Object[]{this, str});
        } else {
            this.bizId = str;
        }
    }

    public void setBusiness(BusinessDTO businessDTO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "18548856")) {
            iSurgeon.surgeon$dispatch("18548856", new Object[]{this, businessDTO});
        } else {
            this.business = businessDTO;
        }
    }

    public void setNextRefreshTimeMillis(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "587013936")) {
            iSurgeon.surgeon$dispatch("587013936", new Object[]{this, str});
        } else {
            this.nextRefreshTimeMillis = str;
        }
    }
}
