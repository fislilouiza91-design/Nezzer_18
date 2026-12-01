package qg;

import aj1.j;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.v;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.statusbar.NotifyId;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.Glide;
import com.bumptech.glide.i;
import com.bumptech.glide.load.resource.bitmap.f0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import sf1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends zi.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15459d;

    /* JADX INFO: renamed from: qg.a$a, reason: collision with other inner class name */
    public class C0182a extends rf1.d<Bitmap> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ vg.b f15460d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f15461e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0182a(String str, vg.b bVar) {
            super(0);
            this.f15460d = bVar;
            this.f15461e = str;
        }

        public final void d(@NonNull Object obj, @Nullable f fVar) {
            Bitmap bitmap = (Bitmap) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-107848413")) {
                iSurgeon.surgeon$dispatch("-107848413", new Object[]{this, bitmap, fVar});
                return;
            }
            vg.b bVar = this.f15460d;
            ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
            concurrentHashMap.put(this.f15461e, bitmap);
            bVar.a(concurrentHashMap);
        }

        public final void h(@Nullable Drawable drawable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-608886275")) {
                iSurgeon.surgeon$dispatch("-608886275", new Object[]{this, drawable});
            }
        }

        public final void j(@Nullable Drawable drawable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1814425644")) {
                iSurgeon.surgeon$dispatch("1814425644", new Object[]{this, drawable});
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f15461e);
            this.f15460d.b(arrayList, null);
        }
    }

    public a(v vVar, int i10) {
        super(vVar, i10);
        this.f15459d = i10;
    }

    public final void b() {
        v vVar = this.f17474b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "665685087")) {
            iSurgeon.surgeon$dispatch("665685087", new Object[]{this});
            return;
        }
        try {
            vf.a.f().k(vVar);
            this.f17473a = vVar.a();
            a();
            vf.a.f().m(this.f17473a);
            ch.b.b().a(new NotifyId(this.f15459d));
            if (dh.v.a()) {
                dh.v.b();
            }
        } catch (Throwable th2) {
            sf.a.b("CustomUIPictureBuilder", "buildThenNotify error:" + th2.getMessage());
            HashMap map = new HashMap();
            androidx.appcompat.view.menu.c.c(th2, new StringBuilder(), CodeInputView.EMPTY_TEXT, map, AHESnapshotModel.KEY_ERROR_MSG);
            j.f("Page_Push", "NotificationNotify_Error", map);
        }
    }

    public final void c(String str, vg.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1369443856")) {
            iSurgeon.surgeon$dispatch("-1369443856", new Object[]{this, str, bVar});
        } else {
            i iVarK = Glide.with(com.aidc.immortal.a.f6247a).b().a0(str).K(new f0(com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 24.0f)));
            iVarK.V(new C0182a(str, bVar), (com.bumptech.glide.request.e) null, iVarK, uf1.e.a);
        }
    }

    public final void d(ArrayList arrayList, ug.a.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "724268338")) {
            iSurgeon.surgeon$dispatch("724268338", new Object[]{this, arrayList, cVar});
        } else {
            vg.c.b(arrayList, cVar);
        }
    }
}
