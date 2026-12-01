package com.huawei.hms.ads.installreferrer.api;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public abstract class InstallReferrerClient {
    protected boolean isTest = false;

    @Keep
    public static final class Builder {
        private boolean isTest;
        private final Context mContext;

        private Builder(Context context) {
            this.isTest = false;
            this.mContext = context;
        }

        @Keep
        public InstallReferrerClient build() {
            Context context = this.mContext;
            if (context == null) {
                throw new IllegalArgumentException("context is null");
            }
            a aVar = new a(context);
            aVar.isTest = this.isTest;
            return aVar;
        }

        @Keep
        public Builder setTest(boolean z12) {
            this.isTest = z12;
            return this;
        }
    }

    @Keep
    @Retention(RetentionPolicy.SOURCE)
    public @interface InstallReferrerResponse {
        public static final int DEVELOPER_ERROR = 3;
        public static final int FEATURE_NOT_SUPPORTED = 2;
        public static final int OK = 0;
        public static final int SERVICE_DISCONNECTED = -1;
        public static final int SERVICE_UNAVAILABLE = 1;
    }

    @Keep
    public static Builder newBuilder(@NonNull Context context) {
        return new Builder(context);
    }

    @Keep
    public abstract void endConnection();

    @Keep
    public abstract ReferrerDetails getInstallReferrer() throws RemoteException, IOException;

    @Keep
    public abstract boolean isReady();

    @Keep
    public abstract int setInstallReferrer(String str, String str2, long j12, long j13) throws RemoteException, IOException;

    @Keep
    public abstract void startConnection(@NonNull InstallReferrerStateListener installReferrerStateListener);
}
