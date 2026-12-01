package u7;

import android.app.Application;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import com.aliexpress.service.eventcenter.EventBean;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements com.aliexpress.service.eventcenter.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Application f16446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f16447c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f16448d;

    public g(@NotNull c cVar) {
        this.f16448d = cVar;
    }

    public final void a(boolean z10) {
        boolean zA;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c cVar = this.f16448d;
        b bVar = cVar.f16439b;
        ArrayList arrayList = cVar.f16438a;
        if (bVar == null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((b) it.next()).r()) {
                }
            }
            return;
        }
        Application application = this.f16446b;
        b bVar2 = cVar.f16439b;
        if (bVar2 == null) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    zA = false;
                    break;
                }
                b bVar3 = (b) it2.next();
                if (bVar3.r()) {
                    zA = b.a(bVar3, application);
                    break;
                }
            }
        } else {
            zA = b.a(bVar2, application);
        }
        f fVar = f.f16444a;
        Handler handler = this.f16447c;
        if (!zA || cVar.b(this.f16446b) == null) {
            if (z10) {
                cVar.a(this.f16446b);
            }
            try {
                handler.postDelayed(fVar, 5000L);
                Field declaredField = Typeface.class.getDeclaredField("SERIF");
                i.b(declaredField, "defaultField");
                declaredField.setAccessible(true);
                declaredField.set(null, Typeface.DEFAULT);
                handler.postDelayed(new d(System.currentTimeMillis() - jCurrentTimeMillis, false, false), 5000L);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                handler.postDelayed(new e(th2.getMessage()), 5000L);
                return;
            }
        }
        Typeface typefaceB = cVar.b(this.f16446b);
        if (typefaceB == null || typefaceB.equals(Typeface.SERIF)) {
            return;
        }
        try {
            handler.postDelayed(fVar, 5000L);
            Field declaredField2 = Typeface.class.getDeclaredField("SERIF");
            i.b(declaredField2, "defaultField");
            declaredField2.setAccessible(true);
            declaredField2.set(null, typefaceB);
            handler.postDelayed(new d(System.currentTimeMillis() - jCurrentTimeMillis, true, true), 5000L);
        } catch (Throwable th3) {
            th3.printStackTrace();
            handler.postDelayed(new e(th3.getMessage()), 5000L);
        }
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        this.f16448d.d();
        a(true);
    }
}
