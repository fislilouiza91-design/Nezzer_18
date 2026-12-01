package com.aliexpress.anc.core.container.vm;

import androidx.lifecycle.LiveData;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface o {
    void A(@Nullable com.aliexpress.anc.core.container.l.a aVar);

    @NotNull
    LiveData<List<IAncItemModel>> H();

    @NotNull
    LiveData<List<IAncItemModel>> L();

    @NotNull
    LiveData<Boolean> b();

    @NotNull
    LiveData<com.alibaba.arch.h> c();

    @NotNull
    LiveData<List<List<IAncItemModel>>> g0();

    @NotNull
    LiveData<com.alibaba.arch.h> getState();

    @NotNull
    LiveData<Boolean> h();

    @NotNull
    LiveData<JSONObject> i();

    void l0(@Nullable ANCContainerView.i iVar);

    @NotNull
    LiveData<List<IAncItemModel>> n();
}
