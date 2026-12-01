package com.aliexpress.module.settings.service;

import android.content.Context;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.service.task.task.async.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class ISettingService extends c {
    public abstract void checkUpdate(Context context, a aVar);

    public abstract void checkUpdate(Context context, a aVar, boolean z12);

    public abstract void deleteAccount(Context context);

    public abstract long getLastRemindElapsedTime();

    @Deprecated
    public abstract void showSafetyFilterForEu(SafetyFilterForEuCallback safetyFilterForEuCallback);

    public abstract void showUniversalSafetyFilter(JSONObject jSONObject, UniversalSafetyFilterCallback universalSafetyFilterCallback);

    public abstract void useTestedSpeed(boolean z12);
}
