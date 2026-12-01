package mu1;

import com.taobao.message.msgboxtree.ErrorCode;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public static final HashSet<String> a;

    static {
        HashSet<String> hashSet = new HashSet<>();
        a = hashSet;
        s6.a.b(hashSet, "30000", "30001", "30002", "30003");
        s6.a.b(hashSet, "30004", "30005", "30006", "30007");
        s6.a.b(hashSet, "30008", "30009", "30010", ErrorCode.LIST_VIRTUAL_NODE);
        hashSet.add(ErrorCode.MESSAGE_PARSE_ERROR);
    }
}
