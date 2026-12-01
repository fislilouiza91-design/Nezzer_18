package androidx.fragment.app;

import com.aliexpress.framework.module.common.util.CountryFlagResource;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class p {
    public static androidx.p002lifecycle.v0 a(FragmentActivity fragmentActivity, Class cls) {
        return new androidx.p002lifecycle.z0(fragmentActivity).a(cls);
    }

    public static String b(Fragment fragment, String str, String str2) {
        return str + fragment + str2;
    }

    public static void c(int i10, CountryFlagResource.countryFlagResourceMap.2.1 r1, String str, int i11, String str2) {
        r1.put(str, Integer.valueOf(i10));
        r1.put(str2, Integer.valueOf(i11));
    }
}
