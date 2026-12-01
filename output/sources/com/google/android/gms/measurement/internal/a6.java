package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzcl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@VisibleForTesting
public final class a6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f43898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f43899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f43900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f43901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Boolean f43902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f43903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final zzcl f43904g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f43905h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final Long f43906i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final String f43907j;

    @VisibleForTesting
    public a6(Context context, @Nullable zzcl zzclVar, @Nullable Long l12) {
        this.f43905h = true;
        com.google.android.gms.common.internal.g.i(context);
        Context applicationContext = context.getApplicationContext();
        com.google.android.gms.common.internal.g.i(applicationContext);
        this.f43898a = applicationContext;
        this.f43906i = l12;
        if (zzclVar != null) {
            this.f43904g = zzclVar;
            this.f43899b = zzclVar.zzf;
            this.f43900c = zzclVar.zze;
            this.f43901d = zzclVar.zzd;
            this.f43905h = zzclVar.zzc;
            this.f43903f = zzclVar.zzb;
            this.f43907j = zzclVar.zzh;
            Bundle bundle = zzclVar.zzg;
            if (bundle != null) {
                this.f43902e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
