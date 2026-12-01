package ye;

import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.painter.exception.BadHttpConnectException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.ae.model.LogModel;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.f;
import com.taobao.monitor.procedure.ViewToken;
import java.util.List;
import java.util.Objects;
import qe.g;
import rf1.j;
import rf1.k;
import sh0.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements f<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public te.f f17294a;

    /* JADX WARN: Code duplicated, block: B:38:0x00dc  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(Object obj, Object obj2, j<Object> jVar, DataSource dataSource, boolean z10) {
        ef.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1791502213")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1791502213", new Object[]{this, obj, obj2, jVar, dataSource, Boolean.valueOf(z10)})).booleanValue();
        }
        if (obj2 instanceof d) {
            d dVar = (d) obj2;
            if (com.alibaba.aliexpress.painter.util.c.d()) {
                String str = dVar.f17314e;
                System.currentTimeMillis();
                long j10 = dVar.f17310a.f13175a;
                Objects.toString(dataSource);
                dataSource.name();
            }
            bVar = dVar.f17310a;
            if (bVar == null || this.f17294a == null) {
                bVar = null;
            } else {
                long j11 = ((LogModel) dVar).finishTimeStamp;
                if (j11 > bVar.f13175a) {
                    bVar.f13180f = j11;
                } else {
                    bVar.f13180f = System.currentTimeMillis();
                }
                DataSource dataSource2 = DataSource.REMOTE;
                ef.b bVar2 = dVar.f17310a;
                if (dataSource == dataSource2) {
                    bVar2.f13200z = 0;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1543463066")) {
                        iSurgeon2.surgeon$dispatch("1543463066", new Object[]{this, obj, jVar, dVar});
                    } else {
                        try {
                            if (obj instanceof BitmapDrawable) {
                                bVar2.C = ((BitmapDrawable) obj).getIntrinsicWidth();
                                bVar2.D = ((BitmapDrawable) obj).getIntrinsicHeight();
                                Object objC = c(jVar);
                                if (objC instanceof ImageView) {
                                    bVar2.E = ((ImageView) objC).getMeasuredWidth();
                                    bVar2.F = ((ImageView) objC).getMeasuredHeight();
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                } else if (dataSource == DataSource.MEMORY_CACHE) {
                    bVar2.f13200z = 2;
                } else {
                    bVar2.f13200z = 1;
                }
                this.f17294a.i(bVar2, c(jVar));
                if (obj instanceof se.a) {
                    se.a aVar = (se.a) obj;
                    aVar.f15809e = bVar2.f13200z;
                    aVar.f15806b = bVar2.f13181g;
                    aVar.f15807c = bVar2;
                    aVar.f15808d = bVar2.f13193s;
                }
            }
        } else {
            bVar = null;
        }
        d(jVar);
        if (jVar instanceof df.c) {
            df.c cVar = (df.c) jVar;
            ImageView imageView = ((k) cVar).b;
            if ((imageView instanceof com.alibaba.aliexpress.painter.widget.a) && com.alibaba.aliexpress.painter.util.c.d() && bVar != null) {
                ((com.alibaba.aliexpress.painter.widget.a) imageView).onLog(bVar);
            }
            if (cVar.b() != null) {
                return cVar.b().a(imageView, obj);
            }
        }
        return false;
    }

    public final boolean b(@Nullable GlideException glideException, Object obj, j<Object> jVar, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1305470507")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1305470507", new Object[]{this, glideException, obj, jVar, Boolean.valueOf(z10)})).booleanValue();
        }
        List rootCauses = glideException.getRootCauses();
        Throwable th2 = !rootCauses.isEmpty() ? (Throwable) rootCauses.get(0) : null;
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (dVar.f17310a != null && this.f17294a != null) {
                if (th2 instanceof BadHttpConnectException) {
                    g.a(dVar.f17314e);
                }
                this.f17294a.h(dVar.f17310a, th2, c(jVar));
            }
        } else if (obj != null && this.f17294a != null) {
            ef.b bVar = new ef.b();
            bVar.f13188n = obj.toString();
            bVar.f13189o = th2;
            this.f17294a.h(bVar, th2, c(jVar));
        }
        d(jVar);
        if (jVar instanceof df.c) {
            df.c cVar = (df.c) jVar;
            if (cVar.b() != null) {
                return cVar.b().b(((k) cVar).b);
            }
        }
        return false;
    }

    public final Object c(j<Object> jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1352357539")) {
            return iSurgeon.surgeon$dispatch("1352357539", new Object[]{this, jVar});
        }
        if (jVar == null) {
            return jVar;
        }
        if (jVar instanceof rf1.g) {
            return ((k) ((rf1.g) jVar)).b;
        }
        return jVar instanceof we.f ? ((we.f) jVar).a() : jVar;
    }

    public final void d(j<Object> jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-301164003")) {
            iSurgeon.surgeon$dispatch("-301164003", new Object[]{this, jVar});
            return;
        }
        if (h.b) {
            return;
        }
        Object objC = c(jVar);
        try {
            if (objC instanceof ImageView) {
                ((ImageView) objC).setTag(ViewToken.APM_VIEW_TOKEN, "valid_view");
            }
        } catch (Throwable unused) {
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1238652169")) {
            iSurgeon.surgeon$dispatch("-1238652169", new Object[]{this, Boolean.FALSE});
        }
    }

    public final void f(te.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1468622973")) {
            iSurgeon.surgeon$dispatch("-1468622973", new Object[]{this, fVar});
        } else {
            this.f17294a = fVar;
        }
    }
}
