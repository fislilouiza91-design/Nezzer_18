package com.google.android.gms.internal.fido;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f43792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f43793c;

    public /* synthetic */ g(String str) {
        f fVar = new f();
        this.f43792b = fVar;
        this.f43793c = fVar;
        this.f43791a = str;
    }

    public final void a(@CheckForNull Object obj, String str) {
        f fVar = new f();
        this.f43793c.f43789c = fVar;
        this.f43793c = fVar;
        fVar.f43788b = obj;
        fVar.f43787a = str;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f43791a);
        sb2.append('{');
        f fVar = this.f43792b.f43789c;
        String str = "";
        while (fVar != null) {
            Object obj = fVar.f43788b;
            sb2.append(str);
            String str2 = fVar.f43787a;
            if (str2 != null) {
                sb2.append(str2);
                sb2.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb2.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            fVar = fVar.f43789c;
            str = AVFSCacheConstants.COMMA_SEP;
        }
        sb2.append('}');
        return sb2.toString();
    }
}
