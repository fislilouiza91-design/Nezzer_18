package com.aliexpress.android.aeaicart.config;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.viewmodel.floor.GroupTitleAHEFloorViewModel;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import dt.d;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.i;
import kv1.p;
import lu.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CartFloorRegistry$floorMap$5 extends FunctionReferenceImpl implements p<IGalaxyComponent, b, GroupTitleAHEFloorViewModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final CartFloorRegistry$floorMap$5 INSTANCE = new CartFloorRegistry$floorMap$5();

    public CartFloorRegistry$floorMap$5() {
        super(2, GroupTitleAHEFloorViewModel.class, "<init>", "<init>(Lcom/aliexpress/android/galaxy/common/model/IGalaxyComponent;Lcom/aliexpress/android/aeaicart/types/page/PageSharedData;)V", 0);
    }

    @NotNull
    public final GroupTitleAHEFloorViewModel invoke(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull b bVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-938194568")) {
            return (GroupTitleAHEFloorViewModel) iSurgeon.surgeon$dispatch("-938194568", new Object[]{this, iGalaxyComponent, bVar});
        }
        i.f(iGalaxyComponent, "p0");
        i.f(bVar, "p1");
        GroupTitleAHEFloorViewModel groupTitleAHEFloorViewModel = new GroupTitleAHEFloorViewModel(iGalaxyComponent, bVar);
        JSONObject fields = iGalaxyComponent.getFields();
        String string = (fields == null || (obj = fields.get("ceiling")) == null) ? null : obj.toString();
        groupTitleAHEFloorViewModel.f = new d(i.a(string, "true") || i.a(string, "1"), 14);
        groupTitleAHEFloorViewModel.g = true;
        return groupTitleAHEFloorViewModel;
    }
}
