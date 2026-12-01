package au1;

import android.os.Handler;
import com.alibaba.fastjson.JSON;
import com.ugc.aaf.base.util.j;
import com.ugc.aaf.msgchannel.parser.pojo.BaseMsg;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class a<T> implements au1.b {
    public b a;
    public Handler b;

    /* JADX INFO: renamed from: au1.a$a, reason: collision with other inner class name */
    public class RunnableC0000a implements Runnable {
        public final /* synthetic */ ArrayList a;

        public RunnableC0000a(ArrayList arrayList) {
            this.a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.a.a(this.a);
        }
    }

    public interface b<T> {
        void a(ArrayList<T> arrayList);
    }

    @Override // au1.b
    public final void a(ArrayList<byte[]> arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator<byte[]> it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                BaseMsg baseMsg = (BaseMsg) JSON.parseObject(new String(it.next()), BaseMsg.class);
                String str = baseMsg.uniqueKey;
                c cVar = c.b;
                if (cVar.a.get(str) != null) {
                    j.d("fredtest", "multi-message: " + baseMsg.uniqueKey);
                } else {
                    arrayList2.add(baseMsg.getBody((Class) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0]));
                    String str2 = baseMsg.uniqueKey;
                    cVar.a.put(str2, str2);
                }
            } catch (Exception e) {
                j.f("BaseMsgParser", e);
            }
        }
        if (this.a == null || arrayList2.isEmpty()) {
            return;
        }
        this.b.post(new RunnableC0000a(arrayList2));
    }
}
