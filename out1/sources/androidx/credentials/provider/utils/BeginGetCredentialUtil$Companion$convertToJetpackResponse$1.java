package androidx.credentials.provider.utils;

import android.app.slice.Slice;
import android.app.slice.SliceSpec;
import android.os.Build;
import android.service.credentials.CredentialEntry;
import androidx.credentials.c0;
import androidx.credentials.provider.a1;
import androidx.credentials.provider.i0;
import androidx.credentials.provider.r0;
import androidx.credentials.provider.s0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/service/credentials/CredentialEntry;", "kotlin.jvm.PlatformType", "entry", "Landroidx/credentials/provider/i0;", "invoke", "(Landroid/service/credentials/CredentialEntry;)Landroidx/credentials/provider/i0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BeginGetCredentialUtil$Companion$convertToJetpackResponse$1 extends Lambda implements kv1.l<CredentialEntry, i0> {
    public static final BeginGetCredentialUtil$Companion$convertToJetpackResponse$1 INSTANCE = new BeginGetCredentialUtil$Companion$convertToJetpackResponse$1();

    public BeginGetCredentialUtil$Companion$convertToJetpackResponse$1() {
        super(1);
    }

    @Nullable
    public final i0 invoke(CredentialEntry credentialEntry) {
        Slice slice = credentialEntry.getSlice();
        kotlin.jvm.internal.i.e(slice, "entry.slice");
        try {
            SliceSpec spec = slice.getSpec();
            String type = spec != null ? spec.getType() : null;
            if (kotlin.jvm.internal.i.a(type, "android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                s0 s0VarA = Build.VERSION.SDK_INT >= 28 ? s0.a.a(slice) : null;
                kotlin.jvm.internal.i.c(s0VarA);
                return s0VarA;
            }
            if (kotlin.jvm.internal.i.a(type, "androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                a1 a1VarA = Build.VERSION.SDK_INT >= 28 ? a1.a.a(slice) : null;
                kotlin.jvm.internal.i.c(a1VarA);
                return a1VarA;
            }
            r0 r0VarA = Build.VERSION.SDK_INT >= 28 ? r0.a.a(slice) : null;
            kotlin.jvm.internal.i.c(r0VarA);
            return r0VarA;
        } catch (Exception unused) {
            if (Build.VERSION.SDK_INT >= 28) {
                return r0.a.a(slice);
            }
            return null;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(c0.b(obj));
    }
}
