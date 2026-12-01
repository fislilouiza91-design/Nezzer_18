package com.lazada.msg.ui.util;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.framework.common.ContainerUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final Uri a(@NotNull Uri uri, @Nullable String str) {
        String strSubstring;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-341274704")) {
            return (Uri) iSurgeon.surgeon$dispatch("-341274704", new Object[]{uri, "url", str});
        }
        kotlin.jvm.internal.i.f(uri, "<this>");
        if (uri.isOpaque()) {
            throw new UnsupportedOperationException("This isn't a hierarchical URI.");
        }
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null) {
            return uri;
        }
        StringBuilder sbA = null;
        boolean z = false;
        do {
            int iB = kotlin.text.w.B(encodedQuery, '&', i, 4);
            if (iB == -1) {
                iB = encodedQuery.length();
            }
            int iB2 = kotlin.text.w.B(encodedQuery, '=', i, 4);
            if (iB2 > iB || iB2 == -1) {
                iB2 = iB;
            }
            String strSubstring2 = encodedQuery.substring(i, iB2);
            kotlin.jvm.internal.i.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            int i2 = iB2 + 1;
            if (i2 >= iB) {
                strSubstring = "";
            } else {
                strSubstring = encodedQuery.substring(i2, iB);
                kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            if ("url".equals(Uri.decode(strSubstring2))) {
                strSubstring = Uri.encode(str, null);
                z = true;
            }
            if (strSubstring != null) {
                if (sbA == null) {
                    sbA = androidx.appcompat.view.a.a(strSubstring2, "=", strSubstring);
                } else {
                    com.lazada.msg.ui.component.translationpanel.i.b(sbA, ContainerUtils.FIELD_DELIMITER, strSubstring2, "=", strSubstring);
                }
            }
            i = iB + 1;
        } while (i < encodedQuery.length());
        if (z) {
            Uri uriBuild = (sbA == null || sbA.length() == 0) ? uri.buildUpon().clearQuery().build() : uri.buildUpon().encodedQuery(sbA.toString()).build();
            kotlin.jvm.internal.i.e(uriBuild, "{\n        if (newQuery.i…).build()\n        }\n    }");
            return uriBuild;
        }
        Uri uriBuild2 = uri.buildUpon().appendQueryParameter("url", str).build();
        kotlin.jvm.internal.i.e(uriBuild2, "{\n        buildUpon().ap…ame, value).build()\n    }");
        return uriBuild2;
    }
}
