package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q<Data, ResourceType, Transcode> {
    public final vf1.a.c a;
    public final List<? extends h<Data, ResourceType, Transcode>> b;
    public final String c;

    public q(Class cls, Class cls2, Class cls3, List list, vf1.a.c cVar) {
        this.a = cVar;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.b = list;
        this.c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final s a(int i, int i2, com.bumptech.glide.load.data.e eVar, DecodeJob.b bVar, @NonNull ef1.f fVar) throws GlideException {
        vf1.a.c cVar = this.a;
        List list = (List) cVar.acquire();
        try {
            List<? extends h<Data, ResourceType, Transcode>> list2 = this.b;
            int size = list2.size();
            s sVarA = null;
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    sVarA = list2.get(i3).a(i, i2, eVar, bVar, fVar);
                } catch (GlideException e) {
                    list.add(e);
                }
                if (sVarA != null) {
                    break;
                }
            }
            if (sVarA != null) {
                cVar.a(list);
                return sVarA;
            }
            throw new GlideException(this.c, new ArrayList(list));
        } catch (Throwable th) {
            cVar.a(list);
            throw th;
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.b.toArray()) + '}';
    }
}
