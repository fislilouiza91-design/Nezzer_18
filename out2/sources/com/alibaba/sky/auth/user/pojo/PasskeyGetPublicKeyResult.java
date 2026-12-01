package com.alibaba.sky.auth.user.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PasskeyGetPublicKeyResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 3039052214310897108L;
    private String authenticatorAttachment;
    private ClientExtensionResultsBean clientExtensionResults;
    private String id;
    private String rawId;
    private ResponseBean response;
    private String type;

    public static class ClientExtensionResultsBean {
    }

    public static class ResponseBean {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String authenticatorData;
        private String clientDataJSON;
        private String signature;
        private String userHandle;

        public String getAuthenticatorData() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "560761166") ? (String) iSurgeon.surgeon$dispatch("560761166", new Object[]{this}) : this.authenticatorData;
        }

        public String getClientDataJSON() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1565131586") ? (String) iSurgeon.surgeon$dispatch("1565131586", new Object[]{this}) : this.clientDataJSON;
        }

        public String getSignature() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1133947703") ? (String) iSurgeon.surgeon$dispatch("-1133947703", new Object[]{this}) : this.signature;
        }

        public String getUserHandle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1777828200") ? (String) iSurgeon.surgeon$dispatch("-1777828200", new Object[]{this}) : this.userHandle;
        }

        public void setAuthenticatorData(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1214721768")) {
                iSurgeon.surgeon$dispatch("1214721768", new Object[]{this, str});
            } else {
                this.authenticatorData = str;
            }
        }

        public void setClientDataJSON(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2137635108")) {
                iSurgeon.surgeon$dispatch("-2137635108", new Object[]{this, str});
            } else {
                this.clientDataJSON = str;
            }
        }

        public void setSignature(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1537121997")) {
                iSurgeon.surgeon$dispatch("1537121997", new Object[]{this, str});
            } else {
                this.signature = str;
            }
        }

        public void setUserHandle(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1387982778")) {
                iSurgeon.surgeon$dispatch("-1387982778", new Object[]{this, str});
            } else {
                this.userHandle = str;
            }
        }
    }

    public String getAuthenticatorAttachment() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "266801030") ? (String) iSurgeon.surgeon$dispatch("266801030", new Object[]{this}) : this.authenticatorAttachment;
    }

    public ClientExtensionResultsBean getClientExtensionResults() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-842388065") ? (ClientExtensionResultsBean) iSurgeon.surgeon$dispatch("-842388065", new Object[]{this}) : this.clientExtensionResults;
    }

    public String getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "450802817") ? (String) iSurgeon.surgeon$dispatch("450802817", new Object[]{this}) : this.id;
    }

    public String getRawId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-17477965") ? (String) iSurgeon.surgeon$dispatch("-17477965", new Object[]{this}) : this.rawId;
    }

    public ResponseBean getResponse() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1498521569") ? (ResponseBean) iSurgeon.surgeon$dispatch("1498521569", new Object[]{this}) : this.response;
    }

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1383994976") ? (String) iSurgeon.surgeon$dispatch("1383994976", new Object[]{this}) : this.type;
    }

    public void setAuthenticatorAttachment(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "326448816")) {
            iSurgeon.surgeon$dispatch("326448816", new Object[]{this, str});
        } else {
            this.authenticatorAttachment = str;
        }
    }

    public void setClientExtensionResults(ClientExtensionResultsBean clientExtensionResultsBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1042134539")) {
            iSurgeon.surgeon$dispatch("1042134539", new Object[]{this, clientExtensionResultsBean});
        } else {
            this.clientExtensionResults = clientExtensionResultsBean;
        }
    }

    public void setId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-68662403")) {
            iSurgeon.surgeon$dispatch("-68662403", new Object[]{this, str});
        } else {
            this.id = str;
        }
    }

    public void setRawId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1949550627")) {
            iSurgeon.surgeon$dispatch("1949550627", new Object[]{this, str});
        } else {
            this.rawId = str;
        }
    }

    public void setResponse(ResponseBean responseBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1935676267")) {
            iSurgeon.surgeon$dispatch("1935676267", new Object[]{this, responseBean});
        } else {
            this.response = responseBean;
        }
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-338585474")) {
            iSurgeon.surgeon$dispatch("-338585474", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }
}
