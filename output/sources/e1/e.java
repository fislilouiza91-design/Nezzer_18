package e1;

import android.content.Context;
import android.content.Intent;
import androidx.p003activity.result.ActivityResult;
import androidx.p003activity.result.IntentSenderRequest;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends a<IntentSenderRequest, ActivityResult> {
    @Override // e1.a
    public final Intent a(Context context, IntentSenderRequest intentSenderRequest) {
        IntentSenderRequest input = intentSenderRequest;
        i.f(input, "input");
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", input);
        i.e(intentPutExtra, "Intent(ACTION_INTENT_SEN…NT_SENDER_REQUEST, input)");
        return intentPutExtra;
    }

    @Override // e1.a
    public final ActivityResult c(int i12, Intent intent) {
        return new ActivityResult(i12, intent);
    }
}
