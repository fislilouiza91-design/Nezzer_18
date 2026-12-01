package zi1;

import android.os.Bundle;
import androidx.credentials.e;
import androidx.credentials.z0;
import kotlin.collections.EmptySet;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends z0 {

    @NotNull
    public final String g;
    public final boolean h;

    /* JADX INFO: renamed from: zi1.a$a, reason: collision with other inner class name */
    public static final class C0151a {
        @JvmStatic
        @NotNull
        public static final Bundle a() {
            Bundle bundleA = e.a("com.google.android.libraries.identity.googleid.BUNDLE_KEY_SERVER_CLIENT_ID", "168421313113-5g3e0olrlkl2bijgp6mkioso63dho4ti.apps.googleusercontent.com", "com.google.android.libraries.identity.googleid.BUNDLE_KEY_NONCE", (String) null);
            bundleA.putBoolean("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FILTER_BY_AUTHORIZED_ACCOUNTS", false);
            bundleA.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_LINKED_SERVICE_ID", null);
            bundleA.putStringArrayList("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN_DEPOSITION_SCOPES", null);
            bundleA.putBoolean("com.google.android.libraries.identity.googleid.BUNDLE_KEY_REQUEST_VERIFIED_PHONE_NUMBER", false);
            bundleA.putBoolean("com.google.android.libraries.identity.googleid.BUNDLE_KEY_AUTO_SELECT_ENABLED", true);
            return bundleA;
        }
    }

    public a() {
        super("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", C0151a.a(), C0151a.a(), true, true, EmptySet.INSTANCE);
        this.g = "168421313113-5g3e0olrlkl2bijgp6mkioso63dho4ti.apps.googleusercontent.com";
        this.h = true;
    }
}
