package com.t.u.instant;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.widget.Toast;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.app.AEApp;
import com.google.android.play.core.splitinstall.i0;
import com.t.u.instant.flow.PatchChecker;
import com.t.u.instant.flow.a.C0055a;
import com.t.u.instant.model.IUInfo;
import com.taobao.downloader.Downloader;
import com.taobao.downloader.request.DownloadRequest;
import com.taobao.downloader.request.Item;
import com.taobao.downloader.request.Param;
import dr1.h;
import dr1.i;
import dr1.o;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import kr1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class InstantPatchUpdater extends kr1.c implements o {
    public static final String j = ze1.a.a("xiziU8oZbqXSQ6wKmE+yJcE09FXYHnW7");
    public static final String k = ze1.a.a("xiziU8oZbqXSQ6wKmEe1Ksoh5U7dEkWhykeq");
    public static final String l = ze1.a.a("xiziU8oZbqXSQ6wKmEe1Ksoh5U7dEkWj1kW8C6hM");
    public static final String m = ze1.a.a("3yPlRMMofKfcWg==");
    public static final String n = ze1.a.a("xiziU8oZbqXSQ6wK51ejKM42+EnMVzT7nRnhTA==");
    public static final String o = ze1.a.a("xiziU8oZbqXSQ6wK50ShI8Ji4kTKGTq90kTvEqZWsCTKJr0H2xt/tMBS7wGrR7I+jybwU8pXe7vXF70Hs1CqbQ==");
    public static final String p = ze1.a.a("3DbwVd9XbrqTU6BCrkygOM4s5VfKA3m9kg==");
    public static final String q = ze1.a.a("xiziU8oZbqXSQ6wK50a8O8Eu/kbPV3y02luqBuY=");
    public static final String r = ze1.a.a("xiziU8oZbqXSQ6wK50a8O8Eu/kbPV2mg0FSqEbQD");
    public static final String s = ze1.a.a("xiziU8oZbqXSQ6wK50a8bN8j5UTDV2mg0FSqEbQD");
    public static final String t = ze1.a.a("xiziU8oZbqXSQ6wK50a8bN8j5UTDV3y02luqBuY=");
    public AEApp a;
    public String b;
    public volatile boolean c;
    public PublishType d;
    public String e;
    public o.a f;
    public SharedPreferences g;
    public boolean h;
    public final i0 i = new i0();

    public enum PublishType {
        BETA,
        RELEASE
    }

    public class a implements Runnable {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Toast.makeText((Context) i.g, (CharSequence) this.a, 1).show();
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PublishType.values().length];
            a = iArr;
            try {
                iArr[PublishType.BETA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[PublishType.RELEASE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class c {
        public static final InstantPatchUpdater a = new InstantPatchUpdater();
    }

    static {
        ze1.a.a("3yPlRMNXfLTaW6oG");
    }

    public static ye1.a g(IUInfo iUInfo) {
        ye1.a aVar = new ye1.a();
        aVar.a = Integer.valueOf(iUInfo.patchVersion).intValue();
        aVar.b = iUInfo.baseVersion;
        aVar.c = Integer.valueOf(iUInfo.priority).intValue();
        return aVar;
    }

    public static void k(String str) {
        new Handler(Looper.getMainLooper()).post(new a(str));
    }

    @Override // dr1.o
    public final void b(JSONObject jSONObject, String str) {
        try {
            this.h = (this.a.getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            this.h = true;
        }
        if (this.h) {
            String str2 = h.a;
            if (!"scan".equals(str)) {
                return;
            }
        }
        String str3 = h.a;
        if (!"scan".equals(str) && this.g.getString(m, "").equals("scan")) {
            return;
        }
        if (this.c) {
            if (str.equals("scan")) {
                k(n);
                return;
            }
            return;
        }
        this.c = true;
        try {
            try {
                IUInfo iUInfoCreate = IUInfo.create(jSONObject);
                if (!TextUtils.isEmpty(iUInfoCreate.pUrl) || iUInfoCreate.rollback) {
                    if (iUInfoCreate.rollback) {
                        j();
                        return;
                    }
                    ze1.b bVarB = ze1.b.b(this.a);
                    if (g(iUInfoCreate).equals(bVarB.c(bVarB.b))) {
                        if (str.equals("scan")) {
                            k(o);
                        }
                    } else if (i(iUInfoCreate)) {
                        h(iUInfoCreate, str);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.c = false;
        }
    }

    @Override // dr1.o
    public final void c(o.a aVar) {
        this.f = aVar;
    }

    @Override // kr1.c
    public final void d(AEApp aEApp) {
        this.a = aEApp;
        this.b = or1.c.b();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(aEApp);
        this.g = defaultSharedPreferences;
        String str = j;
        if (this.b.equals(defaultSharedPreferences.getString(str, ""))) {
            return;
        }
        this.g.edit().putString(str, this.b).putString(l, "").putString(k, "").apply();
        try {
            ze1.b.b(aEApp).e();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // kr1.c
    public final void e() {
    }

    public final void h(IUInfo iUInfo, String str) {
        String str2 = h.a;
        if (str.equals("scan")) {
            k(p);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        lr1.a.a(0, 0L, Long.valueOf(iUInfo.patchVersion).longValue(), "revupdate", "", true);
        com.t.u.instant.a aVar = new com.t.u.instant.a();
        aVar.a = true;
        aVar.d = this.a;
        aVar.f = aVar.a();
        com.t.u.instant.flow.a aVar2 = new com.t.u.instant.flow.a();
        aVar2.a = aVar;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        DownloadRequest downloadRequest = new DownloadRequest();
        Item item = new Item(iUInfo.pUrl);
        item.md5 = iUInfo.md5;
        item.size = Long.valueOf(iUInfo.size).longValue();
        Param param = new Param();
        param.fileStorePath = aVar.a();
        param.bizId = com.t.u.instant.flow.a.b;
        param.priority = 10;
        downloadRequest.downloadParam = param;
        ArrayList arrayList = new ArrayList();
        downloadRequest.downloadList = arrayList;
        arrayList.add(item);
        AEApp aEApp = e.a;
        if (aEApp != null) {
            Downloader.init(aEApp);
        }
        Downloader.getInstance().download(downloadRequest, aVar2.new C0055a(countDownLatch));
        try {
            countDownLatch.await();
            if (aVar.a && !or1.b.b(iUInfo.md5, aVar.e)) {
                aVar.a = false;
                aVar.c = "download fail: md5 mismatch";
            }
        } catch (Throwable th) {
            th.printStackTrace();
            aVar.a = false;
            aVar.c = th.getMessage();
        }
        if (TextUtils.isEmpty(aVar.e) || !new File(aVar.e).exists()) {
            aVar.a = false;
            aVar.c = "download fail";
        }
        boolean z = aVar.a;
        i0 i0Var = this.i;
        if (!z || TextUtils.isEmpty(aVar.e)) {
            i0Var.getClass();
            String str3 = h.a;
            if (str.equals("scan")) {
                k(q);
            }
            lr1.a.a(aVar.b, 0L, Long.valueOf(iUInfo.patchVersion).longValue(), "download", aVar.c, false);
            o.a aVar3 = this.f;
            if (aVar3 != null) {
                aVar3.a(aVar.c);
                return;
            }
            return;
        }
        i0Var.getClass();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        String str4 = h.a;
        if (str.equals("scan")) {
            k(r);
        }
        lr1.a.a(aVar.b, jCurrentTimeMillis2, Long.valueOf(iUInfo.patchVersion).longValue(), "download", aVar.c, true);
        ye1.b bVar = new ye1.b();
        c.a.getClass();
        ye1.a aVarG = g(iUInfo);
        try {
            ze1.b.b(aVar.d).d = new PatchChecker();
            bVar = ze1.b.b(aVar.d).d(aVar.e, aVarG);
        } catch (IOException e) {
            e.printStackTrace();
            bVar.b = 3;
        }
        switch (bVar.b) {
            case 0:
                aVar.a = true;
                break;
            case 1:
                aVar.a = true;
                break;
            case 2:
                aVar.a = false;
                aVar.b = 2;
                aVar.c = com.t.u.instant.flow.b.a;
                break;
            case 3:
                aVar.a = false;
                aVar.b = 3;
                aVar.c = bVar.a;
                break;
            case 4:
                aVar.a = false;
                aVar.b = 4;
                aVar.c = com.t.u.instant.flow.b.b;
                break;
            case 5:
                aVar.a = false;
                aVar.b = 5;
                aVar.c = com.t.u.instant.flow.b.c;
                break;
            case 6:
                aVar.a = false;
                aVar.b = 6;
                aVar.c = bVar.a;
                break;
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (!aVar.a) {
            lr1.a.a(aVar.b, 0L, Long.valueOf(iUInfo.patchVersion).longValue(), "install", aVar.c, false);
            o.a aVar4 = this.f;
            if (aVar4 != null) {
                aVar4.a(aVar.c);
            }
            String str5 = h.a;
            if (str.equals("scan")) {
                k(t);
                return;
            }
            return;
        }
        lr1.a.a(aVar.b, jCurrentTimeMillis3, Long.valueOf(iUInfo.patchVersion).longValue(), "install", aVar.c, true);
        this.g.edit().putString(k, this.d.name()).putString(l, this.e).putString(m, str).apply();
        o.a aVar5 = this.f;
        if (aVar5 != null) {
            aVar5.b();
        }
        String str6 = h.a;
        if (str.equals("scan")) {
            k(s);
        }
    }

    public final boolean i(IUInfo iUInfo) {
        this.d = iUInfo.beta ? PublishType.BETA : PublishType.RELEASE;
        this.e = iUInfo.patchVersion;
        String string = this.g.getString(k, "");
        String string2 = this.g.getString(l, "");
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
            int i = b.a[this.d.ordinal()];
            if (i != 1) {
                if (i == 2 && !string.equals(this.d.name()) && string.equals(PublishType.BETA) && Integer.valueOf(this.e).intValue() <= Integer.valueOf(string2).intValue()) {
                    return false;
                }
            } else if (Integer.valueOf(this.e).intValue() <= Integer.valueOf(string2).intValue()) {
                return false;
            }
        }
        return true;
    }

    public final void j() {
        try {
            ze1.b.b(this.a).a();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.g.edit().putString(l, "").putString(k, "").apply();
    }
}
