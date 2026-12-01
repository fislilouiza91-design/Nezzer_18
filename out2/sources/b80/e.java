package b80;

import a9.f;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.orange.OrangeConfig;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "589867462") ? ((Boolean) iSurgeon.surgeon$dispatch("589867462", new Object[]{this})).booleanValue() : f.b("ae_android_placeorder_switch", "streamEnable", "true", "true");
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-78603305") ? ((Boolean) iSurgeon.surgeon$dispatch("-78603305", new Object[]{this})).booleanValue() : f.b("placeorder_config", "async_error_reload_data", "true", "true");
    }

    public final int c() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1199708805")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1199708805", new Object[]{this})).intValue();
        }
        try {
            String config = OrangeConfig.getInstance().getConfig("ae_android_placeorder_switch", "firstStageTimeout", "10000");
            i.e(config, "getInstance()\n          …stStageTimeout\", \"10000\")");
            obj = Result.constructor-impl(Integer.valueOf(Integer.parseInt(config)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Integer numValueOf = Integer.valueOf(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL);
        if (Result.isFailure-impl(obj)) {
            obj = numValueOf;
        }
        return ((Number) obj).intValue();
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "202407403") ? ((Boolean) iSurgeon.surgeon$dispatch("202407403", new Object[]{this})).booleanValue() : f.b("ae_android_placeorder_switch", "responseAsync", "false", "true");
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-214143974") ? ((Boolean) iSurgeon.surgeon$dispatch("-214143974", new Object[]{this})).booleanValue() : f.b("ae_android_placeorder_switch", "streamFailToRetry", "false", "true");
    }

    public final int f() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "771526400")) {
            return ((Integer) iSurgeon.surgeon$dispatch("771526400", new Object[]{this})).intValue();
        }
        try {
            String config = OrangeConfig.getInstance().getConfig("ae_android_placeorder_switch", "firstStageTimeout", "3000");
            i.e(config, "getInstance()\n          …rstStageTimeout\", \"3000\")");
            obj = Result.constructor-impl(Integer.valueOf(Integer.parseInt(config)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Integer numValueOf = Integer.valueOf(SecExceptionCode.SEC_ERROR_ORANGE);
        if (Result.isFailure-impl(obj)) {
            obj = numValueOf;
        }
        return ((Number) obj).intValue();
    }

    public final boolean g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1912798010")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1912798010", new Object[]{this, str})).booleanValue();
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return (InstrumentAPI.support(iSurgeon2, "1140470500") ? (Set) iSurgeon2.surgeon$dispatch("1140470500", new Object[]{this}) : y.m0(w.M(androidx.recyclerview.widget.b.a("ae_android_placeorder_switch", "streamErrCodeList", "FAIL_SYS_MTOP_RESOURCE_ERROR|FAIL_SYS_MTOP_RESOURCE_INVOKER_NOT_FOUND|FAIL_SYS_MTOP_UNKNOWN_SESSION_TYPE|FAIL_SYS_MTOP_UNKNOWN_INVOCATION_ERROR|FAIL_SYS_MTOP_SERIALIZE_ERROR|FAIL_SYS_MTOP_HANDLE_RESPONSE_ERROR|FAIL_SYS_MTOP_OUTPUT_RESPONSE_ERROR|FAIL_SYS_MTOP_COMPRESS_RESPONSE_ERROR|FAIL_SYS_MTOP_INVOCATION_STATE_ERROR|FAIL_SYS_STREAM_ERROR|FAIL_BIZ_STREAM_ERROR|FAIL_SYS_HSF_THROWN_EXCEPTION", "raw"), new String[]{"|"}, 0, 6))).contains(str);
    }
}
