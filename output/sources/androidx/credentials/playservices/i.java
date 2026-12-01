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
    public final /* synthetic */ Object f2684a;

    public /* synthetic */ i(Object obj) {
        this.f2684a = obj;
    }

    @Override // vg0.d.c
    public void a(boolean z12, CookieRenderResult cookieRenderResult) {
        aw.a.C0054a.n((aw.a.C0054a) this.f2684a, z12, cookieRenderResult);
    }

    @Override // hd0.a.b
    public void c(com.aliexpress.component.photopicker.f fVar) {
        ((AlbumFragment) this.f2684a).S2(fVar.f26625a);
    }

    public boolean d(x1.d dVar, int i12, Bundle bundle) {
        ContentInfoCompat.b aVar;
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 25 && (i12 & 1) != 0) {
            try {
                dVar.f72626a.c();
                InputContentInfo inputContentInfoA = i0.a(dVar.f72626a.a());
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfoA);
            } catch (Exception unused) {
                return false;
            }
        }
        ClipDescription description = dVar.f72626a.getDescription();
        x1.d.c cVar = dVar.f72626a;
        ClipData clipData = new ClipData(description, new ClipData.Item(cVar.b()));
        if (i13 >= 31) {
            aVar = new ContentInfoCompat.a(clipData, 2);
        } else {
            ContentInfoCompat.c cVar2 = new ContentInfoCompat.c();
            cVar2.f2406a = clipData;
            cVar2.f2407b = 2;
            aVar = cVar2;
        }
        aVar.a(cVar.d());
        aVar.setExtras(bundle);
        return ViewCompat.l((AppCompatEditText) this.f2684a, aVar.build()) == null;
    }

    @Override // xi1.d
    public void onFailure(Exception exc) {
        HiddenActivity.handleGetSignInIntent$lambda$6$lambda$5((HiddenActivity) this.f2684a, exc);
    }

    @Override // d61.f.a
    public Object run(d61.f.b bVar) {
        return g0.C((m61.g) this.f2684a, (d61.f.e) bVar);
    }
}
