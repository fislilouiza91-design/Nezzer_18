package com.aliexpress.module.rcmd.card;

import com.alibaba.fastjson.JSONObject;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B#\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0013\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"¨\u0006#"}, d2 = {"Lcom/aliexpress/module/rcmd/card/ChoiceCardStatus;", "", "code", "", "msg", "", "data", "Lcom/alibaba/fastjson/JSONObject;", "(Ljava/lang/String;IILjava/lang/String;Lcom/alibaba/fastjson/JSONObject;)V", "getCode", "()I", "getData", "()Lcom/alibaba/fastjson/JSONObject;", "setData", "(Lcom/alibaba/fastjson/JSONObject;)V", "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "toString", "REQ_CHECK_SUCCESS", "REQ_FAILED_CONFIG", "REQ_FAILED_FATIGUE", "REQ_FAILED_SHOPCART", "REQ_FAILED_COUPON", "REQ_FAILED_CARD_CONTEXT", "REQ_FAILED_CART_INFO_EMPTY", "REQ_FAILED_UNKNOWN", "DISPLAY_FAILED_VIEW_INVALID", "DISPLAY_FAILED_CONFIG", "DISPLAY_FAILED_COUNT", "DISPLAY_FAILED_RESPONSE", "DISPLAY_FAILED_INVISIBLE", "DISPLAY_FAILED_RENDER_ERROR", "DISPLAY_SUCCESS", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public enum ChoiceCardStatus {
    REQ_CHECK_SUCCESS(0, "[req]: success", null, 4, null),
    REQ_FAILED_CONFIG(-200, "[req]: failed get config null", null, 4, null),
    REQ_FAILED_FATIGUE(-201, "[req]: failed fatigue", null, 4, null),
    REQ_FAILED_SHOPCART(-202, "[req]: failed shopcart ", null, 4, null),
    REQ_FAILED_COUPON(-203, "[req]: failed get coupon back", null, 4, null),
    REQ_FAILED_CARD_CONTEXT(-204, "[req]: failed check card context, can not insert card", null, 4, null),
    REQ_FAILED_CART_INFO_EMPTY(-205, "[req]: failed recommendStr is empty", null, 4, null),
    REQ_FAILED_UNKNOWN(-206, "[req]: failed try catch ", null, 4, null),
    DISPLAY_FAILED_VIEW_INVALID(-300, "[display] failed get template", null, 4, null),
    DISPLAY_FAILED_CONFIG(-301, "[display] failed get config", null, 4, null),
    DISPLAY_FAILED_COUNT(-302, "[display] failed count", null, 4, null),
    DISPLAY_FAILED_RESPONSE(-303, "[display] failed response", null, 4, null),
    DISPLAY_FAILED_INVISIBLE(-304, "[display] failed invisible", null, 4, null),
    DISPLAY_FAILED_RENDER_ERROR(-305, "[display] DX render error", null, 4, null),
    DISPLAY_SUCCESS(-400, "[display] success", null, 4, null);

    private final int code;

    @Nullable
    private JSONObject data;

    @NotNull
    private String msg;

    ChoiceCardStatus(int i12, String str, JSONObject jSONObject) {
        this.code = i12;
        this.msg = str;
        this.data = jSONObject;
    }

    public final int getCode() {
        return this.code;
    }

    @Nullable
    public final JSONObject getData() {
        return this.data;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    public final void setData(@Nullable JSONObject jSONObject) {
        this.data = jSONObject;
    }

    public final void setMsg(@NotNull String str) {
        i.f(str, "<set-?>");
        this.msg = str;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.msg + AVFSCacheConstants.COMMA_SEP + this.code;
    }

    /* synthetic */ ChoiceCardStatus(int i12, String str, JSONObject jSONObject, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i12, str, (i13 & 4) != 0 ? null : jSONObject);
    }
}
