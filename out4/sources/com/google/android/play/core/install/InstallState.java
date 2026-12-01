package com.google.android.play.core.install;

import com.google.android.play.core.install.model.InstallErrorCode;
import com.google.android.play.core.install.model.InstallStatus;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class InstallState {
    public abstract long a();

    @InstallErrorCode
    public abstract int b();

    @InstallStatus
    public abstract int c();

    public abstract String d();

    public abstract long e();
}
