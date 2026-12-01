package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class f {

    @KeepForSdk
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f43447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f43448b;

        public /* synthetic */ a(Object obj) {
            g.i(obj);
            this.f43448b = obj;
            this.f43447a = new ArrayList();
        }

        @NonNull
        @CanIgnoreReturnValue
        @KeepForSdk
        public final void a(@NonNull String str, @Nullable Object obj) {
            this.f43447a.add(com.aliexpress.framework.base.a.a(str, "=", String.valueOf(obj)));
        }

        @NonNull
        @KeepForSdk
        public final String toString() {
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(this.f43448b.getClass().getSimpleName());
            sb2.append('{');
            ArrayList arrayList = this.f43447a;
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                sb2.append((String) arrayList.get(i12));
                if (i12 < size - 1) {
                    sb2.append(AVFSCacheConstants.COMMA_SEP);
                }
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    @KeepForSdk
    public static boolean a(@Nullable Object obj, @Nullable Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
