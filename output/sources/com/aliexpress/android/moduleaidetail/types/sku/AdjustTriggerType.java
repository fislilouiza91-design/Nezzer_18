package com.aliexpress.android.moduleaidetail.types.sku;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/types/sku/AdjustTriggerType;", "", "(Ljava/lang/String;I)V", "toRequestValue", "", "ChangeSku", "ChangeHeadSkuImage", "SwitchShippingMethod", "ChangeCountry", "ChangeQuantity", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum AdjustTriggerType {
    ChangeSku,
    ChangeHeadSkuImage,
    SwitchShippingMethod,
    ChangeCountry,
    ChangeQuantity;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20965a;

        static {
            int[] iArr = new int[AdjustTriggerType.values().length];
            iArr[AdjustTriggerType.ChangeSku.ordinal()] = 1;
            iArr[AdjustTriggerType.ChangeHeadSkuImage.ordinal()] = 2;
            iArr[AdjustTriggerType.SwitchShippingMethod.ordinal()] = 3;
            iArr[AdjustTriggerType.ChangeCountry.ordinal()] = 4;
            iArr[AdjustTriggerType.ChangeQuantity.ordinal()] = 5;
            f20965a = iArr;
        }
    }

    @Nullable
    public final String toRequestValue() {
        int i12 = a.f20965a[ordinal()];
        if (i12 == 1) {
            return "ChangeSku";
        }
        if (i12 == 2) {
            return "ChangeHeadSkuImage";
        }
        if (i12 == 3 || i12 == 4) {
            return null;
        }
        if (i12 == 5) {
            return "ChangeQuantity";
        }
        throw new NoWhenBranchMatchedException();
    }
}
