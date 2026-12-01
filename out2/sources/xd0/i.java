package xd0;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.common.api.pojo.FileServerUploadResult3;
import com.aliexpress.component.product.common.photoupload.pojo.Photo;
import com.aliexpress.service.utils.x;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public HashMap<String, Photo> a;
    public d61.a<String> b;
    public final WeakReference<b> e;
    public final Activity g;
    public final Object c = new Object();
    public final Handler d = new Handler(Looper.getMainLooper());
    public final boolean k = true;
    public final int l = 204800;
    public final int m = SecExceptionCode.SEC_ERROR_ATLAS_ENC;
    public String n = null;
    public final int f = 2007;
    public final String i = "filebroker.aliexpress.com";
    public final boolean h = true;
    public final String j = "ae_buyer_sshow";

    public i(Activity activity, b bVar) {
        this.g = activity;
        this.e = new WeakReference<>(bVar);
    }

    public static void b(i iVar, CountDownLatch countDownLatch) {
        iVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "315939021")) {
            iSurgeon.surgeon$dispatch("315939021", new Object[]{iVar, countDownLatch});
            return;
        }
        countDownLatch.countDown();
        if (countDownLatch.getCount() == 0) {
            boolean zF = x.f(iVar.n);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1325174323")) {
                iSurgeon2.surgeon$dispatch("1325174323", new Object[]{iVar, Boolean.valueOf(zF)});
            } else if (iVar.e.get() != null) {
                iVar.j(new h(iVar, zF));
            }
        }
    }

    public static void c(i iVar, String str, String str2) {
        iVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-666726506")) {
            iSurgeon.surgeon$dispatch("-666726506", new Object[]{iVar, str, str2});
        } else if (iVar.e.get() != null) {
            iVar.j(new g(iVar, str, str2));
        }
    }

    public static Photo d(i iVar, FileServerUploadResult3 fileServerUploadResult3) {
        iVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1486096970")) {
            return (Photo) iSurgeon.surgeon$dispatch("-1486096970", new Object[]{iVar, fileServerUploadResult3});
        }
        if (fileServerUploadResult3 == null) {
            return null;
        }
        Photo photo = new Photo();
        photo.fileCode = fileServerUploadResult3.filename;
        photo.width = fileServerUploadResult3.width;
        photo.height = fileServerUploadResult3.height;
        photo.size = String.valueOf(fileServerUploadResult3.size);
        return photo;
    }

    public static void e(i iVar, String str, Photo photo) {
        iVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1468410300")) {
            iSurgeon.surgeon$dispatch("-1468410300", new Object[]{iVar, str, photo});
            return;
        }
        if (photo == null) {
            return;
        }
        synchronized (iVar.c) {
            try {
                if (iVar.a == null) {
                    iVar.a = new HashMap<>();
                }
                iVar.a.put(str, photo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void f(i iVar, String str, String str2) {
        iVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "559291546")) {
            iSurgeon.surgeon$dispatch("559291546", new Object[]{iVar, str, str2});
        } else if (iVar.e.get() != null) {
            iVar.j(new f(iVar, str, str2));
        }
    }

    public static void g(i iVar, String str, c cVar) {
        iVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "16180560")) {
            iSurgeon.surgeon$dispatch("16180560", new Object[]{iVar, str, cVar});
        } else {
            new db0.c(iVar.f, iVar.g).n(iVar.j).o(iVar.i).m(iVar.h).t(str).s(null).p(iVar.m).q(iVar.l).r(iVar.k).h(cVar, true).f().u();
        }
    }

    @Override // xd0.a
    public final boolean a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-53599835")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-53599835", new Object[]{this, str})).booleanValue();
        }
        return str.startsWith("http://") || str.startsWith("https://") || x.f(h(str));
    }

    public final String h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-416435958")) {
            return (String) iSurgeon.surgeon$dispatch("-416435958", new Object[]{this, str});
        }
        synchronized (this.c) {
            try {
                HashMap<String, Photo> map = this.a;
                if (map == null) {
                    return null;
                }
                Photo photo = map.get(str);
                if (photo != null) {
                    return photo.fileCode;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Photo i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1134506182")) {
            return (Photo) iSurgeon.surgeon$dispatch("1134506182", new Object[]{this, str});
        }
        synchronized (this.c) {
            try {
                HashMap<String, Photo> map = this.a;
                if (map == null) {
                    return null;
                }
                return map.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "992015689")) {
            iSurgeon.surgeon$dispatch("992015689", new Object[]{this, runnable});
        } else {
            this.d.post(runnable);
        }
    }

    public final void k(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-94427634")) {
            iSurgeon.surgeon$dispatch("-94427634", new Object[]{this, arrayList});
            return;
        }
        d61.a<String> aVar = this.b;
        if (aVar != null) {
            aVar.cancel();
        }
        if (arrayList.size() != 0) {
            this.b = d61.e.b().a(new d(this, arrayList), new e(), true);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "769702697")) {
            iSurgeon2.surgeon$dispatch("769702697", new Object[]{this, Boolean.FALSE});
            return;
        }
        WeakReference<b> weakReference = this.e;
        if (weakReference.get() != null) {
            weakReference.get().s0(false);
        }
    }
}
