package com.huawei.hms.update.ui;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UpdateBean implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f47688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f47689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f47690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f47692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f47693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f47694g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f47695h = true;

    public static <T> T a(T t7) {
        return t7;
    }

    public String getClientAppId() {
        return (String) a(this.f47692e);
    }

    public String getClientAppName() {
        return (String) a(this.f47693f);
    }

    public String getClientPackageName() {
        return (String) a(this.f47690c);
    }

    public int getClientVersionCode() {
        return ((Integer) a(Integer.valueOf(this.f47691d))).intValue();
    }

    public boolean getResolutionInstallHMS() {
        return this.f47689b;
    }

    public ArrayList getTypeList() {
        return (ArrayList) a(this.f47694g);
    }

    public boolean isHmsOrApkUpgrade() {
        return ((Boolean) a(Boolean.valueOf(this.f47688a))).booleanValue();
    }

    public boolean isNeedConfirm() {
        return ((Boolean) a(Boolean.valueOf(this.f47695h))).booleanValue();
    }

    public void setClientAppId(String str) {
        this.f47692e = str;
    }

    public void setClientAppName(String str) {
        this.f47693f = str;
    }

    public void setClientPackageName(String str) {
        this.f47690c = str;
    }

    public void setClientVersionCode(int i12) {
        this.f47691d = i12;
    }

    public void setHmsOrApkUpgrade(boolean z12) {
        this.f47688a = z12;
    }

    public void setNeedConfirm(boolean z12) {
        this.f47695h = z12;
    }

    public void setResolutionInstallHMS(boolean z12) {
        this.f47689b = z12;
    }

    public void setTypeList(ArrayList arrayList) {
        this.f47694g = arrayList;
    }
}
