package com.taobao.message.orm_common.model;

import android.text.TextUtils;
import androidx.appcompat.view.menu.a;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.orm_common.constant.MessageModelKey;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageModel extends ChangeSenseableModel implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private ChatMessageBody body;
    private int burnable;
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

    public MessageModel() {
        this.messageId = "";
        this.sessionId = "";
        this.clientCode = "";
        this.templateType = -1;
        this.queryTime = 0L;
        this.queryId = 0L;
        this.burnable = 0;
    }

    public ChatMessageBody getBody() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1677465507") ? (ChatMessageBody) iSurgeon.surgeon$dispatch("1677465507", new Object[]{this}) : this.body;
    }

    public int getBurnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-941968203") ? ((Integer) iSurgeon.surgeon$dispatch("-941968203", new Object[]{this})).intValue() : this.burnable;
    }

    public int getCardType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1342332332") ? ((Integer) iSurgeon.surgeon$dispatch("-1342332332", new Object[]{this})).intValue() : this.cardType;
    }

    public String getClientCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-693035827") ? (String) iSurgeon.surgeon$dispatch("-693035827", new Object[]{this}) : this.clientCode;
    }

    public long getCreateTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1777556726") ? ((Long) iSurgeon.surgeon$dispatch("1777556726", new Object[]{this})).longValue() : this.createTime;
    }

    public String getDesc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1734104070") ? (String) iSurgeon.surgeon$dispatch("1734104070", new Object[]{this}) : this.desc;
    }

    public Map<String, String> getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "844936211") ? (Map) iSurgeon.surgeon$dispatch("844936211", new Object[]{this}) : this.ext;
    }

    public boolean getGenerateFromLocal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1897525047") ? ((Boolean) iSurgeon.surgeon$dispatch("1897525047", new Object[]{this})).booleanValue() : this.generateFromLocal;
    }

    public Long getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1576098949") ? (Long) iSurgeon.surgeon$dispatch("1576098949", new Object[]{this}) : this.id;
    }

    public Map<String, String> getLocalData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "329202559") ? (Map) iSurgeon.surgeon$dispatch("329202559", new Object[]{this}) : this.localData;
    }

    public String getMessageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1320055907") ? (String) iSurgeon.surgeon$dispatch("1320055907", new Object[]{this}) : this.messageId;
    }

    public long getModifyTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1287851144") ? ((Long) iSurgeon.surgeon$dispatch("-1287851144", new Object[]{this})).longValue() : this.modifyTime;
    }

    public long getQueryId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1577963568") ? ((Long) iSurgeon.surgeon$dispatch("1577963568", new Object[]{this})).longValue() : this.queryId;
    }

    public long getQueryTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1680764094") ? ((Long) iSurgeon.surgeon$dispatch("1680764094", new Object[]{this})).longValue() : this.queryTime;
    }

    public int getReceiverAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1174299782") ? ((Integer) iSurgeon.surgeon$dispatch("-1174299782", new Object[]{this})).intValue() : this.receiverAccountType;
    }

    public String getReceiverId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "871488223") ? (String) iSurgeon.surgeon$dispatch("871488223", new Object[]{this}) : this.receiverId;
    }

    public long getSendTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1659176554") ? ((Long) iSurgeon.surgeon$dispatch("1659176554", new Object[]{this})).longValue() : this.sendTime;
    }

    public int getSenderAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-559219776") ? ((Integer) iSurgeon.surgeon$dispatch("-559219776", new Object[]{this})).intValue() : this.senderAccountType;
    }

    public String getSenderId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-739142363") ? (String) iSurgeon.surgeon$dispatch("-739142363", new Object[]{this}) : this.senderId;
    }

    public long getServerId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1837779839") ? ((Long) iSurgeon.surgeon$dispatch("-1837779839", new Object[]{this})).longValue() : this.serverId;
    }

    public long getServerTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "506364111") ? ((Long) iSurgeon.surgeon$dispatch("506364111", new Object[]{this})).longValue() : this.serverTime;
    }

    public String getSessionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-472182350") ? (String) iSurgeon.surgeon$dispatch("-472182350", new Object[]{this}) : this.sessionId;
    }

    public int getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1727523148") ? ((Integer) iSurgeon.surgeon$dispatch("1727523148", new Object[]{this})).intValue() : this.status;
    }

    public String getSummary() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "136612871") ? (String) iSurgeon.surgeon$dispatch("136612871", new Object[]{this}) : this.summary;
    }

    public int getTemplateType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1915483478") ? ((Integer) iSurgeon.surgeon$dispatch("-1915483478", new Object[]{this})).intValue() : this.templateType;
    }

    public int getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1649192316") ? ((Integer) iSurgeon.surgeon$dispatch("-1649192316", new Object[]{this})).intValue() : this.type;
    }

    public boolean isBurnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "771060570")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("771060570", new Object[]{this})).booleanValue();
        }
        return this.burnable == 1;
    }

    public boolean isCMD() {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1037165163")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1037165163", new Object[]{this})).booleanValue();
        }
        return this.status == 1 && (i = this.templateType) >= 90000 && i <= 99999;
    }

    public boolean isRemoved() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1512297041")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1512297041", new Object[]{this})).booleanValue();
        }
        if (!isRemovedStatus() || isBurnable()) {
            return false;
        }
        int i = this.templateType;
        return i < 90000 || i > 99999;
    }

    public boolean isRemovedStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "134422493")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("134422493", new Object[]{this})).booleanValue();
        }
        return this.status == 1;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x021d  */
    @Override // com.taobao.message.orm_common.model.ChangeSenseableModel
    public void restoreSenseableData(Map<String, Object> map) {
        Map<String, String> map2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1311637280")) {
            iSurgeon.surgeon$dispatch("1311637280", new Object[]{this, map});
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
        if (map.containsKey("ext")) {
            Object obj17 = map.get("ext");
            if (obj17 instanceof Map) {
                setExt((Map) obj17);
            }
        }
        if (map.containsKey("templateType")) {
            Object obj18 = map.get("templateType");
            if (obj18 instanceof Integer) {
                setTemplateType(((Integer) obj18).intValue());
            }
        }
        if (map.containsKey("cardType")) {
            Object obj19 = map.get("cardType");
            if (obj19 instanceof Integer) {
                setCardType(((Integer) obj19).intValue());
            }
        }
        if (map.containsKey("desc")) {
            Object obj20 = map.get("desc");
            if (obj20 instanceof String) {
                setDesc((String) obj20);
            }
        }
        if (map.containsKey("localData")) {
            Object obj21 = map.get("localData");
            if (obj21 instanceof Map) {
                map2 = (Map) obj21;
            } else if (obj21 instanceof String) {
                String str = (String) obj21;
                if (TextUtils.isEmpty(str)) {
                    map2 = null;
                } else {
                    map2 = (Map) JSON.parseObject(str, new TypeReference<Map<String, String>>() { // from class: com.taobao.message.orm_common.model.MessageModel.1
                    }, new Feature[0]);
                }
            } else {
                map2 = null;
            }
            if (map2 != null && !map2.isEmpty()) {
                setLocalData(map2);
            }
        }
        if (map.containsKey("generateFromLocal")) {
            Object obj22 = map.get("generateFromLocal");
            if (obj22 instanceof Boolean) {
                setGenerateFromLocal(((Boolean) obj22).booleanValue());
            }
        }
        if (map.containsKey(MessageModelKey.BURNABLE)) {
            Object obj23 = map.get(MessageModelKey.BURNABLE);
            if (obj23 instanceof Integer) {
                setBurnable(((Integer) obj23).intValue());
            }
        }
    }

    public void setBody(ChatMessageBody chatMessageBody) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559119949")) {
            iSurgeon.surgeon$dispatch("1559119949", new Object[]{this, chatMessageBody});
        } else {
            this.body = chatMessageBody;
        }
    }

    public void setBurnable(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1774539149")) {
            iSurgeon.surgeon$dispatch("1774539149", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.burnable = i;
        }
    }

    public void setCardType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2046814258")) {
            iSurgeon.surgeon$dispatch("-2046814258", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.cardType = i;
        }
    }

    public void setClientCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2119157583")) {
            iSurgeon.surgeon$dispatch("-2119157583", new Object[]{this, str});
        } else {
            this.clientCode = str;
        }
    }

    public void setCreateTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1670438386")) {
            iSurgeon.surgeon$dispatch("-1670438386", new Object[]{this, Long.valueOf(j)});
        } else {
            this.createTime = j;
        }
    }

    public void setDesc(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1924861848")) {
            iSurgeon.surgeon$dispatch("1924861848", new Object[]{this, str});
        } else {
            this.desc = str;
        }
    }

    public void setExt(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-519165989")) {
            iSurgeon.surgeon$dispatch("-519165989", new Object[]{this, map});
        } else {
            this.ext = map;
        }
    }

    public void setGenerateFromLocal(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2110301067")) {
            iSurgeon.surgeon$dispatch("-2110301067", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.generateFromLocal = z;
        }
    }

    public void setId(Long l) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "571733315")) {
            iSurgeon.surgeon$dispatch("571733315", new Object[]{this, l});
        } else {
            this.id = l;
        }
    }

    public void setLocalData(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1612834543")) {
            iSurgeon.surgeon$dispatch("1612834543", new Object[]{this, map});
        } else {
            this.localData = map;
        }
    }

    public void setMessageId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "301822579")) {
            iSurgeon.surgeon$dispatch("301822579", new Object[]{this, str});
        } else {
            this.messageId = str;
        }
    }

    public void setModifyTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2086165452")) {
            iSurgeon.surgeon$dispatch("2086165452", new Object[]{this, Long.valueOf(j)});
        } else {
            this.modifyTime = j;
        }
    }

    public void setQueryId(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-99475076")) {
            iSurgeon.surgeon$dispatch("-99475076", new Object[]{this, Long.valueOf(j)});
        } else {
            this.queryId = j;
        }
    }

    public void setQueryTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1267332690")) {
            iSurgeon.surgeon$dispatch("-1267332690", new Object[]{this, Long.valueOf(j)});
        } else {
            this.queryTime = j;
        }
    }

    public void setReceiverAccountType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1671287344")) {
            iSurgeon.surgeon$dispatch("-1671287344", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.receiverAccountType = i;
        }
    }

    public void setReceiverId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-863552289")) {
            iSurgeon.surgeon$dispatch("-863552289", new Object[]{this, str});
        } else {
            this.receiverId = str;
        }
    }

    public void setSendTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "805648922")) {
            iSurgeon.surgeon$dispatch("805648922", new Object[]{this, Long.valueOf(j)});
        } else {
            this.sendTime = j;
        }
    }

    public void setSenderAccountType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-959995062")) {
            iSurgeon.surgeon$dispatch("-959995062", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.senderAccountType = i;
        }
    }

    public void setSenderId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1320904615")) {
            iSurgeon.surgeon$dispatch("-1320904615", new Object[]{this, str});
        } else {
            this.senderId = str;
        }
    }

    public void setServerId(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-225816861")) {
            iSurgeon.surgeon$dispatch("-225816861", new Object[]{this, Long.valueOf(j)});
        } else {
            this.serverId = j;
        }
    }

    public void setServerTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1872263509")) {
            iSurgeon.surgeon$dispatch("1872263509", new Object[]{this, Long.valueOf(j)});
        } else {
            this.serverTime = j;
        }
    }

    public void setSessionId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "577011460")) {
            iSurgeon.surgeon$dispatch("577011460", new Object[]{this, str});
        } else {
            this.sessionId = str;
        }
    }

    public void setStatus(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1507196202")) {
            iSurgeon.surgeon$dispatch("-1507196202", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.status = i;
        }
    }

    public void setSummary(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1676221873")) {
            iSurgeon.surgeon$dispatch("-1676221873", new Object[]{this, str});
        } else {
            this.summary = str;
        }
    }

    public void setTemplateType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-794143688")) {
            iSurgeon.surgeon$dispatch("-794143688", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.templateType = i;
        }
    }

    public void setType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "326095774")) {
            iSurgeon.surgeon$dispatch("326095774", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.type = i;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1255479293")) {
            return (String) iSurgeon.surgeon$dispatch("-1255479293", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("MessageModel{id=");
        sb.append(this.id);
        sb.append(", messageId='");
        sb.append(this.messageId);
        sb.append("', sessionId='");
        sb.append(this.sessionId);
        sb.append("', senderAccountType=");
        sb.append(this.senderAccountType);
        sb.append(", senderId='");
        sb.append(this.senderId);
        sb.append("', receiverAccountType=");
        sb.append(this.receiverAccountType);
        sb.append(", receiverId='");
        sb.append(this.receiverId);
        sb.append("', sendTime=");
        sb.append(this.sendTime);
        sb.append(", clientCode='");
        sb.append(this.clientCode);
        sb.append("', serverId=");
        sb.append(this.serverId);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", summary='");
        sb.append(this.summary);
        sb.append("', type=");
        sb.append(this.type);
        sb.append(", body=");
        sb.append(this.body);
        sb.append(", ext=");
        sb.append(this.ext);
        sb.append(", createTime=");
        sb.append(this.createTime);
        sb.append(", modifyTime=");
        sb.append(this.modifyTime);
        sb.append(", serverTime=");
        sb.append(this.serverTime);
        sb.append(", templateType=");
        sb.append(this.templateType);
        sb.append(", cardType=");
        sb.append(this.cardType);
        sb.append(", desc='");
        sb.append(this.desc);
        sb.append("', localData=");
        sb.append(this.localData);
        sb.append(", generateFromLocal=");
        sb.append(this.generateFromLocal);
        sb.append(", burnable=");
        sb.append(this.burnable);
        sb.append(", queryTime=");
        sb.append(this.queryTime);
        sb.append(", queryId=");
        return a.b(sb, this.queryId, '}');
    }

    public MessageModel(Long l, String str, String str2, int i, String str3, int i2, String str4, long j, String str5, long j2, int i3, String str6, int i4, ChatMessageBody chatMessageBody, Map<String, String> map, long j3, long j4, long j5, int i5, int i6, String str7, Map<String, String> map2, boolean z, int i7) {
        this.queryTime = 0L;
        this.queryId = 0L;
        this.id = l;
        this.messageId = str;
        this.sessionId = str2;
        this.senderAccountType = i;
        this.senderId = str3;
        this.receiverAccountType = i2;
        this.receiverId = str4;
        this.sendTime = j;
        this.clientCode = str5;
        this.serverId = j2;
        this.status = i3;
        this.summary = str6;
        this.type = i4;
        this.body = chatMessageBody;
        this.ext = map;
        this.createTime = j3;
        this.modifyTime = j4;
        this.serverTime = j5;
        this.templateType = i5;
        this.cardType = i6;
        this.desc = str7;
        this.localData = map2;
        this.generateFromLocal = z;
        this.burnable = i7;
    }
}
