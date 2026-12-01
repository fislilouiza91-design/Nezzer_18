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
    public static final androidx.collection.f<String, Typeface> f68697a = new androidx.collection.f<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f68698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f68699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("LOCK")
    public static final androidx.collection.h<String, ArrayList<Consumer<a>>> f68700d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new n());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f68698b = threadPoolExecutor;
        f68699c = new Object();
        f68700d = new androidx.collection.h<>();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e A[EDGE_INSN: B:10:0x001e->B:24:0x003b BREAK  A[LOOP:0: B:17:0x002b->B:23:0x0038]] */
    @NonNull
    public static a a(@NonNull String str, @NonNull Context context, @NonNull f fVar, int i12) {
        androidx.collection.f<String, Typeface> fVar2 = f68697a;
        Typeface typeface = fVar2.get(str);
        if (typeface != null) {
            return new a(typeface);
        }
        try {
            l lVarA = e.a(context, fVar);
            int i13 = 1;
            m[] mVarArr = lVarA.f68704b;
            int i14 = lVarA.f68703a;
            if (i14 != 0) {
                if (i14 != 1) {
                    i13 = -3;
                    break;
                }
                i13 = -2;
            } else if (mVarArr != null && mVarArr.length != 0) {
                i13 = 0;
                for (m mVar : mVarArr) {
                    int i15 = mVar.f68709e;
                    if (i15 != 0) {
                        if (i15 >= 0) {
                            i13 = i15;
                            break;
                        }
                        i13 = -3;
                        break;
                    }
                }
            }
            if (i13 != 0) {
                return new a(i13);
            }
            Typeface typefaceB = o1.e.f63601a.b(context, mVarArr, i12);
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
        public final Typeface f68701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f68702b;

        public a(int i12) {
            this.f68701a = null;
            this.f68702b = i12;
        }

        @SuppressLint({"WrongConstant"})
        public a(@NonNull Typeface typeface) {
            this.f68701a = typeface;
            this.f68702b = 0;
        }
    }
}
