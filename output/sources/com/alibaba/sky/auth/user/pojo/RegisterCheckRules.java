package com.alibaba.sky.auth.user.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class RegisterCheckRules implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -568497088637686457L;
    private int code;
    private String codeInfo;
    private ReturnObject returnObject;
    private boolean success;

    public static class BusinessProcess {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private List<String> EMAIL_REGISTER;
        private List<String> PHONE_REGISTER;
        private List<String> SNS_REGISTER;

        public List<String> getEMAIL_REGISTER() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1660684289") ? (List) iSurgeon.surgeon$dispatch("-1660684289", new Object[]{this}) : this.EMAIL_REGISTER;
        }

        public List<String> getPHONE_REGISTER() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1356100333") ? (List) iSurgeon.surgeon$dispatch("1356100333", new Object[]{this}) : this.PHONE_REGISTER;
        }

        public List<String> getSNS_REGISTER() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "51406435") ? (List) iSurgeon.surgeon$dispatch("51406435", new Object[]{this}) : this.SNS_REGISTER;
        }

        public void setEMAIL_REGISTER(List<String> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1361822381")) {
                iSurgeon.surgeon$dispatch("1361822381", new Object[]{this, list});
            } else {
                this.EMAIL_REGISTER = list;
            }
        }

        public void setPHONE_REGISTER(List<String> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "392865151")) {
                iSurgeon.surgeon$dispatch("392865151", new Object[]{this, list});
            } else {
                this.PHONE_REGISTER = list;
            }
        }

        public void setSNS_REGISTER(List<String> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "389262793")) {
                iSurgeon.surgeon$dispatch("389262793", new Object[]{this, list});
            } else {
                this.SNS_REGISTER = list;
            }
        }
    }

    public static class CheckRulesList {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String maxLength;
        private String minLength;

        public String getMaxLength() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1375196178") ? (String) iSurgeon.surgeon$dispatch("-1375196178", new Object[]{this}) : this.maxLength;
        }

        public String getMinLength() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-144326820") ? (String) iSurgeon.surgeon$dispatch("-144326820", new Object[]{this}) : this.minLength;
        }

        public void setMaxLength(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1646613432")) {
                iSurgeon.surgeon$dispatch("-1646613432", new Object[]{this, str});
            } else {
                this.maxLength = str;
            }
        }

        public void setMinLength(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2144368998")) {
                iSurgeon.surgeon$dispatch("-2144368998", new Object[]{this, str});
            } else {
                this.minLength = str;
            }
        }
    }

    public static class ReturnObject {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private BusinessProcess businessProcess;
        private List<CheckRulesList> checkRulesList;
        private String extInfo;
        private List<ShowRules> showRules;
        private String type;

        public BusinessProcess getBusinessProcess() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1669577184") ? (BusinessProcess) iSurgeon.surgeon$dispatch("1669577184", new Object[]{this}) : this.businessProcess;
        }

        public List<CheckRulesList> getCheckRulesList() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1927256356") ? (List) iSurgeon.surgeon$dispatch("1927256356", new Object[]{this}) : this.checkRulesList;
        }

        public String getExtInfo() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2080602763") ? (String) iSurgeon.surgeon$dispatch("-2080602763", new Object[]{this}) : this.extInfo;
        }

        public List<ShowRules> getShowRules() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-689611161") ? (List) iSurgeon.surgeon$dispatch("-689611161", new Object[]{this}) : this.showRules;
        }

        public String getType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "441129770") ? (String) iSurgeon.surgeon$dispatch("441129770", new Object[]{this}) : this.type;
        }

        public void setBusinessProcess(BusinessProcess businessProcess) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1283373614")) {
                iSurgeon.surgeon$dispatch("1283373614", new Object[]{this, businessProcess});
            } else {
                this.businessProcess = businessProcess;
            }
        }

        public void setCheckRulesList(List<CheckRulesList> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "918832680")) {
                iSurgeon.surgeon$dispatch("918832680", new Object[]{this, list});
            } else {
                this.checkRulesList = list;
            }
        }

        public void setExtInfo(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1690429791")) {
                iSurgeon.surgeon$dispatch("-1690429791", new Object[]{this, str});
            } else {
                this.extInfo = str;
            }
        }

        public void setShowRules(List<ShowRules> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-613816355")) {
                iSurgeon.surgeon$dispatch("-613816355", new Object[]{this, list});
            } else {
                this.showRules = list;
            }
        }

        public void setType(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "497364212")) {
                iSurgeon.surgeon$dispatch("497364212", new Object[]{this, str});
            } else {
                this.type = str;
            }
        }
    }

    public static class ShowRules {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String reg;
        private String regOpts;
        private String result;

        public String getReg() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "593396547") ? (String) iSurgeon.surgeon$dispatch("593396547", new Object[]{this}) : this.reg;
        }

        public String getRegOpts() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-631897213") ? (String) iSurgeon.surgeon$dispatch("-631897213", new Object[]{this}) : this.regOpts;
        }

        public String getResult() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-940817404") ? (String) iSurgeon.surgeon$dispatch("-940817404", new Object[]{this}) : this.result;
        }

        public void setReg(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1660995437")) {
                iSurgeon.surgeon$dispatch("-1660995437", new Object[]{this, str});
            } else {
                this.reg = str;
            }
        }

        public void setRegOpts(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "269769299")) {
                iSurgeon.surgeon$dispatch("269769299", new Object[]{this, str});
            } else {
                this.regOpts = str;
            }
        }

        public void setResult(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-495660454")) {
                iSurgeon.surgeon$dispatch("-495660454", new Object[]{this, str});
            } else {
                this.result = str;
            }
        }
    }

    public int getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1725790775") ? ((Integer) iSurgeon.surgeon$dispatch("-1725790775", new Object[]{this})).intValue() : this.code;
    }

    public String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1947499560") ? (String) iSurgeon.surgeon$dispatch("-1947499560", new Object[]{this}) : this.codeInfo;
    }

    @Nullable
    public ReturnObject getReturnObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1125061105") ? (ReturnObject) iSurgeon.surgeon$dispatch("-1125061105", new Object[]{this}) : this.returnObject;
    }

    public boolean getSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-785326488") ? ((Boolean) iSurgeon.surgeon$dispatch("-785326488", new Object[]{this})).booleanValue() : this.success;
    }

    public void setCode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2048456455")) {
            iSurgeon.surgeon$dispatch("-2048456455", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.code = i12;
        }
    }

    public void setCodeInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-125272058")) {
            iSurgeon.surgeon$dispatch("-125272058", new Object[]{this, str});
        } else {
            this.codeInfo = str;
        }
    }

    public void setReturnObject(ReturnObject returnObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1442576491")) {
            iSurgeon.surgeon$dispatch("-1442576491", new Object[]{this, returnObject});
        } else {
            this.returnObject = returnObject;
        }
    }

    public void setSuccess(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-347007900")) {
            iSurgeon.surgeon$dispatch("-347007900", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.success = z12;
        }
    }
}
