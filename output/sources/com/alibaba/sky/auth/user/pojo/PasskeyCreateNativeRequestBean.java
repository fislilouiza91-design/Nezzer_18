package com.alibaba.sky.auth.user.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PasskeyCreateNativeRequestBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -2914371829114014608L;
    private String attestation;
    private AuthenticatorSelectionBean authenticatorSelection;
    private String challenge;
    private List<ExcludeCredentialsBean> excludeCredentials;
    private List<PubKeyCredParamsBean> pubKeyCredParams;

    /* JADX INFO: renamed from: rp, reason: collision with root package name */
    private RpBean f14897rp;
    private int timeout;
    private UserBean user;

    public static class ExcludeCredentialsBean {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String id;
        private String type;

        public String getId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "552019956") ? (String) iSurgeon.surgeon$dispatch("552019956", new Object[]{this}) : this.id;
        }

        public String getType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-130582253") ? (String) iSurgeon.surgeon$dispatch("-130582253", new Object[]{this}) : this.type;
        }

        public void setId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1225898390")) {
                iSurgeon.surgeon$dispatch("-1225898390", new Object[]{this, str});
            } else {
                this.id = str;
            }
        }

        public void setType(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-45839317")) {
                iSurgeon.surgeon$dispatch("-45839317", new Object[]{this, str});
            } else {
                this.type = str;
            }
        }
    }

    public static class PubKeyCredParamsBean {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private int alg;
        private String type;

        public PubKeyCredParamsBean(String str, int i12) {
            this.type = str;
            this.alg = i12;
        }

        public int getAlg() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1436680794") ? ((Integer) iSurgeon.surgeon$dispatch("-1436680794", new Object[]{this})).intValue() : this.alg;
        }

        public String getType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1430941407") ? (String) iSurgeon.surgeon$dispatch("1430941407", new Object[]{this}) : this.type;
        }

        public void setAlg(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "349403428")) {
                iSurgeon.surgeon$dispatch("349403428", new Object[]{this, Integer.valueOf(i12)});
            } else {
                this.alg = i12;
            }
        }

        public void setType(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1116753887")) {
                iSurgeon.surgeon$dispatch("1116753887", new Object[]{this, str});
            } else {
                this.type = str;
            }
        }
    }

    public static class UserBean {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String displayName;
        private String id;
        private String name;

        public UserBean(String str, String str2, String str3) {
            this.id = str;
            this.name = str2;
            this.displayName = str3;
        }

        public String getDisplayName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "370212275") ? (String) iSurgeon.surgeon$dispatch("370212275", new Object[]{this}) : this.displayName;
        }

        public String getId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "243547915") ? (String) iSurgeon.surgeon$dispatch("243547915", new Object[]{this}) : this.id;
        }

        public String getName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2102771909") ? (String) iSurgeon.surgeon$dispatch("-2102771909", new Object[]{this}) : this.name;
        }

        public void setDisplayName(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "586694691")) {
                iSurgeon.surgeon$dispatch("586694691", new Object[]{this, str});
            } else {
                this.displayName = str;
            }
        }

        public void setId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2096370227")) {
                iSurgeon.surgeon$dispatch("2096370227", new Object[]{this, str});
            } else {
                this.id = str;
            }
        }

        public void setName(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1054176509")) {
                iSurgeon.surgeon$dispatch("-1054176509", new Object[]{this, str});
            } else {
                this.name = str;
            }
        }
    }

    public String getAttestation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1449481515") ? (String) iSurgeon.surgeon$dispatch("-1449481515", new Object[]{this}) : this.attestation;
    }

    public AuthenticatorSelectionBean getAuthenticatorSelection() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1420624449") ? (AuthenticatorSelectionBean) iSurgeon.surgeon$dispatch("-1420624449", new Object[]{this}) : this.authenticatorSelection;
    }

    public String getChallenge() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "120383336") ? (String) iSurgeon.surgeon$dispatch("120383336", new Object[]{this}) : this.challenge;
    }

    public List<ExcludeCredentialsBean> getExcludeCredentials() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1879843962") ? (List) iSurgeon.surgeon$dispatch("1879843962", new Object[]{this}) : this.excludeCredentials;
    }

    public List<PubKeyCredParamsBean> getPubKeyCredParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-349367186") ? (List) iSurgeon.surgeon$dispatch("-349367186", new Object[]{this}) : this.pubKeyCredParams;
    }

    public RpBean getRp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1629358379") ? (RpBean) iSurgeon.surgeon$dispatch("-1629358379", new Object[]{this}) : this.f14897rp;
    }

    public int getTimeout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1237382125") ? ((Integer) iSurgeon.surgeon$dispatch("1237382125", new Object[]{this})).intValue() : this.timeout;
    }

    public UserBean getUser() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-473158337") ? (UserBean) iSurgeon.surgeon$dispatch("-473158337", new Object[]{this}) : this.user;
    }

    public void setAttestation(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "10762049")) {
            iSurgeon.surgeon$dispatch("10762049", new Object[]{this, str});
        } else {
            this.attestation = str;
        }
    }

    public void setAuthenticatorSelection(AuthenticatorSelectionBean authenticatorSelectionBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1791626825")) {
            iSurgeon.surgeon$dispatch("1791626825", new Object[]{this, authenticatorSelectionBean});
        } else {
            this.authenticatorSelection = authenticatorSelectionBean;
        }
    }

    public void setChallenge(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1766678542")) {
            iSurgeon.surgeon$dispatch("1766678542", new Object[]{this, str});
        } else {
            this.challenge = str;
        }
    }

    public void setExcludeCredentials(List<ExcludeCredentialsBean> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2120627310")) {
            iSurgeon.surgeon$dispatch("-2120627310", new Object[]{this, list});
        } else {
            this.excludeCredentials = list;
        }
    }

    public void setPubKeyCredParams(List<PubKeyCredParamsBean> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-452008162")) {
            iSurgeon.surgeon$dispatch("-452008162", new Object[]{this, list});
        } else {
            this.pubKeyCredParams = list;
        }
    }

    public void setRp(RpBean rpBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "169583535")) {
            iSurgeon.surgeon$dispatch("169583535", new Object[]{this, rpBean});
        } else {
            this.f14897rp = rpBean;
        }
    }

    public void setTimeout(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2067566147")) {
            iSurgeon.surgeon$dispatch("-2067566147", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.timeout = i12;
        }
    }

    public void setUser(UserBean userBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1045606427")) {
            iSurgeon.surgeon$dispatch("-1045606427", new Object[]{this, userBean});
        } else {
            this.user = userBean;
        }
    }

    public static class AuthenticatorSelectionBean {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String authenticatorAttachment;
        private boolean requireResidentKey;
        private String residentKey;
        private String userVerification;

        public AuthenticatorSelectionBean(String str, boolean z12, String str2, String str3) {
            this.authenticatorAttachment = str;
            this.requireResidentKey = z12;
            this.residentKey = str2;
            this.userVerification = str3;
        }

        public String getAuthenticatorAttachment() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-341494134") ? (String) iSurgeon.surgeon$dispatch("-341494134", new Object[]{this}) : this.authenticatorAttachment;
        }

        public String getResidentKey() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1593427331") ? (String) iSurgeon.surgeon$dispatch("1593427331", new Object[]{this}) : this.residentKey;
        }

        public String getUserVerification() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "287009704") ? (String) iSurgeon.surgeon$dispatch("287009704", new Object[]{this}) : this.userVerification;
        }

        public boolean isRequireResidentKey() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1010159814") ? ((Boolean) iSurgeon.surgeon$dispatch("1010159814", new Object[]{this})).booleanValue() : this.requireResidentKey;
        }

        public void setAuthenticatorAttachment(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1350832084")) {
                iSurgeon.surgeon$dispatch("-1350832084", new Object[]{this, str});
            } else {
                this.authenticatorAttachment = str;
            }
        }

        public void setRequireResidentKey(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1791854356")) {
                iSurgeon.surgeon$dispatch("-1791854356", new Object[]{this, Boolean.valueOf(z12)});
            } else {
                this.requireResidentKey = z12;
            }
        }

        public void setResidentKey(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-148344237")) {
                iSurgeon.surgeon$dispatch("-148344237", new Object[]{this, str});
            } else {
                this.residentKey = str;
            }
        }

        public void setUserVerification(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-864428490")) {
                iSurgeon.surgeon$dispatch("-864428490", new Object[]{this, str});
            } else {
                this.userVerification = str;
            }
        }

        public AuthenticatorSelectionBean() {
        }
    }
}
