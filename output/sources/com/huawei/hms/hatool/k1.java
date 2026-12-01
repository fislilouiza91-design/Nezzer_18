package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.zcache.global.ZCacheGlobal;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f47265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m f47266b;

    public k1(String str) {
        this.f47265a = str;
        this.f47266b = new m(str);
        i.c().a(this.f47265a, this.f47266b);
    }

    public void a(int i12) {
        z.d("hmsSdk", "onReport. TAG: " + this.f47265a + ", TYPE: " + i12);
        j1.a().a(this.f47265a, i12);
    }

    public final k b(int i12) {
        if (i12 == 0) {
            return this.f47266b.c();
        }
        if (i12 == 1) {
            return this.f47266b.b();
        }
        if (i12 == 2) {
            return this.f47266b.d();
        }
        if (i12 != 3) {
            return null;
        }
        return this.f47266b.a();
    }

    public final boolean c(int i12) {
        String str;
        if (i12 != 2) {
            k kVarB = b(i12);
            if (kVarB != null && !TextUtils.isEmpty(kVarB.h())) {
                return true;
            }
            str = "verifyURL(): URL check failed. type: " + i12;
        } else {
            if ("_default_config_tag".equals(this.f47265a)) {
                return true;
            }
            str = "verifyURL(): type: preins. Only default config can report Pre-install data.";
        }
        z.e("hmsSdk", str);
        return false;
    }

    public void a(int i12, String str, LinkedHashMap<String, String> linkedHashMap) {
        z.d("hmsSdk", "onEvent. TAG: " + this.f47265a + ", TYPE: " + i12 + ", eventId : " + str);
        if (t0.a(str) || !c(i12)) {
            z.e("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f47265a + ", TYPE: " + i12);
            return;
        }
        if (!t0.a(linkedHashMap)) {
            z.e("hmsSdk", "onEvent() parameter mapValue will be cleared.TAG: " + this.f47265a + ", TYPE: " + i12);
            linkedHashMap = null;
        }
        j1.a().a(this.f47265a, i12, str, linkedHashMap);
    }

    public void b(int i12, String str, LinkedHashMap<String, String> linkedHashMap) {
        z.d("hmsSdk", "onStreamEvent. TAG: " + this.f47265a + ", TYPE: " + i12 + ", eventId : " + str);
        if (t0.a(str) || !c(i12)) {
            z.e("hmsSdk", "onStreamEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f47265a + ", TYPE: " + i12);
            return;
        }
        if (!t0.a(linkedHashMap)) {
            z.e("hmsSdk", "onStreamEvent() parameter mapValue will be cleared.TAG: " + this.f47265a + ", TYPE: " + i12);
            linkedHashMap = null;
        }
        j1.a().b(this.f47265a, i12, str, linkedHashMap);
    }

    public void a(Context context, String str, String str2) {
        z.d("hmsSdk", "onEvent(context). TAG: " + this.f47265a + ", eventId : " + str);
        if (context == null) {
            z.e("hmsSdk", "context is null in onevent ");
            return;
        }
        if (t0.a(str) || !c(0)) {
            z.e("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f47265a);
        } else {
            if (!t0.a("value", str2, ZCacheGlobal.ZCacheFeatureDisableIncrement)) {
                z.e("hmsSdk", "onEvent() parameter VALUE is overlong, content will be cleared.TAG: " + this.f47265a);
                str2 = "";
            }
            j1.a().a(this.f47265a, context, str, str2);
        }
    }

    public void b(k kVar) {
        z.c("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf() is executed.TAG: " + this.f47265a);
        if (kVar != null) {
            this.f47266b.b(kVar);
        } else {
            this.f47266b.b(null);
            z.e("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf(): config for oper is null!");
        }
    }

    public void a(k kVar) {
        z.c("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf() is executed.TAG : " + this.f47265a);
        if (kVar != null) {
            this.f47266b.a(kVar);
        } else {
            z.e("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf(): config for maint is null!");
            this.f47266b.a((k) null);
        }
    }
}
