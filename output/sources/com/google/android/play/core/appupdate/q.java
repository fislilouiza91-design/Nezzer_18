package com.google.android.play.core.appupdate;

import com.google.android.play.core.install.model.AppUpdateType;
import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46188a;

    @Override // com.google.android.play.core.appupdate.c
    public final boolean a() {
        return false;
    }

    @Override // com.google.android.play.core.appupdate.c
    @AppUpdateType
    public final int b() {
        return this.f46188a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f46188a == cVar.b() && !cVar.a();
    }

    public final int hashCode() {
        return ((this.f46188a ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ 1237;
    }

    public final String toString() {
        return com.alibaba.fastjson.serializer.b.c(this.f46188a, ", allowAssetPackDeletion=false}", new StringBuilder("AppUpdateOptions{appUpdateType="));
    }
}
