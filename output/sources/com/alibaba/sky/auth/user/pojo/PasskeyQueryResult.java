package com.alibaba.sky.auth.user.pojo;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d20.c;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PasskeyQueryResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 82570964943968154L;
    private int code;
    private String codeInfo;
    private List<SkyPasskeyListItem> returnObject;
    private boolean success;

    public static class SkyPasskeyListItem implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 8969630140156172344L;
        private String createTime;
        private String credentialId;
        private String iconUrl;
        private String terminal;
        private String type;

        public String getCreateTime() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-370201809") ? (String) iSurgeon.surgeon$dispatch("-370201809", new Object[]{this}) : this.createTime;
        }

        public String getCredentialId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2963416") ? (String) iSurgeon.surgeon$dispatch("2963416", new Object[]{this}) : this.credentialId;
        }

        public String getIconUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "324471014") ? (String) iSurgeon.surgeon$dispatch("324471014", new Object[]{this}) : this.iconUrl;
        }

        public String getTerminal() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "576745218") ? (String) iSurgeon.surgeon$dispatch("576745218", new Object[]{this}) : this.terminal;
        }

        public String getType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "882587200") ? (String) iSurgeon.surgeon$dispatch("882587200", new Object[]{this}) : this.type;
        }

        public void setCreateTime(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-701237617")) {
                iSurgeon.surgeon$dispatch("-701237617", new Object[]{this, str});
            } else {
                this.createTime = str;
            }
        }

        public void setCredentialId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "489746950")) {
                iSurgeon.surgeon$dispatch("489746950", new Object[]{this, str});
            } else {
                this.credentialId = str;
            }
        }

        public void setIconUrl(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-147586736")) {
                iSurgeon.surgeon$dispatch("-147586736", new Object[]{this, str});
            } else {
                this.iconUrl = str;
            }
        }

        public void setTerminal(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "816904732")) {
                iSurgeon.surgeon$dispatch("816904732", new Object[]{this, str});
            } else {
                this.terminal = str;
            }
        }

        public void setType(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1297642654")) {
                iSurgeon.surgeon$dispatch("1297642654", new Object[]{this, str});
            } else {
                this.type = str;
            }
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1848486418")) {
                return (String) iSurgeon.surgeon$dispatch("1848486418", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("ReturnObjectBean{credentialId='");
            sb2.append(this.credentialId);
            sb2.append("', createTime='");
            sb2.append(this.createTime);
            sb2.append("', terminal='");
            return a0.b(sb2, this.terminal, "'}");
        }
    }

    public int getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1488014354") ? ((Integer) iSurgeon.surgeon$dispatch("-1488014354", new Object[]{this})).intValue() : this.code;
    }

    public String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-904130861") ? (String) iSurgeon.surgeon$dispatch("-904130861", new Object[]{this}) : this.codeInfo;
    }

    public List<SkyPasskeyListItem> getReturnObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "55624206") ? (List) iSurgeon.surgeon$dispatch("55624206", new Object[]{this}) : this.returnObject;
    }

    public boolean isSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1425386263") ? ((Boolean) iSurgeon.surgeon$dispatch("-1425386263", new Object[]{this})).booleanValue() : this.success;
    }

    public void setCode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1027645300")) {
            iSurgeon.surgeon$dispatch("1027645300", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.code = i12;
        }
    }

    public void setCodeInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2140580757")) {
            iSurgeon.surgeon$dispatch("-2140580757", new Object[]{this, str});
        } else {
            this.codeInfo = str;
        }
    }

    public void setReturnObject(List<SkyPasskeyListItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "520013694")) {
            iSurgeon.surgeon$dispatch("520013694", new Object[]{this, list});
        } else {
            this.returnObject = list;
        }
    }

    public void setSuccess(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1916819447")) {
            iSurgeon.surgeon$dispatch("-1916819447", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.success = z12;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2134139840")) {
            return (String) iSurgeon.surgeon$dispatch("2134139840", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PasskeyQueryResult{code=");
        sb2.append(this.code);
        sb2.append(", codeInfo='");
        sb2.append(this.codeInfo);
        sb2.append("', success=");
        sb2.append(this.success);
        sb2.append(", returnObject=");
        return c.a(sb2, this.returnObject, '}');
    }
}
