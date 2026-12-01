package t20;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.aliexpress.android.galaxy.common.model.GalaxyTemplate;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.taobao.android.ultron.datamodel.IDMContext;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface a extends IDMContext {
    @NonNull
    String a(IGalaxyComponent iGalaxyComponent);

    @Nullable
    List<GalaxyTemplate> b();

    @Nullable
    List<IGalaxyComponent> c();
}
