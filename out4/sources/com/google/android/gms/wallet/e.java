package com.google.android.gms.wallet;

import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    public static final com.google.android.gms.common.api.a<a> a = new com.google.android.gms.common.api.a<>("Wallet.API", new k(), new com.google.android.gms.common.api.a.g());

    public static final class a implements com.google.android.gms.common.api.a.d.InterfaceC0024a {
        public final int a;
        public final int b;

        @VisibleForTesting
        public final boolean c;

        /* JADX INFO: renamed from: com.google.android.gms.wallet.e$a$a, reason: collision with other inner class name */
        public static final class C0027a {
            public int a = 3;

            public final void a(int i) {
                if (i == 0 || i == 0 || i == 2 || i == 1 || i == 23 || i == 3) {
                    this.a = i;
                } else {
                    Locale locale = Locale.US;
                    throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i, "Invalid environment value "));
                }
            }
        }

        public a() {
            this(new C0027a());
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return com.google.android.gms.common.internal.f.a(Integer.valueOf(this.a), Integer.valueOf(aVar.a)) && com.google.android.gms.common.internal.f.a(Integer.valueOf(this.b), Integer.valueOf(aVar.b)) && com.google.android.gms.common.internal.f.a(null, null) && com.google.android.gms.common.internal.f.a(Boolean.valueOf(this.c), Boolean.valueOf(aVar.c));
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), null, Boolean.valueOf(this.c)});
        }

        public a(C0027a c0027a) {
            this.a = c0027a.a;
            this.b = 1;
            this.c = true;
        }
    }
}
