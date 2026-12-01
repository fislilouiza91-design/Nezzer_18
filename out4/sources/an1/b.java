package an1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.lazada.msg.ui.component.messageflow.cmd.content.action.ReqInfo;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface b {

    public interface a<T> {
        void a(@NonNull Exception exc, @Nullable oo1.b bVar);

        void b(@Nullable Object obj, @Nullable oo1.b bVar);
    }

    void a(@NonNull ReqInfo reqInfo, @Nullable Map map, @Nullable oo1.b bVar, @Nullable d dVar);
}
