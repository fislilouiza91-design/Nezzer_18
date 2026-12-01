package t1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.core.util.Consumer;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.collection.f<String, Typeface> f15956a = new androidx.collection.f<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f15957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f15958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("LOCK")
    public static final androidx.collection.h<String, ArrayList<Consumer<a>>> f15959d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new n());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f15957b = threadPoolExecutor;
        f15958c = new Object();
        f15959d = new androidx.collection.h<>();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e A[EDGE_INSN: B:10:0x001e->B:24:0x003b BREAK  A[LOOP:0: B:17:0x002b->B:23:0x0038]] */
    @NonNull
    public static a a(@NonNull String str, @NonNull Context context, @NonNull f fVar, int i10) {
        androidx.collection.f<String, Typeface> fVar2 = f15956a;
        Typeface typeface = fVar2.get(str);
        if (typeface != null) {
            return new a(typeface);
        }
        try {
            l lVarA = e.a(context, fVar);
            int i11 = 1;
            m[] mVarArr = lVarA.f15963b;
            int i12 = lVarA.f15962a;
            if (i12 != 0) {
                if (i12 != 1) {
                    i11 = -3;
                    break;
                }
                i11 = -2;
            } else if (mVarArr != null && mVarArr.length != 0) {
                i11 = 0;
                for (m mVar : mVarArr) {
                    int i13 = mVar.f15968e;
                    if (i13 != 0) {
                        if (i13 >= 0) {
                            i11 = i13;
                            break;
                        }
                        i11 = -3;
                        break;
                    }
                }
            }
            if (i11 != 0) {
                return new a(i11);
            }
            Typeface typefaceB = o1.e.f14922a.b(context, mVarArr, i10);
            if (typefaceB == null) {
                return new a(-3);
            }
            fVar2.put(str, typefaceB);
            return new a(typefaceB);
        } catch (PackageManager.NameNotFoundException unused) {
            return new a(-1);
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Typeface f15960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f15961b;

        public a(int i10) {
            this.f15960a = null;
            this.f15961b = i10;
        }

        @SuppressLint({"WrongConstant"})
        public a(@NonNull Typeface typeface) {
            this.f15960a = typeface;
            this.f15961b = 0;
        }
    }
}
