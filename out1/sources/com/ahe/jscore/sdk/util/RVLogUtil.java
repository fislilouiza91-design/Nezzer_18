package com.ahe.jscore.sdk.util;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00032\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/ahe/jscore/sdk/util/RVLogUtil;", CodeInputView.EMPTY_TEXT, "()V", "Companion", "RVLogType", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RVLogUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TAG = "AHE/Log";

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000f\u0010\u000eJ!\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0010\u0010\u000eJ!\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/ahe/jscore/sdk/util/RVLogUtil$Companion;", CodeInputView.EMPTY_TEXT, "<init>", "()V", "Lcom/taobao/android/riverlogger/RVLLevel;", "level", "Lcom/ahe/jscore/sdk/util/RVLogUtil$RVLogType;", "type", CodeInputView.EMPTY_TEXT, "message", "Lkotlin/l;", "printLog", "(Lcom/taobao/android/riverlogger/RVLLevel;Lcom/ahe/jscore/sdk/util/RVLogUtil$RVLogType;Ljava/lang/String;)V", "printWarnLog", "(Lcom/ahe/jscore/sdk/util/RVLogUtil$RVLogType;Ljava/lang/String;)V", "printErrorLog", "printDebugLog", "printInfoLog", "TAG", "Ljava/lang/String;", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void printDebugLog(@NotNull RVLogType type, @Nullable String message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1278589536")) {
                iSurgeon.surgeon$dispatch("1278589536", new Object[]{this, type, message});
            } else {
                i.f(type, "type");
                printLog(RVLLevel.Debug, type, message);
            }
        }

        @JvmStatic
        public final void printErrorLog(@NotNull RVLogType type, @Nullable String message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-980766773")) {
                iSurgeon.surgeon$dispatch("-980766773", new Object[]{this, type, message});
            } else {
                i.f(type, "type");
                printLog(RVLLevel.Error, type, message);
            }
        }

        @JvmStatic
        public final void printInfoLog(@NotNull RVLogType type, @Nullable String message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "422084803")) {
                iSurgeon.surgeon$dispatch("422084803", new Object[]{this, type, message});
            } else {
                i.f(type, "type");
                printLog(RVLLevel.Info, type, message);
            }
        }

        @JvmStatic
        public final void printLog(@NotNull RVLLevel level, @NotNull RVLogType type, @Nullable String message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2090514218")) {
                iSurgeon.surgeon$dispatch("-2090514218", new Object[]{this, level, type, message});
                return;
            }
            i.f(level, "level");
            i.f(type, "type");
            if (DebugUtil.isDebuggable()) {
                RVLLog.log(level, RVLogUtil.TAG, "[" + type + "]: " + ((Object) message));
            }
        }

        @JvmStatic
        public final void printWarnLog(@NotNull RVLogType type, @Nullable String message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-886048277")) {
                iSurgeon.surgeon$dispatch("-886048277", new Object[]{this, type, message});
            } else {
                i.f(type, "type");
                printLog(RVLLevel.Warn, type, message);
            }
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/ahe/jscore/sdk/util/RVLogUtil$RVLogType;", CodeInputView.EMPTY_TEXT, "(Ljava/lang/String;I)V", "Console", "JSException", a.NATIVE_ERROR_POINT, "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum RVLogType {
        Console,
        JSException,
        NativeError
    }

    @JvmStatic
    public static final void printDebugLog(@NotNull RVLogType rVLogType, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "53643496")) {
            iSurgeon.surgeon$dispatch("53643496", new Object[]{rVLogType, str});
        } else {
            INSTANCE.printDebugLog(rVLogType, str);
        }
    }

    @JvmStatic
    public static final void printErrorLog(@NotNull RVLogType rVLogType, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2089254483")) {
            iSurgeon.surgeon$dispatch("2089254483", new Object[]{rVLogType, str});
        } else {
            INSTANCE.printErrorLog(rVLogType, str);
        }
    }

    @JvmStatic
    public static final void printInfoLog(@NotNull RVLogType rVLogType, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "798212411")) {
            iSurgeon.surgeon$dispatch("798212411", new Object[]{rVLogType, str});
        } else {
            INSTANCE.printInfoLog(rVLogType, str);
        }
    }

    @JvmStatic
    public static final void printLog(@NotNull RVLLevel rVLLevel, @NotNull RVLogType rVLogType, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-373591202")) {
            iSurgeon.surgeon$dispatch("-373591202", new Object[]{rVLLevel, rVLogType, str});
        } else {
            INSTANCE.printLog(rVLLevel, rVLogType, str);
        }
    }

    @JvmStatic
    public static final void printWarnLog(@NotNull RVLogType rVLogType, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-509920669")) {
            iSurgeon.surgeon$dispatch("-509920669", new Object[]{rVLogType, str});
        } else {
            INSTANCE.printWarnLog(rVLogType, str);
        }
    }
}
