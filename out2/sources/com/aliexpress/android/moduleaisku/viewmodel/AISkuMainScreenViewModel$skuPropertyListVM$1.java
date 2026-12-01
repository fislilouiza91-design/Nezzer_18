package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.usecase.AISkuSelectHelper;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0010\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\n¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUProperty;", "a", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;", "b", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxySkuProperty;", "_allSelectableSKUInfoIDS", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "invoke", "([Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;Ljava/util/List;Ljava/util/Set;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class AISkuMainScreenViewModel$skuPropertyListVM$1 extends Lambda implements kv1.q<GalaxySKUPropertyValue[], List<? extends GalaxyProductDetail.GalaxySkuProperty>, Set<? extends String>, List<? extends GalaxySKUProperty>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ n0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuMainScreenViewModel$skuPropertyListVM$1(n0 n0Var) {
        super(3);
        this.this$0 = n0Var;
    }

    @Nullable
    public final List<GalaxySKUProperty> invoke(@Nullable GalaxySKUPropertyValue[] galaxySKUPropertyValueArr, @Nullable List<GalaxyProductDetail.GalaxySkuProperty> list, @Nullable final Set<String> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "558428751")) {
            return (List) iSurgeon.surgeon$dispatch("558428751", new Object[]{this, galaxySKUPropertyValueArr, list, set});
        }
        final n0 n0Var = this.this$0;
        return (List) zk.a.a(new kv1.p<GalaxySKUPropertyValue[], List<? extends GalaxyProductDetail.GalaxySkuProperty>, List<? extends GalaxySKUProperty>>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuMainScreenViewModel$skuPropertyListVM$1.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Nullable
            public final List<GalaxySKUProperty> invoke(@NotNull GalaxySKUPropertyValue[] galaxySKUPropertyValueArr2, @NotNull List<GalaxyProductDetail.GalaxySkuProperty> list2) {
                Object obj;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "338541779")) {
                    return (List) iSurgeon2.surgeon$dispatch("338541779", new Object[]{this, galaxySKUPropertyValueArr2, list2});
                }
                kotlin.jvm.internal.i.f(galaxySKUPropertyValueArr2, "_selectPropValues");
                kotlin.jvm.internal.i.f(list2, "_propList");
                com.aliexpress.android.moduleaisku.util.x xVar = com.aliexpress.android.moduleaisku.util.x.a;
                com.aliexpress.android.moduleaisku.util.t tVar = com.aliexpress.android.moduleaisku.util.t.a;
                n0Var.getClass();
                Object obj2 = null;
                boolean zB = tVar.b(null);
                n0Var.getClass();
                n0Var.getClass();
                List<GalaxySKUProperty> listB = xVar.b(list2, zB, null);
                if (galaxySKUPropertyValueArr2.length == listB.size()) {
                    n0 n0Var2 = n0Var;
                    Set<String> set2 = set;
                    int length = galaxySKUPropertyValueArr2.length;
                    int i = 0;
                    int i2 = 0;
                    while (i < length) {
                        GalaxySKUPropertyValue galaxySKUPropertyValue = galaxySKUPropertyValueArr2[i];
                        int i3 = i2 + 1;
                        GalaxySKUPropertyValue galaxySKUPropertyValue2 = galaxySKUPropertyValueArr2[i2];
                        for (GalaxySKUPropertyValue galaxySKUPropertyValue3 : listB.get(i2).getPropValues()) {
                            if (kotlin.jvm.internal.i.a(galaxySKUPropertyValue3.getPropertyValueId(), galaxySKUPropertyValue != null ? galaxySKUPropertyValue.getPropertyValueId() : null)) {
                                galaxySKUPropertyValue3.setSelected(true);
                            }
                            galaxySKUPropertyValueArr2[i2] = galaxySKUPropertyValue3;
                            n0Var2.getClass();
                            boolean zB2 = tVar.b(null);
                            AISkuSelectHelper aISkuSelectHelper = AISkuSelectHelper.a;
                            if (zB2) {
                                GalaxySKUPropertyValue[] galaxySKUPropertyValueArr3 = (GalaxySKUPropertyValue[]) galaxySKUPropertyValueArr2.clone();
                                int length2 = galaxySKUPropertyValueArr2.length;
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= length2) {
                                        i4 = -1;
                                        break;
                                    }
                                    GalaxySKUPropertyValue galaxySKUPropertyValue4 = galaxySKUPropertyValueArr2[i4];
                                    int i5 = length2;
                                    if (kotlin.jvm.internal.i.a(galaxySKUPropertyValue4 != null ? galaxySKUPropertyValue4.getParentId() : null, "200007763")) {
                                        break;
                                    }
                                    i4++;
                                    length2 = i5;
                                }
                                obj = null;
                                if (i4 != -1) {
                                    galaxySKUPropertyValueArr3[i4] = null;
                                }
                                galaxySKUPropertyValue3.setEnable(aISkuSelectHelper.g(set2, galaxySKUPropertyValueArr3));
                            } else {
                                obj = null;
                                galaxySKUPropertyValue3.setEnable(aISkuSelectHelper.g(set2, galaxySKUPropertyValueArr2));
                            }
                            listB = listB;
                            obj2 = obj;
                            n0Var2 = n0Var2;
                        }
                        galaxySKUPropertyValueArr2[i2] = galaxySKUPropertyValue2;
                        i++;
                        i2 = i3;
                    }
                }
                return listB;
            }
        }, galaxySKUPropertyValueArr, list);
    }
}
