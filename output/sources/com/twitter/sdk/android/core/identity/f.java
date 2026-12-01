package com.twitter.sdk.android.core.identity;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f extends a {
    @Override // com.twitter.sdk.android.core.identity.a
    public final boolean a(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) OAuthActivity.class);
        intent.putExtra("auth_config", this.f49072b);
        activity.startActivityForResult(intent, this.f49071a);
        return true;
    }
}
