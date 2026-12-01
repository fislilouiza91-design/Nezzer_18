package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.data.d;
import ef1.c;
import ef1.f;
import java.util.Collections;
import java.util.List;
import uf1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface ModelLoader<Model, Data> {

    public static class LoadData<Data> {
        public final List<c> alternateKeys;
        public final d<Data> fetcher;
        public final c sourceKey;

        public LoadData(@NonNull c cVar, @NonNull d<Data> dVar) {
            this(cVar, Collections.EMPTY_LIST, dVar);
        }

        public LoadData(@NonNull c cVar, @NonNull List<c> list, @NonNull d<Data> dVar) {
            l.c(cVar, "Argument must not be null");
            this.sourceKey = cVar;
            l.c(list, "Argument must not be null");
            this.alternateKeys = list;
            l.c(dVar, "Argument must not be null");
            this.fetcher = dVar;
        }
    }

    @Nullable
    LoadData<Data> buildLoadData(@NonNull Model model, int i12, int i13, @NonNull f fVar);

    boolean handles(@NonNull Model model);
}
