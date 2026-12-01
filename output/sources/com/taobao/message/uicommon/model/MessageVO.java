package com.taobao.message.uicommon.model;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.model.ContentDiffer;
import com.lazada.msg.ui.model.ItemDiffer;
import com.lazada.msg.ui.model.TypeData;
import com.taobao.message.common.code.Code;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageVO<Content> implements Serializable, TypeData, ItemDiffer, ContentDiffer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int DIRECTION_RECEIVE = 1;
    public static final int DIRECTION_SEND = 0;
    public static final int STATUS_BURNABLE = 3;
    public static final int STATUS_FAIL = 2;
    public static final int STATUS_SENDING = 1;
    public static final int STATUS_SUCCESS = 0;
    private static final long serialVersionUID = -6996447888826546146L;
    public String bizIconRes;
    public Code code;
    public Content content;
    public MessageDescVO contentDes;
    public int dataType;
    public int direction;
    public String formatTime;
    public String headUrl;
    public boolean hideAvatar;
    public boolean isAheCard = false;
    public String name;
    public String officialMessageStrTime;
    public boolean onTop;
    public boolean read;
    public String senderId;
    public int status;
    public String strTime;
    public Object tag;
    public String templateData;
    public String templateInfo;
    public long time;
    public String type;
    public String userStyle;
    public String userTag;

    public MessageVO() {
    }

    @Override // com.lazada.msg.ui.model.ContentDiffer
    public boolean contentEquals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "885004084") ? ((Boolean) iSurgeon.surgeon$dispatch("885004084", new Object[]{this, obj})).booleanValue() : equals(obj);
    }

    @Override // com.lazada.msg.ui.model.ContentDiffer
    @Nullable
    public Object getChangePayload(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-420230784") ? iSurgeon.surgeon$dispatch("-420230784", new Object[]{this, obj}) : ContentDiffer.EMPTY_PAYLOAD;
    }

    @Override // com.lazada.msg.ui.model.TypeData
    public int getDataType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-828016411")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-828016411", new Object[]{this})).intValue();
        }
        return 2;
    }

    @Override // com.lazada.msg.ui.model.ItemDiffer
    public boolean itemEquals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "478023756")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("478023756", new Object[]{this, obj})).booleanValue();
        }
        return obj instanceof MessageVO ? Objects.equals(((MessageVO) obj).code, this.code) : equals(obj);
    }

    public MessageVO(int i12, String str, String str2, String str3, int i13, long j12, Content content, Object obj) {
        this.status = i12;
        this.bizIconRes = str;
        this.name = str2;
        this.headUrl = str3;
        this.direction = i13;
        this.time = j12;
        this.content = content;
        this.tag = obj;
    }
}
