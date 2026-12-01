package com.aliexpress.android.aesearch.recommend.module.commonwaterfall.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import kotlin.collections.o;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.d;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CommonRecommendCacheKey {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final CommonRecommendCacheKey a = new CommonRecommendCacheKey();

    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n*L\n1#1,328:1\n*E\n"})
    public static final class a<T> implements Comparator {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "936909739") ? ((Integer) iSurgeon.surgeon$dispatch("936909739", new Object[]{this, t, t2})).intValue() : fv1.a.a((String) ((Map.Entry) t).getKey(), (String) ((Map.Entry) t2).getKey());
        }
    }

    public final void a(String str, StringBuilder sb) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-385795949")) {
            iSurgeon.surgeon$dispatch("-385795949", new Object[]{this, sb, str});
            return;
        }
        sb.append(str.length());
        sb.append(':');
        sb.append(str);
    }

    @NotNull
    public final String b(@NotNull String str, @NotNull Map<String, String> map) throws NoSuchAlgorithmException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1897299448")) {
            return (String) iSurgeon.surgeon$dispatch("1897299448", new Object[]{this, str, map});
        }
        i.f(str, "bizType");
        i.f(map, "params");
        StringBuilder sb = new StringBuilder();
        CommonRecommendCacheKey commonRecommendCacheKey = a;
        commonRecommendCacheKey.a(str, sb);
        for (Map.Entry entry : y.e0(map.entrySet(), new a())) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            commonRecommendCacheKey.a(str2, sb);
            commonRecommendCacheKey.a(str3, sb);
        }
        String string = sb.toString();
        i.e(string, "StringBuilder().apply(builderAction).toString()");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = string.getBytes(d.b);
        i.e(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        i.e(bArrDigest, "getInstance(\"SHA-256\")\n …yteArray(Charsets.UTF_8))");
        return o.s(bArrDigest, new l<Byte, CharSequence>() { // from class: com.aliexpress.android.aesearch.recommend.module.commonwaterfall.repo.CommonRecommendCacheKey$create$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final CharSequence invoke(byte b) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "1169446834") ? (CharSequence) iSurgeon2.surgeon$dispatch("1169446834", new Object[]{this, Byte.valueOf(b)}) : String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).byteValue());
            }
        });
    }
}
