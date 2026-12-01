package androidx.credentials.provider.utils;

import android.app.slice.Slice;
import android.os.Build;
import android.service.credentials.CreateEntry;
import androidx.credentials.provider.f0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/service/credentials/CreateEntry;", "kotlin.jvm.PlatformType", "entry", "Landroidx/credentials/provider/f0;", "invoke", "(Landroid/service/credentials/CreateEntry;)Landroidx/credentials/provider/f0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BeginCreateCredentialUtil$Companion$convertToJetpackResponse$1 extends Lambda implements kv1.l<CreateEntry, f0> {
    public static final BeginCreateCredentialUtil$Companion$convertToJetpackResponse$1 INSTANCE = new BeginCreateCredentialUtil$Companion$convertToJetpackResponse$1();

    public BeginCreateCredentialUtil$Companion$convertToJetpackResponse$1() {
        super(1);
    }

    @Nullable
    public final f0 invoke(CreateEntry createEntry) {
        Slice slice = createEntry.getSlice();
        kotlin.jvm.internal.i.e(slice, "entry.slice");
        if (Build.VERSION.SDK_INT >= 28) {
            return f0.a.b(slice);
        }
        return null;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(l.a(obj));
    }
}
