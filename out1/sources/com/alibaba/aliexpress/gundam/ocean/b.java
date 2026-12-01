package com.alibaba.aliexpress.gundam.ocean;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f7782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f7783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f7784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f7785d;

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1216097442")) {
            return (String) iSurgeon.surgeon$dispatch("1216097442", new Object[]{this});
        }
        return TextUtils.isEmpty(this.f7785d) ? x.h(new Object[]{this.f7782a, this.f7783b, this.f7784c}) : x.h(new Object[]{this.f7782a, this.f7783b, this.f7784c, this.f7785d});
    }
}
