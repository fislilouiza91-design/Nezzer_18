package gy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.types.SearchBarStyleVariant;
import com.aliexpress.android.aesearch.service.searchbar.SearchBarOptions;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SearchBarOptions.StyleVariant.values().length];
            iArr[SearchBarOptions.StyleVariant.TRANSPARENT_BORDER.ordinal()] = 1;
            iArr[SearchBarOptions.StyleVariant.DEFAULT.ordinal()] = 2;
            a = iArr;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r4.equals("displayquery") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        if (r4.equals("display_query") != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
    
        return com.aliexpress.android.aesearch.common.searchbar.types.SearchBarTextMode.DISPLAY_QUERY;
     */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.aliexpress.android.aesearch.common.searchbar.types.SearchBarTextMode a(@org.jetbrains.annotations.NotNull java.lang.String r4) {
        /*
            com.alibaba.surgeon.bridge.ISurgeon r0 = gy.c.$surgeonFlag
            java.lang.String r1 = "487430883"
            boolean r2 = com.alibaba.surgeon.instrument.InstrumentAPI.support(r0, r1)
            if (r2 == 0) goto L17
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r4
            java.lang.Object r4 = r0.surgeon$dispatch(r1, r2)
            com.aliexpress.android.aesearch.common.searchbar.types.SearchBarTextMode r4 = (com.aliexpress.android.aesearch.common.searchbar.types.SearchBarTextMode) r4
            return r4
        L17:
            java.lang.String r0 = "raw"
            kotlin.jvm.internal.i.f(r4, r0)
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r4 = r4.toLowerCase(r0)
            java.lang.String r0 = "this as java.lang.String).toLowerCase(Locale.ROOT)"
            kotlin.jvm.internal.i.e(r4, r0)
            int r0 = r4.hashCode()
            r1 = -1468564725(0xffffffffa8777b0b, float:-1.3737935E-14)
            if (r0 == r1) goto L54
            r1 = 1631922502(0x61452946, float:2.2731142E20)
            if (r0 == r1) goto L4a
            r1 = 2053804970(0x7a6a93aa, float:3.0449811E35)
            if (r0 == r1) goto L3d
            goto L60
        L3d:
            java.lang.String r0 = "shading"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L47
            goto L60
        L47:
            com.aliexpress.android.aesearch.common.searchbar.types.SearchBarTextMode r4 = com.aliexpress.android.aesearch.common.searchbar.types.SearchBarTextMode.SHADING
            return r4
        L4a:
            java.lang.String r0 = "displayquery"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L5d
            goto L60
        L54:
            java.lang.String r0 = "display_query"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L60
        L5d:
            com.aliexpress.android.aesearch.common.searchbar.types.SearchBarTextMode r4 = com.aliexpress.android.aesearch.common.searchbar.types.SearchBarTextMode.DISPLAY_QUERY
            return r4
        L60:
            com.aliexpress.android.aesearch.common.searchbar.types.SearchBarTextMode r4 = com.aliexpress.android.aesearch.common.searchbar.types.SearchBarTextMode.SHADING
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: gy.c.a(java.lang.String):com.aliexpress.android.aesearch.common.searchbar.types.SearchBarTextMode");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final SearchBarStyleVariant b(@NotNull SearchBarOptions.StyleVariant styleVariant) throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "959797603")) {
            return (SearchBarStyleVariant) iSurgeon.surgeon$dispatch("959797603", new Object[]{styleVariant});
        }
        kotlin.jvm.internal.i.f(styleVariant, "<this>");
        int i = a.a[styleVariant.ordinal()];
        if (i == 1) {
            return SearchBarStyleVariant.TRANSPARENT_BORDER;
        }
        if (i == 2) {
            return SearchBarStyleVariant.DEFAULT;
        }
        throw new NoWhenBranchMatchedException();
    }
}
