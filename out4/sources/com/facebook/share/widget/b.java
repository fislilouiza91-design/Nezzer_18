package com.facebook.share.widget;

import android.os.Bundle;
import com.facebook.internal.g;
import com.facebook.share.model.ShareContent;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements g.a {
    public final /* synthetic */ com.facebook.internal.a a;
    public final /* synthetic */ ShareContent<?, ?> b;

    public b(com.facebook.internal.a aVar, ShareContent shareContent) {
        this.a = aVar;
        this.b = shareContent;
    }

    @Override // com.facebook.internal.g.a
    @Nullable
    public final Bundle a() {
        return ih1.b.a(this.a.a(), this.b);
    }

    @Override // com.facebook.internal.g.a
    @Nullable
    public final Bundle getParameters() {
        return ih1.c.a(this.a.a(), this.b);
    }
}
