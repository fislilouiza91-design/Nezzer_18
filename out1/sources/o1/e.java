package o1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat$FontRequestCallback;
import androidx.core.util.Consumer;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f14922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.collection.f<String, Typeface> f14923b;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static class a extends FontsContractCompat$FontRequestCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public androidx.core.content.res.a.e f14924a;
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            f14922a = new j();
        } else if (i10 >= 28) {
            f14922a = new i();
        } else if (i10 >= 26) {
            f14922a = new h();
        } else if (i10 < 24 || g.f14932d == null) {
            f14922a = new f();
        } else {
            f14922a = new g();
        }
        f14923b = new androidx.collection.f<>(16);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static Typeface a(@NonNull Context context, @NonNull FontResourcesParserCompat.b bVar, @NonNull Resources resources, int i10, @Nullable String str, int i11, int i12, @Nullable androidx.core.content.res.a.e eVar, boolean z10) {
        Typeface typefaceCreate;
        Typeface typeface = null;
        if (bVar instanceof FontResourcesParserCompat.e) {
            FontResourcesParserCompat.e eVar2 = (FontResourcesParserCompat.e) bVar;
            String str2 = eVar2.f1826d;
            boolean z11 = false;
            if (str2 == null || str2.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                if (eVar != null) {
                    eVar.callbackSuccessAsync(typefaceCreate, null);
                }
                return typefaceCreate;
            }
            if (!z10 ? eVar == null : eVar2.f1825c == 0) {
                z11 = true;
            }
            int i13 = z10 ? eVar2.f1824b : -1;
            Handler handler = androidx.core.content.res.a.e.getHandler(null);
            a aVar = new a();
            aVar.f14924a = eVar;
            t1.f fVar = eVar2.f1823a;
            t1.c cVar = new t1.c(aVar, handler);
            if (z11) {
                androidx.collection.f<String, Typeface> fVar2 = t1.k.f15956a;
                String str3 = fVar.f15945e + "-" + i12;
                Typeface typeface2 = t1.k.f15956a.get(str3);
                if (typeface2 != null) {
                    handler.post(new t1.a(aVar, typeface2));
                    typeface = typeface2;
                } else if (i13 == -1) {
                    t1.k.a aVarA = t1.k.a(str3, context, fVar, i12);
                    cVar.a(aVarA);
                    typeface = aVarA.f15960a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    t1.k.a aVar2 = (t1.k.a) t1.k.f15957b.submit(new t1.g(str3, context, fVar, i12)).get(i13, TimeUnit.MILLISECONDS);
                                    cVar.a(aVar2);
                                    typeface = aVar2.f15960a;
                                } catch (TimeoutException unused) {
                                    throw new InterruptedException("timeout");
                                }
                            } catch (InterruptedException e10) {
                                throw e10;
                            }
                        } catch (ExecutionException e11) {
                            throw new RuntimeException(e11);
                        }
                    } catch (InterruptedException unused2) {
                        cVar.f15939b.post(new t1.b(cVar.f15938a, -3));
                    }
                }
            } else {
                androidx.collection.f<String, Typeface> fVar3 = t1.k.f15956a;
                String str4 = fVar.f15945e + "-" + i12;
                Typeface typeface3 = t1.k.f15956a.get(str4);
                if (typeface3 != null) {
                    handler.post(new t1.a(aVar, typeface3));
                    typeface = typeface3;
                } else {
                    t1.h hVar = new t1.h(cVar);
                    synchronized (t1.k.f15958c) {
                        try {
                            androidx.collection.h<String, ArrayList<Consumer<t1.k.a>>> hVar2 = t1.k.f15959d;
                            ArrayList<Consumer<t1.k.a>> arrayList = hVar2.get(str4);
                            if (arrayList != null) {
                                arrayList.add(hVar);
                            } else {
                                ArrayList<Consumer<t1.k.a>> arrayList2 = new ArrayList<>();
                                arrayList2.add(hVar);
                                hVar2.put(str4, arrayList2);
                                t1.i iVar = new t1.i(str4, context, fVar, i12);
                                ThreadPoolExecutor threadPoolExecutor = t1.k.f15957b;
                                t1.j jVar = new t1.j(str4);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                t1.o oVar = new t1.o();
                                oVar.f15970a = iVar;
                                oVar.f15971b = jVar;
                                oVar.f15972c = handler2;
                                threadPoolExecutor.execute(oVar);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
        } else {
            Typeface typefaceA = f14922a.a(context, (FontResourcesParserCompat.c) bVar, resources, i12);
            if (eVar != null) {
                if (typefaceA != null) {
                    eVar.callbackSuccessAsync(typefaceA, null);
                } else {
                    eVar.callbackFailAsync(-3, null);
                }
            }
            typeface = typefaceA;
        }
        if (typeface != null) {
            f14923b.put(b(resources, i10, str, i11, i12), typeface);
        }
        return typeface;
    }

    public static String b(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + '-' + str + '-' + i11 + '-' + i10 + '-' + i12;
    }
}
