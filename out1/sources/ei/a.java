package ei;

import androidx.annotation.Nullable;
import com.taobao.orange.OrangeConfig;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f13205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public List f13206b;

    public final void a() {
        this.f13205a = OrangeConfig.getInstance().getConfig("umbrella_trace", "UMUniformErrorReport", "taobao.buy,buy");
        this.f13206b = null;
    }
}
