package zf;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.aliexpresshd.data.model.AgooPushMessage;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageBody;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageRecallInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Calendar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f17461a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f17462b;

        public a(String str, int i10) {
            this.f17461a = str;
            this.f17462b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1753261626")) {
                iSurgeon.surgeon$dispatch("1753261626", new Object[]{this});
            } else {
                k.f(this.f17462b, this.f17461a);
            }
        }
    }

    public static final class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f17463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f17464b;

        public b(String str, int i10) {
            this.f17463a = str;
            this.f17464b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1861647300")) {
                iSurgeon.surgeon$dispatch("-1861647300", new Object[]{this});
            } else {
                k.e(this.f17464b, this.f17463a);
            }
        }
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "758737586")) {
            iSurgeon.surgeon$dispatch("758737586", new Object[0]);
        } else {
            k.a(c(2));
        }
    }

    public static AgooPushMessage b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1929605452") ? (AgooPushMessage) iSurgeon.surgeon$dispatch("-1929605452", new Object[0]) : k.b(c(0));
    }

    public static long c(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-752251323")) {
            return ((Long) iSurgeon.surgeon$dispatch("-752251323", new Object[]{Integer.valueOf(i10)})).longValue();
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (i10 != 0) {
            calendar.add(5, -i10);
        }
        return calendar.getTimeInMillis();
    }

    public static void d(@NonNull AgooPushMessage agooPushMessage) {
        int priority;
        AgooPushMessageRecallInfo agooPushMessageRecallInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-418294603")) {
            iSurgeon.surgeon$dispatch("-418294603", new Object[]{agooPushMessage});
            return;
        }
        if (agooPushMessage.getRecallInfo() == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-895513948")) {
                agooPushMessageRecallInfo = (AgooPushMessageRecallInfo) iSurgeon2.surgeon$dispatch("-895513948", new Object[]{agooPushMessage});
            } else {
                AgooPushMessageRecallInfo agooPushMessageRecallInfo2 = new AgooPushMessageRecallInfo();
                agooPushMessageRecallInfo2.setReceiveTime(System.currentTimeMillis());
                AgooPushMessageBody body = agooPushMessage.getBody();
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "670438533")) {
                    priority = ((Integer) iSurgeon3.surgeon$dispatch("670438533", new Object[]{body})).intValue();
                } else {
                    priority = (body == null || body.getExts() == null) ? 0 : body.getExts().getPriority();
                }
                agooPushMessageRecallInfo2.setPriority(priority);
                agooPushMessageRecallInfo2.setStatus(0);
                agooPushMessageRecallInfo = agooPushMessageRecallInfo2;
            }
            agooPushMessage.setRecallInfo(agooPushMessageRecallInfo);
        }
    }

    public static void e(AgooPushMessage agooPushMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-625683305")) {
            iSurgeon.surgeon$dispatch("-625683305", new Object[]{agooPushMessage});
        } else {
            if (agooPushMessage == null || TextUtils.isEmpty(agooPushMessage.getMessageId())) {
                return;
            }
            d(agooPushMessage);
            k.c(agooPushMessage);
        }
    }

    public static void f(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1178943967")) {
            iSurgeon.surgeon$dispatch("-1178943967", new Object[]{str, Boolean.TRUE});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            uf.a.a(new j(str));
        }
    }

    public static void g(int i10, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1338058234")) {
            iSurgeon.surgeon$dispatch("-1338058234", new Object[]{str, Integer.valueOf(i10)});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            uf.a.a(new b(str, i10));
        }
    }

    public static void h(@NonNull AgooPushMessage agooPushMessage, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1383397757")) {
            iSurgeon.surgeon$dispatch("-1383397757", new Object[]{agooPushMessage, Integer.valueOf(i10)});
            return;
        }
        d(agooPushMessage);
        agooPushMessage.getRecallInfo().setStatus(i10);
        k.d(agooPushMessage);
    }

    public static void i(@NonNull AgooPushMessage agooPushMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1851384345")) {
            iSurgeon.surgeon$dispatch("-1851384345", new Object[]{agooPushMessage});
            return;
        }
        d(agooPushMessage);
        AgooPushMessageRecallInfo recallInfo = agooPushMessage.getRecallInfo();
        recallInfo.setStatus(1);
        recallInfo.setDisplayCount(recallInfo.getDisplayCount() + 1);
        recallInfo.setDisplayTime(System.currentTimeMillis());
        k.d(agooPushMessage);
    }

    public static void j(int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744682736")) {
            iSurgeon.surgeon$dispatch("1744682736", new Object[]{str, Integer.valueOf(i10)});
        } else {
            uf.a.a(new a(str, i10));
        }
    }
}
