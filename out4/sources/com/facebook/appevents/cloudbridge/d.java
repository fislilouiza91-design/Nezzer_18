package com.facebook.appevents.cloudbridge;

import aa0.z0;
import androidx.credentials.d1;
import com.facebook.LoggingBehavior;
import com.facebook.internal.d0;
import com.huawei.agconnect.exception.AGCServerException;
import com.taobao.downloader.util.DownloadErrorCode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.o0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {

    @NotNull
    public static final HashSet<Integer> a = o0.a(new Integer[]{200, Integer.valueOf(DownloadErrorCode.OPEN_CONNECTION)});

    @NotNull
    public static final HashSet<Integer> b = o0.a(new Integer[]{Integer.valueOf(AGCServerException.SERVER_NOT_AVAILABLE), 504, 429});
    public static a c;
    public static List<Map<String, Object>> d;
    public static int e;

    public static final class a {

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        @NotNull
        public final String c;

        public a(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            i.f(str2, "cloudBridgeURL");
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c);
        }

        public final int hashCode() {
            return this.c.hashCode() + d1.a(this.a.hashCode() * 31, 31, this.b);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("CloudBridgeCredentials(datasetID=");
            sb.append(this.a);
            sb.append(", cloudBridgeURL=");
            sb.append(this.b);
            sb.append(", accessKey=");
            return z0.b(sb, this.c, ')');
        }
    }

    @JvmStatic
    public static final void a(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        i.f(str2, "url");
        d0.a aVar = d0.d;
        d0.a.b(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", " \n\nCloudbridge Configured: \n================\ndatasetID: %s\nurl: %s\naccessKey: %s\n\n", str, str2, str3);
        c = new a(str, str2, str3);
        d = new ArrayList();
    }

    @NotNull
    public static List b() {
        List<Map<String, Object>> list = d;
        if (list != null) {
            return list;
        }
        i.o("transformedEvents");
        throw null;
    }
}
