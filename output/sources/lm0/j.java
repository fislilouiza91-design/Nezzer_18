package lm0;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.p004lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Llm0/j;", "Landroidx/lifecycle/v0;", "<init>", "()V", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public final class j extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f61223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public String f61224b = "";

    @NotNull
    public final Map<String, String> N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1874042040")) {
            return (Map) iSurgeon.surgeon$dispatch("-1874042040", new Object[]{this});
        }
        HashMap map = new HashMap();
        if (this.f61223a && !TextUtils.isEmpty(this.f61224b)) {
            map.put("productIds2Top", this.f61224b);
            this.f61224b = "";
        }
        return map;
    }

    public final void O0(@NotNull Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "375418629")) {
            iSurgeon.surgeon$dispatch("375418629", new Object[]{this, bundle});
            return;
        }
        if (bundle.containsKey("isChoiceActivity")) {
            this.f61223a = bundle.getBoolean("isChoiceActivity");
        }
        if (bundle.containsKey("productIds2Top")) {
            String string = bundle.getString("productIds2Top", "");
            kotlin.jvm.internal.i.e(string, "bundle.getString(EXTRA_PRODUCT_IDS, \"\")");
            this.f61224b = string;
        }
    }

    public final boolean P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-330531020") ? ((Boolean) iSurgeon.surgeon$dispatch("-330531020", new Object[]{this})).booleanValue() : this.f61223a;
    }
}
