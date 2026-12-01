package com.google.android.play.core.splitinstall;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f46197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f46198b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f46199a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f46200b = new ArrayList();
    }

    public /* synthetic */ c(a aVar) {
        this.f46197a = new ArrayList(aVar.f46199a);
        this.f46198b = new ArrayList(aVar.f46200b);
    }

    public final String toString() {
        return String.format("SplitInstallRequest{modulesNames=%s,languages=%s}", this.f46197a, this.f46198b);
    }
}
