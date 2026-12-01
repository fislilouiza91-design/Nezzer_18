package z61;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyCreateAccountFragment;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements n61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPasskeyCreateAccountFragment a;
    public final /* synthetic */ LoginConfigs b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Long d;
    public final /* synthetic */ String e;
    public final /* synthetic */ JSONObject f;

    public i(SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment, LoginConfigs loginConfigs, String str, Long l, String str2, JSONObject jSONObject) {
        this.a = skyPasskeyCreateAccountFragment;
        this.b = loginConfigs;
        this.c = str;
        this.d = l;
        this.e = str2;
        this.f = jSONObject;
    }

    @Override // n61.b
    public final void a(@Nullable ArrayList arrayList) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-708906665")) {
            iSurgeon.surgeon$dispatch("-708906665", new Object[]{this, arrayList});
            return;
        }
        SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment = this.a;
        if (arrayList == null || arrayList.isEmpty()) {
            skyPasskeyCreateAccountFragment.h3(this.b);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AHETemplateItem aHETemplateItem = (AHETemplateItem) it.next();
            if ((aHETemplateItem != null ? aHETemplateItem.name : null) != null && aHETemplateItem.name.equals(this.c) && aHETemplateItem.version == this.d.longValue() && (str = aHETemplateItem.templateUrl) != null && str.equals(this.e)) {
                com.aliexpress.sky.user.manager.i iVar = com.aliexpress.sky.user.manager.i.a;
                iVar.f(skyPasskeyCreateAccountFragment.f3());
                iVar.g(skyPasskeyCreateAccountFragment.getActivity(), this.f, iVar.c(), aHETemplateItem, skyPasskeyCreateAccountFragment.e3());
            }
        }
    }
}
