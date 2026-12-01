package fg;

import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.motion.widget.r;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.utils.l;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f13346a = new a();

    @NotNull
    public final r.b a(@NotNull Rect rect, @NotNull ImageView imageView, @NotNull r rVar) {
        int width;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-457816205")) {
            return (r.b) iSurgeon.surgeon$dispatch("-457816205", new Object[]{this, rect, imageView, rVar});
        }
        i.f(rect, "targetPos");
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1081012045")) {
            iSurgeon2.surgeon$dispatch("1081012045", new Object[]{this, bVar, 2131364379});
        } else {
            bVar.e(7, 7);
            bVar.e(6, 6);
            bVar.e(3, 3);
            bVar.e(4, 4);
        }
        androidx.constraintlayout.widget.b bVar2 = new androidx.constraintlayout.widget.b();
        bVar2.e(7, 7);
        bVar2.e(6, 6);
        bVar2.e(3, 3);
        bVar2.m(rect.top);
        int iHeight = rect.height();
        try {
            width = (imageView.getWidth() * iHeight) / imageView.getHeight();
        } catch (Exception unused) {
            width = iHeight;
        }
        bVar2.h(2131364379).f1540d.f1548c = width;
        bVar2.h(2131364379).f1540d.f1550d = iHeight;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        r.b bVar3 = new r.b(ViewCompat.e.a(), rVar, ViewCompat.e.a(), ViewCompat.e.a());
        int i10 = bVar3.f1096d;
        int i11 = bVar3.f1095c;
        rVar.f1080h.put(i10, bVar);
        rVar.f1080h.put(i11, bVar2);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1333505301")) {
            iSurgeon3.surgeon$dispatch("-1333505301", new Object[]{f13346a, bVar3});
        } else {
            try {
                Field declaredField = r.b.class.getDeclaredField("mKeyFramesList");
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(bVar3);
                Boolean boolValueOf = null;
                ArrayList arrayList = obj2 instanceof ArrayList ? (ArrayList) obj2 : null;
                AEApp aEApp = com.aidc.immortal.a.f6247a;
                androidx.constraintlayout.motion.widget.i iVar = new androidx.constraintlayout.motion.widget.i(aEApp, aEApp.getResources().getXml(2132082702));
                if (arrayList != null) {
                    boolValueOf = Boolean.valueOf(arrayList.add(iVar));
                }
                obj = Result.constructor-impl(boolValueOf);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(g.a(th2));
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj);
            if (th3 != null) {
                l.b("AESplash.HomeFloorCenterAnimCreator", "createAlphaKeyFrame mKeyFramesList error ", th3, new Object[0]);
            }
        }
        return bVar3;
    }
}
