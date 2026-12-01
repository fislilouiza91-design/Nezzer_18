package com.google.firebase.components;

import aq0.a0;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j {
    public final Qualified<?> a;
    public final int b;
    public final int c;

    public j(int i, int i2, Class cls) {
        this((Qualified<?>) Qualified.a(cls), i, i2);
    }

    public static j a(Class<?> cls) {
        return new j(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.a.equals(jVar.a) && this.b == jVar.b && this.c == jVar.c;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.b) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.c;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        int i = this.b;
        if (i == 1) {
            str = "required";
        } else {
            str = i == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        int i2 = this.c;
        if (i2 == 0) {
            str2 = DevicePublicKeyStringDef.DIRECT;
        } else if (i2 == 1) {
            str2 = "provider";
        } else {
            if (i2 != 2) {
                throw new AssertionError(androidx.appcompat.view.menu.c.a(i2, "Unsupported injection: "));
            }
            str2 = "deferred";
        }
        return a0.b(sb, str2, "}");
    }

    public j(Qualified<?> qualified, int i, int i2) {
        this.a = qualified;
        this.b = i;
        this.c = i2;
    }
}
