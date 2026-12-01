package androidx.p001activity;

import android.content.Intent;
import android.content.IntentSender;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IntentSender.SendIntentException f654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity.b f655c;

    public f(ComponentActivity.b bVar, int i10, IntentSender.SendIntentException sendIntentException) {
        this.f655c = bVar;
        this.f653a = i10;
        this.f654b = sendIntentException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f655c.a(this.f653a, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.f654b));
    }
}
