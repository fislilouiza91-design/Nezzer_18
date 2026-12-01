package oz;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.config.SearchUrlParamsConfig$1;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kv1.a<Boolean> a;

    public a(int i) {
        SearchUrlParamsConfig$1 searchUrlParamsConfig$1 = new kv1.a<Boolean>() { // from class: com.aliexpress.android.aesearch.srp.config.SearchUrlParamsConfig$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m470invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-384477784") ? (Boolean) iSurgeon.surgeon$dispatch("-384477784", new Object[]{this}) : Boolean.valueOf(SrpSwitcher.a.b("enable_srp_search_url_params_passthrough", true));
            }
        };
        i.f(searchUrlParamsConfig$1, "isEnabled");
        this.a = searchUrlParamsConfig$1;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1127359063") ? ((Boolean) iSurgeon.surgeon$dispatch("-1127359063", new Object[]{this})).booleanValue() : ((Boolean) this.a.invoke()).booleanValue();
    }
}
