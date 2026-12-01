package uh;

import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.android.prefetchx.PFException;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile Context f16519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Boolean f16520i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile f f16521j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public wh.a f16524c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public vh.b f16522a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public vh.e f16523b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f16525d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16526e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16527f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16528g = false;

    public static f a() throws PFException {
        if (f16521j == null) {
            synchronized (f.class) {
                try {
                    if (f16521j == null) {
                        f16521j = new f();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f16521j;
    }

    public final void b(@NonNull Application application) {
        synchronized (this) {
            SystemClock.uptimeMillis();
            if (this.f16528g) {
                a.c(new Throwable[0]);
                return;
            }
            if (application != null) {
                f16519h = application.getApplicationContext();
            }
            this.f16522a = new vh.b();
            this.f16523b = new vh.e();
            wh.a aVar = new wh.a();
            this.f16524c = aVar;
            wh.b.a aVar2 = new wh.b.a();
            aVar2.f16816a = 0L;
            aVar2.f16817b = true;
            new ArrayList();
            aVar.f16814a = aVar2;
            wh.b.C0224b c0224b = new wh.b.C0224b();
            c0224b.f16818a = CodeInputView.EMPTY_TEXT;
            aVar.f16815b = c0224b;
            vh.c cVar = new vh.c();
            g gVar = new g();
            gVar.f16529a = cVar;
            this.f16525d = gVar;
            HashMap map = zh.a.f17472a;
            zh.c cVar2 = new zh.c();
            if (!TextUtils.isEmpty("$$org_url$$")) {
                zh.a.f17472a.put("$$org_url$$", cVar2);
            }
            xh.e.f16924c.getClass();
            if (!xh.e.f16923b) {
                if (application == null) {
                    application = com.aidc.immortal.a.f6247a;
                }
                for (xh.c cVar3 : xh.e.f16922a) {
                    i.b(application, "gContext");
                    cVar3.init(application);
                }
                xh.e.f16923b = true;
            }
            this.f16528g = true;
        }
    }
}
