package androidx.credentials.provider.utils;

import android.service.credentials.BeginGetCredentialOption;
import androidx.credentials.provider.z;
import androidx.credentials.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\n \u0001*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/credentials/provider/z;", "kotlin.jvm.PlatformType", "option", "Landroid/service/credentials/BeginGetCredentialOption;", "invoke", "(Landroidx/credentials/provider/z;)Landroid/service/credentials/BeginGetCredentialOption;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BeginGetCredentialUtil$Companion$convertToFrameworkRequest$1 extends Lambda implements kv1.l<z, BeginGetCredentialOption> {
    public static final BeginGetCredentialUtil$Companion$convertToFrameworkRequest$1 INSTANCE = new BeginGetCredentialUtil$Companion$convertToFrameworkRequest$1();

    public BeginGetCredentialUtil$Companion$convertToFrameworkRequest$1() {
        super(1);
    }

    public final BeginGetCredentialOption invoke(z zVar) {
        kotlin.jvm.internal.i.e(zVar, "option");
        androidx.credentials.z.b();
        return y.a(zVar.f2209c, zVar.f2207a, zVar.f2208b);
    }
}
