package rf;

import android.os.SystemClock;
import android.taobao.windvane.extra.uc.u;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.sdk.android.media.upload.f;
import com.alibaba.sdk.android.media.upload.g;
import com.alibaba.sdk.android.media.upload.h;
import com.alibaba.sdk.android.media.upload.j;
import iu1.b;
import java.io.File;
import java.util.HashMap;
import java.util.UUID;
import ml.d;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f15665c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public il.a f15666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f15667b;

    public static a a(il.a aVar, String str) {
        if (f15665c == null) {
            a aVar2 = new a();
            aVar2.f15667b = str;
            aVar2.f15666a = aVar;
            f15665c = aVar2;
        }
        return f15665c;
    }

    @RequiresPermission("android.permission.INTERNET")
    public final void b(@NonNull String str, d dVar, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        HashMap map = new HashMap();
        map.put("publishInfo", jSONObject);
        String str3 = "file_" + UUID.randomUUID().toString().replaceAll("-", CodeInputView.EMPTY_TEXT);
        if (u.c(str)) {
            f.a aVar = new f.a();
            aVar.a = String.valueOf(SystemClock.elapsedRealtime());
            g.a aVar2 = aVar.c;
            aVar2.c = str2;
            if (!b.d(str2)) {
                str2.startsWith("/");
            }
            aVar.b = map;
            aVar2.b = str3;
            f fVar = new f(aVar);
            File file = new File(str);
            com.alibaba.sdk.android.media.upload.d dVar2 = this.f15666a.a.a;
            if (dVar2 == null) {
                dVar.b((h) null, new ml.b("upload must be init with UploadEngine before using"));
            } else {
                new j(dVar2, file, fVar, dVar, this.f15667b).k();
            }
        }
    }
}
