package com.aliexpress.module.shippingaddress.bean;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AddressCommonData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private ExplainTipInfo explainTipInfo;

    @Nullable
    private String tips;
    private boolean tipsAlwaysShow;

    @Nullable
    private String title;

    @Nullable
    private WarnTipInfo warnTipInfo;

    public static class ExplainTipInfo implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String bubbleText;

        @Nullable
        private String icon;

        @Nullable
        private String text;

        @Nullable
        public String getBubbleText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "416331929") ? (String) iSurgeon.surgeon$dispatch("416331929", new Object[]{this}) : this.bubbleText;
        }

        @Nullable
        public String getIcon() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1055365369") ? (String) iSurgeon.surgeon$dispatch("1055365369", new Object[]{this}) : this.icon;
        }

        @Nullable
        public String getText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1381679187") ? (String) iSurgeon.surgeon$dispatch("-1381679187", new Object[]{this}) : this.text;
        }

        public void setBubbleText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2088495515")) {
                iSurgeon.surgeon$dispatch("-2088495515", new Object[]{this, str});
            } else {
                this.bubbleText = str;
            }
        }

        public void setIcon(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1936168699")) {
                iSurgeon.surgeon$dispatch("-1936168699", new Object[]{this, str});
            } else {
                this.icon = str;
            }
        }

        public void setText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-175138607")) {
                iSurgeon.surgeon$dispatch("-175138607", new Object[]{this, str});
            } else {
                this.text = str;
            }
        }
    }

    public static class WarnTipInfo implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String bgColor;

        @Nullable
        private String icon;

        @Nullable
        private String text;

        @Nullable
        public String getBgColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1461458409") ? (String) iSurgeon.surgeon$dispatch("1461458409", new Object[]{this}) : this.bgColor;
        }

        @Nullable
        public String getIcon() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1643000124") ? (String) iSurgeon.surgeon$dispatch("-1643000124", new Object[]{this}) : this.icon;
        }

        @Nullable
        public String getText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "214922616") ? (String) iSurgeon.surgeon$dispatch("214922616", new Object[]{this}) : this.text;
        }

        public void setBgColor(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "739284141")) {
                iSurgeon.surgeon$dispatch("739284141", new Object[]{this, str});
            } else {
                this.bgColor = str;
            }
        }

        public void setIcon(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "313846938")) {
                iSurgeon.surgeon$dispatch("313846938", new Object[]{this, str});
            } else {
                this.icon = str;
            }
        }

        public void setText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2074877030")) {
                iSurgeon.surgeon$dispatch("2074877030", new Object[]{this, str});
            } else {
                this.text = str;
            }
        }
    }

    @Nullable
    public ExplainTipInfo getExplainTipInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "394353478") ? (ExplainTipInfo) iSurgeon.surgeon$dispatch("394353478", new Object[]{this}) : this.explainTipInfo;
    }

    @Nullable
    public String getTips() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1552864670") ? (String) iSurgeon.surgeon$dispatch("-1552864670", new Object[]{this}) : this.tips;
    }

    @Nullable
    public String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1410911580") ? (String) iSurgeon.surgeon$dispatch("-1410911580", new Object[]{this}) : this.title;
    }

    @Nullable
    public WarnTipInfo getWarnTipInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1244133038") ? (WarnTipInfo) iSurgeon.surgeon$dispatch("1244133038", new Object[]{this}) : this.warnTipInfo;
    }

    public boolean isTipsAlwaysShow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "728016596") ? ((Boolean) iSurgeon.surgeon$dispatch("728016596", new Object[]{this})).booleanValue() : this.tipsAlwaysShow;
    }

    public void setExplainTipInfo(@Nullable ExplainTipInfo explainTipInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-273626854")) {
            iSurgeon.surgeon$dispatch("-273626854", new Object[]{this, explainTipInfo});
        } else {
            this.explainTipInfo = explainTipInfo;
        }
    }

    public void setTips(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1186921284")) {
            iSurgeon.surgeon$dispatch("-1186921284", new Object[]{this, str});
        } else {
            this.tips = str;
        }
    }

    public void setTipsAlwaysShow(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-974096978")) {
            iSurgeon.surgeon$dispatch("-974096978", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.tipsAlwaysShow = z12;
        }
    }

    public void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1702781522")) {
            iSurgeon.surgeon$dispatch("1702781522", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public void setWarnTipInfo(@Nullable WarnTipInfo warnTipInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1643099610")) {
            iSurgeon.surgeon$dispatch("-1643099610", new Object[]{this, warnTipInfo});
        } else {
            this.warnTipInfo = warnTipInfo;
        }
    }
}
