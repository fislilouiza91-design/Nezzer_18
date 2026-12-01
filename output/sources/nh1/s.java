package nh1;

import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import aq0.a0;
import com.google.android.datatransport.Priority;
import com.google.auto.value.AutoValue;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@AutoValue
public abstract class s {

    @AutoValue.Builder
    public static abstract class a {
    }

    public static j.a a() {
        j.a aVar = new j.a();
        Priority priority = Priority.DEFAULT;
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        aVar.f63036c = priority;
        return aVar;
    }

    public abstract String b();

    @Nullable
    public abstract byte[] c();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public abstract Priority d();

    public final String toString() {
        String strB = b();
        Priority priorityD = d();
        String strEncodeToString = c() == null ? "" : Base64.encodeToString(c(), 2);
        StringBuilder sb2 = new StringBuilder("TransportContext(");
        sb2.append(strB);
        sb2.append(AVFSCacheConstants.COMMA_SEP);
        sb2.append(priorityD);
        sb2.append(AVFSCacheConstants.COMMA_SEP);
        return a0.b(sb2, strEncodeToString, ")");
    }
}
