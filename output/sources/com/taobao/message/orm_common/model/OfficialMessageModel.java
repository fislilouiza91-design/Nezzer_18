package com.taobao.message.orm_common.model;

import androidx.appcompat.view.menu.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.orm_common.constant.OfficialMessageModelKey;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialMessageModel extends MessageModel implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private ChatMessageBody body;
    private int cardType;
    private String clientCode;
    private long createTime;
    private String desc;
    private Map<String, String> ext;
    private boolean generateFromLocal;
    private Long id;
    private Map<String, String> localData;
    private String messageId;
    private long modifyTime;
    private long queryId;
    private long queryTime;
    private int receiverAccountType;
    private String receiverId;
    private long sendTime;
    private int senderAccountType;
    private String senderId;
    private long serverId;
    private long serverTime;
    private String sessionId;
    private int status;
    private String summary;
    private int templateType;
    private int type;

    public OfficialMessageModel(Long l12, String str, String str2, int i12, String str3, int i13, String str4, long j12, String str5, long j13, int i14, String str6, int i15, ChatMessageBody chatMessageBody, Map<String, String> map, long j14, long j15, long j16, int i16, int i17, String str7, Map<String, String> map2, boolean z12) {
        this.queryTime = 0L;
        this.queryId = 0L;
        this.id = l12;
        this.messageId = str;
        this.sessionId = str2;
        this.senderAccountType = i12;
        this.senderId = str3;
        this.receiverAccountType = i13;
        this.receiverId = str4;
        this.sendTime = j12;
        this.clientCode = str5;
        this.serverId = j13;
        this.status = i14;
        this.summary = str6;
        this.type = i15;
        this.body = chatMessageBody;
        this.ext = map;
        this.createTime = j14;
        this.modifyTime = j15;
        this.serverTime = j16;
        this.templateType = i16;
        this.cardType = i17;
        this.desc = str7;
        this.localData = map2;
        this.generateFromLocal = z12;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public ChatMessageBody getBody() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-989356754") ? (ChatMessageBody) iSurgeon.surgeon$dispatch("-989356754", new Object[]{this}) : this.body;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public int getCardType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1688434209") ? ((Integer) iSurgeon.surgeon$dispatch("-1688434209", new Object[]{this})).intValue() : this.cardType;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public String getClientCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1880999070") ? (String) iSurgeon.surgeon$dispatch("-1880999070", new Object[]{this}) : this.clientCode;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public long getCreateTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-113865279") ? ((Long) iSurgeon.surgeon$dispatch("-113865279", new Object[]{this})).longValue() : this.createTime;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public String getDesc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "689522267") ? (String) iSurgeon.surgeon$dispatch("689522267", new Object[]{this}) : this.desc;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public Map<String, String> getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "431102184") ? (Map) iSurgeon.surgeon$dispatch("431102184", new Object[]{this}) : this.ext;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public boolean getGenerateFromLocal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1483691020") ? ((Boolean) iSurgeon.surgeon$dispatch("1483691020", new Object[]{this})).booleanValue() : this.generateFromLocal;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public Long getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1162264922") ? (Long) iSurgeon.surgeon$dispatch("1162264922", new Object[]{this}) : this.id;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public Map<String, String> getLocalData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1508437140") ? (Map) iSurgeon.surgeon$dispatch("1508437140", new Object[]{this}) : this.localData;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public String getMessageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-935022802") ? (String) iSurgeon.surgeon$dispatch("-935022802", new Object[]{this}) : this.messageId;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public long getModifyTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1115694147") ? ((Long) iSurgeon.surgeon$dispatch("1115694147", new Object[]{this})).longValue() : this.modifyTime;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public long getQueryId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-927052987") ? ((Long) iSurgeon.surgeon$dispatch("-927052987", new Object[]{this})).longValue() : this.queryId;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public long getQueryTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-458459501") ? ((Long) iSurgeon.surgeon$dispatch("-458459501", new Object[]{this})).longValue() : this.queryTime;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public int getReceiverAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "563158799") ? ((Integer) iSurgeon.surgeon$dispatch("563158799", new Object[]{this})).intValue() : this.receiverAccountType;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public String getReceiverId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-316475020") ? (String) iSurgeon.surgeon$dispatch("-316475020", new Object[]{this}) : this.receiverId;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public long getSendTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1313074677") ? ((Long) iSurgeon.surgeon$dispatch("1313074677", new Object[]{this})).longValue() : this.sendTime;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public int getSenderAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-973053803") ? ((Integer) iSurgeon.surgeon$dispatch("-973053803", new Object[]{this})).intValue() : this.senderAccountType;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public String getSenderId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1366076166") ? (String) iSurgeon.surgeon$dispatch("-1366076166", new Object[]{this}) : this.senderId;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public long getServerId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2111085580") ? ((Long) iSurgeon.surgeon$dispatch("2111085580", new Object[]{this})).longValue() : this.serverId;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public long getServerTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1385057894") ? ((Long) iSurgeon.surgeon$dispatch("-1385057894", new Object[]{this})).longValue() : this.serverTime;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public String getSessionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1567706237") ? (String) iSurgeon.surgeon$dispatch("1567706237", new Object[]{this}) : this.sessionId;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public int getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1955514473") ? ((Integer) iSurgeon.surgeon$dispatch("-1955514473", new Object[]{this})).intValue() : this.status;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public String getSummary() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1961820782") ? (String) iSurgeon.surgeon$dispatch("-1961820782", new Object[]{this}) : this.summary;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public int getTemplateType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1494103221") ? ((Integer) iSurgeon.surgeon$dispatch("1494103221", new Object[]{this})).intValue() : this.templateType;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public int getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1748088719") ? ((Integer) iSurgeon.surgeon$dispatch("1748088719", new Object[]{this})).intValue() : this.type;
    }

    @Override // com.taobao.message.orm_common.model.MessageModel, com.taobao.message.orm_common.model.ChangeSenseableModel
    public void restoreSenseableData(Map<String, Object> map) {
        ChatMessageBody body;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-616450645")) {
            iSurgeon.surgeon$dispatch("-616450645", new Object[]{this, map});
            return;
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        if (map.containsKey("createTime")) {
            Object obj = map.get("createTime");
            if (obj instanceof Long) {
                setCreateTime(((Long) obj).longValue());
            }
        }
        if (map.containsKey("modifyTime")) {
            Object obj2 = map.get("modifyTime");
            if (obj2 instanceof Long) {
                setModifyTime(((Long) obj2).longValue());
            }
        }
        if (map.containsKey("serverTime")) {
            Object obj3 = map.get("serverTime");
            if (obj3 instanceof Long) {
                setServerTime(((Long) obj3).longValue());
            }
        }
        if (map.containsKey("id")) {
            Object obj4 = map.get("id");
            if (obj4 instanceof Long) {
                setId((Long) obj4);
            }
        }
        if (map.containsKey("messageId")) {
            Object obj5 = map.get("messageId");
            if (obj5 instanceof String) {
                setMessageId((String) obj5);
            }
        }
        if (map.containsKey("sessionId")) {
            Object obj6 = map.get("sessionId");
            if (obj6 instanceof String) {
                setSessionId((String) obj6);
            }
        }
        if (map.containsKey("senderAccountType")) {
            Object obj7 = map.get("senderAccountType");
            if (obj7 instanceof Integer) {
                setSenderAccountType(((Integer) obj7).intValue());
            }
        }
        if (map.containsKey("senderId")) {
            Object obj8 = map.get("senderId");
            if (obj8 instanceof String) {
                setSenderId((String) obj8);
            }
        }
        if (map.containsKey("receiverAccountType")) {
            Object obj9 = map.get("receiverAccountType");
            if (obj9 instanceof Integer) {
                setReceiverAccountType(((Integer) obj9).intValue());
            }
        }
        if (map.containsKey("receiverId")) {
            Object obj10 = map.get("receiverId");
            if (obj10 instanceof String) {
                setReceiverId((String) obj10);
            }
        }
        if (map.containsKey("senderTime")) {
            Object obj11 = map.get("senderTime");
            if (obj11 instanceof Long) {
                setSendTime(((Long) obj11).longValue());
            }
        }
        if (map.containsKey("clientCode")) {
            Object obj12 = map.get("clientCode");
            if (obj12 instanceof String) {
                setClientCode((String) obj12);
            }
        }
        if (map.containsKey("serverId")) {
            Object obj13 = map.get("serverId");
            if (obj13 instanceof Long) {
                setServerId(((Long) obj13).longValue());
            }
        }
        if (map.containsKey("status")) {
            Object obj14 = map.get("status");
            if (obj14 instanceof Integer) {
                setStatus(((Integer) obj14).intValue());
            }
        }
        if (map.containsKey("summary")) {
            Object obj15 = map.get("summary");
            if (obj15 instanceof String) {
                setSummary((String) obj15);
            }
        }
        if (map.containsKey("body")) {
            Object obj16 = map.get("body");
            if (obj16 instanceof ChatMessageBody) {
                setBody((ChatMessageBody) obj16);
            }
        }
        if (map.containsKey(OfficialMessageModelKey.BODY_READ_STATUS)) {
            Object obj17 = map.get(OfficialMessageModelKey.BODY_READ_STATUS);
            if ((obj17 instanceof Integer) && (body = getBody()) != null) {
                body.setReadStatus(((Integer) obj17).intValue());
            }
        }
        if (map.containsKey("ext")) {
            Object obj18 = map.get("ext");
            if (obj18 instanceof Map) {
                setExt((Map) obj18);
            }
        }
        if (map.containsKey("templateType")) {
            Object obj19 = map.get("templateType");
            if (obj19 instanceof Integer) {
                setTemplateType(((Integer) obj19).intValue());
            }
        }
        if (map.containsKey("cardType")) {
            Object obj20 = map.get("cardType");
            if (obj20 instanceof Integer) {
                setCardType(((Integer) obj20).intValue());
            }
        }
        if (map.containsKey("desc")) {
            Object obj21 = map.get("desc");
            if (obj21 instanceof String) {
                setDesc((String) obj21);
            }
        }
        if (map.containsKey("localData")) {
            Object obj22 = map.get("localData");
            if (obj22 instanceof Map) {
                setLocalData((Map) obj22);
            }
        }
        if (map.containsKey("generateFromLocal")) {
            Object obj23 = map.get("generateFromLocal");
            if (obj23 instanceof Boolean) {
                setGenerateFromLocal(((Boolean) obj23).booleanValue());
            }
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setBody(ChatMessageBody chatMessageBody) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "492008482")) {
            iSurgeon.surgeon$dispatch("492008482", new Object[]{this, chatMessageBody});
        } else {
            this.body = chatMessageBody;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setCardType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "108929443")) {
            iSurgeon.surgeon$dispatch("108929443", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.cardType = i12;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setClientCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-291312452")) {
            iSurgeon.surgeon$dispatch("-291312452", new Object[]{this, str});
        } else {
            this.clientCode = str;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setCreateTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-174978397")) {
            iSurgeon.surgeon$dispatch("-174978397", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.createTime = j12;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setDesc(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-392402973")) {
            iSurgeon.surgeon$dispatch("-392402973", new Object[]{this, str});
        } else {
            this.desc = str;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setExt(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-463118938")) {
            iSurgeon.surgeon$dispatch("-463118938", new Object[]{this, map});
        } else {
            this.ext = map;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setGenerateFromLocal(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2054254016")) {
            iSurgeon.surgeon$dispatch("-2054254016", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.generateFromLocal = z12;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setId(Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "627780366")) {
            iSurgeon.surgeon$dispatch("627780366", new Object[]{this, l12});
        } else {
            this.id = l12;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setLocalData(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-485599110")) {
            iSurgeon.surgeon$dispatch("-485599110", new Object[]{this, map});
        } else {
            this.localData = map;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setMessageId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-886140664")) {
            iSurgeon.surgeon$dispatch("-886140664", new Object[]{this, str});
        } else {
            this.messageId = str;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setModifyTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-713341855")) {
            iSurgeon.surgeon$dispatch("-713341855", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.modifyTime = j12;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setQueryId(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-445576953")) {
            iSurgeon.surgeon$dispatch("-445576953", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.queryId = j12;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setQueryTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1136212601")) {
            iSurgeon.surgeon$dispatch("1136212601", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.queryTime = j12;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setReceiverAccountType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "650321115")) {
            iSurgeon.surgeon$dispatch("650321115", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.receiverAccountType = i12;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setReceiverId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "964292842")) {
            iSurgeon.surgeon$dispatch("964292842", new Object[]{this, str});
        } else {
            this.receiverId = str;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setSendTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1333574673")) {
            iSurgeon.surgeon$dispatch("-1333574673", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.sendTime = j12;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setSenderAccountType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903948011")) {
            iSurgeon.surgeon$dispatch("-903948011", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.senderAccountType = i12;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setSenderId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "718983972")) {
            iSurgeon.surgeon$dispatch("718983972", new Object[]{this, str});
        } else {
            this.senderId = str;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setServerId(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1929926840")) {
            iSurgeon.surgeon$dispatch("1929926840", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.serverId = j12;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setServerTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-927243798")) {
            iSurgeon.surgeon$dispatch("-927243798", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.serverTime = j12;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setSessionId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-610951783")) {
            iSurgeon.surgeon$dispatch("-610951783", new Object[]{this, str});
        } else {
            this.sessionId = str;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setStatus(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "282754539")) {
            iSurgeon.surgeon$dispatch("282754539", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.status = i12;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setSummary(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1991811620")) {
            iSurgeon.surgeon$dispatch("1991811620", new Object[]{this, str});
        } else {
            this.summary = str;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setTemplateType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1823828877")) {
            iSurgeon.surgeon$dispatch("1823828877", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.templateType = i12;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public void setType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1732374541")) {
            iSurgeon.surgeon$dispatch("-1732374541", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.type = i12;
        }
    }

    @Override // com.taobao.message.orm_common.model.MessageModel
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "722223182")) {
            return (String) iSurgeon.surgeon$dispatch("722223182", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("MessageModel{id=");
        sb2.append(this.id);
        sb2.append(", messageId='");
        sb2.append(this.messageId);
        sb2.append("', sessionId='");
        sb2.append(this.sessionId);
        sb2.append("', senderAccountType=");
        sb2.append(this.senderAccountType);
        sb2.append(", senderId='");
        sb2.append(this.senderId);
        sb2.append("', receiverAccountType=");
        sb2.append(this.receiverAccountType);
        sb2.append(", receiverId='");
        sb2.append(this.receiverId);
        sb2.append("', sendTime=");
        sb2.append(this.sendTime);
        sb2.append(", clientCode='");
        sb2.append(this.clientCode);
        sb2.append("', serverId=");
        sb2.append(this.serverId);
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
        sb2.append(", templateType=");
        sb2.append(this.templateType);
        sb2.append(", cardType=");
        sb2.append(this.cardType);
        sb2.append(", desc='");
        sb2.append(this.desc);
        sb2.append("', localData=");
        sb2.append(this.localData);
        sb2.append(", generateFromLocal=");
        sb2.append(this.generateFromLocal);
        sb2.append(", queryTime=");
        sb2.append(this.queryTime);
        sb2.append(", queryId=");
        return a.b(sb2, this.queryId, '}');
    }

    public OfficialMessageModel() {
        this.messageId = "";
        this.sessionId = "";
        this.clientCode = "";
        this.templateType = -1;
        this.queryTime = 0L;
        this.queryId = 0L;
    }
}
