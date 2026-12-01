package com.google.android.gms.measurement.internal;

import com.google.firebase.messaging.Constants;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ d f43974a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f43975b = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", "user_id", "last_advertising_id_reset", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "session_number", UTDataCollectorNodeColumn.SESSION_ID};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f43976c = {Constants.ScionAnalytics.USER_PROPERTY_FIREBASE_LAST_NOTIFICATION, "_fot", "_fvt", "_ldl", "_id", "_lair", "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_sno", "_sid"};

    @Override // com.google.android.gms.measurement.internal.e
    public String e(String str, String str2) {
        return null;
    }
}
