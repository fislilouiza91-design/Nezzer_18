package com.google.android.gms.internal.auth;

import android.content.Context;
import com.lazada.msg.ui.data.model.CardType;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x extends p0 {
    public final Context a;
    public final s0 b;

    public x(Context context, @Nullable s0 s0Var) {
        this.a = context;
        this.b = s0Var;
    }

    @Override // com.google.android.gms.internal.auth.p0
    public final Context a() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.auth.p0
    @Nullable
    public final s0 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return this.a.equals(p0Var.a()) && this.b.equals(p0Var.b());
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        return (iHashCode * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.b.hashCode();
    }

    public final String toString() {
        return android.taobao.windvane.extra.uc.m.a("FlagsContext{context=", this.a.toString(), ", hermeticFileOverrides=", this.b.toString(), "}");
    }
}
