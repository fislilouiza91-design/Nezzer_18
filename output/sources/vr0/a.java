package vr0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.launcher.common.api.params.ILauncherParamFactory;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements ILauncherParamFactory {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f71690a = new a();

    @Override // com.taobao.android.launcher.common.api.params.ILauncherParamFactory
    @NotNull
    public final Object getParamOrDefault(@Nullable String str, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1263278835")) {
            return iSurgeon.surgeon$dispatch("1263278835", new Object[]{this, str, obj});
        }
        return obj == null ? "unknown" : obj;
    }

    @Override // com.taobao.android.launcher.common.api.params.ILauncherParamFactory
    @NotNull
    public final HashMap<String, Object> getParams(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "266755665") ? (HashMap) iSurgeon.surgeon$dispatch("266755665", new Object[]{this, str}) : new HashMap<>();
    }
}
