package androidx.credentials;

import android.os.Bundle;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b1 extends m {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f2603g;

    @JvmOverloads
    public b1() {
        throw null;
    }

    @JvmOverloads
    public b1(@NotNull String requestJson) {
        kotlin.jvm.internal.i.f(requestJson, "requestJson");
        EmptySet allowedProviders = EmptySet.INSTANCE;
        kotlin.jvm.internal.i.f(allowedProviders, "allowedProviders");
        Bundle bundle = new Bundle();
        bundle.putString("androidx.credentials.BUNDLE_KEY_SUBTYPE", "androidx.credentials.BUNDLE_VALUE_SUBTYPE_GET_PUBLIC_KEY_CREDENTIAL_OPTION");
        bundle.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", requestJson);
        bundle.putByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH", null);
        Bundle bundle2 = new Bundle();
        bundle2.putString("androidx.credentials.BUNDLE_KEY_SUBTYPE", "androidx.credentials.BUNDLE_VALUE_SUBTYPE_GET_PUBLIC_KEY_CREDENTIAL_OPTION");
        bundle2.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", requestJson);
        bundle2.putByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH", null);
        this(requestJson, allowedProviders, bundle, bundle2);
    }

    public b1(String jsonString, Set set, Bundle bundle, Bundle bundle2) {
        super("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, bundle2, false, true, set);
        this.f2603g = jsonString;
        kotlin.jvm.internal.i.f(jsonString, "jsonString");
        if (jsonString.length() != 0) {
            try {
                new JSONObject(jsonString);
                return;
            } catch (Exception unused) {
            }
        }
        throw new IllegalArgumentException("requestJson must not be empty, and must be a valid JSON");
    }
}
