package com.aliexpress.android.aeaicart.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class y extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Set<CartScene> b;

    public y(@NotNull lu.b bVar) {
        super(bVar);
        this.b = kotlin.collections.o.A(new CartScene[]{CartScene.Default.INSTANCE, CartScene.Island.INSTANCE, CartScene.FusionBar.INSTANCE, CartScene.ChoiceTab.INSTANCE});
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-594963174")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-594963174", new Object[]{this})).booleanValue();
        }
        lu.b bVarA = a();
        if (bVarA != null && this.b.contains(bVarA.l())) {
            com.aliexpress.android.aeaicart.repo.repository.a aVar = com.aliexpress.android.aeaicart.repo.repository.a.a;
            Map<String, Object> mapA = aVar.a(bVarA.l());
            if (mapA != null) {
                Object obj = mapA.get("ultronContext");
                t20.a aVar2 = obj instanceof t20.a ? (t20.a) obj : null;
                if (aVar2 != null) {
                    bVarA.C(aVar2);
                    Object obj2 = mapA.get("timestamp");
                    bVarA.D(obj2 instanceof String ? (String) obj2 : null);
                    bVarA.s(true);
                    bVarA.t(false);
                    bVarA.q(aVar.b(bVarA.l()));
                    return true;
                }
            } else {
                Map<String, Object> mapC = aVar.c(bVarA.l());
                if (mapC != null) {
                    Object obj3 = mapC.get("ultronContext");
                    t20.a aVar3 = obj3 instanceof t20.a ? (t20.a) obj3 : null;
                    if (aVar3 != null) {
                        bVarA.C(aVar3);
                        Object obj4 = mapC.get("timestamp");
                        bVarA.D(obj4 instanceof String ? (String) obj4 : null);
                        bVarA.s(true);
                        bVarA.t(true);
                        bVarA.q(aVar.b(bVarA.l()));
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
