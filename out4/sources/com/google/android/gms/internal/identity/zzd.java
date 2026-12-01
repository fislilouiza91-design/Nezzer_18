package com.google.android.gms.internal.identity;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzd extends zzf {
    public final int a;

    @Nullable
    public Activity b;

    public zzd(int i, Activity activity) {
        this.a = i;
        this.b = activity;
    }

    @Override // com.google.android.gms.internal.identity.zzg
    public final void zzc(int i, Bundle bundle) throws IntentSender.SendIntentException {
        PendingIntent pendingIntentCreatePendingResult;
        int i2 = this.a;
        try {
            if (i == 1) {
                Intent intent = new Intent();
                intent.putExtras(bundle);
                Activity activity = this.b;
                if (activity == null || (pendingIntentCreatePendingResult = activity.createPendingResult(i2, intent, 1073741824)) == null) {
                    return;
                }
                pendingIntentCreatePendingResult.send(1);
                return;
            }
            ConnectionResult connectionResult = new ConnectionResult(i, bundle != null ? (PendingIntent) bundle.getParcelable("com.google.android.gms.identity.intents.EXTRA_PENDING_INTENT") : null);
            if (connectionResult.hasResolution()) {
                Activity activity2 = this.b;
                g.i(activity2);
                connectionResult.startResolutionForResult(activity2, i2);
            } else {
                Activity activity3 = this.b;
                g.i(activity3);
                PendingIntent pendingIntentCreatePendingResult2 = activity3.createPendingResult(i2, new Intent(), 1073741824);
                if (pendingIntentCreatePendingResult2 != null) {
                    pendingIntentCreatePendingResult2.send(1);
                }
            }
        } catch (PendingIntent.CanceledException | IntentSender.SendIntentException unused) {
        }
    }
}
