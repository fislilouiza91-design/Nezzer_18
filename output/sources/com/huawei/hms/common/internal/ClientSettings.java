package com.huawei.hms.common.internal;

import android.app.Activity;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.api.entity.auth.Scope;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ClientSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f46980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f46981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Scope> f46982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f46983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f46984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f46985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SubAppInfo f46986g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private WeakReference<Activity> f46987h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f46988i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f46989j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f46990k;

    public ClientSettings(String str, String str2, List<Scope> list, String str3, List<String> list2) {
        this.f46980a = str;
        this.f46981b = str2;
        this.f46982c = list;
        this.f46983d = str3;
        this.f46984e = list2;
    }

    public List<String> getApiName() {
        return this.f46984e;
    }

    public String getAppID() {
        return this.f46983d;
    }

    public String getClientClassName() {
        return this.f46981b;
    }

    public String getClientPackageName() {
        return this.f46980a;
    }

    public Activity getCpActivity() {
        WeakReference<Activity> weakReference = this.f46987h;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public String getCpID() {
        return this.f46985f;
    }

    public String getInnerHmsPkg() {
        return this.f46989j;
    }

    public List<Scope> getScopes() {
        return this.f46982c;
    }

    public SubAppInfo getSubAppID() {
        return this.f46986g;
    }

    public boolean isHasActivity() {
        return this.f46988i;
    }

    public boolean isUseInnerHms() {
        return this.f46990k;
    }

    public void setApiName(List<String> list) {
        this.f46984e = list;
    }

    public void setAppID(String str) {
        this.f46983d = str;
    }

    public void setClientClassName(String str) {
        this.f46981b = str;
    }

    public void setClientPackageName(String str) {
        this.f46980a = str;
    }

    public void setCpActivity(Activity activity) {
        this.f46987h = new WeakReference<>(activity);
        this.f46988i = true;
    }

    public void setCpID(String str) {
        this.f46985f = str;
    }

    public void setInnerHmsPkg(String str) {
        this.f46989j = str;
    }

    public void setScopes(List<Scope> list) {
        this.f46982c = list;
    }

    public void setSubAppId(SubAppInfo subAppInfo) {
        this.f46986g = subAppInfo;
    }

    public void setUseInnerHms(boolean z12) {
        this.f46990k = z12;
    }

    public ClientSettings(String str, String str2, List<Scope> list, String str3, List<String> list2, SubAppInfo subAppInfo) {
        this(str, str2, list, str3, list2);
        setSubAppId(subAppInfo);
    }
}
