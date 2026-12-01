package com.google.firebase.components;

import aq0.a0;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qualified<?> f46386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46388c;

    public j(int i12, int i13, Class cls) {
        this((Qualified<?>) Qualified.a(cls), i12, i13);
    }

    public static j a(Class<?> cls) {
        return new j(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f46386a.equals(jVar.f46386a) && this.f46387b == jVar.f46387b && this.f46388c == jVar.f46388c;
    }

    public final int hashCode() {
        return ((((this.f46386a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f46387b) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f46388c;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f46386a);
        sb2.append(", type=");
        int i12 = this.f46387b;
        if (i12 == 1) {
            str = "required";
        } else {
            str = i12 == 0 ? "optional" : "set";
        }
        sb2.append(str);
        sb2.append(", injection=");
        int i13 = this.f46388c;
        if (i13 == 0) {
            str2 = DevicePublicKeyStringDef.DIRECT;
        } else if (i13 == 1) {
            str2 = "provider";
        } else {
            if (i13 != 2) {
                throw new AssertionError(androidx.appcompat.view.menu.c.a(i13, "Unsupported injection: "));
            }
            str2 = "deferred";
        }
        return a0.b(sb2, str2, "}");
    }

    public j(Qualified<?> qualified, int i12, int i13) {
        this.f46386a = qualified;
        this.f46387b = i12;
        this.f46388c = i13;
    }
}
