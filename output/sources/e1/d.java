package e1;

import android.content.Context;
import android.content.Intent;
import androidx.p003activity.result.ActivityResult;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends a<Intent, ActivityResult> {
    @Override // e1.a
    public final Intent a(Context context, Intent intent) {
        Intent input = intent;
        i.f(input, "input");
        return input;
    }

    @Override // e1.a
    public final ActivityResult c(int i12, Intent intent) {
        return new ActivityResult(i12, intent);
    }
}
