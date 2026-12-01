package com.aliexpress.android.moduleaidetail.legacy.detail.data;

import com.aliexpress.android.moduleaidetail.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/legacy/detail/data/GalaxySkuPropertyBO;", "Ljava/io/Serializable;", "()V", "selectPropertyValueId", InitSecurityBridge.BLANK_STRING, "skuPropertyValues", "Ljava/util/ArrayList;", "Lcom/aliexpress/android/moduleaidetail/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxySkuPropertyValue;", "supportTabImgSelect", InitSecurityBridge.BLANK_STRING, "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GalaxySkuPropertyBO implements Serializable {

    @JvmField
    public long selectPropertyValueId;

    @JvmField
    @NotNull
    public ArrayList<GalaxyProductDetail.GalaxySkuPropertyValue> skuPropertyValues = new ArrayList<>();

    @JvmField
    public int supportTabImgSelect;
}
