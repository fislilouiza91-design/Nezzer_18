package okhttp3.internal.cache;

import com.taobao.powermsg.common.protocol.MsgSubType;
import kotlin.jvm.internal.i;
import okhttp3.d0;
import okhttp3.s;
import okhttp3.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {

    @Nullable
    public final y a;

    @Nullable
    public final d0 b;

    public static final class a {
        /* JADX WARN: Code duplicated, block: B:24:0x0033  */
        /* JADX WARN: Code duplicated, block: B:27:0x003e  */
        public static boolean a(@NotNull y request, @NotNull d0 d0Var) {
            String strA;
            i.f(request, "request");
            int i = d0Var.e;
            if (i != 200 && i != 410 && i != 414 && i != 501 && i != 203 && i != 204) {
                if (i == 307) {
                    strA = d0Var.g.a("Expires");
                    if (strA == null) {
                        strA = null;
                    }
                    if (strA == null && d0Var.f().c == -1 && !d0Var.f().f && !d0Var.f().e) {
                        return false;
                    }
                } else if (i != 308 && i != 404 && i != 405) {
                    switch (i) {
                        case 300:
                        case MsgSubType.addBlackList /* 301 */:
                            break;
                        case MsgSubType.removeBlackList /* 302 */:
                            strA = d0Var.g.a("Expires");
                            if (strA == null) {
                                strA = null;
                            }
                            if (strA == null) {
                                return false;
                            }
                            break;
                        default:
                            return false;
                    }
                }
            }
            if (d0Var.f().b) {
                return false;
            }
            okhttp3.e eVarA = request.a;
            if (eVarA == null) {
                okhttp3.e.b bVar = okhttp3.e.n;
                s sVar = request.d;
                bVar.getClass();
                eVarA = okhttp3.e.b.a(sVar);
                request.a = eVarA;
            }
            return !eVarA.b;
        }
    }

    public c(@Nullable y yVar, @Nullable d0 d0Var) {
        this.a = yVar;
        this.b = d0Var;
    }
}
