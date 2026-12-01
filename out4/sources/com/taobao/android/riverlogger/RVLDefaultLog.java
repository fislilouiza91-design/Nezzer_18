package com.taobao.android.riverlogger;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.android.riverlogger.internal.RVLUtils;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLog;
import com.taobao.tao.log.TTraceLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class RVLDefaultLog implements RVLLogInterface {
    public static final RVLDefaultLog instance = new RVLDefaultLog();
    private RVLLevel _logLevel = RVLLevel.Info;
    private final boolean _supportTLog;
    private final boolean _supportTrace;

    /* JADX INFO: renamed from: com.taobao.android.riverlogger.RVLDefaultLog$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$android$riverlogger$RVLLevel;

        static {
            int[] iArr = new int[RVLLevel.values().length];
            $SwitchMap$com$taobao$android$riverlogger$RVLLevel = iArr;
            try {
                iArr[RVLLevel.Error.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$android$riverlogger$RVLLevel[RVLLevel.Warn.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$taobao$android$riverlogger$RVLLevel[RVLLevel.Info.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$taobao$android$riverlogger$RVLLevel[RVLLevel.Debug.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public RVLDefaultLog() {
        boolean z = false;
        try {
            if (TTraceLog.class.getMethod("event", LogLevel.class, String.class, String.class, String.class, String.class, Long.TYPE, String.class, String.class, String.class, Integer.TYPE, String.class, String.class) != null) {
                z = true;
            }
        } catch (NoClassDefFoundError | NoSuchMethodException unused) {
        }
        this._supportTrace = z;
        this._supportTLog = true;
    }

    private LogLevel getTLogLevel(RVLLevel rVLLevel) {
        int i = AnonymousClass1.$SwitchMap$com$taobao$android$riverlogger$RVLLevel[rVLLevel.ordinal()];
        if (i == 1) {
            return LogLevel.E;
        }
        if (i == 2) {
            return LogLevel.W;
        }
        if (i != 3) {
            return i != 4 ? LogLevel.V : LogLevel.D;
        }
        return LogLevel.I;
    }

    @Override // com.taobao.android.riverlogger.RVLLogInterface
    public void log(@NonNull RVLInfo rVLInfo) {
        if (rVLInfo.level.value <= this._logLevel.value || RVLUtils.isDebuggable()) {
            if (this._supportTrace && !TextUtils.isEmpty(rVLInfo.event)) {
                LogLevel tLogLevel = getTLogLevel(rVLInfo.level);
                String str = rVLInfo.traceId;
                String str2 = rVLInfo.parentId;
                String str3 = rVLInfo.module;
                TTraceLog.event(tLogLevel, str, str2, str3, str3, rVLInfo.timestamp, rVLInfo.event, rVLInfo.errorCode, rVLInfo.errorMsg, 0, RVLUtils.RVLModuleName, rVLInfo.ext);
                return;
            }
            if (this._supportTLog) {
                int i = AnonymousClass1.$SwitchMap$com$taobao$android$riverlogger$RVLLevel[rVLInfo.level.ordinal()];
                if (i == 1 || i == 2 || i == 3) {
                    String str4 = rVLInfo.module;
                    TLog.loge(str4, str4, rVLInfo.getMessage());
                    return;
                } else if (i != 4) {
                    String str5 = rVLInfo.module;
                    TLog.logv(str5, str5, rVLInfo.getMessage());
                    return;
                } else {
                    String str6 = rVLInfo.module;
                    TLog.logd(str6, str6, rVLInfo.getMessage());
                    return;
                }
            }
            if (RVLUtils.isDebuggable()) {
                int i2 = AnonymousClass1.$SwitchMap$com$taobao$android$riverlogger$RVLLevel[rVLInfo.level.ordinal()];
                if (i2 == 1) {
                    rVLInfo.getMessage();
                    return;
                }
                if (i2 == 2) {
                    rVLInfo.getMessage();
                    return;
                }
                if (i2 == 3) {
                    rVLInfo.getMessage();
                } else if (i2 != 4) {
                    rVLInfo.getMessage();
                } else {
                    rVLInfo.getMessage();
                }
            }
        }
    }

    @Override // com.taobao.android.riverlogger.RVLLogInterface
    public RVLLevel logLevel() {
        return this._logLevel;
    }

    public void setLogLevel(RVLLevel rVLLevel) {
        this._logLevel = rVLLevel;
        RVLLog.logLevelUpdated();
    }
}
