package com.alibaba.global.payment.sdk.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R&\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR&\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR&\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/alibaba/global/payment/sdk/pojo/ValidInfo;", CodeInputView.EMPTY_TEXT, "()V", "fieldsList", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, "getFieldsList", "()Ljava/util/List;", "setFieldsList", "(Ljava/util/List;)V", "msgList", "getMsgList", "setMsgList", "regexList", "getRegexList", "setRegexList", "global-payment-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ValidInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSONField(name = "fields")
    @Nullable
    private List<String> fieldsList;

    @JSONField(name = "msg")
    @Nullable
    private List<String> msgList;

    @JSONField(name = "regex")
    @Nullable
    private List<String> regexList;

    @Nullable
    public final List<String> getFieldsList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1641429062") ? (List) iSurgeon.surgeon$dispatch("1641429062", new Object[]{this}) : this.fieldsList;
    }

    @Nullable
    public final List<String> getMsgList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1057962612") ? (List) iSurgeon.surgeon$dispatch("1057962612", new Object[]{this}) : this.msgList;
    }

    @Nullable
    public final List<String> getRegexList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "813204986") ? (List) iSurgeon.surgeon$dispatch("813204986", new Object[]{this}) : this.regexList;
    }

    public final void setFieldsList(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "367912262")) {
            iSurgeon.surgeon$dispatch("367912262", new Object[]{this, list});
        } else {
            this.fieldsList = list;
        }
    }

    public final void setMsgList(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1834016880")) {
            iSurgeon.surgeon$dispatch("1834016880", new Object[]{this, list});
        } else {
            this.msgList = list;
        }
    }

    public final void setRegexList(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1271156054")) {
            iSurgeon.surgeon$dispatch("-1271156054", new Object[]{this, list});
        } else {
            this.regexList = list;
        }
    }
}
