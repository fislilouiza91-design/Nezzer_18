package com.facebook.appevents;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"com/facebook/appevents/AppEventsLogger$ProductAvailability", "", "Lcom/facebook/appevents/AppEventsLogger$ProductAvailability;", "<init>", "(Ljava/lang/String;I)V", "IN_STOCK", "OUT_OF_STOCK", "PREORDER", "AVALIABLE_FOR_ORDER", "DISCONTINUED", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum AppEventsLogger$ProductAvailability {
    IN_STOCK,
    OUT_OF_STOCK,
    PREORDER,
    AVALIABLE_FOR_ORDER,
    DISCONTINUED;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static AppEventsLogger$ProductAvailability[] valuesCustom() {
        AppEventsLogger$ProductAvailability[] appEventsLogger$ProductAvailabilityArrValuesCustom = values();
        return (AppEventsLogger$ProductAvailability[]) Arrays.copyOf(appEventsLogger$ProductAvailabilityArrValuesCustom, appEventsLogger$ProductAvailabilityArrValuesCustom.length);
    }
}
