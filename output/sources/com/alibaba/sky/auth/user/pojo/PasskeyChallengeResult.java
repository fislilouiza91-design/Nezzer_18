package com.alibaba.sky.auth.user.pojo;

import androidx.recyclerview.widget.c;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PasskeyChallengeResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -1492978113168097183L;
    private int code;
    private String codeInfo;
    private ReturnObjectBean returnObject;
    private boolean success;

    public static class ReturnObjectBean {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String challenge;
        private ArrayList<String> credentialIds;
        public String displayName;
        public String msgCode;
        public String msgInfo;
        private String name;
        private int pubKeyAlgorithm;
        private String rpId;
        private String rpName;
        private long userId;

        public String getChallenge() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-292776199") ? (String) iSurgeon.surgeon$dispatch("-292776199", new Object[]{this}) : this.challenge;
        }

        public String getName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1211858347") ? (String) iSurgeon.surgeon$dispatch("1211858347", new Object[]{this}) : this.name;
        }

        public int getPubKeyAlgorithm() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-11637648") ? ((Integer) iSurgeon.surgeon$dispatch("-11637648", new Object[]{this})).intValue() : this.pubKeyAlgorithm;
        }

        public String getRpId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1715306471") ? (String) iSurgeon.surgeon$dispatch("-1715306471", new Object[]{this}) : this.rpId;
        }

        public String getRpName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "928806089") ? (String) iSurgeon.surgeon$dispatch("928806089", new Object[]{this}) : this.rpName;
        }

        public long getUserId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "124349230") ? ((Long) iSurgeon.surgeon$dispatch("124349230", new Object[]{this})).longValue() : this.userId;
        }

        public void setChallenge(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1843634845")) {
                iSurgeon.surgeon$dispatch("1843634845", new Object[]{this, str});
            } else {
                this.challenge = str;
            }
        }

        public void setName(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1379853677")) {
                iSurgeon.surgeon$dispatch("-1379853677", new Object[]{this, str});
            } else {
                this.name = str;
            }
        }

        public void setPubKeyAlgorithm(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "952391066")) {
                iSurgeon.surgeon$dispatch("952391066", new Object[]{this, Integer.valueOf(i12)});
            } else {
                this.pubKeyAlgorithm = i12;
            }
        }

        public void setRpId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1927649819")) {
                iSurgeon.surgeon$dispatch("-1927649819", new Object[]{this, str});
            } else {
                this.rpId = str;
            }
        }

        public void setRpName(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1628092981")) {
                iSurgeon.surgeon$dispatch("1628092981", new Object[]{this, str});
            } else {
                this.rpName = str;
            }
        }

        public void setUserId(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "334020822")) {
                iSurgeon.surgeon$dispatch("334020822", new Object[]{this, Long.valueOf(j12)});
            } else {
                this.userId = j12;
            }
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1718767288")) {
                return (String) iSurgeon.surgeon$dispatch("1718767288", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("ReturnObjectBean{challenge='");
            sb2.append(this.challenge);
            sb2.append("', credentialIds=");
            sb2.append(this.credentialIds);
            sb2.append(", pubKeyAlgorithm=");
            sb2.append(this.pubKeyAlgorithm);
            sb2.append(", rpId='");
            sb2.append(this.rpId);
            sb2.append("', rpName='");
            sb2.append(this.rpName);
            sb2.append("', userId='");
            sb2.append(this.userId);
            sb2.append("', name='");
            sb2.append(this.name);
            sb2.append("', msgInfo='");
            sb2.append(this.msgInfo);
            sb2.append("', msgCode='");
            sb2.append(this.msgCode);
            sb2.append("', displayName='");
            return a0.b(sb2, this.displayName, "'}");
        }
    }

    public int getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1338415799") ? ((Integer) iSurgeon.surgeon$dispatch("-1338415799", new Object[]{this})).intValue() : this.code;
    }

    public String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1627171752") ? (String) iSurgeon.surgeon$dispatch("-1627171752", new Object[]{this}) : this.codeInfo;
    }

    public ReturnObjectBean getReturnObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1611154369") ? (ReturnObjectBean) iSurgeon.surgeon$dispatch("-1611154369", new Object[]{this}) : this.returnObject;
    }

    public boolean isSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "604904324") ? ((Boolean) iSurgeon.surgeon$dispatch("604904324", new Object[]{this})).booleanValue() : this.success;
    }

    public void setCode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370233209")) {
            iSurgeon.surgeon$dispatch("1370233209", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.code = i12;
        }
    }

    public void setCodeInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1214955398")) {
            iSurgeon.surgeon$dispatch("1214955398", new Object[]{this, str});
        } else {
            this.codeInfo = str;
        }
    }

    public void setReturnObject(ReturnObjectBean returnObjectBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "410046405")) {
            iSurgeon.surgeon$dispatch("410046405", new Object[]{this, returnObjectBean});
        } else {
            this.returnObject = returnObjectBean;
        }
    }

    public void setSuccess(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722717724")) {
            iSurgeon.surgeon$dispatch("-722717724", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.success = z12;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-893021093")) {
            return (String) iSurgeon.surgeon$dispatch("-893021093", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PasskeyChallengeResult{code=");
        sb2.append(this.code);
        sb2.append(", codeInfo='");
        sb2.append(this.codeInfo);
        sb2.append("', returnObject=");
        sb2.append(this.returnObject);
        sb2.append(", success=");
        return c.c(sb2, this.success, '}');
    }
}
