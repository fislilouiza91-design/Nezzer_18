package com.taobao.message.ripple.datasource.dataobject;

import android.taobao.windvane.webview.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.kit.util.Env;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.sync.util.SyncContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Message<BODY> implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private BODY body;
    private boolean createFromSession;
    private long createTime;
    private String desc;
    private Map<String, String> ext;
    private String fromTaskId;
    private Map<String, String> localData;
    private Code messageCode;
    private long modifyTime;
    private int receiverAccountType;
    private String receiverId;
    private long sendTime;
    private int senderAccountType;
    private String senderId;
    private long serverTime;
    private Code sessionCode;
    private int status;
    private String summary;
    private SyncContext syncContext;
    private int type;
    private boolean generateFromLocal = false;
    private int burnable = 0;

    public static Message clone(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1798054644")) {
            return (Message) iSurgeon.surgeon$dispatch("1798054644", new Object[]{message});
        }
        try {
            Message message2 = (Message) message.clone();
            message2.ext = new HashMap();
            message2.localData = new HashMap();
            Map<String, String> map = message.ext;
            if (map != null) {
                message2.ext.putAll(map);
            }
            Map<String, String> map2 = message.localData;
            if (map2 != null) {
                message2.localData.putAll(map2);
            }
            return message2;
        } catch (Exception e12) {
            if (Env.isDebug()) {
                throw new IllegalStateException(e12);
            }
            return message;
        }
    }

    public static List<Message> listClone(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1162754552")) {
            return (List) iSurgeon.surgeon$dispatch("-1162754552", new Object[]{list});
        }
        if (list == null || list.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Message> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(clone(it.next()));
        }
        return arrayList;
    }

    public BODY getBody() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-857408067") ? (BODY) iSurgeon.surgeon$dispatch("-857408067", new Object[]{this}) : this.body;
    }

    public int getBurnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-266529375") ? ((Integer) iSurgeon.surgeon$dispatch("-266529375", new Object[]{this})).intValue() : this.burnable;
    }

    public long getCreateTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1960758558") ? ((Long) iSurgeon.surgeon$dispatch("-1960758558", new Object[]{this})).longValue() : this.createTime;
    }

    public String getDesc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1637100902") ? (String) iSurgeon.surgeon$dispatch("-1637100902", new Object[]{this}) : this.desc;
    }

    public Map<String, String> getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-226845529") ? (Map) iSurgeon.surgeon$dispatch("-226845529", new Object[]{this}) : this.ext;
    }

    public String getFromTaskId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1900086483") ? (String) iSurgeon.surgeon$dispatch("1900086483", new Object[]{this}) : this.fromTaskId;
    }

    public boolean getGenerateFromLocal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "825743307") ? ((Boolean) iSurgeon.surgeon$dispatch("825743307", new Object[]{this})).booleanValue() : this.generateFromLocal;
    }

    public Map<String, String> getLocalData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-993434349") ? (Map) iSurgeon.surgeon$dispatch("-993434349", new Object[]{this}) : this.localData;
    }

    public Code getMessageCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "570298634") ? (Code) iSurgeon.surgeon$dispatch("570298634", new Object[]{this}) : this.messageCode;
    }

    public long getModifyTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-731199132") ? ((Long) iSurgeon.surgeon$dispatch("-731199132", new Object[]{this})).longValue() : this.modifyTime;
    }

    public int getReceiverAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-364400882") ? ((Integer) iSurgeon.surgeon$dispatch("-364400882", new Object[]{this})).intValue() : this.receiverAccountType;
    }

    public String getReceiverId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1979377037") ? (String) iSurgeon.surgeon$dispatch("-1979377037", new Object[]{this}) : this.receiverId;
    }

    public long getSendTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1960351914") ? ((Long) iSurgeon.surgeon$dispatch("-1960351914", new Object[]{this})).longValue() : this.sendTime;
    }

    public int getSenderAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1631001516") ? ((Integer) iSurgeon.surgeon$dispatch("-1631001516", new Object[]{this})).intValue() : this.senderAccountType;
    }

    public String getSenderId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-482891335") ? (String) iSurgeon.surgeon$dispatch("-482891335", new Object[]{this}) : this.senderId;
    }

    public long getServerTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1063016123") ? ((Long) iSurgeon.surgeon$dispatch("1063016123", new Object[]{this})).longValue() : this.serverTime;
    }

    public Code getSessionCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1191848731") ? (Code) iSurgeon.surgeon$dispatch("1191848731", new Object[]{this}) : this.sessionCode;
    }

    public int getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-671771336") ? ((Integer) iSurgeon.surgeon$dispatch("-671771336", new Object[]{this})).intValue() : this.status;
    }

    public String getSummary() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2084541683") ? (String) iSurgeon.surgeon$dispatch("2084541683", new Object[]{this}) : this.summary;
    }

    public SyncContext getSyncContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-590796346") ? (SyncContext) iSurgeon.surgeon$dispatch("-590796346", new Object[]{this}) : this.syncContext;
    }

    public int getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1405290864") ? ((Integer) iSurgeon.surgeon$dispatch("1405290864", new Object[]{this})).intValue() : this.type;
    }

    public boolean isBurnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-592624402")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-592624402", new Object[]{this})).booleanValue();
        }
        return this.burnable == 1;
    }

    public boolean isCMD() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1616289665")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1616289665", new Object[]{this})).booleanValue();
        }
        BODY body = this.body;
        if (body instanceof ChatMessageBody) {
            ChatMessageBody chatMessageBody = (ChatMessageBody) body;
            if (this.status == 1 && chatMessageBody.getTemplateType() >= 90000 && chatMessageBody.getTemplateType() <= 99999) {
                return true;
            }
        }
        return false;
    }

    public boolean isCreateFromSession() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "655551627") ? ((Boolean) iSurgeon.surgeon$dispatch("655551627", new Object[]{this})).booleanValue() : this.createFromSession;
    }

    public boolean isRemoved() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "383375771")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("383375771", new Object[]{this})).booleanValue();
        }
        if (!isRemovedStatus() || isBurnable()) {
            return false;
        }
        BODY body = this.body;
        if (body instanceof ChatMessageBody) {
            ChatMessageBody chatMessageBody = (ChatMessageBody) body;
            if (chatMessageBody.getTemplateType() >= 90000 && chatMessageBody.getTemplateType() <= 99999) {
                return false;
            }
        }
        return true;
    }

    public boolean isRemovedStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1793905975")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1793905975", new Object[]{this})).booleanValue();
        }
        return this.status == 1;
    }

    public void setBody(BODY body) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-698404059")) {
            iSurgeon.surgeon$dispatch("-698404059", new Object[]{this, body});
        } else {
            this.body = body;
        }
    }

    public void setBurnable(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1238306337")) {
            iSurgeon.surgeon$dispatch("1238306337", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.burnable = i12;
        }
    }

    public void setCreateFromSession(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811775333")) {
            iSurgeon.surgeon$dispatch("811775333", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.createFromSession = z12;
        }
    }

    public void setCreateTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1594095198")) {
            iSurgeon.surgeon$dispatch("-1594095198", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.createTime = j12;
        }
    }

    public void setDesc(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "496722820")) {
            iSurgeon.surgeon$dispatch("496722820", new Object[]{this, str});
        } else {
            this.desc = str;
        }
    }

    public void setExt(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "615338439")) {
            iSurgeon.surgeon$dispatch("615338439", new Object[]{this, map});
        } else {
            this.ext = map;
        }
    }

    public void setFromTaskId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "958222699")) {
            iSurgeon.surgeon$dispatch("958222699", new Object[]{this, str});
        } else {
            this.fromTaskId = str;
        }
    }

    public void setGenerateFromLocal(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-975796639")) {
            iSurgeon.surgeon$dispatch("-975796639", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.generateFromLocal = z12;
        }
    }

    public void setLocalData(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-734203941")) {
            iSurgeon.surgeon$dispatch("-734203941", new Object[]{this, map});
        } else {
            this.localData = map;
        }
    }

    public void setMessageCode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-458084944")) {
            iSurgeon.surgeon$dispatch("-458084944", new Object[]{this, code});
        } else {
            this.messageCode = code;
        }
    }

    public void setModifyTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2132458656")) {
            iSurgeon.surgeon$dispatch("-2132458656", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.modifyTime = j12;
        }
    }

    public void setReceiverAccountType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1960742076")) {
            iSurgeon.surgeon$dispatch("1960742076", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.receiverAccountType = i12;
        }
    }

    public void setReceiverId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "953937867")) {
            iSurgeon.surgeon$dispatch("953937867", new Object[]{this, str});
        } else {
            this.receiverId = str;
        }
    }

    public void setSendTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "269416110")) {
            iSurgeon.surgeon$dispatch("269416110", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.sendTime = j12;
        }
    }

    public void setSenderAccountType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "174509366")) {
            iSurgeon.surgeon$dispatch("174509366", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.senderAccountType = i12;
        }
    }

    public void setSenderId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1967057339")) {
            iSurgeon.surgeon$dispatch("-1967057339", new Object[]{this, str});
        } else {
            this.senderId = str;
        }
    }

    public void setServerTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1948606697")) {
            iSurgeon.surgeon$dispatch("1948606697", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.serverTime = j12;
        }
    }

    public void setSessionCode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1630098879")) {
            iSurgeon.surgeon$dispatch("1630098879", new Object[]{this, code});
        } else {
            this.sessionCode = code;
        }
    }

    public void setStatus(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1424086122")) {
            iSurgeon.surgeon$dispatch("1424086122", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.status = i12;
        }
    }

    public void setSummary(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1419970845")) {
            iSurgeon.surgeon$dispatch("-1419970845", new Object[]{this, str});
        } else {
            this.summary = str;
        }
    }

    public void setSyncContext(SyncContext syncContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "281752410")) {
            iSurgeon.surgeon$dispatch("281752410", new Object[]{this, syncContext});
        } else {
            this.syncContext = syncContext;
        }
    }

    public void setType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "525793842")) {
            iSurgeon.surgeon$dispatch("525793842", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.type = i12;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1611348975")) {
            return (String) iSurgeon.surgeon$dispatch("1611348975", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("Message{messageCode=");
        sb2.append(this.messageCode);
        sb2.append(", sessionCode=");
        sb2.append(this.sessionCode);
        sb2.append(", senderAccountType=");
        sb2.append(this.senderAccountType);
        sb2.append(", senderId='");
        sb2.append(this.senderId);
        sb2.append("', receiverAccountType=");
        sb2.append(this.receiverAccountType);
        sb2.append(", receiverId='");
        sb2.append(this.receiverId);
        sb2.append("', sendTime=");
        sb2.append(this.sendTime);
        sb2.append(", status=");
        sb2.append(this.status);
        sb2.append(", summary='");
        sb2.append(this.summary);
        sb2.append("', type=");
        sb2.append(this.type);
        sb2.append(", body=");
        sb2.append(this.body);
        sb2.append(", ext=");
        sb2.append(this.ext);
        sb2.append(", createTime=");
        sb2.append(this.createTime);
        sb2.append(", modifyTime=");
        sb2.append(this.modifyTime);
        sb2.append(", serverTime=");
        sb2.append(this.serverTime);
        sb2.append(", desc='");
        sb2.append(this.desc);
        sb2.append("', generateFromLocal=");
        sb2.append(this.generateFromLocal);
        sb2.append(", localData=");
        sb2.append(this.localData);
        sb2.append(", burnable=");
        return c.a(sb2, this.burnable, '}');
    }
}
