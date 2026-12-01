package com.alibaba.aliexpresshd.push.pojo;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NotificationCustomResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String action;
    private TitleResult actionTitle;
    private String bgExpSubUrl;
    private String bgExpSubUrlDark;
    private String bgExpUrl;
    private String bgExpUrlDark;
    private String bgSubUrl;
    private String bgSubUrlDark;
    private String bgUrl;
    private String bgUrlDark;
    private TitleResult countDownTitle;
    private TitleResult couponTitle;
    private String customUI;
    private String disappearTime;
    private String dismiss;
    private String engTime;
    private String fatigueControl;
    private String fsTimeEnd;
    private String fsTimeStart;
    private String gifValue;
    private TitleResult mainTitle;
    private TitleResult secondSubTitle;
    private TitleResult subTitle;
    private String type;

    public static class TitleResult implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String color;
        private String colorDark;
        private String gbColor;
        private String size;
        private String value;

        public String getColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1304107914") ? (String) iSurgeon.surgeon$dispatch("1304107914", new Object[]{this}) : this.color;
        }

        public String getColorDark() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "969072800") ? (String) iSurgeon.surgeon$dispatch("969072800", new Object[]{this}) : this.colorDark;
        }

        public String getGbColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1464730607") ? (String) iSurgeon.surgeon$dispatch("1464730607", new Object[]{this}) : this.gbColor;
        }

        public String getSize() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2019569168") ? (String) iSurgeon.surgeon$dispatch("-2019569168", new Object[]{this}) : this.size;
        }

        public String getValue() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-661067112") ? (String) iSurgeon.surgeon$dispatch("-661067112", new Object[]{this}) : this.value;
        }

        public void setColor(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-30960084")) {
                iSurgeon.surgeon$dispatch("-30960084", new Object[]{this, str});
            } else {
                this.color = str;
            }
        }

        public void setColorDark(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1988719146")) {
                iSurgeon.surgeon$dispatch("-1988719146", new Object[]{this, str});
            } else {
                this.colorDark = str;
            }
        }

        public void setGbColor(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "840722279")) {
                iSurgeon.surgeon$dispatch("840722279", new Object[]{this, str});
            } else {
                this.gbColor = str;
            }
        }

        public void setSize(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1525108462")) {
                iSurgeon.surgeon$dispatch("1525108462", new Object[]{this, str});
            } else {
                this.size = str;
            }
        }

        public void setValue(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-821843746")) {
                iSurgeon.surgeon$dispatch("-821843746", new Object[]{this, str});
            } else {
                this.value = str;
            }
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-636108087")) {
                return (String) iSurgeon.surgeon$dispatch("-636108087", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("TitleResult{value='");
            sb2.append(this.value);
            sb2.append("', color='");
            sb2.append(this.color);
            sb2.append("', colorDark='");
            sb2.append(this.colorDark);
            sb2.append("', size='");
            sb2.append(this.size);
            sb2.append("', gbColor='");
            return a0.b(sb2, this.gbColor, "'}");
        }
    }

    public String getAction() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1351857514") ? (String) iSurgeon.surgeon$dispatch("-1351857514", new Object[]{this}) : this.action;
    }

    public TitleResult getActionTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1270302969") ? (TitleResult) iSurgeon.surgeon$dispatch("1270302969", new Object[]{this}) : this.actionTitle;
    }

    public String getBgExpSubUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1055543453") ? (String) iSurgeon.surgeon$dispatch("1055543453", new Object[]{this}) : this.bgExpSubUrl;
    }

    public String getBgExpSubUrlDark() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-413445069") ? (String) iSurgeon.surgeon$dispatch("-413445069", new Object[]{this}) : this.bgExpSubUrlDark;
    }

    public String getBgExpUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1883444055") ? (String) iSurgeon.surgeon$dispatch("1883444055", new Object[]{this}) : this.bgExpUrl;
    }

    public String getBgExpUrlDark() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1690315245") ? (String) iSurgeon.surgeon$dispatch("1690315245", new Object[]{this}) : this.bgExpUrlDark;
    }

    public String getBgSubUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "897509332") ? (String) iSurgeon.surgeon$dispatch("897509332", new Object[]{this}) : this.bgSubUrl;
    }

    public String getBgSubUrlDark() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-959219734") ? (String) iSurgeon.surgeon$dispatch("-959219734", new Object[]{this}) : this.bgSubUrlDark;
    }

    public String getBgUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1445306240") ? (String) iSurgeon.surgeon$dispatch("1445306240", new Object[]{this}) : this.bgUrl;
    }

    public String getBgUrlDark() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1086224790") ? (String) iSurgeon.surgeon$dispatch("1086224790", new Object[]{this}) : this.bgUrlDark;
    }

    public TitleResult getCountDownTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2016740662") ? (TitleResult) iSurgeon.surgeon$dispatch("-2016740662", new Object[]{this}) : this.countDownTitle;
    }

    public TitleResult getCouponTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1383154409") ? (TitleResult) iSurgeon.surgeon$dispatch("1383154409", new Object[]{this}) : this.couponTitle;
    }

    public String getCustomUI() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-899425435") ? (String) iSurgeon.surgeon$dispatch("-899425435", new Object[]{this}) : this.customUI;
    }

    public String getDisappearTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "641229734") ? (String) iSurgeon.surgeon$dispatch("641229734", new Object[]{this}) : this.disappearTime;
    }

    public String getDismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1524849760") ? (String) iSurgeon.surgeon$dispatch("1524849760", new Object[]{this}) : this.dismiss;
    }

    public String getEngTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-142036959") ? (String) iSurgeon.surgeon$dispatch("-142036959", new Object[]{this}) : this.engTime;
    }

    public String getFatigueControl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "447443958") ? (String) iSurgeon.surgeon$dispatch("447443958", new Object[]{this}) : this.fatigueControl;
    }

    public String getFsTimeEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1451670231") ? (String) iSurgeon.surgeon$dispatch("1451670231", new Object[]{this}) : this.fsTimeEnd;
    }

    public String getFsTimeStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1748354206") ? (String) iSurgeon.surgeon$dispatch("1748354206", new Object[]{this}) : this.fsTimeStart;
    }

    public String getGifValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1733539245") ? (String) iSurgeon.surgeon$dispatch("1733539245", new Object[]{this}) : this.gifValue;
    }

    public TitleResult getMainTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1087515716") ? (TitleResult) iSurgeon.surgeon$dispatch("-1087515716", new Object[]{this}) : this.mainTitle;
    }

    public TitleResult getSecondSubTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1016922021") ? (TitleResult) iSurgeon.surgeon$dispatch("1016922021", new Object[]{this}) : this.secondSubTitle;
    }

    public TitleResult getSubTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-539906823") ? (TitleResult) iSurgeon.surgeon$dispatch("-539906823", new Object[]{this}) : this.subTitle;
    }

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-470936870") ? (String) iSurgeon.surgeon$dispatch("-470936870", new Object[]{this}) : this.type;
    }

    public void setAction(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-353001976")) {
            iSurgeon.surgeon$dispatch("-353001976", new Object[]{this, str});
        } else {
            this.action = str;
        }
    }

    public void setActionTitle(TitleResult titleResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "485978349")) {
            iSurgeon.surgeon$dispatch("485978349", new Object[]{this, titleResult});
        } else {
            this.actionTitle = titleResult;
        }
    }

    public void setBgExpSubUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "357124729")) {
            iSurgeon.surgeon$dispatch("357124729", new Object[]{this, str});
        } else {
            this.bgExpSubUrl = str;
        }
    }

    public void setBgExpSubUrlDark(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "349918115")) {
            iSurgeon.surgeon$dispatch("349918115", new Object[]{this, str});
        } else {
            this.bgExpSubUrlDark = str;
        }
    }

    public void setBgExpUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1625104281")) {
            iSurgeon.surgeon$dispatch("-1625104281", new Object[]{this, str});
        } else {
            this.bgExpUrl = str;
        }
    }

    public void setBgExpUrlDark(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1258046097")) {
            iSurgeon.surgeon$dispatch("1258046097", new Object[]{this, str});
        } else {
            this.bgExpUrlDark = str;
        }
    }

    public void setBgSubUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2124309622")) {
            iSurgeon.surgeon$dispatch("-2124309622", new Object[]{this, str});
        } else {
            this.bgSubUrl = str;
        }
    }

    public void setBgSubUrlDark(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "726840372")) {
            iSurgeon.surgeon$dispatch("726840372", new Object[]{this, str});
        } else {
            this.bgSubUrlDark = str;
        }
    }

    public void setBgUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "51220726")) {
            iSurgeon.surgeon$dispatch("51220726", new Object[]{this, str});
        } else {
            this.bgUrl = str;
        }
    }

    public void setBgUrlDark(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1642992544")) {
            iSurgeon.surgeon$dispatch("1642992544", new Object[]{this, str});
        } else {
            this.bgUrlDark = str;
        }
    }

    public void setCountDownTitle(TitleResult titleResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2011690540")) {
            iSurgeon.surgeon$dispatch("-2011690540", new Object[]{this, titleResult});
        } else {
            this.countDownTitle = titleResult;
        }
    }

    public void setCouponTitle(TitleResult titleResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-310594307")) {
            iSurgeon.surgeon$dispatch("-310594307", new Object[]{this, titleResult});
        } else {
            this.couponTitle = titleResult;
        }
    }

    public void setCustomUI(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1994712551")) {
            iSurgeon.surgeon$dispatch("-1994712551", new Object[]{this, str});
        } else {
            this.customUI = str;
        }
    }

    public void setDisappearTime(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "829588880")) {
            iSurgeon.surgeon$dispatch("829588880", new Object[]{this, str});
        } else {
            this.disappearTime = str;
        }
    }

    public void setDismiss(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1590551274")) {
            iSurgeon.surgeon$dispatch("-1590551274", new Object[]{this, str});
        } else {
            this.dismiss = str;
        }
    }

    public void setEngTime(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1724432011")) {
            iSurgeon.surgeon$dispatch("-1724432011", new Object[]{this, str});
        } else {
            this.engTime = str;
        }
    }

    public void setFatigueControl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1868754088")) {
            iSurgeon.surgeon$dispatch("1868754088", new Object[]{this, str});
        } else {
            this.fatigueControl = str;
        }
    }

    public void setFsTimeEnd(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "86899327")) {
            iSurgeon.surgeon$dispatch("86899327", new Object[]{this, str});
        } else {
            this.fsTimeEnd = str;
        }
    }

    public void setFsTimeStart(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "359421592")) {
            iSurgeon.surgeon$dispatch("359421592", new Object[]{this, str});
        } else {
            this.fsTimeStart = str;
        }
    }

    public void setGifValue(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1977186095")) {
            iSurgeon.surgeon$dispatch("-1977186095", new Object[]{this, str});
        } else {
            this.gifValue = str;
        }
    }

    public void setMainTitle(TitleResult titleResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "357370762")) {
            iSurgeon.surgeon$dispatch("357370762", new Object[]{this, titleResult});
        } else {
            this.mainTitle = titleResult;
        }
    }

    public void setSecondSubTitle(TitleResult titleResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1837539417")) {
            iSurgeon.surgeon$dispatch("1837539417", new Object[]{this, titleResult});
        } else {
            this.secondSubTitle = titleResult;
        }
    }

    public void setSubTitle(TitleResult titleResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1691085179")) {
            iSurgeon.surgeon$dispatch("-1691085179", new Object[]{this, titleResult});
        } else {
            this.subTitle = titleResult;
        }
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2006897852")) {
            iSurgeon.surgeon$dispatch("-2006897852", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1456054088")) {
            return (String) iSurgeon.surgeon$dispatch("-1456054088", new Object[]{this});
        }
        return "NotificationCustomResult{type='" + this.type + "', bgUrl='" + this.bgUrl + "', bgSubUrl='" + this.bgSubUrl + "', bgUrlDark='" + this.bgUrlDark + "', bgSubUrlDark='" + this.bgSubUrlDark + "', bgExpUrl='" + this.bgExpUrl + "', bgExpSubUrl='" + this.bgExpSubUrl + "', bgExpUrlDark='" + this.bgExpUrlDark + "', bgExpSubUrlDark='" + this.bgExpSubUrlDark + "', mainTitle=" + this.mainTitle + ", subTitle=" + this.subTitle + ", secondSubTitle=" + this.secondSubTitle + ", couponTitle=" + this.couponTitle + ", actionTitle=" + this.actionTitle + ", countDownTitle=" + this.countDownTitle + '}';
    }
}
