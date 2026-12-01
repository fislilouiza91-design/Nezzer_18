package pt;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.alibaba.arch.h;
import com.alibaba.fastjson.JSONObject;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface g<T> {
    void a();

    @NotNull
    LiveData<Boolean> b();

    @NotNull
    LiveData<h> c();

    @NotNull
    d0 d();

    void e();

    @NotNull
    d0 g();

    @NotNull
    LiveData<T> getBody();

    @NotNull
    LiveData<h> getState();

    @NotNull
    LiveData<Boolean> h();

    @NotNull
    LiveData<JSONObject> i();

    @NotNull
    LiveData<List<T>> j();
}
