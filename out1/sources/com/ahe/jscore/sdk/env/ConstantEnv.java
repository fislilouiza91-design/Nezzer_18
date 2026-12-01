package com.ahe.jscore.sdk.env;

import android.content.Context;
import com.ahe.jscore.sdk.util.AppUtil;
import com.ahe.jscore.sdk.util.DebugUtil;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fR0\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\rj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001`\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/ahe/jscore/sdk/env/ConstantEnv;", CodeInputView.EMPTY_TEXT, "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/l;", "init", "(Landroid/content/Context;)V", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, "getConstantEnv", "(Landroid/content/Context;)Ljava/util/Map;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "constantEnv", "Ljava/util/HashMap;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInit", "Ljava/util/concurrent/atomic/AtomicBoolean;", "ENV_KEY_PLATFORM", "Ljava/lang/String;", "ENV_KEY_VERSION_CODE", "ENV_KEY_IS_DEBUG_APP", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ConstantEnv {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String ENV_KEY_IS_DEBUG_APP = "isDebug";

    @NotNull
    private static final String ENV_KEY_PLATFORM = "platform";

    @NotNull
    private static final String ENV_KEY_VERSION_CODE = "vercode";

    @NotNull
    public static final ConstantEnv INSTANCE = new ConstantEnv();

    @NotNull
    private static final HashMap<String, Object> constantEnv = new HashMap<>();

    @NotNull
    private static AtomicBoolean isInit = new AtomicBoolean(false);

    private ConstantEnv() {
    }

    @NotNull
    public final Map<String, Object> getConstantEnv(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1462931255")) {
            return (Map) iSurgeon.surgeon$dispatch("1462931255", new Object[]{this, context});
        }
        i.f(context, "context");
        init(context);
        return constantEnv;
    }

    public final void init(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-379059809")) {
            iSurgeon.surgeon$dispatch("-379059809", new Object[]{this, context});
            return;
        }
        i.f(context, "context");
        if (isInit.compareAndSet(false, true)) {
            int appVersionCode = AppUtil.getAppVersionCode(context);
            HashMap<String, Object> map = constantEnv;
            map.put(ENV_KEY_PLATFORM, "android");
            map.put(ENV_KEY_VERSION_CODE, Integer.valueOf(appVersionCode));
            map.put(ENV_KEY_IS_DEBUG_APP, Integer.valueOf(DebugUtil.isDebuggable() ? 1 : 0));
        }
    }
}
