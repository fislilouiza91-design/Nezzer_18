package com.huawei.hms.support.api.entity.core;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;
import com.huawei.hms.support.api.entity.auth.Scope;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ConnectInfo implements IMessageEntity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Packed
    private List<String> f47609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Packed
    private List<Scope> f47610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Packed
    private String f47611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Packed
    private String f47612d;

    public ConnectInfo() {
    }

    public List<String> getApiNameList() {
        return this.f47609a;
    }

    public String getFingerprint() {
        return this.f47611c;
    }

    public List<Scope> getScopeList() {
        return this.f47610b;
    }

    public String getSubAppID() {
        return this.f47612d;
    }

    public void setApiNameList(List<String> list) {
        this.f47609a = list;
    }

    public void setFingerprint(String str) {
        this.f47611c = str;
    }

    public void setScopeList(List<Scope> list) {
        this.f47610b = list;
    }

    public void setSubAppID(String str) {
        this.f47612d = str;
    }

    public ConnectInfo(List<String> list, List<Scope> list2, String str, String str2) {
        this.f47609a = list;
        this.f47610b = list2;
        this.f47611c = str;
        this.f47612d = str2;
    }
}
