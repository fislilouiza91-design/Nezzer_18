package com.facebook;

import android.content.Intent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface i {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f42501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f42502b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Intent f42503c;

        public a(int i12, int i13, @Nullable Intent intent) {
            this.f42501a = i12;
            this.f42502b = i13;
            this.f42503c = intent;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f42501a == aVar.f42501a && this.f42502b == aVar.f42502b && kotlin.jvm.internal.i.a(this.f42503c, aVar.f42503c);
        }

        public final int hashCode() {
            int i12 = ((this.f42501a * 31) + this.f42502b) * 31;
            Intent intent = this.f42503c;
            return i12 + (intent == null ? 0 : intent.hashCode());
        }

        @NotNull
        public final String toString() {
            return "ActivityResultParameters(requestCode=" + this.f42501a + ", resultCode=" + this.f42502b + ", data=" + this.f42503c + ')';
        }
    }

    boolean onActivityResult(int i12, int i13, @Nullable Intent intent);
}
