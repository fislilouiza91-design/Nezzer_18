package com.alibaba.sky.auth.user.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class LoginConfigs {
    public boolean canOpenEuWallet = false;
    public ExtendConfig extendConfig;
    public NewbieBenefits newbieBenefits;
    public SnsConfig snsConfig;

    public static class CustomFields implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String aheName;
        private String aheUrl;
        private String aheVersion;
        private String hsfResult;
        private String spm;

        public String getAheName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1531604180") ? (String) iSurgeon.surgeon$dispatch("1531604180", new Object[]{this}) : this.aheName;
        }

        public String getAheUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2043560452") ? (String) iSurgeon.surgeon$dispatch("-2043560452", new Object[]{this}) : this.aheUrl;
        }

        public String getAheVersion() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1697098267") ? (String) iSurgeon.surgeon$dispatch("-1697098267", new Object[]{this}) : this.aheVersion;
        }

        public String getHsfResult() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "912185155") ? (String) iSurgeon.surgeon$dispatch("912185155", new Object[]{this}) : this.hsfResult;
        }

        public String getSpm() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-877828037") ? (String) iSurgeon.surgeon$dispatch("-877828037", new Object[]{this}) : this.spm;
        }

        public void setAheName(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1381164254")) {
                iSurgeon.surgeon$dispatch("-1381164254", new Object[]{this, str});
            } else {
                this.aheName = str;
            }
        }

        public void setAheUrl(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-320956574")) {
                iSurgeon.surgeon$dispatch("-320956574", new Object[]{this, str});
            } else {
                this.aheUrl = str;
            }
        }

        public void setAheVersion(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1114645145")) {
                iSurgeon.surgeon$dispatch("1114645145", new Object[]{this, str});
            } else {
                this.aheVersion = str;
            }
        }

        public void setHsfResult(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "542731155")) {
                iSurgeon.surgeon$dispatch("542731155", new Object[]{this, str});
            } else {
                this.hsfResult = str;
            }
        }

        public void setSpm(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-24317285")) {
                iSurgeon.surgeon$dispatch("-24317285", new Object[]{this, str});
            } else {
                this.spm = str;
            }
        }
    }

    public static class ExtendConfig {
        public List<String> bindPhoneGuideScene;
        public String ipCountryCode;
        public String loginTheme;
        public String notice;
        public List<String> openPushGuideScene;
        public List<String> snsForNewUser;
        public List<String> supportLoginType;
        public List<String> supportPhoneCountries;
        public List<String> supportRegisterType;
    }

    public static class NewbieBenefits implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private CustomFields customFields;
        private String headerImage;
        private double heightToWidthRatio;
        private String houyiTrack;
        private String image;
        public RegisterFinishBenefits registerFinishBenefits;
        private String subText;
        private String text;

        public CustomFields getCustomFields() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1675946275") ? (CustomFields) iSurgeon.surgeon$dispatch("1675946275", new Object[]{this}) : this.customFields;
        }

        public String getHeaderImage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "210551369") ? (String) iSurgeon.surgeon$dispatch("210551369", new Object[]{this}) : this.headerImage;
        }

        public double getHeightToWidthRatio() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-631495380") ? ((Double) iSurgeon.surgeon$dispatch("-631495380", new Object[]{this})).doubleValue() : this.heightToWidthRatio;
        }

        public String getHouyiTrack() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-640488792") ? (String) iSurgeon.surgeon$dispatch("-640488792", new Object[]{this}) : this.houyiTrack;
        }

        public String getImage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-886210474") ? (String) iSurgeon.surgeon$dispatch("-886210474", new Object[]{this}) : this.image;
        }

        public RegisterFinishBenefits getRegisterFinishBenefits() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1906963037") ? (RegisterFinishBenefits) iSurgeon.surgeon$dispatch("-1906963037", new Object[]{this}) : this.registerFinishBenefits;
        }

        public String getSubText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1297266056") ? (String) iSurgeon.surgeon$dispatch("1297266056", new Object[]{this}) : this.subText;
        }

        public String getText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1704581176") ? (String) iSurgeon.surgeon$dispatch("-1704581176", new Object[]{this}) : this.text;
        }

        public void setCustomFields(CustomFields customFields) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1443820247")) {
                iSurgeon.surgeon$dispatch("1443820247", new Object[]{this, customFields});
            } else {
                this.customFields = customFields;
            }
        }

        public void setHeaderImage(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-67826099")) {
                iSurgeon.surgeon$dispatch("-67826099", new Object[]{this, str});
            } else {
                this.headerImage = str;
            }
        }

        public void setHeightToWidthRatio(double d12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1553170740")) {
                iSurgeon.surgeon$dispatch("-1553170740", new Object[]{this, Double.valueOf(d12)});
            } else {
                this.heightToWidthRatio = d12;
            }
        }

        public void setHouyiTrack(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-490199498")) {
                iSurgeon.surgeon$dispatch("-490199498", new Object[]{this, str});
            } else {
                this.houyiTrack = str;
            }
        }

        public void setImage(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "788646624")) {
                iSurgeon.surgeon$dispatch("788646624", new Object[]{this, str});
            } else {
                this.image = str;
            }
        }

        public void setRegisterFinishBenefits(RegisterFinishBenefits registerFinishBenefits) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "412908487")) {
                iSurgeon.surgeon$dispatch("412908487", new Object[]{this, registerFinishBenefits});
            } else {
                this.registerFinishBenefits = registerFinishBenefits;
            }
        }

        public void setSubText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-55711506")) {
                iSurgeon.surgeon$dispatch("-55711506", new Object[]{this, str});
            } else {
                this.subText = str;
            }
        }

        public void setText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1595165674")) {
                iSurgeon.surgeon$dispatch("-1595165674", new Object[]{this, str});
            } else {
                this.text = str;
            }
        }
    }

    public static class RegisterFinishBenefits implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String benefitsPageUrl;
        private boolean display;
        private String displayType;

        public String getBenefitsPageUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-597222089") ? (String) iSurgeon.surgeon$dispatch("-597222089", new Object[]{this}) : this.benefitsPageUrl;
        }

        public String getDisplayType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1272781233") ? (String) iSurgeon.surgeon$dispatch("-1272781233", new Object[]{this}) : this.displayType;
        }

        public boolean isDisplay() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-153531297") ? ((Boolean) iSurgeon.surgeon$dispatch("-153531297", new Object[]{this})).booleanValue() : this.display;
        }

        public void setBenefitsPageUrl(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1052202209")) {
                iSurgeon.surgeon$dispatch("-1052202209", new Object[]{this, str});
            } else {
                this.benefitsPageUrl = str;
            }
        }

        public void setDisplay(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1280390301")) {
                iSurgeon.surgeon$dispatch("1280390301", new Object[]{this, Boolean.valueOf(z12)});
            } else {
                this.display = z12;
            }
        }

        public void setDisplayType(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1193503495")) {
                iSurgeon.surgeon$dispatch("1193503495", new Object[]{this, str});
            } else {
                this.displayType = str;
            }
        }
    }

    public static class SnsConfig {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public List<String> displayItems;
        private List<OidcSnsItemsBean> oidcSnsItems;

        public static class OidcSnsItemsBean {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private String clientId;
            private String discoverUrl;
            private String issuerUrl;
            private String name;
            private String redirectUrl;
            private String scope;
            private String state;

            public String getClientId() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-956876000") ? (String) iSurgeon.surgeon$dispatch("-956876000", new Object[]{this}) : this.clientId;
            }

            public String getDiscoverUrl() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1514204382") ? (String) iSurgeon.surgeon$dispatch("-1514204382", new Object[]{this}) : this.discoverUrl;
            }

            public String getIssuerUrl() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-159932782") ? (String) iSurgeon.surgeon$dispatch("-159932782", new Object[]{this}) : this.issuerUrl;
            }

            public String getName() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1310132837") ? (String) iSurgeon.surgeon$dispatch("1310132837", new Object[]{this}) : this.name;
            }

            public String getRedirectUrl() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2099663311") ? (String) iSurgeon.surgeon$dispatch("2099663311", new Object[]{this}) : this.redirectUrl;
            }

            public String getScope() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1007296912") ? (String) iSurgeon.surgeon$dispatch("-1007296912", new Object[]{this}) : this.scope;
            }

            public String getState() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1955535827") ? (String) iSurgeon.surgeon$dispatch("-1955535827", new Object[]{this}) : this.state;
            }

            public void setClientId(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "519287230")) {
                    iSurgeon.surgeon$dispatch("519287230", new Object[]{this, str});
                } else {
                    this.clientId = str;
                }
            }

            public void setDiscoverUrl(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1995646828")) {
                    iSurgeon.surgeon$dispatch("-1995646828", new Object[]{this, str});
                } else {
                    this.discoverUrl = str;
                }
            }

            public void setIssuerUrl(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1666813476")) {
                    iSurgeon.surgeon$dispatch("1666813476", new Object[]{this, str});
                } else {
                    this.issuerUrl = str;
                }
            }

            public void setName(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1666655513")) {
                    iSurgeon.surgeon$dispatch("1666655513", new Object[]{this, str});
                } else {
                    this.name = str;
                }
            }

            public void setRedirectUrl(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1634898041")) {
                    iSurgeon.surgeon$dispatch("-1634898041", new Object[]{this, str});
                } else {
                    this.redirectUrl = str;
                }
            }

            public void setScope(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1329934342")) {
                    iSurgeon.surgeon$dispatch("1329934342", new Object[]{this, str});
                } else {
                    this.scope = str;
                }
            }

            public void setState(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1999299049")) {
                    iSurgeon.surgeon$dispatch("1999299049", new Object[]{this, str});
                } else {
                    this.state = str;
                }
            }
        }

        public List<OidcSnsItemsBean> getOidcSnsItems() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "603305689") ? (List) iSurgeon.surgeon$dispatch("603305689", new Object[]{this}) : this.oidcSnsItems;
        }

        public void setOidcSnsItems(List<OidcSnsItemsBean> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "318270483")) {
                iSurgeon.surgeon$dispatch("318270483", new Object[]{this, list});
            } else {
                this.oidcSnsItems = list;
            }
        }
    }
}
