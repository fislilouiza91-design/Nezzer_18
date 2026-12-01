package ef1;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d<T> implements i<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f52175b;

    @SafeVarargs
    public d(@NonNull i<T>... iVarArr) {
        if (iVarArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.f52175b = Arrays.asList(iVarArr);
    }

    @Override // ef1.i
    @NonNull
    public final s<T> a(@NonNull Context context, @NonNull s<T> sVar, int i12, int i13) {
        Iterator it = this.f52175b.iterator();
        s<T> sVar2 = sVar;
        while (it.hasNext()) {
            s<T> sVarA = ((i) it.next()).a(context, sVar2, i12, i13);
            if (sVar2 != null && !sVar2.equals(sVar) && !sVar2.equals(sVarA)) {
                sVar2.recycle();
            }
            sVar2 = sVarA;
        }
        return sVar2;
    }

    @Override // ef1.c
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f52175b.equals(((d) obj).f52175b);
        }
        return false;
    }

    @Override // ef1.c
    public final int hashCode() {
        return this.f52175b.hashCode();
    }

    @Override // ef1.c
    public final void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        Iterator it = this.f52175b.iterator();
        while (it.hasNext()) {
            ((i) it.next()).updateDiskCacheKey(messageDigest);
        }
    }

    public d(@NonNull ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            this.f52175b = arrayList;
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }
}
