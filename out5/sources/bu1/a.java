package bu1;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.Properties;
import kotlin.jvm.internal.i;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public static long a;

    @Nullable
    public static Boolean b;

    /* JADX INFO: renamed from: bu1.a$a, reason: collision with other inner class name */
    public static final class C0003a {
        public static void a(boolean z, @NotNull String topic, int i, @NotNull byte[] data, long j) {
            String string;
            LoginInfo loginInfoC;
            i.f(topic, "topic");
            i.f(data, "data");
            if (a.b == null) {
                a.b = Boolean.valueOf(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("live_powermsg_track", "track_disable", "false")));
            }
            Boolean bool = a.b;
            if ((bool != null ? bool.booleanValue() : true) || !z) {
                return;
            }
            Properties properties = new Properties();
            properties.put("topic", topic);
            properties.put("type", Integer.valueOf(i));
            if (!j61.a.b().k() || (loginInfoC = j61.a.b().c()) == null || (string = Long.valueOf(loginInfoC.memberSeq).toString()) == null) {
                string = "null";
            }
            properties.put("memberSeq", string);
            properties.put("msg_timestamp", Long.valueOf(j));
            properties.put("register_timestamp", Long.valueOf(a.a));
            properties.put("info", new String(data, d.b));
            properties.put("upload_all", Boolean.FALSE);
            ke.i.d("PowerMessage_event", properties);
        }
    }
}
