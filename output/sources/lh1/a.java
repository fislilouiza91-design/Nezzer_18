package lh1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.reflect.jvm.internal.impl.types.checker.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f60745c = r.b("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set<kh1.b> f60746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f60747e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f60748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f60749b;

    static {
        String strB = r.b("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String strB2 = r.b("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f60746d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new kh1.b("proto"), new kh1.b("json"))));
        f60747e = new a(strB, strB2);
    }

    public a(@NonNull String str, @Nullable String str2) {
        this.f60748a = str;
        this.f60749b = str2;
    }

    @NonNull
    public static a a(@NonNull byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new a(str2, str3);
    }
}
