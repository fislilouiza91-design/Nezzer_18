package androidx.credentials.playservices;

import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputContentInfo;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.ViewCompat;
import com.aliexpress.component.photopicker.AlbumFragment;
import com.aliexpress.framework.module.gdpr.pojo.CookieRenderResult;
import m1.i0;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class i implements xi1.d, vg0.d.c, hd0.a.b, d61.f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f2156a;

    public /* synthetic */ i(Object obj) {
        this.f2156a = obj;
    }

    public void a(boolean z10, CookieRenderResult cookieRenderResult) {
        aw.a.a.n((aw.a.a) this.f2156a, z10, cookieRenderResult);
    }

    public void c(com.aliexpress.component.photopicker.f fVar) {
        ((AlbumFragment) this.f2156a).S2(fVar.a);
    }

    public boolean d(x1.d dVar, int i10, Bundle bundle) {
        ContentInfoCompat.b aVar;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 25 && (i10 & 1) != 0) {
            try {
                dVar.f16849a.c();
                InputContentInfo inputContentInfoA = i0.a(dVar.f16849a.a());
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfoA);
            } catch (Exception unused) {
                return false;
            }
        }
        ClipDescription description = dVar.f16849a.getDescription();
        x1.d.c cVar = dVar.f16849a;
        ClipData clipData = new ClipData(description, new ClipData.Item(cVar.b()));
        if (i11 >= 31) {
            aVar = new ContentInfoCompat.a(clipData, 2);
        } else {
            ContentInfoCompat.c cVar2 = new ContentInfoCompat.c();
            cVar2.f1878a = clipData;
            cVar2.f1879b = 2;
            aVar = cVar2;
        }
        aVar.a(cVar.d());
        aVar.setExtras(bundle);
        return ViewCompat.l((AppCompatEditText) this.f2156a, aVar.build()) == null;
    }

    public void onFailure(Exception exc) {
        HiddenActivity.handleGetSignInIntent$lambda$6$lambda$5((HiddenActivity) this.f2156a, exc);
    }

    public Object run(d61.f.b bVar) {
        return g0.C((m61.g) this.f2156a, (d61.f.e) bVar);
    }
}
