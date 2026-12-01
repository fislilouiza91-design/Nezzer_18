package androidx.credentials.provider.utils;

import android.app.PendingIntent;
import android.app.slice.Slice;
import android.app.slice.SliceItem;
import android.service.credentials.Action;
import androidx.credentials.f0;
import androidx.credentials.provider.t;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/service/credentials/Action;", "kotlin.jvm.PlatformType", "entry", "Landroidx/credentials/provider/t;", "invoke", "(Landroid/service/credentials/Action;)Landroidx/credentials/provider/t;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BeginGetCredentialUtil$Companion$convertToJetpackResponse$7 extends Lambda implements kv1.l<Action, t> {
    public static final BeginGetCredentialUtil$Companion$convertToJetpackResponse$7 INSTANCE = new BeginGetCredentialUtil$Companion$convertToJetpackResponse$7();

    public BeginGetCredentialUtil$Companion$convertToJetpackResponse$7() {
        super(1);
    }

    @Nullable
    public final t invoke(Action action) {
        Slice slice = action.getSlice();
        kotlin.jvm.internal.i.e(slice, "entry.slice");
        List listC = a10.d.c(slice);
        kotlin.jvm.internal.i.e(listC, "slice.items");
        Iterator it = listC.iterator();
        CharSequence text = null;
        PendingIntent action2 = null;
        while (it.hasNext()) {
            SliceItem sliceItemA = androidx.credentials.provider.f.a(it.next());
            if (sliceItemA.hasHint("androidx.credentials.provider.authenticationAction.SLICE_HINT_PENDING_INTENT")) {
                action2 = sliceItemA.getAction();
            } else if (sliceItemA.hasHint("androidx.credentials.provider.authenticationAction.SLICE_HINT_TITLE")) {
                text = sliceItemA.getText();
            }
        }
        try {
            kotlin.jvm.internal.i.c(text);
            kotlin.jvm.internal.i.c(action2);
            return new t(text, action2);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(f0.b(obj));
    }
}
