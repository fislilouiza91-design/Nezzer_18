package com.twitter.sdk.android.core;

import android.text.TextUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.twitter.sdk.android.core.models.SafeListAdapter;
import com.twitter.sdk.android.core.models.SafeMapAdapter;
import okhttp3.s;
import retrofit2.z;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TwitterApiException extends TwitterException {
    public static final int DEFAULT_ERROR_CODE = 0;
    private final com.twitter.sdk.android.core.models.a apiError;
    private final int code;
    private final z response;
    private final o twitterRateLimit;

    public TwitterApiException(z zVar) {
        this(zVar, readApiError(zVar), readApiRateLimit(zVar), zVar.a.e);
    }

    public static String createExceptionMessage(int i) {
        return androidx.appcompat.view.menu.c.a(i, "HTTP request failed, Status: ");
    }

    public static com.twitter.sdk.android.core.models.a parseApiError(String str) {
        try {
            com.twitter.sdk.android.core.models.b bVar = (com.twitter.sdk.android.core.models.b) new GsonBuilder().registerTypeAdapterFactory(new SafeListAdapter()).registerTypeAdapterFactory(new SafeMapAdapter()).create().fromJson(str, com.twitter.sdk.android.core.models.b.class);
            if (bVar.a.isEmpty()) {
                return null;
            }
            return bVar.a.get(0);
        } catch (JsonSyntaxException unused) {
            i.b().getClass();
            return null;
        }
    }

    public static com.twitter.sdk.android.core.models.a readApiError(z zVar) {
        try {
            String strJ0 = zVar.c.c.clone().j0();
            if (TextUtils.isEmpty(strJ0)) {
                return null;
            }
            return parseApiError(strJ0);
        } catch (Exception unused) {
            i.b().getClass();
            return null;
        }
    }

    public static o readApiRateLimit(z zVar) {
        s sVar = zVar.a.g;
        o oVar = new o();
        if (sVar == null) {
            throw new IllegalArgumentException("headers must not be null");
        }
        for (int i = 0; i < sVar.size(); i++) {
            if ("x-rate-limit-limit".equals(sVar.c(i))) {
                Integer.valueOf(sVar.j(i)).getClass();
            } else if ("x-rate-limit-remaining".equals(sVar.c(i))) {
                Integer.valueOf(sVar.j(i)).getClass();
            } else if ("x-rate-limit-reset".equals(sVar.c(i))) {
                Long.valueOf(sVar.j(i)).getClass();
            }
        }
        return oVar;
    }

    public int getErrorCode() {
        com.twitter.sdk.android.core.models.a aVar = this.apiError;
        if (aVar == null) {
            return 0;
        }
        aVar.getClass();
        return 0;
    }

    public String getErrorMessage() {
        com.twitter.sdk.android.core.models.a aVar = this.apiError;
        if (aVar == null) {
            return null;
        }
        aVar.getClass();
        return null;
    }

    public z getResponse() {
        return this.response;
    }

    public int getStatusCode() {
        return this.code;
    }

    public o getTwitterRateLimit() {
        return this.twitterRateLimit;
    }

    public TwitterApiException(z zVar, com.twitter.sdk.android.core.models.a aVar, o oVar, int i) {
        super(createExceptionMessage(i));
        this.apiError = aVar;
        this.twitterRateLimit = oVar;
        this.code = i;
        this.response = zVar;
    }
}
