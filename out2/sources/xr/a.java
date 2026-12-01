package xr;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.base.BaseAdcAppFragment;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lxr/a;", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/adc/ui/base/BaseAdcAppFragment;", "fragment", "<init>", "(Lcom/aliexpress/adc/ui/base/BaseAdcAppFragment;)V", "Lkotlin/l;", "onCreate", "()V", "onDestroy", "Lcom/aliexpress/adc/ui/base/BaseAdcAppFragment;", "getFragment", "()Lcom/aliexpress/adc/ui/base/BaseAdcAppFragment;", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final BaseAdcAppFragment fragment;

    public a(@NotNull BaseAdcAppFragment baseAdcAppFragment) {
        i.f(baseAdcAppFragment, "fragment");
        this.fragment = baseAdcAppFragment;
    }

    @NotNull
    public final BaseAdcAppFragment getFragment() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-588058125") ? (BaseAdcAppFragment) iSurgeon.surgeon$dispatch("-588058125", new Object[]{this}) : this.fragment;
    }

    public abstract void onCreate();

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-585783376")) {
            iSurgeon.surgeon$dispatch("-585783376", new Object[]{this});
        }
    }
}
