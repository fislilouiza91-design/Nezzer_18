package wo1;

import androidx.annotation.NonNull;
import com.lazada.msg.ui.data.model.ActionResult;
import com.taobao.message.kit.network.Request;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends Request {

    @NonNull
    public final Class<?> a;

    public a(@NonNull String str) {
        super(str);
        this.a = ActionResult.class;
    }

    public a(@NonNull String str, @NonNull Class cls, @NonNull String str2) {
        super(str, str2);
        this.a = cls;
    }
}
