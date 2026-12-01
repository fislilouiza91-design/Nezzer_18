package com.google.android.gms.internal.fido;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g {
    public final String a;
    public final f b;
    public f c;

    public /* synthetic */ g(String str) {
        f fVar = new f();
        this.b = fVar;
        this.c = fVar;
        this.a = str;
    }

    public final void a(@CheckForNull Object obj, String str) {
        f fVar = new f();
        this.c.c = fVar;
        this.c = fVar;
        fVar.b = obj;
        fVar.a = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.a);
        sb.append('{');
        f fVar = this.b.c;
        String str = "";
        while (fVar != null) {
            Object obj = fVar.b;
            sb.append(str);
            String str2 = fVar.a;
            if (str2 != null) {
                sb.append(str2);
                sb.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            fVar = fVar.c;
            str = AVFSCacheConstants.COMMA_SEP;
        }
        sb.append('}');
        return sb.toString();
    }
}
