package com.facebook.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import com.taobao.accs.common.Constants;
import java.util.HashSet;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l {

    @NotNull
    public static final HashSet<String> a = kotlin.collections.o0.a(new String[]{"8a3c4b262d721acd49a4bf97d5213199c86fa2b9", "cc2751449a350f668590264ed76692694a80308a", "a4b7452e2ed8f5f191058ca7bbfd26b0d3214bfc", "df6b721c8b4d3b6eb44c861d4415007e5a35fc95", "9b8f518b086098de3d77736f9458a3d2f6f95a37", "2438bce1ddb7bd026d5ff89f598b3b5e5bb824b3", "c56fb7d591ba6704df047fd98f535372fea00211"});

    @JvmStatic
    public static final boolean a(@NotNull Context context, @NotNull String str) {
        kotlin.jvm.internal.i.f(context, "context");
        String str2 = Build.BRAND;
        int i = context.getApplicationInfo().flags;
        kotlin.jvm.internal.i.e(str2, Constants.KEY_BRAND);
        if (!kotlin.text.t.t(str2, "generic", false) || (i & 2) == 0) {
            try {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo(str, 64).signatures;
                if (signatureArr != null && signatureArr.length != 0) {
                    kotlin.jvm.internal.i.e(signatureArr, "packageInfo.signatures");
                    for (Signature signature : signatureArr) {
                        HashSet<String> hashSet = a;
                        p0 p0Var = p0.a;
                        byte[] byteArray = signature.toByteArray();
                        kotlin.jvm.internal.i.e(byteArray, "it.toByteArray()");
                        p0.a.getClass();
                        if (kotlin.collections.y.A(hashSet, p0.u("SHA-1", byteArray))) {
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            return false;
        }
        return true;
    }
}
