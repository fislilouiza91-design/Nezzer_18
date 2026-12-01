package com.huawei.hms.common.internal;

import b.b;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class Objects {

    public static final class ToStringHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<String> f46996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f46997b;

        public final ToStringHelper add(String str, Object obj) {
            String str2 = (String) Preconditions.checkNotNull(str);
            String strValueOf = String.valueOf(obj);
            this.f46996a.add(b.a(str2, "=", strValueOf, new StringBuilder(strValueOf.length() + str2.length() + 1)));
            return this;
        }

        public final String toString() {
            String simpleName = this.f46997b.getClass().getSimpleName();
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(simpleName);
            sb2.append('{');
            int size = this.f46996a.size();
            for (int i12 = 0; i12 < size; i12++) {
                sb2.append(this.f46996a.get(i12));
                if (i12 < size - 1) {
                    sb2.append(AVFSCacheConstants.COMMA_SEP);
                }
            }
            sb2.append('}');
            return sb2.toString();
        }

        public ToStringHelper(Object obj) {
            this.f46997b = Preconditions.checkNotNull(obj);
            this.f46996a = new ArrayList();
        }
    }

    public Objects() {
        throw new AssertionError("Uninstantiable");
    }

    public static boolean equal(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        return obj != null && obj.equals(obj2);
    }

    public static int hashCode(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static ToStringHelper toStringHelper(Object obj) {
        return new ToStringHelper(obj);
    }
}
