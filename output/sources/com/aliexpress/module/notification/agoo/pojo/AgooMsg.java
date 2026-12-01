package com.aliexpress.module.notification.agoo.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import su0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AgooMsg implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 9148398934831095128L;
    private String messageId;
    private AgooMsgBody msgBody;
    private String taskId;

    public static class Builder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String msgBody;
        private AgooMsg agooMsg = new AgooMsg();
        private a msgHandler = ru0.a.c().a();

        public AgooMsg build() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1580879908")) {
                return (AgooMsg) iSurgeon.surgeon$dispatch("1580879908", new Object[]{this});
            }
            this.agooMsg.setMsgBody(AgooMsgBody.parseFromString(this.msgBody, this.msgHandler));
            return this.agooMsg;
        }

        public Builder setAgooMsgHandler(a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "978560494")) {
                return (Builder) iSurgeon.surgeon$dispatch("978560494", new Object[]{this, aVar});
            }
            this.msgHandler = aVar;
            return this;
        }

        public Builder setMessageId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1382065865")) {
                return (Builder) iSurgeon.surgeon$dispatch("-1382065865", new Object[]{this, str});
            }
            this.agooMsg.setMessageId(str);
            return this;
        }

        public Builder setMsgBody(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "365837304")) {
                return (Builder) iSurgeon.surgeon$dispatch("365837304", new Object[]{this, str});
            }
            this.msgBody = str;
            return this;
        }

        public Builder setTaskId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-383747785")) {
                return (Builder) iSurgeon.surgeon$dispatch("-383747785", new Object[]{this, str});
            }
            this.agooMsg.setTaskId(str);
            return this;
        }
    }

    public String getMessageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1713309297") ? (String) iSurgeon.surgeon$dispatch("1713309297", new Object[]{this}) : this.messageId;
    }

    public AgooMsgBody getMsgBody() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1851325932") ? (AgooMsgBody) iSurgeon.surgeon$dispatch("1851325932", new Object[]{this}) : this.msgBody;
    }

    public String getTaskId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-593956953") ? (String) iSurgeon.surgeon$dispatch("-593956953", new Object[]{this}) : this.taskId;
    }

    public void setMessageId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-392224219")) {
            iSurgeon.surgeon$dispatch("-392224219", new Object[]{this, str});
        } else {
            this.messageId = str;
        }
    }

    public void setMsgBody(AgooMsgBody agooMsgBody) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1072118338")) {
            iSurgeon.surgeon$dispatch("-1072118338", new Object[]{this, agooMsgBody});
        } else {
            this.msgBody = agooMsgBody;
        }
    }

    public void setTaskId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1667078935")) {
            iSurgeon.surgeon$dispatch("1667078935", new Object[]{this, str});
        } else {
            this.taskId = str;
        }
    }
}
