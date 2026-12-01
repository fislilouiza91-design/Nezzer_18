package com.ahe.jscore.sdk.env;

import android.content.Context;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\n\u001a\u00020\t2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\f¢\u0006\u0004\b\n\u0010\u000eJ\u001b\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/ahe/jscore/sdk/env/EnvManager;", CodeInputView.EMPTY_TEXT, "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", CodeInputView.EMPTY_TEXT, "key", "value", "Lkotlin/l;", "updateEnv", "(Ljava/lang/String;Ljava/lang/Object;)V", CodeInputView.EMPTY_TEXT, "envs", "(Ljava/util/Map;)V", "getEnv", "()Ljava/util/Map;", "Ljava/util/concurrent/ConcurrentHashMap;", "envMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Companion", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EnvManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String ENV = "env";

    @NotNull
    private final ConcurrentHashMap<String, Object> envMap;

    public EnvManager(@NotNull Context context) {
        i.f(context, "context");
        ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
        this.envMap = concurrentHashMap;
        concurrentHashMap.putAll(ConstantEnv.INSTANCE.getConstantEnv(context));
    }

    @NotNull
    public final Map<String, Object> getEnv() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "856961092") ? (Map) iSurgeon.surgeon$dispatch("856961092", new Object[]{this}) : this.envMap;
    }

    public final void updateEnv(@Nullable String key, @Nullable Object value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1694499110")) {
            iSurgeon.surgeon$dispatch("1694499110", new Object[]{this, key, value});
        } else {
            if (key == null || value == null) {
                return;
            }
            this.envMap.put(key, value);
        }
    }

    public final void updateEnv(@Nullable Map<String, ? extends Object> envs) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1757156741")) {
            iSurgeon.surgeon$dispatch("1757156741", new Object[]{this, envs});
            return;
        }
        if (envs == null) {
            return;
        }
        for (Map.Entry<String, ? extends Object> entry : envs.entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                this.envMap.put(entry.getKey(), value);
            }
        }
    }
}
