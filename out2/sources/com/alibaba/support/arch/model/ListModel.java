package com.alibaba.support.arch.model;

import com.alibaba.support.arch.model.Model;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ListModel<T extends Model> extends Model {
    private List<T> mModels = new ArrayList();

    public void addModel(T t) {
        if (t != null) {
            this.mModels.add(t);
        }
    }

    public List<T> getModels() {
        return this.mModels;
    }

    public void removeModel(T t) {
        if (t != null) {
            this.mModels.remove(t);
        }
    }
}
