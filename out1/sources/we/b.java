package we;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpress.painter.image.plugin.glide.ActivityDestroyedException;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.image.request.SubDiskSceneConfig;
import com.alibaba.aliexpress.painter.url.urlOpt.UrlInfo;
import com.alibaba.aliexpress.painter.util.ImageRateUtil;
import com.alibaba.aliexpress.painter.util.NetWorkUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.imagestrategy.image.NetworkSpeed;
import com.aliexpress.service.utils.l;
import com.bumptech.glide.Glide;
import com.bumptech.glide.MemoryCategory;
import com.bumptech.glide.Priority;
import com.bumptech.glide.ae.model.LogModel;
import com.bumptech.glide.k;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.Model;
import com.bumptech.glide.load.model.ModelCache;
import com.bumptech.glide.manager.m;
import com.bumptech.glide.request.SingleRequest;
import com.taobao.monitor.procedure.ViewToken;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import rf1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements cf.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f16768p = 1000;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final e f16769q = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f16770a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16772c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ye.c.a f16777h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f16778i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f16779j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f16780k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16781l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ConcurrentHashMap<Integer, WeakReference<j>> f16782m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Bitmap.Config f16783n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public NetworkSpeed f16784o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ye.a f16771b = new ye.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f16773d = new g();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final df.d f16774e = new df.d();

    public class a implements com.bumptech.glide.manager.b.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void a(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "153736035")) {
                iSurgeon.surgeon$dispatch("153736035", new Object[]{this, Boolean.valueOf(z10)});
                return;
            }
            b bVar = b.this;
            if (!bVar.f16780k) {
                bVar.f16772c = true;
                bVar.onResume();
                return;
            }
            bVar.f16772c = z10;
            if (z10) {
                bVar.onResume();
            } else {
                bVar.onPause();
            }
        }
    }

    /* JADX INFO: renamed from: we.b$b, reason: collision with other inner class name */
    public class RunnableC0221b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public RunnableC0221b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1510672901")) {
                iSurgeon.surgeon$dispatch("1510672901", new Object[]{this});
            } else {
                try {
                    Glide.get(b.this.f16770a).clearMemory();
                } catch (Throwable unused) {
                }
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f16787a;

        public c(boolean z10) {
            this.f16787a = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-296781562")) {
                iSurgeon.surgeon$dispatch("-296781562", new Object[]{this});
            } else {
                b.this.w(this.f16787a);
            }
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f16789a;

        public d(int i10) {
            this.f16789a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2104236025")) {
                iSurgeon.surgeon$dispatch("-2104236025", new Object[]{this});
            } else {
                b.this.v(this.f16789a);
            }
        }
    }

    public class e extends i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1393027199")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1393027199", new Object[]{this})).booleanValue();
            }
            return false;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "845213597")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("845213597", new Object[]{this})).booleanValue();
            }
            return true;
        }

        public final boolean c(DataSource dataSource) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1632474033")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1632474033", new Object[]{this, dataSource})).booleanValue();
            }
            return false;
        }

        public final boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1915436709")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1915436709", new Object[]{this, Boolean.valueOf(z10), dataSource, encodeStrategy})).booleanValue();
            }
            return (EncodeStrategy.TRANSFORMED != encodeStrategy || dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    public class f implements com.bumptech.glide.load.data.d.a<InputStream> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ye.d f16791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ qe.e f16792b;

        public f(ye.d dVar, qe.e eVar) {
            this.f16791a = dVar;
            this.f16792b = eVar;
        }

        public final void onDataReady(@Nullable Object obj) {
            InputStream inputStream = (InputStream) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "476282009")) {
                iSurgeon.surgeon$dispatch("476282009", new Object[]{this, inputStream});
                return;
            }
            se.a aVar = new se.a();
            if (inputStream == null) {
                onLoadFailed(new RuntimeException("bytes not null"));
                return;
            }
            try {
                byte[] bArr = new byte[inputStream.available()];
                inputStream.read(bArr);
                ye.d dVar = this.f16791a;
                dVar.f17310a.f13179e = System.currentTimeMillis();
                aVar.f15805a = bArr;
                ef.b bVar = dVar.f17310a;
                aVar.f15806b = bVar.f13181g;
                aVar.f15807c = bVar;
                this.f16792b.c(aVar);
                b.this.f16771b.a(aVar, this.f16791a, null, DataSource.REMOTE, true);
            } catch (IOException e10) {
                onLoadFailed(e10);
            }
        }

        public final void onLoadFailed(@NonNull Exception exc) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "905667826")) {
                iSurgeon.surgeon$dispatch("905667826", new Object[]{this, exc});
            } else {
                this.f16792b.a();
                b.this.f16771b.b(new GlideException(exc.getMessage(), exc), this.f16791a, null, true);
            }
        }
    }

    public b(Context context) {
        this.f16772c = true;
        new ModelCache(500L);
        this.f16778i = new a();
        this.f16779j = new Handler(Looper.getMainLooper());
        this.f16780k = true;
        this.f16781l = 0;
        this.f16782m = new ConcurrentHashMap<>(32);
        this.f16783n = Bitmap.Config.ARGB_8888;
        this.f16784o = NetworkSpeed.GOOD;
        if (context == null) {
            throw new NullPointerException("context can't be null");
        }
        Context applicationContext = context.getApplicationContext();
        this.f16770a = applicationContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-740113452")) {
            iSurgeon.surgeon$dispatch("-740113452", new Object[]{this});
        } else {
            try {
                DisplayMetrics displayMetrics = applicationContext.getResources().getDisplayMetrics();
                f16768p = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
            } catch (Exception unused) {
                f16768p = 1000;
            }
        }
        anet.channel.b.Z1();
        ye.c.a aVar = new ye.c.a();
        aVar.f17309a = context;
        this.f16777h = aVar;
        Glide.get(context).getRegistry().a.replace(ye.d.class, InputStream.class, aVar);
        if (sh0.h.c) {
            (ContextCompat.a(context, "android.permission.ACCESS_NETWORK_STATE") == 0 ? new com.bumptech.glide.manager.d(context, this.f16778i) : new m()).onStart();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-139215511")) {
            iSurgeon2.surgeon$dispatch("-139215511", new Object[]{this, context});
        } else {
            if (!NetWorkUtil.g(context) || this.f16772c) {
                return;
            }
            this.f16772c = true;
            onResume();
        }
    }

    public final com.bumptech.glide.j A(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1051130482")) {
            return (com.bumptech.glide.j) iSurgeon.surgeon$dispatch("-1051130482", new Object[]{this, context});
        }
        try {
            return Glide.with(context);
        } catch (IllegalArgumentException | IllegalStateException unused) {
            throw new ActivityDestroyedException();
        }
    }

    public final boolean B() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-576621139")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-576621139", new Object[]{this})).booleanValue();
        }
        if (this.f16777h == null) {
            return false;
        }
        return this.f16776g;
    }

    @NonNull
    public final ArrayList<ef1.i> C(Context context, RequestParams requestParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "536778379")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("536778379", new Object[]{this, context, requestParams});
        }
        ArrayList<ef1.i> arrayList = new ArrayList<>();
        if (requestParams.D() != null) {
            for (ue.b bVar : requestParams.D()) {
                bf.a aVar = new bf.a();
                aVar.f4538b = bVar;
                if (bVar == null) {
                    throw new NullPointerException("PainterTransformation can not be null");
                }
                if (TextUtils.isEmpty(bVar.getID())) {
                    throw new IllegalArgumentException("PainterTransformation getID can not be null");
                }
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public final boolean D(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1425656554")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1425656554", new Object[]{this, context})).booleanValue();
        }
        if (!(context instanceof Activity)) {
            if (context instanceof ContextWrapper) {
                return D(((ContextWrapper) context).getBaseContext());
            }
            return false;
        }
        Activity activity = (Activity) context;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1540765833")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("1540765833", new Object[]{this, activity})).booleanValue();
        }
        return activity.isDestroyed();
    }

    public final void E(j jVar, Object obj) {
        Model model;
        ef.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "131371454")) {
            iSurgeon.surgeon$dispatch("131371454", new Object[]{this, jVar, obj});
            return;
        }
        try {
            if (!(obj instanceof ye.d) || ((ye.d) obj).f17310a == null || jVar == null || !(jVar.g() instanceof SingleRequest) || !(jVar.g().g instanceof ye.d) || (model = (ye.d) jVar.g().g) == null || (bVar = model.f17310a) == null) {
                return;
            }
            char[] cArr = uf1.m.a;
            if (model instanceof Model ? model.isEquivalentTo(obj) : model.equals(obj)) {
                bVar.f13175a = ((ye.d) obj).f17310a.f13175a;
                ((LogModel) model).finishTimeStamp = 0L;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final void F(Context context, RequestParams requestParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-345142360")) {
            iSurgeon.surgeon$dispatch("-345142360", new Object[]{this, context, requestParams});
            return;
        }
        if (context instanceof ue.a) {
            ue.a aVar = (ue.a) context;
            if (SubDiskSceneConfig.f7947a.containsKey(aVar.getSubareaName())) {
                requestParams.B0(aVar.getSubareaName());
                return;
            }
        }
        if (requestParams.W()) {
            requestParams.B0("gif_disCache");
        }
    }

    public final void G(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1394029377")) {
            iSurgeon.surgeon$dispatch("-1394029377", new Object[]{this, str});
            return;
        }
        try {
            if (ImageRateUtil.b(ImageRateUtil.Rate.RATE_1000)) {
                HashMap map = new HashMap();
                if (TextUtils.isEmpty(str)) {
                    str = "null";
                }
                map.put("page", str);
                te.g.n().r("IMAGE_URL_EMPTY", map);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // cf.a
    public final void a(te.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "116908797")) {
            iSurgeon.surgeon$dispatch("116908797", new Object[]{this, fVar});
        } else {
            this.f16771b.f(fVar);
        }
    }

    @Override // cf.a
    public final void b(qe.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1040012133")) {
            iSurgeon.surgeon$dispatch("1040012133", new Object[]{this, eVar});
            return;
        }
        WeakReference<j> weakReferenceRemove = this.f16782m.remove(Integer.valueOf(eVar.hashCode()));
        j jVar = weakReferenceRemove != null ? weakReferenceRemove.get() : null;
        if (jVar == null || eVar.getContext() == null) {
            return;
        }
        try {
            A(eVar.getContext()).m(jVar);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // cf.a
    public final double c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1159189229")) {
            return ((Double) iSurgeon.surgeon$dispatch("1159189229", new Object[]{this})).doubleValue();
        }
        Context context = this.f16770a;
        if (context != null) {
            return com.alibaba.aliexpress.painter.util.e.g(Glide.getPhotoCacheDir(context));
        }
        return 0.0d;
    }

    @Override // cf.a
    public final void d(qe.e eVar, RequestParams requestParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-768736957")) {
            iSurgeon.surgeon$dispatch("-768736957", new Object[]{this, eVar, requestParams});
            return;
        }
        if (eVar == null) {
            return;
        }
        if (requestParams == null || TextUtils.isEmpty(requestParams.L())) {
            G(requestParams == null ? null : requestParams.j0());
            return;
        }
        Context context = eVar.getContext() == null ? this.f16770a : eVar.getContext();
        requestParams.b();
        ye.d dVarG = new ye.d(requestParams.L()).w(requestParams.M0()).u(requestParams.D0()).k(requestParams.x()).n(requestParams.j0()).j(requestParams.S()).t().h(requestParams.q()).p(requestParams.I()).m(requestParams.A()).v(requestParams.L0()).o(requestParams.F()).g(requestParams.N());
        new ye.b(new GlideUrl(requestParams.L()), dVarG, context).loadData(Priority.NORMAL, new f(dVarG, eVar));
    }

    @Override // cf.a
    public final void e(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-122513125")) {
            iSurgeon.surgeon$dispatch("-122513125", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f16776g = z10;
        }
    }

    @Override // cf.a
    public final void f(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1390418036")) {
            iSurgeon.surgeon$dispatch("-1390418036", new Object[]{this, context});
        }
    }

    @Override // cf.a
    public final void g(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1845225927")) {
            iSurgeon.surgeon$dispatch("-1845225927", new Object[]{this, Boolean.valueOf(z10)});
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:91:? A[SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    @Override // cf.a
    public final void h(ImageView imageView, RequestParams requestParams) throws Throwable {
        Throwable th2;
        Boolean bool;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1174969470")) {
            iSurgeon.surgeon$dispatch("1174969470", new Object[]{this, imageView, requestParams});
            return;
        }
        if (imageView == null || D(imageView.getContext())) {
            return;
        }
        if (requestParams == null || TextUtils.isEmpty(requestParams.L()) || requestParams.L().trim().isEmpty()) {
            try {
                com.bumptech.glide.j jVarA = A(imageView.getContext());
                jVarA.getClass();
                jVarA.m(new com.bumptech.glide.j.b(imageView));
            } catch (ActivityDestroyedException e10) {
                l.d("Painter.GlideImageLoaderEngine", e10, new Object[0]);
            }
            if (requestParams != null) {
                if (requestParams.H() > 0) {
                    imageView.setImageResource(requestParams.H());
                } else if (requestParams.G() != null) {
                    imageView.setImageDrawable(requestParams.G());
                }
            }
            G(requestParams != null ? requestParams.j0() : null);
            return;
        }
        try {
            if (!sh0.h.b && ((bool = requestParams.G) == null || !bool.booleanValue())) {
                imageView.setTag(ViewToken.APM_VIEW_TOKEN, "invalid_view");
            }
        } catch (Throwable unused) {
        }
        try {
            try {
                com.bumptech.glide.i iVarT = t(imageView.getContext(), requestParams);
                try {
                    j jVarA2 = this.f16774e.a(imageView, requestParams.R() ? Bitmap.class : Drawable.class, requestParams.z(), this, this.f16775f);
                    E(jVarA2, iVarT.C);
                    iVarT.V(jVarA2, (com.bumptech.glide.request.e) null, iVarT, uf1.e.a);
                    if (requestParams.M() != null) {
                        requestParams.M().l();
                    }
                } catch (ActivityDestroyedException e11) {
                    e = e11;
                    l.d("Painter.GlideImageLoaderEngine", e, new Object[0]);
                    if (requestParams.M() != null) {
                    }
                } catch (NullPointerException e12) {
                    e = e12;
                    l.d("Painter.GlideImageLoaderEngine", e, new Object[0]);
                    if (requestParams.M() != null) {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                th2 = th;
                if (requestParams.M() != null) {
                    throw th2;
                }
                requestParams.M().l();
                throw th2;
            }
        } catch (ActivityDestroyedException e13) {
            e = e13;
            l.d("Painter.GlideImageLoaderEngine", e, new Object[0]);
            if (requestParams.M() != null) {
                requestParams.M().l();
            }
        } catch (NullPointerException e14) {
            e = e14;
            l.d("Painter.GlideImageLoaderEngine", e, new Object[0]);
            if (requestParams.M() != null) {
                requestParams.M().l();
            }
        } catch (Throwable th4) {
            th = th4;
            th2 = th;
            if (requestParams.M() != null) {
                throw th2;
            }
            requestParams.M().l();
            throw th2;
        }
    }

    @Override // cf.a
    public final void i(NetworkSpeed networkSpeed) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "559345789")) {
            iSurgeon.surgeon$dispatch("559345789", new Object[]{this, networkSpeed});
        } else {
            if (networkSpeed == null || networkSpeed == this.f16784o) {
                return;
            }
            this.f16784o = networkSpeed;
        }
    }

    @Override // cf.a
    public final void j(ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-319007825")) {
            iSurgeon.surgeon$dispatch("-319007825", new Object[]{this, imageView});
            return;
        }
        if (imageView == null || D(imageView.getContext())) {
            return;
        }
        try {
            com.bumptech.glide.j jVarA = A(imageView.getContext());
            jVarA.getClass();
            jVarA.m(new com.bumptech.glide.j.b(imageView));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // cf.a
    public final void k(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-355278732")) {
            iSurgeon.surgeon$dispatch("-355278732", new Object[]{this, Boolean.valueOf(z10)});
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            w(z10);
        } else {
            this.f16779j.post(new c(z10));
        }
    }

    @Override // cf.a
    public final void l(qe.e eVar, RequestParams requestParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1129432898")) {
            iSurgeon.surgeon$dispatch("1129432898", new Object[]{this, eVar, requestParams});
            return;
        }
        if (requestParams == null || TextUtils.isEmpty(requestParams.L())) {
            G(requestParams != null ? requestParams.j0() : null);
            return;
        }
        Context context = eVar.getContext();
        if (context == null) {
            context = this.f16770a;
        }
        if (D(context)) {
            return;
        }
        Integer numValueOf = Integer.valueOf(eVar.hashCode());
        ConcurrentHashMap<Integer, WeakReference<j>> concurrentHashMap = this.f16782m;
        WeakReference<j> weakReference = concurrentHashMap.get(numValueOf);
        j fVar = weakReference != null ? weakReference.get() : null;
        if (!requestParams.T()) {
            if (fVar == null) {
                fVar = new we.f(eVar, this);
                concurrentHashMap.put(Integer.valueOf(eVar.hashCode()), new WeakReference<>(fVar));
            } else {
                try {
                    A(eVar.getContext()).m(fVar);
                } catch (Throwable unused) {
                }
            }
        }
        if (requestParams.m0() == null) {
            requestParams.n0(RequestParams.Priority.LOW);
        }
        int iR0 = requestParams.R0();
        int iO = requestParams.O();
        UrlInfo urlInfoM = requestParams.M();
        if (urlInfoM == null) {
            urlInfoM = new UrlInfo(requestParams);
            urlInfoM.k();
        }
        if (urlInfoM.h() > 0) {
            iR0 = urlInfoM.h();
            iO = urlInfoM.h();
        }
        try {
            if (requestParams.T()) {
                t(context, requestParams).d0(iR0, iO);
            } else {
                com.bumptech.glide.i iVarT = t(context, requestParams);
                E(fVar, iVarT.C);
                iVarT.V(fVar, (com.bumptech.glide.request.e) null, iVarT, uf1.e.a);
            }
        } catch (ActivityDestroyedException e10) {
            l.d("Painter.GlideImageLoaderEngine", e10, new Object[0]);
        } finally {
            if (requestParams.M() != null) {
                requestParams.M().l();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00f6 A[LOOP:0: B:9:0x0049->B:60:0x00f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f5 A[SYNTHETIC] */
    @Override // cf.a
    public final boolean m(File file, String str) {
        boolean z10;
        boolean zBooleanValue;
        Bitmap bitmapE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-475775543")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-475775543", new Object[]{this, str, file})).booleanValue();
        }
        l.a("Painter.GlideImageLoaderEngine", "downloadFile, remoteUrl: " + str + ", toFile: " + file, new Object[0]);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new NetworkOnMainThreadException();
        }
        for (int i10 = 0; i10 < 3; i10++) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-197613575")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-197613575", new Object[]{this, str, file})).booleanValue();
            } else {
                RequestParams requestParamsP = RequestParams.p();
                Context context = this.f16770a;
                try {
                    File file2 = (File) y(context, str, requestParamsP).T().d0(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
                    if (str.endsWith("_.webp") && file2 != null) {
                        OutputStream outputStream = null;
                        try {
                            try {
                                bitmapE = com.alibaba.aliexpress.painter.util.i.e(context, file2.getPath());
                            } catch (OutOfMemoryError unused) {
                                onLowMemory();
                                Thread.sleep(200L);
                                bitmapE = null;
                            }
                            OutputStream outputStreamH = com.alibaba.aliexpress.painter.util.e.h(context, file);
                            bitmapE.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamH);
                            if (outputStreamH != null) {
                                try {
                                    outputStreamH.close();
                                } catch (Exception e10) {
                                    try {
                                        l.d("Painter.GlideImageLoaderEngine", e10, new Object[0]);
                                    } catch (InterruptedException e11) {
                                        e = e11;
                                        z10 = true;
                                        e.printStackTrace();
                                        zBooleanValue = z10;
                                    } catch (ExecutionException e12) {
                                        e = e12;
                                        z10 = true;
                                        e.printStackTrace();
                                        zBooleanValue = z10;
                                    } catch (Exception e13) {
                                        e = e13;
                                        z10 = true;
                                        e.printStackTrace();
                                        zBooleanValue = z10;
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            if (0 != 0) {
                                try {
                                    outputStream.close();
                                } catch (Exception e14) {
                                    l.d("Painter.GlideImageLoaderEngine", e14, new Object[0]);
                                }
                            }
                            throw th2;
                        }
                    } else if (!com.alibaba.aliexpress.painter.util.e.a(context, file2, file)) {
                        zBooleanValue = false;
                    }
                    zBooleanValue = true;
                } catch (InterruptedException e15) {
                    e = e15;
                    z10 = false;
                    e.printStackTrace();
                    zBooleanValue = z10;
                    if (zBooleanValue) {
                        return true;
                    }
                } catch (ExecutionException e16) {
                    e = e16;
                    z10 = false;
                    e.printStackTrace();
                    zBooleanValue = z10;
                    if (zBooleanValue) {
                        return true;
                    }
                } catch (Exception e17) {
                    e = e17;
                    z10 = false;
                    e.printStackTrace();
                    zBooleanValue = z10;
                    if (zBooleanValue) {
                        return true;
                    }
                }
            }
            if (zBooleanValue) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a5, code lost:
    
        if (r8.M() != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a7, code lost:
    
        r8.M().l();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bc, code lost:
    
        if (r8.M() != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cd, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:?, code lost:
    
        return;
     */
    @Override // cf.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n(qe.e r7, com.alibaba.aliexpress.painter.image.request.RequestParams r8) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: we.b.n(qe.e, com.alibaba.aliexpress.painter.image.request.RequestParams):void");
    }

    @Override // cf.a
    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "830683197")) {
            iSurgeon.surgeon$dispatch("830683197", new Object[]{this, Boolean.FALSE});
        } else {
            this.f16771b.e();
        }
    }

    @Override // cf.a
    public final void onLowMemory() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-991965748")) {
            iSurgeon.surgeon$dispatch("-991965748", new Object[]{this});
            return;
        }
        Context context = this.f16770a;
        if (context != null) {
            try {
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    Glide.get(context).clearMemory();
                } else {
                    this.f16779j.post(new RunnableC0221b());
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // cf.a
    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "762617771")) {
            iSurgeon.surgeon$dispatch("762617771", new Object[]{this});
        }
    }

    @Override // cf.a
    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-480866372")) {
            iSurgeon.surgeon$dispatch("-480866372", new Object[]{this});
        }
    }

    @Override // cf.a
    public final void p(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-695905667")) {
            iSurgeon.surgeon$dispatch("-695905667", new Object[]{this, context});
        }
    }

    @Override // cf.a
    public final void q(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-268766120")) {
            iSurgeon.surgeon$dispatch("-268766120", new Object[]{this, Integer.valueOf(i10)});
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            v(i10);
        } else {
            this.f16779j.post(new d(i10));
        }
    }

    @Override // cf.a
    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2010373932")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2010373932", new Object[]{this})).booleanValue();
        }
        Context context = this.f16770a;
        if (context == null) {
            return false;
        }
        com.alibaba.aliexpress.painter.util.e.d(Glide.getPhotoCacheDir(context, "image_manager_disk_cache"));
        com.alibaba.aliexpress.painter.util.e.d(Glide.getPhotoCacheDir(context, "image_manager_disk_cache_sub"));
        return true;
    }

    @Override // cf.a
    public final void s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1895746146")) {
            iSurgeon.surgeon$dispatch("1895746146", new Object[]{this});
        }
    }

    @Override // cf.a
    public final void setAutoRelease(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "914655874")) {
            iSurgeon.surgeon$dispatch("914655874", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f16775f = z10;
        }
    }

    public final com.bumptech.glide.i t(Context context, RequestParams requestParams) {
        com.bumptech.glide.i iVarA0;
        int iH;
        int iH2;
        com.bumptech.glide.i iVarZ;
        int iH3;
        Context context2 = context;
        int iH4 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1039773492")) {
            return (com.bumptech.glide.i) iSurgeon.surgeon$dispatch("1039773492", new Object[]{this, context2, requestParams});
        }
        boolean zA0 = requestParams.a0();
        g gVar = this.f16773d;
        ye.a aVar = this.f16771b;
        Context context3 = this.f16770a;
        if (zA0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "137337562")) {
                return (com.bumptech.glide.i) iSurgeon2.surgeon$dispatch("137337562", new Object[]{this, context2, requestParams});
            }
            com.bumptech.glide.request.g gVar2 = new com.bumptech.glide.request.g();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1595645743")) {
                iVarZ = (com.bumptech.glide.i) iSurgeon3.surgeon$dispatch("1595645743", new Object[]{this, context2, requestParams});
            } else {
                if (context2 == null) {
                    context2 = context3;
                }
                F(context2, requestParams);
                String strL = requestParams.L();
                if (!TextUtils.isEmpty(strL)) {
                    strL = strL.trim();
                }
                com.bumptech.glide.j jVarA = A(context2);
                requestParams.b();
                iVarZ = jVarA.a(se.a.class).H(true).Z(new ye.d(strL).r(requestParams.t()).w(requestParams.M0()).u(requestParams.D0()).k(requestParams.x()).p(requestParams.I()).m(requestParams.A()).n(requestParams.j0()).t().j(requestParams.S()).h(requestParams.q()).v(requestParams.L0()).o(requestParams.F()).g(requestParams.N()));
            }
            iVarZ.W(aVar);
            if (requestParams.R0() > 0 && requestParams.O() > 0) {
                gVar2.w(requestParams.R0(), requestParams.O());
            }
            if (requestParams.M() != null && (iH3 = requestParams.M().h()) > 0) {
                gVar2.w(iH3, iH3);
            }
            if (requestParams.X()) {
                gVar2.w(Integer.MIN_VALUE, Integer.MIN_VALUE);
            }
            gVar2.A(z(requestParams));
            gVar2.i(gVar);
            gVar2.p(requestParams.Z());
            u(gVar2, requestParams);
            return iVarZ.P(gVar2);
        }
        boolean zR = requestParams.R();
        sf1.e.a aVar2 = sf1.e.b;
        e eVar = f16769q;
        int[] iArrA = null;
        Drawable drawableG = null;
        if (zR) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "194760899")) {
                return (com.bumptech.glide.i) iSurgeon4.surgeon$dispatch("194760899", new Object[]{this, context2, requestParams});
            }
            String strL2 = requestParams.L();
            com.bumptech.glide.request.g gVar3 = new com.bumptech.glide.request.g();
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-1531366264")) {
                iVarA0 = (com.bumptech.glide.i) iSurgeon5.surgeon$dispatch("-1531366264", new Object[]{this, context2, strL2, requestParams});
            } else {
                if (context2 != null) {
                    context3 = context2;
                }
                F(context3, requestParams);
                if (!TextUtils.isEmpty(strL2)) {
                    strL2 = strL2.trim();
                }
                if (!TextUtils.isEmpty(strL2) && requestParams.c0()) {
                    iVarA0 = A(context3).b().X(Uri.fromFile(new File(strL2)));
                } else if (TextUtils.isEmpty(strL2) || strL2.startsWith("/") || (!TextUtils.isEmpty(strL2) && strL2.startsWith("android.resource://"))) {
                    iVarA0 = A(context3).b().a0(strL2);
                } else if (TextUtils.isEmpty(strL2) || !strL2.startsWith("data:image")) {
                    com.bumptech.glide.j jVarA2 = A(context3);
                    requestParams.b();
                    if (requestParams.M() != null) {
                        iH4 = requestParams.M().h();
                        iArrA = UrlInfo.f7950i.a();
                    }
                    iVarA0 = jVarA2.b().H(requestParams.b0()).Z(new ye.d(strL2).s().i().w(requestParams.M0()).x(iH4).q(iArrA).r(requestParams.t()).u(requestParams.D0()).k(requestParams.x()).n(requestParams.j0()).t().j(requestParams.S()).h(requestParams.q()).v(requestParams.L0()).p(requestParams.I()).m(requestParams.A()).o(requestParams.F()).g(requestParams.N()));
                } else {
                    iVarA0 = A(context3).b().a0(strL2);
                }
            }
            if (requestParams.v() != 0) {
                gVar3.j(requestParams.v());
            } else if (requestParams.u() != null) {
                gVar3.k(requestParams.u());
            }
            if (requestParams.H() != 0) {
                gVar3.x(requestParams.H());
            } else if (requestParams.G() != null) {
                gVar3.z(requestParams.G());
            }
            com.bumptech.glide.i iVarW = iVarA0.W(aVar);
            if (!requestParams.W()) {
                gVar3.f(eVar);
            }
            if (requestParams.R0() > 0 && requestParams.O() > 0) {
                gVar3.w(requestParams.R0(), requestParams.O());
            }
            if (requestParams.M() != null && (iH = requestParams.M().h()) > 0) {
                gVar3.w(iH, iH);
            }
            if (requestParams.X()) {
                gVar3.w(Integer.MIN_VALUE, Integer.MIN_VALUE);
            }
            ArrayList<ef1.i> arrayListC = C(context, requestParams);
            if (!arrayListC.isEmpty()) {
                gVar3.L(new ef1.d(arrayListC), true);
            }
            com.bumptech.glide.load.resource.bitmap.j jVar = new com.bumptech.glide.load.resource.bitmap.j();
            if (requestParams.V() && sh0.g.b) {
                ((k) jVar).a = new sf1.b(new bf.b.a(sh0.h.j).a());
            } else {
                ((k) jVar).a = aVar2;
            }
            gVar3.A(z(requestParams));
            gVar3.i(gVar);
            gVar3.p(requestParams.Z());
            u(gVar3, requestParams);
            iVarW.P(gVar3).f0(jVar);
            return iVarW;
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-490134286")) {
            return (com.bumptech.glide.i) iSurgeon6.surgeon$dispatch("-490134286", new Object[]{this, context2, requestParams});
        }
        String strL3 = requestParams.L();
        com.bumptech.glide.request.g gVar4 = new com.bumptech.glide.request.g();
        gVar4.l(x(requestParams, requestParams.i()));
        lf1.i iVar = new lf1.i();
        com.bumptech.glide.i<Drawable> iVarY = y(context2, strL3, requestParams);
        if (requestParams.v() != 0) {
            gVar4.j(requestParams.v());
        } else if (requestParams.u() != null) {
            gVar4.k(requestParams.u());
        }
        if (requestParams.H() != 0) {
            drawableG = context2.getDrawable(requestParams.H());
        } else if (requestParams.G() != null) {
            drawableG = requestParams.G();
        }
        if (drawableG != null) {
            gVar4.z(drawableG);
        }
        ArrayList<ef1.i> arrayListC2 = C(context, requestParams);
        if (!arrayListC2.isEmpty()) {
            gVar4 = (com.bumptech.glide.request.g) gVar4.L(new ef1.d(arrayListC2), true);
        }
        if (requestParams.V() && sh0.g.b) {
            sf1.c cVarA = new bf.b.a(sh0.h.j).a();
            uf1.l.c(cVarA, "Argument must not be null");
            ((k) iVar).a = cVarA;
        } else {
            ((k) iVar).a = aVar2;
        }
        if (!TextUtils.isEmpty(requestParams.K())) {
            gVar4 = gVar4.g();
            String strK = requestParams.K();
            com.bumptech.glide.request.g gVar5 = new com.bumptech.glide.request.g();
            lf1.i iVar2 = new lf1.i();
            com.bumptech.glide.i<Drawable> iVarY2 = y(context2, strK, requestParams);
            gVar5.l(x(requestParams, this.f16783n));
            if (!arrayListC2.isEmpty()) {
                gVar5 = gVar5.L(new ef1.d(arrayListC2), true);
            }
            if (requestParams.W()) {
                gVar5.f(i.b);
            } else {
                gVar5.f(eVar);
            }
            if (requestParams.G0() <= 0 || requestParams.I0() <= 0) {
                gVar5.w(150, 150);
            } else {
                gVar5.w(requestParams.I0(), requestParams.G0());
            }
            if (requestParams.H() != 0) {
                gVar5.x(requestParams.H());
            } else if (requestParams.G() != null) {
                gVar5.z(requestParams.G());
            }
            ((k) iVar).a = aVar2;
            gVar5.i(gVar);
            u(gVar5, requestParams);
            iVarY2.P(gVar5).f0(iVar2);
            iVarY.e0(iVarY2);
        }
        com.bumptech.glide.i iVarW2 = iVarY.W(aVar);
        if (requestParams.R0() > 0 && requestParams.O() > 0) {
            gVar4.w(requestParams.R0(), requestParams.O());
        }
        if (requestParams.M() != null && (iH2 = requestParams.M().h()) > 0) {
            gVar4.w(iH2, iH2);
        }
        if (requestParams.W()) {
            gVar4.f(i.b);
        } else {
            gVar4.f(eVar);
        }
        if (requestParams.X()) {
            gVar4.w(Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
        gVar4.A(z(requestParams));
        gVar4.i(gVar);
        gVar4.p(requestParams.Z());
        u(gVar4, requestParams);
        iVarW2.P(gVar4);
        iVarW2.f0(iVar);
        return iVarW2;
    }

    public final void u(com.bumptech.glide.request.g gVar, RequestParams requestParams) {
        ef1.c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1951320717")) {
            iSurgeon.surgeon$dispatch("-1951320717", new Object[]{this, gVar, requestParams});
        } else {
            if (!ph0.c.e || requestParams == null || (cVar = SubDiskSceneConfig.f7947a.get(requestParams.J())) == null) {
                return;
            }
            gVar.G(cVar);
        }
    }

    public final void v(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "271104899")) {
            iSurgeon.surgeon$dispatch("271104899", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        try {
            if (this.f16781l != i10) {
                this.f16781l = i10;
                Context context = this.f16770a;
                if (i10 == 0) {
                    Glide.get(context).setMemoryCategory(MemoryCategory.NORMAL);
                } else if (i10 == 1) {
                    Glide.get(context).setMemoryCategory(MemoryCategory.LOW);
                }
                l.a("Painter.GlideImageLoaderEngine", "setImageMemoryMode:" + i10, new Object[0]);
            }
        } catch (Throwable th2) {
            l.b("Painter.GlideImageLoaderEngine", "setImageMemoryMode", th2, new Object[0]);
        }
    }

    public final void w(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1055490153")) {
            iSurgeon.surgeon$dispatch("1055490153", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        if (this.f16780k == z10) {
            return;
        }
        this.f16780k = z10;
        if (z10) {
            return;
        }
        try {
            this.f16772c = true;
            onResume();
            l.a("Painter.GlideImageLoaderEngine", "doSetImagePauseLoadNoConnection:" + Boolean.valueOf(z10), new Object[0]);
        } catch (Throwable th2) {
            l.b("Painter.GlideImageLoaderEngine", "doSetImagePauseLoadNoConnection", th2, new Object[0]);
        }
    }

    public final DecodeFormat x(RequestParams requestParams, Bitmap.Config config) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-601372594")) {
            return (DecodeFormat) iSurgeon.surgeon$dispatch("-601372594", new Object[]{this, requestParams, config});
        }
        if (!TextUtils.isEmpty(requestParams.L()) && requestParams.L().endsWith(".gif")) {
            return DecodeFormat.PREFER_ARGB_8888;
        }
        boolean z10 = sh0.i.b;
        Bitmap.Config config2 = this.f16783n;
        if (z10) {
            if (config == null) {
                config = config2;
            }
            return config == Bitmap.Config.RGB_565 ? DecodeFormat.PREFER_RGB_565 : DecodeFormat.PREFER_ARGB_8888;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-831239917")) {
            return (DecodeFormat) iSurgeon2.surgeon$dispatch("-831239917", new Object[]{this, config});
        }
        if (config == null || config.ordinal() < config2.ordinal()) {
            config = config2;
        }
        return config == Bitmap.Config.ARGB_8888 ? DecodeFormat.PREFER_ARGB_8888 : DecodeFormat.PREFER_RGB_565;
    }

    public final com.bumptech.glide.i<Drawable> y(Context context, String str, RequestParams requestParams) {
        int[] iArrA;
        int iH = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-693549319")) {
            return (com.bumptech.glide.i) iSurgeon.surgeon$dispatch("-693549319", new Object[]{this, context, str, requestParams});
        }
        if (context == null) {
            context = this.f16770a;
        }
        if (requestParams == null) {
            requestParams = RequestParams.p();
        }
        F(context, requestParams);
        if (!TextUtils.isEmpty(str) && requestParams.c0()) {
            return A(context).o(Uri.fromFile(new File(str)));
        }
        if (TextUtils.isEmpty(str) || str.startsWith("/") || (!TextUtils.isEmpty(str) && str.startsWith("android.resource://"))) {
            return A(context).r(str);
        }
        if (!TextUtils.isEmpty(str) && str.startsWith("data:image")) {
            return A(context).r(str);
        }
        com.bumptech.glide.j jVarA = A(context);
        requestParams.b();
        if (requestParams.M() != null) {
            iH = requestParams.M().h();
            iArrA = UrlInfo.f7950i.a();
        } else {
            iArrA = null;
        }
        return jVarA.q(new ye.d(str).s().w(requestParams.M0()).x(iH).q(iArrA).r(requestParams.t()).u(requestParams.D0()).k(requestParams.x()).n(requestParams.j0()).j(requestParams.S()).t().h(requestParams.q()).p(requestParams.I()).m(requestParams.A()).v(requestParams.L0()).o(requestParams.F()).g(requestParams.N())).H(requestParams.f7944x);
    }

    public final Priority z(RequestParams requestParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1104897884")) {
            return (Priority) iSurgeon.surgeon$dispatch("-1104897884", new Object[]{this, requestParams});
        }
        Priority priority = Priority.NORMAL;
        if (requestParams != null) {
            if (requestParams.m0() == RequestParams.Priority.IMMEDIATE) {
                return Priority.IMMEDIATE;
            }
            if (requestParams.m0() == RequestParams.Priority.HIGH) {
                return Priority.HIGH;
            }
            if (requestParams.m0() == RequestParams.Priority.LOW) {
                return Priority.LOW;
            }
        }
        return priority;
    }
}
