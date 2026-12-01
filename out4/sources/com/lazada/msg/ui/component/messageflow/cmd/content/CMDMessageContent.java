package com.lazada.msg.ui.component.messageflow.cmd.content;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.util.TypeUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public final class CMDMessageContent<T, E> implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String CMD_LEVEL_HIGH = "high";
    public static final String CMD_LEVEL_LOW = "low";
    public static final String CMD_LEVEL_MEDIUM = "medium";
    public static final String CMD_TYPE_BURN_UPDATE = "burnUpdate";
    public static final String CMD_TYPE_OPEN_URL = "openUrl";
    public static final String CMD_TYPE_OTHER_ENTER = "otherEnter";
    public static final String CMD_TYPE_REFRESH_PLUS_ACTION = "refreshPlusAction";
    public static final String CMD_TYPE_REFRESH_QUICK_REPLY = "refreshQuickReply";
    public static final String CMD_TYPE_REFRESH_TOP_BAR = "refreshTopBar";
    public static final String CMD_TYPE_REFRESH_TOP_FLOAT = "refreshTopFloat";
    public static final String CMD_TYPE_UNKNOWN = "unknown";
    private static final long serialVersionUID = 6820252966377192612L;

    @Nullable
    public final E action;

    @NonNull
    public final String cmdLevel;

    @NonNull
    public final String cmdType;

    @Nullable
    public final T commandData;

    @Nullable
    public final MetaData metaData;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CMDLevel {
    }

    @Target({ElementType.TYPE_USE, ElementType.FIELD, ElementType.METHOD})
    @Retention(RetentionPolicy.SOURCE)
    public @interface CMDType {
    }

    public CMDMessageContent() {
        this("unknown", CMD_LEVEL_LOW, null, null, null);
    }

    public static <R, F> CMDMessageContent<R, F> parser(@NonNull String str, @Nullable R r, @Nullable F f, @NonNull Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1931124173")) {
            return (CMDMessageContent) iSurgeon.surgeon$dispatch("-1931124173", new Object[]{str, r, f, map});
        }
        String strCastToString = TypeUtils.castToString(map.get("cmdLevel"));
        if (TextUtils.isEmpty(strCastToString)) {
            strCastToString = CMD_LEVEL_LOW;
        }
        String str2 = strCastToString;
        Object obj = map.get("metaData");
        return obj instanceof Map ? new CMDMessageContent<>(str, str2, r, f, MetaData.parser((Map) obj)) : new CMDMessageContent<>(str, str2, r, f, null);
    }

    private CMDMessageContent(@NonNull String str, @NonNull String str2, @Nullable T t, @Nullable E e, @Nullable MetaData metaData) {
        this.cmdType = str;
        this.cmdLevel = str2;
        this.commandData = t;
        this.action = e;
        this.metaData = metaData;
    }
}
