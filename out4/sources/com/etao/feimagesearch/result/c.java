package com.etao.feimagesearch.result;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.g0;
import com.aliexpress.module.imagesearch.irp.IrpActivity;
import com.etao.feimagesearch.model.IrpParamModel;
import com.etao.feimagesearch.model.PhotoFrom;
import com.etao.feimagesearch.permission.PermissionActivity;
import com.taobao.alivfssdk.cache.IAVFSCache;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    public final IrpActivity.c a;
    public IrpParamModel b;

    @NonNull
    public final l c;

    @Nullable
    public IrpPresenter d;

    @NonNull
    public n e;

    @Nullable
    public C0018c f;
    public boolean g;
    public boolean h;
    public final eg1.k i;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = c.this;
            StringBuilder sb = new StringBuilder(cVar.a.b().getString(2131887916));
            Activity activityB = cVar.a.b();
            String string = sb.toString();
            if (activityB == null || activityB.isFinishing()) {
                return;
            }
            hg1.d.a(activityB, "提示", string, "确定", new yf1.a(activityB), "", null);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.this.a();
        }
    }

    /* JADX INFO: renamed from: com.etao.feimagesearch.result.c$c, reason: collision with other inner class name */
    public class C0018c extends BroadcastReceiver {
        public C0018c() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            IrpPresenter irpPresenter = c.this.d;
            if (irpPresenter != null) {
                irpPresenter.o();
            }
        }
    }

    public c(IrpActivity.c cVar) {
        l lVar = new l();
        lVar.a = "";
        this.c = lVar;
        this.a = cVar;
        if (!eg1.k.i) {
            eg1.k.i = true;
            ArrayList arrayList = new ArrayList();
            arrayList.add("total");
            arrayList.add(ProtocolConst.KEY_REQUEST);
            arrayList.add("fileSize");
            arrayList.add("srt");
            arrayList.add("srt2");
            arrayList.add("srt2_2");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("base64");
            arrayList2.add("type");
            xf1.f.a.h("SearchResultPage_New", arrayList, arrayList2);
        }
        Activity activityB = cVar.b();
        eg1.k kVar = new eg1.k();
        kVar.a = new androidx.collection.a();
        kVar.b = new androidx.collection.a();
        Handler handler = new Handler(Looper.getMainLooper());
        kVar.c = handler;
        kVar.d = false;
        kVar.h = false;
        kVar.g = activityB;
        this.i = kVar;
        handler.post(new eg1.f(kVar, System.currentTimeMillis()));
    }

    public final void a() {
        if (this.f == null) {
            this.f = new C0018c();
        }
        IntentFilter intentFilterA = androidx.appcompat.app.p.a("DETECT_BROADCAST_ACTION");
        this.a.h(this.f, intentFilterA);
        IrpPresenter irpPresenter = this.d;
        if (irpPresenter != null) {
            irpPresenter.k();
        }
    }

    public final void b() {
        IrpPresenter irpPresenter = this.d;
        if (irpPresenter != null) {
            irpPresenter.v.m.disappearAnim();
        }
        IrpActivity.c cVar = this.a;
        cVar.l();
        cVar.a();
    }

    public final void c() {
        c cVar;
        IrpParamModel fromIntent = IrpParamModel.parseFromIntent(this.a.c());
        this.b = fromIntent;
        Objects.toString(fromIntent.getPicUrl());
        this.e = new n(this.a, this.c, this.b);
        eg1.a.b("UtilInitImage");
        eg1.a.d("SrpLoad");
        eg1.a.d("OnCreate");
        eg1.a.d("InitImage");
        int i = Build.VERSION.SDK_INT;
        if (am1.d.a) {
            this.a.d().setFlags(1024, 1024);
        }
        this.g = false;
        this.a.e();
        try {
            IrpPresenter irpPresenter = (IrpPresenter) IrpActivity.e.class.newInstance();
            this.d = irpPresenter;
            irpPresenter.r = this.i;
            IrpActivity.c cVar2 = this.a;
            n nVar = this.e;
            IrpParamModel irpParamModel = this.b;
            cVar = this;
            try {
                irpPresenter.e(cVar, cVar2, nVar, irpParamModel, this.c, irpParamModel.getPageConfig());
                cVar.d.j();
                if (i < 23 || cVar.b.getPhotoFrom() != PhotoFrom.Values.SYSTEM_ALBUM) {
                    a();
                } else {
                    e();
                }
                cVar.h = false;
                cVar.e.getClass();
                eg1.a.b("OnCreate");
            } catch (Exception unused) {
                xf1.f.a.g("PhotoSearchTake", "IrpControllerCrash", xf1.f.a(new String[0]));
                cVar.a.b().finish();
            }
        } catch (Exception unused2) {
            cVar = this;
        }
    }

    public final void d() {
        this.e.getClass();
        HashMap map = eg1.a.a;
        HashMap map2 = eg1.a.b;
        xf1.f.a.d("SearchResultPage", map, map2);
        map.clear();
        map2.clear();
        C0018c c0018c = this.f;
        if (c0018c != null) {
            this.a.i(c0018c);
        }
        IrpPresenter irpPresenter = this.d;
        if (irpPresenter != null) {
            irpPresenter.s.removeCallbacksAndMessages(null);
            eg1.e eVar = irpPresenter.h;
            if (eVar != null) {
                eVar.g = true;
                Uri uri = eVar.c;
                if (uri != null) {
                    eVar.i.a(uri.toString());
                }
            }
            k kVar = irpPresenter.v;
            com.etao.feimagesearch.ui.e eVar2 = kVar.p;
            if (eVar2 != null) {
                eVar2.a();
            }
            ig1.a aVar = kVar.o;
            if (aVar != null) {
                aVar.a();
            }
            IrpPresenter.C = null;
        }
    }

    public final void e() {
        dg1.c.a aVar;
        int i = Build.VERSION.SDK_INT;
        Activity activityB = this.a.b();
        String str = Build.VERSION.CODENAME;
        String[] strArr = (str.length() != 1 || str.charAt(0) < 'Q' || str.charAt(0) > 'Z') ? new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"} : new String[]{"android.permission.READ_MEDIA_IMAGES"};
        synchronized (dg1.c.class) {
            try {
                if (activityB == null) {
                    throw new NullPointerException("context can not be null");
                }
                if (strArr.length == 0) {
                    throw new NullPointerException("permissions can not be null");
                }
                aVar = new dg1.c.a();
                aVar.a = activityB;
                aVar.b = strArr;
            } catch (Throwable th) {
                throw th;
            }
        }
        aVar.c = this.a.b().getString(2131887940);
        b bVar = new b();
        aVar.d = bVar;
        aVar.e = new a();
        if (i < 23) {
            try {
                bVar.run();
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        }
        String[] strArr2 = aVar.b;
        if (strArr2.length == 1 && strArr2[0].equals("android.permission.SYSTEM_ALERT_WINDOW")) {
            if (Settings.canDrawOverlays(aVar.a)) {
                aVar.d.run();
                return;
            }
            Intent intent = new Intent();
            intent.setClass(aVar.a, PermissionActivity.class);
            intent.putExtra("permissions", aVar.b);
            dg1.c.a = aVar;
            aVar.a.startActivity(intent);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : aVar.b) {
            try {
                if (ContextCompat.a(aVar.a, str2) != 0) {
                    arrayList.add(str2);
                }
            } catch (Throwable unused) {
                aVar.d.run();
                return;
            }
        }
        if (arrayList.size() == 0) {
            aVar.d.run();
            return;
        }
        Intent intent2 = new Intent();
        intent2.setClass(aVar.a, PermissionActivity.class);
        if (!g0.b(aVar.a)) {
            intent2.addFlags(IAVFSCache.CACHE_KEY_NO_ENCRYPTION);
        }
        intent2.putExtra("permissions", aVar.b);
        intent2.putExtra("explain", aVar.c);
        dg1.c.a = aVar;
        aVar.a.startActivity(intent2);
    }
}
