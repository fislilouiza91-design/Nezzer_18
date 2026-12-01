package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.manager.p;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.SingleRequest;
import com.taobao.accs.data.Message;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import uf1.l;
import uf1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class i<TranscodeType> extends com.bumptech.glide.request.a<i<TranscodeType>> {
    public static final com.bumptech.glide.request.g J = new com.bumptech.glide.request.g().f(com.bumptech.glide.load.engine.i.b).A(Priority.LOW).H(true);
    public final e A;

    @NonNull
    public k<?, ? super TranscodeType> B;

    @Nullable
    public Object C;

    @Nullable
    public ArrayList D;

    @Nullable
    public i<TranscodeType> E;

    @Nullable
    public i<TranscodeType> F;
    public boolean G;
    public boolean H;
    public boolean I;
    public final Context w;
    public final j x;
    public final Class<TranscodeType> y;
    public final Glide z;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Priority.values().length];
            b = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    public i(@NonNull Glide glide, j jVar, Class<TranscodeType> cls, Context context) {
        com.bumptech.glide.request.g gVar;
        this.G = true;
        this.z = glide;
        this.x = jVar;
        this.y = cls;
        this.w = context;
        Map<Class<?>, k<?, ?>> map = jVar.a.getGlideContext().f;
        k value = map.get(cls);
        if (value == null) {
            for (Map.Entry<Class<?>, k<?, ?>> entry : map.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    value = entry.getValue();
                }
            }
        }
        this.B = value == null ? e.k : value;
        this.A = glide.getGlideContext();
        Iterator<com.bumptech.glide.request.f<Object>> it = jVar.i.iterator();
        while (it.hasNext()) {
            O((com.bumptech.glide.request.f) it.next());
        }
        synchronized (jVar) {
            gVar = jVar.j;
        }
        a(gVar);
    }

    @NonNull
    @CheckResult
    public i<TranscodeType> O(@Nullable com.bumptech.glide.request.f<TranscodeType> fVar) {
        if (this.s) {
            return clone().O(fVar);
        }
        if (fVar != null) {
            if (this.D == null) {
                this.D = new ArrayList();
            }
            this.D.add(fVar);
        }
        D();
        return this;
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public i<TranscodeType> a(@NonNull com.bumptech.glide.request.a<?> aVar) {
        l.b(aVar);
        return (i) super.a(aVar);
    }

    public final i<TranscodeType> Q(i<TranscodeType> iVar) {
        PackageInfo packageInfo;
        Context context = this.w;
        i<TranscodeType> iVarI = iVar.I(context.getTheme());
        ConcurrentHashMap concurrentHashMap = tf1.b.a;
        String packageName = context.getPackageName();
        ConcurrentHashMap concurrentHashMap2 = tf1.b.a;
        ef1.c cVar = (ef1.c) concurrentHashMap2.get(packageName);
        if (cVar == null) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
                context.getPackageName();
                packageInfo = null;
            }
            tf1.d dVar = new tf1.d(packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString());
            ef1.c cVar2 = (ef1.c) concurrentHashMap2.putIfAbsent(packageName, dVar);
            cVar = cVar2 == null ? dVar : cVar2;
        }
        return iVarI.G(new tf1.a(context.getResources().getConfiguration().uiMode & 48, cVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final com.bumptech.glide.request.d R(Object obj, rf1.j jVar, @Nullable com.bumptech.glide.request.e eVar, @Nullable RequestCoordinator requestCoordinator, k kVar, Priority priority, int i, int i2, com.bumptech.glide.request.a aVar, Executor executor) {
        RequestCoordinator requestCoordinator2;
        RequestCoordinator bVar;
        com.bumptech.glide.request.a aVar2;
        com.bumptech.glide.request.d singleRequest;
        Priority priority2;
        if (this.F != null) {
            bVar = new com.bumptech.glide.request.b(obj, requestCoordinator);
            requestCoordinator2 = bVar;
        } else {
            requestCoordinator2 = null;
            bVar = requestCoordinator;
        }
        i<TranscodeType> iVar = this.E;
        if (iVar == null) {
            Object obj2 = this.C;
            ArrayList arrayList = this.D;
            e eVar2 = this.A;
            aVar2 = aVar;
            singleRequest = new SingleRequest(this.w, eVar2, obj, obj2, this.y, aVar2, i, i2, priority, jVar, eVar, arrayList, bVar, eVar2.g, kVar.a, executor);
        } else {
            if (this.I) {
                throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
            }
            k kVar2 = iVar.G ? kVar : iVar.B;
            if (com.bumptech.glide.request.a.n(iVar.a, 8)) {
                priority2 = this.E.c;
            } else {
                int i3 = a.b[priority.ordinal()];
                if (i3 == 1) {
                    priority2 = Priority.NORMAL;
                } else if (i3 == 2) {
                    priority2 = Priority.HIGH;
                } else {
                    if (i3 != 3 && i3 != 4) {
                        throw new IllegalArgumentException("unknown priority: " + this.c);
                    }
                    priority2 = Priority.IMMEDIATE;
                }
            }
            Priority priority3 = priority2;
            i<TranscodeType> iVar2 = this.E;
            int i4 = iVar2.j;
            int i5 = iVar2.i;
            if (m.i(i, i2)) {
                i<TranscodeType> iVar3 = this.E;
                if (!m.i(iVar3.j, iVar3.i)) {
                    i4 = aVar.j;
                    i5 = aVar.i;
                }
            }
            int i6 = i5;
            int i7 = i4;
            com.bumptech.glide.request.i iVar4 = new com.bumptech.glide.request.i(obj, bVar);
            Object obj3 = this.C;
            ArrayList arrayList2 = this.D;
            e eVar3 = this.A;
            SingleRequest singleRequest2 = new SingleRequest(this.w, eVar3, obj, obj3, this.y, aVar, i, i2, priority, jVar, eVar, arrayList2, iVar4, eVar3.g, kVar.a, executor);
            this.I = true;
            i<TranscodeType> iVar5 = this.E;
            com.bumptech.glide.request.d dVarR = iVar5.R(obj, jVar, eVar, iVar4, kVar2, priority3, i7, i6, iVar5, executor);
            this.I = false;
            iVar4.c = singleRequest2;
            iVar4.d = dVarR;
            aVar2 = aVar;
            singleRequest = iVar4;
        }
        if (requestCoordinator2 == null) {
            return singleRequest;
        }
        i<TranscodeType> iVar6 = this.F;
        int i8 = iVar6.j;
        int i9 = iVar6.i;
        if (m.i(i, i2)) {
            i<TranscodeType> iVar7 = this.F;
            if (!m.i(iVar7.j, iVar7.i)) {
                i8 = aVar2.j;
                i9 = aVar2.i;
            }
        }
        int i10 = i9;
        i<TranscodeType> iVar8 = this.F;
        com.bumptech.glide.request.b bVar2 = requestCoordinator2;
        com.bumptech.glide.request.d dVarR2 = iVar8.R(obj, jVar, eVar, bVar2, iVar8.B, iVar8.c, i8, i10, iVar8, executor);
        bVar2.c = singleRequest;
        bVar2.d = dVarR2;
        return bVar2;
    }

    @Override // com.bumptech.glide.request.a
    @CheckResult
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public i<TranscodeType> clone() {
        i<TranscodeType> iVar = (i) super.clone();
        iVar.B = iVar.B.clone();
        if (iVar.D != null) {
            iVar.D = new ArrayList(iVar.D);
        }
        i<TranscodeType> iVar2 = iVar.E;
        if (iVar2 != null) {
            iVar.E = iVar2.clone();
        }
        i<TranscodeType> iVar3 = iVar.F;
        if (iVar3 != null) {
            iVar.F = iVar3.clone();
        }
        return iVar;
    }

    @NonNull
    @CheckResult
    public i<File> T() {
        return new i(this).a(J);
    }

    @NonNull
    public final rf1.k<ImageView, TranscodeType> U(@NonNull ImageView imageView) {
        com.bumptech.glide.request.a aVarQ;
        rf1.k<ImageView, TranscodeType> fVar;
        m.a();
        l.b(imageView);
        if (!com.bumptech.glide.request.a.n(this.a, Message.FLAG_RET) && this.m && imageView.getScaleType() != null) {
            switch (a.a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarQ = clone().q();
                    break;
                case 2:
                    aVarQ = clone().t();
                    break;
                case 3:
                case 4:
                case 5:
                    aVarQ = clone().u();
                    break;
                case 6:
                    aVarQ = clone().t();
                    break;
                default:
                    aVarQ = this;
                    break;
            }
        } else {
            aVarQ = this;
        }
        this.A.c.getClass();
        Class<TranscodeType> cls = this.y;
        if (Bitmap.class.equals(cls)) {
            fVar = new rf1.c(imageView);
        } else {
            if (!Drawable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
            }
            fVar = new rf1.f(imageView);
        }
        V(fVar, null, aVarQ, uf1.e.a);
        return fVar;
    }

    public final void V(@NonNull rf1.j jVar, @Nullable com.bumptech.glide.request.e eVar, com.bumptech.glide.request.a aVar, Executor executor) {
        l.b(jVar);
        if (!this.H) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        com.bumptech.glide.request.d dVarR = R(new Object(), jVar, eVar, null, this.B, aVar.c, aVar.j, aVar.i, aVar, executor);
        com.bumptech.glide.request.d dVarG = jVar.g();
        if (dVarR.h(dVarG) && (aVar.h || !dVarG.f())) {
            l.c(dVarG, "Argument must not be null");
            if (dVarG.isRunning()) {
                return;
            }
            dVarG.begin();
            return;
        }
        this.x.m(jVar);
        jVar.i(dVarR);
        j jVar2 = this.x;
        synchronized (jVar2) {
            jVar2.f.a.add(jVar);
            p pVar = jVar2.d;
            pVar.a.add(dVarR);
            if (pVar.c) {
                dVarR.j();
                pVar.b.add(dVarR);
            } else {
                dVarR.begin();
            }
        }
    }

    @NonNull
    @CheckResult
    public i<TranscodeType> W(@Nullable com.bumptech.glide.request.f<TranscodeType> fVar) {
        if (this.s) {
            return clone().W(fVar);
        }
        this.D = null;
        return O(fVar);
    }

    @NonNull
    @CheckResult
    public i<TranscodeType> X(@Nullable Uri uri) {
        i<TranscodeType> iVarC0 = c0(uri);
        return (uri == null || !"android.resource".equals(uri.getScheme())) ? iVarC0 : Q(iVarC0);
    }

    @NonNull
    @CheckResult
    public i<TranscodeType> Y(@Nullable @DrawableRes @RawRes Integer num) {
        return Q(c0(num));
    }

    @NonNull
    @CheckResult
    public i<TranscodeType> Z(@Nullable Object obj) {
        return c0(obj);
    }

    @NonNull
    @CheckResult
    public i<TranscodeType> a0(@Nullable String str) {
        return c0(str);
    }

    @NonNull
    @CheckResult
    public i<TranscodeType> b0(@Nullable byte[] bArr) {
        i<TranscodeType> iVarC0 = c0(bArr);
        if (!com.bumptech.glide.request.a.n(iVarC0.a, 4)) {
            iVarC0 = iVarC0.a(new com.bumptech.glide.request.g().f(com.bumptech.glide.load.engine.i.a));
        }
        if (com.bumptech.glide.request.a.n(iVarC0.a, 256)) {
            return iVarC0;
        }
        if (com.bumptech.glide.request.g.w == null) {
            com.bumptech.glide.request.g.w = new com.bumptech.glide.request.g().H(true).b();
        }
        return iVarC0.a(com.bumptech.glide.request.g.w);
    }

    @NonNull
    public final i<TranscodeType> c0(@Nullable Object obj) {
        if (this.s) {
            return clone().c0(obj);
        }
        this.C = obj;
        this.H = true;
        D();
        return this;
    }

    @NonNull
    public final com.bumptech.glide.request.e d0(int i, int i2) {
        com.bumptech.glide.request.e eVar = new com.bumptech.glide.request.e(i, i2);
        V(eVar, eVar, this, uf1.e.b);
        return eVar;
    }

    @NonNull
    @CheckResult
    public i<TranscodeType> e0(@Nullable i<TranscodeType> iVar) {
        if (this.s) {
            return clone().e0(iVar);
        }
        this.E = iVar;
        D();
        return this;
    }

    @Override // com.bumptech.glide.request.a
    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (super.equals(iVar)) {
            return Objects.equals(this.y, iVar.y) && this.B.equals(iVar.B) && Objects.equals(this.C, iVar.C) && Objects.equals(this.D, iVar.D) && Objects.equals(this.E, iVar.E) && Objects.equals(this.F, iVar.F) && this.G == iVar.G && this.H == iVar.H;
        }
        return false;
    }

    @NonNull
    @CheckResult
    public i<TranscodeType> f0(@NonNull k<?, ? super TranscodeType> kVar) {
        if (this.s) {
            return clone().f0(kVar);
        }
        this.B = kVar;
        this.G = false;
        D();
        return this;
    }

    @Override // com.bumptech.glide.request.a
    public final int hashCode() {
        return m.g(this.H ? 1 : 0, m.g(this.G ? 1 : 0, m.h(m.h(m.h(m.h(m.h(m.h(m.h(super.hashCode(), this.y), this.B), this.C), this.D), this.E), this.F), null)));
    }

    @SuppressLint({"CheckResult"})
    public i(i iVar) {
        this(iVar.z, iVar.x, File.class, iVar.w);
        this.C = iVar.C;
        this.H = iVar.H;
        a(iVar);
    }
}
