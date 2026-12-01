package com.alibaba.aliexpress.gundam.ocean;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9890d;

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1216097442")) {
            return (String) iSurgeon.surgeon$dispatch("1216097442", new Object[]{this});
        }
        return TextUtils.isEmpty(this.f9890d) ? x.h(this.f9887a, this.f9888b, this.f9889c) : x.h(this.f9887a, this.f9888b, this.f9889c, this.f9890d);
    }
}
