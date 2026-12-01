package pa0;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.module.service.IAdcService;
import com.aliexpress.channel.hybrid.multitab.model.HybridMultiTabModel;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends n0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public List<HybridMultiTabModel> g;

    public final void destroyItem(@NotNull ViewGroup viewGroup, int i, @NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1156740573")) {
            iSurgeon.surgeon$dispatch("1156740573", new Object[]{this, viewGroup, Integer.valueOf(i), obj});
            return;
        }
        i.f(viewGroup, "container");
        i.f(obj, "object");
        super.destroyItem(viewGroup, i, obj);
    }

    @NotNull
    public final Fragment e(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-344500974")) {
            return (Fragment) iSurgeon.surgeon$dispatch("-344500974", new Object[]{this, Integer.valueOf(i)});
        }
        HybridMultiTabModel hybridMultiTabModel = this.g.get(i);
        IAdcService iAdcService = (IAdcService) com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class);
        String url = hybridMultiTabModel.getUrl();
        JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("sceneType", "embed");
        l lVar = l.a;
        return iAdcService.getFragment(url, jSONObjectA);
    }

    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-225273420") ? ((Integer) iSurgeon.surgeon$dispatch("-225273420", new Object[]{this})).intValue() : this.g.size();
    }

    @Nullable
    public final CharSequence getPageTitle(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "855959134") ? (CharSequence) iSurgeon.surgeon$dispatch("855959134", new Object[]{this, Integer.valueOf(i)}) : this.g.get(i).getTitle();
    }
}
