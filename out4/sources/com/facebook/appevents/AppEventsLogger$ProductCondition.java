package com.facebook.appevents;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"com/facebook/appevents/AppEventsLogger$ProductCondition", "", "Lcom/facebook/appevents/AppEventsLogger$ProductCondition;", "<init>", "(Ljava/lang/String;I)V", "NEW", "REFURBISHED", "USED", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum AppEventsLogger$ProductCondition {
    NEW,
    REFURBISHED,
    USED;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static AppEventsLogger$ProductCondition[] valuesCustom() {
        AppEventsLogger$ProductCondition[] appEventsLogger$ProductConditionArrValuesCustom = values();
        return (AppEventsLogger$ProductCondition[]) Arrays.copyOf(appEventsLogger$ProductConditionArrValuesCustom, appEventsLogger$ProductConditionArrValuesCustom.length);
    }
}
