package com.alibaba.wireless.security.framework;

import android.content.pm.PackageInfo;
import android.content.res.AssetManager;
import com.alibaba.wireless.security.framework.utils.FLOG;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class c implements ISGPluginInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ClassLoader f15056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AssetManager f15057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f15058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ISecurityGuardPlugin f15059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ISGPluginManager f15060g;

    public c(String str, ISGPluginManager iSGPluginManager, String str2, ClassLoader classLoader, a aVar, ISecurityGuardPlugin iSecurityGuardPlugin) {
        this.f15054a = str;
        this.f15060g = iSGPluginManager;
        this.f15055b = str2;
        this.f15056c = classLoader;
        this.f15058e = aVar;
        this.f15059f = iSecurityGuardPlugin;
    }

    public String a(String str) {
        a aVar = this.f15058e;
        PackageInfo packageInfo = aVar.f15041c;
        return packageInfo != null ? packageInfo.applicationInfo.metaData.getString(str) : aVar.a(str);
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public AssetManager getAssetManager() {
        AssetManager assetManager = this.f15057d;
        if (assetManager != null) {
            return assetManager;
        }
        try {
            AssetManager assetManager2 = (AssetManager) AssetManager.class.newInstance();
            com.alibaba.wireless.security.framework.utils.c.a(assetManager2).a("addAssetPath", this.f15054a);
            this.f15057d = assetManager2;
            return assetManager2;
        } catch (Exception e12) {
            FLOG.w("", e12);
            return null;
        }
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public ClassLoader getClassLoader() {
        return this.f15056c;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public PackageInfo getPackageInfo() {
        return this.f15058e.f15041c;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public String getPluginName() {
        return this.f15055b;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public String getPluginPath() {
        return this.f15054a;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public ISecurityGuardPlugin getSGPluginEntry() {
        return this.f15059f;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public ISGPluginManager getSGPluginManager() {
        return this.f15060g;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public String getVersion() {
        a aVar = this.f15058e;
        PackageInfo packageInfo = aVar.f15041c;
        return packageInfo != null ? packageInfo.versionName : aVar.a("version");
    }
}
