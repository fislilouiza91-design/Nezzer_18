package oz;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.config.SearchUrlParamsConfig$1;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final kv1.a<Boolean> f65282a;

    public a(int i12) {
        SearchUrlParamsConfig$1 isEnabled = new kv1.a<Boolean>() { // from class: com.aliexpress.android.aesearch.srp.config.SearchUrlParamsConfig$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kv1.a
            @NotNull
            public final Boolean invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-384477784") ? (Boolean) iSurgeon.surgeon$dispatch("-384477784", new Object[]{this}) : Boolean.valueOf(SrpSwitcher.f19412a.b("enable_srp_search_url_params_passthrough", true));
            }
        };
        i.f(isEnabled, "isEnabled");
        this.f65282a = isEnabled;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1127359063") ? ((Boolean) iSurgeon.surgeon$dispatch("-1127359063", new Object[]{this})).booleanValue() : this.f65282a.invoke().booleanValue();
    }
}
