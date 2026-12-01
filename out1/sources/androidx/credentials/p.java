package androidx.credentials;

import android.credentials.ClearCredentialStateRequest;
import android.os.Bundle;
import android.service.credentials.BeginGetCredentialResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class p {
    public static /* synthetic */ ClearCredentialStateRequest a(Bundle bundle) {
        return new ClearCredentialStateRequest(bundle);
    }

    public static /* synthetic */ BeginGetCredentialResponse.Builder b() {
        return new BeginGetCredentialResponse.Builder();
    }
}
