package qu1;

import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.taobao.message.sync.constant.SyncConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import ju1.d;
import ju1.e;
import ju1.f;
import ju1.h;
import ju1.i;
import nu1.c;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.message.MessageService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements nu1.b, qu1.a {
    public static final AtomicInteger i = new AtomicInteger(0);
    public i a;
    public final c e;
    public final Handler f;
    public final iu1.c h;
    public final ArrayList<e> b = new ArrayList<>();
    public final ArrayList<C0145b> c = new ArrayList<>();
    public final ArrayList<a> d = new ArrayList<>();
    public final int g = hashCode();

    public static class a implements Runnable {
        public final int a;
        public final b b;
        public final Object[] c;

        public a(int i, @NonNull b bVar, Object... objArr) {
            this.a = i;
            this.b = bVar;
            this.c = objArr;
        }

        /* JADX WARN: Code duplicated, block: B:107:0x03cb  */
        /* JADX WARN: Code duplicated, block: B:110:0x03dd  */
        /* JADX WARN: Code duplicated, block: B:112:0x03e9  */
        /* JADX WARN: Code duplicated, block: B:114:0x03f0  */
        /* JADX WARN: Code duplicated, block: B:115:0x040b  */
        /* JADX WARN: Code duplicated, block: B:118:0x0418  */
        /* JADX WARN: Code duplicated, block: B:119:0x041f  */
        /* JADX WARN: Code duplicated, block: B:122:0x042d  */
        /* JADX WARN: Code duplicated, block: B:124:0x0436  */
        /* JADX WARN: Code duplicated, block: B:125:0x0452  */
        /* JADX WARN: Code duplicated, block: B:140:0x04b5  */
        /* JADX WARN: Code duplicated, block: B:143:0x04c1  */
        /* JADX WARN: Code duplicated, block: B:144:0x04cf  */
        /* JADX WARN: Code duplicated, block: B:146:0x04d7  */
        /* JADX WARN: Code duplicated, block: B:150:0x04e7  */
        /* JADX WARN: Code duplicated, block: B:153:0x0504  */
        /* JADX WARN: Code duplicated, block: B:155:0x0512  */
        /* JADX WARN: Code duplicated, block: B:158:0x053f  */
        /* JADX WARN: Code duplicated, block: B:159:0x0551  */
        /* JADX WARN: Code duplicated, block: B:161:0x056e  */
        /* JADX WARN: Code duplicated, block: B:163:0x059f  */
        /* JADX WARN: Code duplicated, block: B:165:0x05ce  */
        /* JADX WARN: Code duplicated, block: B:167:0x05d3  */
        /* JADX WARN: Code duplicated, block: B:169:0x05df  */
        /* JADX WARN: Code duplicated, block: B:171:0x05f5  */
        /* JADX WARN: Code duplicated, block: B:172:0x0605  */
        /* JADX WARN: Code duplicated, block: B:174:0x0610  */
        /* JADX WARN: Code duplicated, block: B:175:0x061e  */
        /* JADX WARN: Code duplicated, block: B:177:0x062d  */
        /* JADX WARN: Code duplicated, block: B:178:0x063b  */
        /* JADX WARN: Code duplicated, block: B:180:0x0645  */
        /* JADX WARN: Code duplicated, block: B:182:0x064b  */
        /* JADX WARN: Code duplicated, block: B:191:0x06b1  */
        /* JADX WARN: Code duplicated, block: B:193:0x06c7  */
        /* JADX WARN: Code duplicated, block: B:203:0x070e  */
        /* JADX WARN: Code duplicated, block: B:207:0x074b A[Catch: Exception -> 0x076e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x076e, blocks: (B:204:0x0718, B:207:0x074b), top: B:316:0x0718 }] */
        /* JADX WARN: Code duplicated, block: B:214:0x0774  */
        /* JADX WARN: Code duplicated, block: B:216:0x07a9  */
        /* JADX WARN: Code duplicated, block: B:217:0x07cd  */
        /* JADX WARN: Code duplicated, block: B:227:0x07ff  */
        /* JADX WARN: Code duplicated, block: B:230:0x0806  */
        /* JADX WARN: Code duplicated, block: B:232:0x0810 A[FALL_THROUGH, PHI: r3
          0x0810: PHI (r3v78 pu1.a) = (r3v77 pu1.a), (r3v84 pu1.a) binds: [B:225:0x07fb, B:231:0x080a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:233:0x0816  */
        /* JADX WARN: Code duplicated, block: B:235:0x0819  */
        /* JADX WARN: Code duplicated, block: B:241:0x0837  */
        /* JADX WARN: Code duplicated, block: B:242:0x083a  */
        /* JADX WARN: Code duplicated, block: B:244:0x0852  */
        /* JADX WARN: Code duplicated, block: B:245:0x0854  */
        /* JADX WARN: Code duplicated, block: B:247:0x085c  */
        /* JADX WARN: Code duplicated, block: B:248:0x0860  */
        /* JADX WARN: Code duplicated, block: B:250:0x0868  */
        /* JADX WARN: Code duplicated, block: B:251:0x086f  */
        /* JADX WARN: Code duplicated, block: B:253:0x0877  */
        /* JADX WARN: Code duplicated, block: B:254:0x087c  */
        /* JADX WARN: Code duplicated, block: B:257:0x0884  */
        /* JADX WARN: Code duplicated, block: B:259:0x088a  */
        /* JADX WARN: Code duplicated, block: B:260:0x0893  */
        /* JADX WARN: Code duplicated, block: B:262:0x089d  */
        /* JADX WARN: Code duplicated, block: B:263:0x089f  */
        /* JADX WARN: Code duplicated, block: B:265:0x08a7  */
        /* JADX WARN: Code duplicated, block: B:267:0x08ae  */
        /* JADX WARN: Code duplicated, block: B:314:0x046c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:333:0x02d4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:72:0x02ca  */
        /* JADX WARN: Code duplicated, block: B:76:0x02de  */
        /* JADX WARN: Code duplicated, block: B:78:0x02ec  */
        /* JADX WARN: Code duplicated, block: B:80:0x02f0  */
        /* JADX WARN: Code duplicated, block: B:82:0x0304  */
        /* JADX WARN: Code duplicated, block: B:85:0x035d  */
        /* JADX WARN: Code duplicated, block: B:87:0x0365  */
        /* JADX WARN: Code duplicated, block: B:88:0x0379  */
        /* JADX WARN: Instruction removed from duplicated block: B:114:0x03f0, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:124:0x0436, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:155:0x0512, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:161:0x056e, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:163:0x059f, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:193:0x06c7, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:207:0x074b, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:214:0x0774, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:82:0x0304, please report this as an issue */
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            Iterator it;
            Pair pair;
            Object obj;
            i iVar;
            int i;
            Iterator it2;
            b bVar;
            e eVar;
            lu1.a aVar;
            int i2;
            i iVar2;
            e eVar2;
            char c;
            b bVar2;
            iu1.c cVar;
            Object obj2;
            Pair pair2;
            boolean zB;
            int i3;
            ju1.c cVar2;
            Object obj3;
            String strA;
            boolean zB2;
            int i4;
            int i5;
            Pair pair3;
            String strA2;
            int iIndexOf;
            int iIndexOf2;
            int i6;
            Map<String, String> map;
            ju1.c cVar3;
            Object obj4;
            boolean zB3;
            int i7;
            String strA3;
            String strA4;
            String strA5;
            Object obj5;
            String strA6;
            pu1.a aVarA;
            e eVar3;
            WeakReference<d> weakReference;
            d dVar;
            Object obj6;
            Object obj7;
            WeakReference<d> weakReference2;
            d dVar2;
            String strA7;
            i iVar3;
            int i8;
            int i9;
            Exception exc = null;
            switch (this.a) {
                case 1:
                    b bVar3 = this.b;
                    nu1.d dVar3 = (nu1.d) this.c[0];
                    ArrayList<C0145b> arrayList = bVar3.c;
                    int i10 = b.i(dVar3, arrayList);
                    int i11 = bVar3.g;
                    if (i10 != -1) {
                        if (iu1.b.b(2)) {
                            StringBuilder sbA = androidx.recyclerview.widget.a.a(i11, " doConnect, connection:");
                            sbA.append(dVar3.hashCode());
                            iu1.b.a(2, "UploaderSession", sbA.toString(), null);
                        }
                        i iVar4 = bVar3.a;
                        if (iVar4 != null) {
                            e eVar4 = arrayList.get(i10).a;
                            if (iu1.b.b(2)) {
                                iu1.b.a(2, "UploaderAction", iVar4.a + " onConnect, session:" + bVar3.hashCode() + " request:" + eVar4.hashCode(), null);
                            }
                            ju1.c cVar4 = iVar4.k;
                            if (cVar4 != null) {
                                cVar4.o = System.currentTimeMillis();
                            }
                        }
                        i iVar5 = bVar3.a;
                        if (iVar5 != null) {
                            iVar5.p(bVar3, arrayList.get(i10).a);
                        }
                        bVar3.j(i10);
                    } else if (iu1.b.b(8)) {
                        StringBuilder sbA2 = androidx.recyclerview.widget.a.a(i11, " doConnect, NO_POSITION, connection:");
                        sbA2.append(dVar3.hashCode());
                        iu1.b.a(8, "UploaderSession", sbA2.toString(), null);
                    }
                    break;
                case 2:
                    b bVar4 = this.b;
                    nu1.d dVar4 = (nu1.d) this.c[0];
                    ArrayList<C0145b> arrayList2 = bVar4.c;
                    int i12 = b.i(dVar4, arrayList2);
                    int i13 = bVar4.g;
                    if (i12 != -1) {
                        if (iu1.b.b(2)) {
                            StringBuilder sbA3 = androidx.recyclerview.widget.a.a(i13, " doClose, connection:");
                            sbA3.append(dVar4.hashCode());
                            iu1.b.a(2, "UploaderSession", sbA3.toString(), null);
                        }
                        dVar4.a(null);
                        C0145b c0145b = arrayList2.get(i12);
                        c0145b.a();
                        bVar4.q(c0145b.c);
                    } else if (iu1.b.b(8)) {
                        StringBuilder sbA4 = androidx.recyclerview.widget.a.a(i13, " doClose, NO_POSITION, connection:");
                        sbA4.append(dVar4.hashCode());
                        iu1.b.a(8, "UploaderSession", sbA4.toString(), null);
                    }
                    break;
                case 3:
                    b bVar5 = this.b;
                    Object[] objArr = this.c;
                    nu1.d dVar5 = (nu1.d) objArr[0];
                    pu1.a aVar2 = (pu1.a) objArr[1];
                    ArrayList<C0145b> arrayList3 = bVar5.c;
                    int i14 = b.i(dVar5, arrayList3);
                    int i15 = bVar5.g;
                    if (i14 != -1) {
                        if (iu1.b.b(2)) {
                            StringBuilder sbA5 = androidx.recyclerview.widget.a.a(i15, " doError, connection:");
                            sbA5.append(dVar5.hashCode());
                            sbA5.append(" error:");
                            sbA5.append(aVar2.toString());
                            sbA5.append(" sendingList.size:");
                            sbA5.append(arrayList3.size());
                            iu1.b.a(2, "UploaderSession", sbA5.toString(), null);
                        }
                        C0145b c0145b2 = arrayList3.get(i14);
                        c0145b2.a();
                        bVar5.q(c0145b2.c);
                        bVar5.k(i14, aVar2);
                    } else if (iu1.b.b(8)) {
                        StringBuilder sbA6 = androidx.recyclerview.widget.a.a(i15, " doError, NO_POSITION, connection:");
                        sbA6.append(dVar5.hashCode());
                        iu1.b.a(8, "UploaderSession", sbA6.toString(), null);
                    }
                    break;
                case 4:
                    b bVar6 = this.b;
                    Object[] objArr2 = this.c;
                    nu1.d dVar6 = (nu1.d) objArr2[0];
                    nu1.e eVar5 = (nu1.e) objArr2[1];
                    int i16 = b.i(dVar6, bVar6.c);
                    if (i16 != -1) {
                        if (iu1.b.b(2)) {
                            iu1.b.a(2, "UploaderSession", bVar6.g + " doReceive, sendingList.size:" + bVar6.c.size() + " index:" + i16 + " connection:" + dVar6.hashCode() + " data:" + eVar5.toString(), null);
                        }
                        C0145b c0145b3 = bVar6.c.get(i16);
                        bVar6.p(c0145b3.c, c0145b3.i);
                        if (c0145b3.j == null) {
                            c0145b3.j = ByteBuffer.allocate(128);
                            c0145b3.k = eVar5.a;
                        }
                        int iPosition = c0145b3.j.position() + eVar5.b.length;
                        if (c0145b3.j.capacity() < iPosition) {
                            c0145b3.j.flip();
                            c0145b3.j = ByteBuffer.allocate(iPosition).put(c0145b3.j);
                        }
                        c0145b3.j.put(eVar5.b);
                        ArrayList arrayList4 = null;
                        do {
                            Pair pairA = c0145b3.a.a(c0145b3.k, c0145b3.j.array(), c0145b3.j.arrayOffset(), c0145b3.j.position());
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                            }
                            arrayList4.add(pairA);
                            if (pairA.first != null) {
                                byte[] bArr = new byte[((Integer) pairA.second).intValue()];
                                c0145b3.j.flip();
                                c0145b3.j.get(bArr, 0, ((Integer) pairA.second).intValue());
                                c0145b3.j.compact();
                            }
                            it = arrayList4.iterator();
                            while (it.hasNext()) {
                                pair = (Pair) it.next();
                                obj = pair.first;
                                if (obj == null) {
                                    iVar = bVar6.a;
                                    if (iVar != null) {
                                        eVar = c0145b3.a;
                                        aVar = (lu1.a) ((f) obj);
                                        i2 = aVar.a;
                                        if (iu1.b.b(2)) {
                                            iu1.b.a(2, "AbstractUploaderAction", iVar.a + " onReceive, session:" + bVar6.hashCode() + " request:" + eVar.hashCode() + " response:" + aVar.hashCode() + " state:" + iVar.d + " type:" + i2 + " content:" + aVar.b.toString(), exc);
                                        }
                                        if (iVar.d == 3) {
                                            if (iu1.b.b(8)) {
                                                iu1.b.a(8, "AbstractUploaderAction", com.alibaba.fastjson.serializer.b.c(iVar.a, " onReceive, state is finish", new StringBuilder()), exc);
                                            }
                                            c0145b3 = c0145b3;
                                            i = i16;
                                            it2 = it;
                                            bVar = bVar6;
                                        } else {
                                            if (iVar.k != null || (strA7 = aVar.a("divided_length")) == null) {
                                                iVar2 = iVar;
                                                eVar2 = eVar;
                                                c = 3;
                                            } else {
                                                try {
                                                    eVar2 = eVar;
                                                    c = 3;
                                                    try {
                                                        iVar3 = iVar;
                                                        try {
                                                            iVar.k.c += (long) Integer.parseInt(strA7);
                                                        } catch (Exception e) {
                                                            e = e;
                                                            if (iu1.b.b(2)) {
                                                                StringBuilder sb = new StringBuilder();
                                                                iVar2 = iVar3;
                                                                sb.append(iVar2.a);
                                                                sb.append(e.toString());
                                                                iu1.b.a(2, "UploaderAction", sb.toString(), null);
                                                            }
                                                            switch (aVar.a) {
                                                                case 1:
                                                                    c0145b3 = c0145b3;
                                                                    i = i16;
                                                                    it2 = it;
                                                                    bVar2 = bVar6;
                                                                    cVar = iVar2.q;
                                                                    try {
                                                                        Object[] objArr3 = aVar.c;
                                                                        cVar.a.d((String) objArr3[0], ((Long) objArr3[1]).longValue(), (List) objArr3[2], (List) objArr3[c]);
                                                                        zB = iu1.b.b(8);
                                                                        i3 = iVar2.a;
                                                                        if (zB) {
                                                                            iu1.b.a(8, "UploaderAction", i3 + " ConnectionStrategy update:" + cVar.a.toString(), null);
                                                                        }
                                                                        cVar2 = iVar2.k;
                                                                        if (cVar2 != null) {
                                                                            cVar2.g = 1;
                                                                            cVar2.q = (String) cVar.a.a().first;
                                                                            iVar2.k.m = System.currentTimeMillis();
                                                                            iVar2.j = "Declare" + iVar2.k.a();
                                                                            if (iu1.b.b(8)) {
                                                                                StringBuilder sbA7 = androidx.recyclerview.widget.a.a(i3, " retrieveDeclare, statistics:");
                                                                                sbA7.append(iVar2.k.hashCode());
                                                                                sbA7.append(" costTimeMillisEnd:");
                                                                                sbA7.append(iVar2.k.m);
                                                                                obj3 = null;
                                                                                iu1.b.a(8, "UploaderAction", sbA7.toString(), null);
                                                                            } else {
                                                                                obj3 = null;
                                                                            }
                                                                        } else {
                                                                            obj3 = null;
                                                                        }
                                                                        pair2 = new Pair(obj3, obj3);
                                                                    } catch (Exception e2) {
                                                                        if (iu1.b.b(4)) {
                                                                            obj2 = null;
                                                                            iu1.b.a(4, "UploaderAction", e2.toString(), null);
                                                                        } else {
                                                                            obj2 = null;
                                                                        }
                                                                        pair2 = new Pair(new pu1.a("200", MessageService.MSG_ACCS_NOTIFY_CLICK, e2.toString(), true), obj2);
                                                                    }
                                                                    break;
                                                                case 2:
                                                                    c0145b3 = c0145b3;
                                                                    i = i16;
                                                                    it2 = it;
                                                                    bVar2 = bVar6;
                                                                    strA = aVar.a("x-arup-process");
                                                                    zB2 = iu1.b.b(4);
                                                                    i4 = iVar2.a;
                                                                    if (zB2) {
                                                                        iu1.b.a(4, "UploaderAction", i4 + " progress :" + strA, null);
                                                                    }
                                                                    try {
                                                                        i5 = Integer.parseInt(strA);
                                                                    } catch (Exception e3) {
                                                                        if (iu1.b.b(8)) {
                                                                            iu1.b.a(8, "UploaderAction", i4 + "", e3);
                                                                        }
                                                                        i5 = 0;
                                                                    }
                                                                    pair3 = new Pair(null, Integer.valueOf(i5));
                                                                    pair2 = pair3;
                                                                    break;
                                                                case 3:
                                                                    c0145b3 = c0145b3;
                                                                    i = i16;
                                                                    it2 = it;
                                                                    bVar2 = bVar6;
                                                                    strA2 = aVar.a("x-arup-offset");
                                                                    if (TextUtils.isEmpty(strA2)) {
                                                                        pair2 = new Pair(new pu1.a("200", "7", "onReceiveOffset:1", true), null);
                                                                    } else {
                                                                        iIndexOf = strA2.indexOf("=");
                                                                        if (iIndexOf == -1) {
                                                                            pair2 = new Pair(new pu1.a("200", "7", "onReceiveOffset:2", true), null);
                                                                        } else if (iVar2.l.d.equals(strA2.substring(0, iIndexOf))) {
                                                                            iIndexOf2 = strA2.indexOf(",");
                                                                            i6 = iIndexOf + 1;
                                                                            pair2 = iIndexOf2 <= i6 ? new Pair(new pu1.a("200", "7", "onReceiveOffset:4", true), null) : new Pair(new pu1.a("200", "7", "onReceiveOffset:4", true), null);
                                                                        } else {
                                                                            pair2 = new Pair(new pu1.a("200", "7", "onReceiveOffset:3", true), null);
                                                                        }
                                                                    }
                                                                    break;
                                                                case 4:
                                                                    c0145b3 = c0145b3;
                                                                    i = i16;
                                                                    it2 = it;
                                                                    if (iu1.b.b(2)) {
                                                                        iu1.b.a(2, "UploaderAction", iVar2.a + " onReceiveResult ,response=" + aVar.b, null);
                                                                    }
                                                                    if (!iVar2.l.d.equals(aVar.a("x-arup-file-id"))) {
                                                                        pair2 = new Pair(new pu1.a("300", "1", "fileId!=", true), null);
                                                                        bVar2 = bVar6;
                                                                    } else {
                                                                        map = aVar.b;
                                                                        String strA8 = aVar.a("x-arup-file-url");
                                                                        String strA9 = aVar.a("x-arup-biz-ret");
                                                                        i.b bVar7 = new i.b();
                                                                        bVar7.a = map;
                                                                        bVar7.c = strA8;
                                                                        bVar7.b = strA9;
                                                                        cVar3 = iVar2.k;
                                                                        if (cVar3 != null) {
                                                                            cVar3.g = 1;
                                                                            bVar2 = bVar6;
                                                                            cVar3.m = System.currentTimeMillis();
                                                                            iVar2.j += ", File" + iVar2.k.a();
                                                                            if (iu1.b.b(8)) {
                                                                                obj4 = null;
                                                                                iu1.b.a(8, "UploaderAction", iVar2.a + " retrieveResult, statistics:" + iVar2.k.hashCode() + " costTimeMillisEnd:" + iVar2.k.m, null);
                                                                            }
                                                                            if (map != null) {
                                                                                map.put("", iVar2.j);
                                                                            }
                                                                            pair3 = new Pair(obj4, bVar7);
                                                                            pair2 = pair3;
                                                                        } else {
                                                                            bVar2 = bVar6;
                                                                        }
                                                                        obj4 = null;
                                                                        if (map != null) {
                                                                            map.put("", iVar2.j);
                                                                        }
                                                                        pair3 = new Pair(obj4, bVar7);
                                                                        pair2 = pair3;
                                                                    }
                                                                    break;
                                                                case 5:
                                                                    zB3 = iu1.b.b(2);
                                                                    i7 = iVar2.a;
                                                                    if (zB3) {
                                                                        iu1.b.a(2, "UploaderAction", i7 + " onReceiveError ,response=" + aVar, null);
                                                                    }
                                                                    strA3 = aVar.a("x-arup-error-code");
                                                                    strA4 = aVar.a("x-arup-error-msg");
                                                                    strA5 = aVar.a("x-arup-server-timestamp");
                                                                    if (TextUtils.isEmpty(strA5)) {
                                                                        i = i16;
                                                                        it2 = it;
                                                                    } else {
                                                                        try {
                                                                            i = i16;
                                                                            it2 = it;
                                                                            try {
                                                                                iVar2.q.a.c(Long.parseLong(strA5));
                                                                            } catch (Exception e4) {
                                                                                e = e4;
                                                                                if (iu1.b.b(2)) {
                                                                                    iu1.b.a(2, "UploaderAction", i7 + " retrieveError " + e, null);
                                                                                }
                                                                                StringBuilder sbB = v.b(strA4, " ");
                                                                                sbB.append(e.toString());
                                                                                strA4 = sbB.toString();
                                                                            }
                                                                        } catch (Exception e5) {
                                                                            e = e5;
                                                                            i = i16;
                                                                            it2 = it;
                                                                        }
                                                                    }
                                                                    if (mu1.a.a.contains(strA3)) {
                                                                        pair2 = new Pair(new pu1.a("300", strA3, strA4, true), null);
                                                                    } else {
                                                                        pair2 = "20021".equalsIgnoreCase(strA3) ? new Pair(new pu1.a("300", "2", strA4, true), null) : new Pair(new pu1.a("300", "2", strA4, true), null);
                                                                    }
                                                                    bVar2 = bVar6;
                                                                    break;
                                                                case 6:
                                                                    if (iu1.b.b(2)) {
                                                                        obj5 = null;
                                                                        iu1.b.a(2, "UploaderAction", iVar2.a + " retrieveStatus ,response=" + aVar, null);
                                                                    } else {
                                                                        obj5 = null;
                                                                    }
                                                                    strA6 = aVar.a("x-arup-session-status");
                                                                    if (TextUtils.isEmpty(strA6)) {
                                                                        pair2 = new Pair(obj5, obj5);
                                                                    } else {
                                                                        pair2 = new Pair(obj5, strA6);
                                                                    }
                                                                    c0145b3 = c0145b3;
                                                                    i = i16;
                                                                    it2 = it;
                                                                    bVar2 = bVar6;
                                                                    break;
                                                                default:
                                                                    c0145b3 = c0145b3;
                                                                    i = i16;
                                                                    it2 = it;
                                                                    bVar2 = bVar6;
                                                                    pair2 = null;
                                                                    break;
                                                            }
                                                            aVarA = (pu1.a) pair2.first;
                                                            switch (i2) {
                                                                case 1:
                                                                    eVar3 = eVar2;
                                                                    bVar = bVar2;
                                                                    if (aVarA == null) {
                                                                        if (!iVar2.i()) {
                                                                            iVar2.f(3);
                                                                            bVar.l(eVar3);
                                                                            weakReference = iVar2.c;
                                                                            if (weakReference == null) {
                                                                                dVar = null;
                                                                            } else {
                                                                                dVar = weakReference.get();
                                                                            }
                                                                            if (dVar != null) {
                                                                                dVar.b(iVar2);
                                                                            }
                                                                        } else {
                                                                            iVar2.f(2);
                                                                            aVarA = iVar2.a(bVar, eVar3);
                                                                        }
                                                                    }
                                                                    break;
                                                                case 2:
                                                                    eVar3 = eVar2;
                                                                    bVar = bVar2;
                                                                    obj6 = pair2.second;
                                                                    if (obj6 != null) {
                                                                        iVar2.d(3, obj6);
                                                                    }
                                                                    break;
                                                                case 3:
                                                                    eVar3 = eVar2;
                                                                    bVar = bVar2;
                                                                    obj7 = pair2.second;
                                                                    if (obj7 != null) {
                                                                        aVarA = iVar2.m(bVar, eVar3, (Pair) obj7);
                                                                    }
                                                                    break;
                                                                case 4:
                                                                    bVar = bVar2;
                                                                    iVar2.f(3);
                                                                    bVar.a = null;
                                                                    eVar3 = eVar2;
                                                                    bVar.l(eVar3);
                                                                    iVar2.d(0, pair2.second);
                                                                    weakReference2 = iVar2.c;
                                                                    if (weakReference2 == null) {
                                                                        dVar2 = null;
                                                                    } else {
                                                                        dVar2 = weakReference2.get();
                                                                    }
                                                                    if (dVar2 != null) {
                                                                        dVar2.b(iVar2);
                                                                    }
                                                                    break;
                                                                case 5:
                                                                    if (aVarA == null) {
                                                                        bVar = bVar2;
                                                                    } else {
                                                                        bVar = bVar2;
                                                                    }
                                                                    eVar3 = eVar2;
                                                                    break;
                                                                case 6:
                                                                    Object obj8 = pair2.second;
                                                                    aVarA = new pu1.a("300", MessageService.MSG_DB_NOTIFY_DISMISS, obj8 != null ? obj8.toString() : "", true);
                                                                default:
                                                                    eVar3 = eVar2;
                                                                    bVar = bVar2;
                                                                    break;
                                                            }
                                                            iVar2.k(bVar, eVar3, aVarA);
                                                            bVar6 = bVar;
                                                            c0145b3 = c0145b3;
                                                            i16 = i;
                                                            it = it2;
                                                            exc = null;
                                                        }
                                                    } catch (Exception e6) {
                                                        e = e6;
                                                        iVar3 = iVar;
                                                    }
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    iVar3 = iVar;
                                                    eVar2 = eVar;
                                                    c = 3;
                                                }
                                                iVar2 = iVar3;
                                            }
                                            switch (aVar.a) {
                                                case 1:
                                                    c0145b3 = c0145b3;
                                                    i = i16;
                                                    it2 = it;
                                                    bVar2 = bVar6;
                                                    cVar = iVar2.q;
                                                    Object[] objArr4 = aVar.c;
                                                    cVar.a.d((String) objArr4[0], ((Long) objArr4[1]).longValue(), (List) objArr4[2], (List) objArr4[c]);
                                                    zB = iu1.b.b(8);
                                                    i3 = iVar2.a;
                                                    if (zB) {
                                                        iu1.b.a(8, "UploaderAction", i3 + " ConnectionStrategy update:" + cVar.a.toString(), null);
                                                    }
                                                    cVar2 = iVar2.k;
                                                    if (cVar2 != null) {
                                                        cVar2.g = 1;
                                                        cVar2.q = (String) cVar.a.a().first;
                                                        iVar2.k.m = System.currentTimeMillis();
                                                        iVar2.j = "Declare" + iVar2.k.a();
                                                        if (iu1.b.b(8)) {
                                                            StringBuilder sbA8 = androidx.recyclerview.widget.a.a(i3, " retrieveDeclare, statistics:");
                                                            sbA8.append(iVar2.k.hashCode());
                                                            sbA8.append(" costTimeMillisEnd:");
                                                            sbA8.append(iVar2.k.m);
                                                            obj3 = null;
                                                            iu1.b.a(8, "UploaderAction", sbA8.toString(), null);
                                                        } else {
                                                            obj3 = null;
                                                        }
                                                    } else {
                                                        obj3 = null;
                                                    }
                                                    pair2 = new Pair(obj3, obj3);
                                                    break;
                                                case 2:
                                                    c0145b3 = c0145b3;
                                                    i = i16;
                                                    it2 = it;
                                                    bVar2 = bVar6;
                                                    strA = aVar.a("x-arup-process");
                                                    zB2 = iu1.b.b(4);
                                                    i4 = iVar2.a;
                                                    if (zB2) {
                                                        iu1.b.a(4, "UploaderAction", i4 + " progress :" + strA, null);
                                                    }
                                                    i5 = Integer.parseInt(strA);
                                                    pair3 = new Pair(null, Integer.valueOf(i5));
                                                    pair2 = pair3;
                                                    break;
                                                case 3:
                                                    c0145b3 = c0145b3;
                                                    i = i16;
                                                    it2 = it;
                                                    bVar2 = bVar6;
                                                    strA2 = aVar.a("x-arup-offset");
                                                    if (TextUtils.isEmpty(strA2)) {
                                                        pair2 = new Pair(new pu1.a("200", "7", "onReceiveOffset:1", true), null);
                                                    } else {
                                                        iIndexOf = strA2.indexOf("=");
                                                        if (iIndexOf == -1) {
                                                            pair2 = new Pair(new pu1.a("200", "7", "onReceiveOffset:2", true), null);
                                                        } else if (iVar2.l.d.equals(strA2.substring(0, iIndexOf))) {
                                                            pair2 = new Pair(new pu1.a("200", "7", "onReceiveOffset:3", true), null);
                                                        } else {
                                                            iIndexOf2 = strA2.indexOf(",");
                                                            i6 = iIndexOf + 1;
                                                            if (iIndexOf2 <= i6 && iIndexOf2 < strA2.length()) {
                                                                try {
                                                                    pair2 = new Pair(null, new Pair(Integer.valueOf(Integer.parseInt(strA2.substring(i6, iIndexOf2))), Integer.valueOf(Integer.parseInt(strA2.substring(iIndexOf2 + 1, strA2.length())))));
                                                                } catch (Exception e8) {
                                                                    if (iu1.b.b(16)) {
                                                                        iu1.b.a(16, "UploaderAction", com.alibaba.fastjson.serializer.b.c(iVar2.a, " parse offset error.", new StringBuilder()), e8);
                                                                    }
                                                                    pair3 = new Pair(new pu1.a("200", "7", e8.toString(), true), null);
                                                                    pair2 = pair3;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    break;
                                                case 4:
                                                    c0145b3 = c0145b3;
                                                    i = i16;
                                                    it2 = it;
                                                    if (iu1.b.b(2)) {
                                                        iu1.b.a(2, "UploaderAction", iVar2.a + " onReceiveResult ,response=" + aVar.b, null);
                                                    }
                                                    if (!iVar2.l.d.equals(aVar.a("x-arup-file-id"))) {
                                                        map = aVar.b;
                                                        String strA10 = aVar.a("x-arup-file-url");
                                                        String strA11 = aVar.a("x-arup-biz-ret");
                                                        i.b bVar8 = new i.b();
                                                        bVar8.a = map;
                                                        bVar8.c = strA10;
                                                        bVar8.b = strA11;
                                                        cVar3 = iVar2.k;
                                                        if (cVar3 != null) {
                                                            cVar3.g = 1;
                                                            bVar2 = bVar6;
                                                            cVar3.m = System.currentTimeMillis();
                                                            iVar2.j += ", File" + iVar2.k.a();
                                                            if (iu1.b.b(8)) {
                                                                obj4 = null;
                                                                iu1.b.a(8, "UploaderAction", iVar2.a + " retrieveResult, statistics:" + iVar2.k.hashCode() + " costTimeMillisEnd:" + iVar2.k.m, null);
                                                            }
                                                            if (map != null) {
                                                                map.put("", iVar2.j);
                                                            }
                                                            pair3 = new Pair(obj4, bVar8);
                                                            pair2 = pair3;
                                                        } else {
                                                            bVar2 = bVar6;
                                                        }
                                                        obj4 = null;
                                                        if (map != null) {
                                                            map.put("", iVar2.j);
                                                        }
                                                        pair3 = new Pair(obj4, bVar8);
                                                        pair2 = pair3;
                                                    } else {
                                                        pair2 = new Pair(new pu1.a("300", "1", "fileId!=", true), null);
                                                        bVar2 = bVar6;
                                                    }
                                                    break;
                                                case 5:
                                                    zB3 = iu1.b.b(2);
                                                    i7 = iVar2.a;
                                                    if (zB3) {
                                                        iu1.b.a(2, "UploaderAction", i7 + " onReceiveError ,response=" + aVar, null);
                                                    }
                                                    strA3 = aVar.a("x-arup-error-code");
                                                    strA4 = aVar.a("x-arup-error-msg");
                                                    strA5 = aVar.a("x-arup-server-timestamp");
                                                    if (TextUtils.isEmpty(strA5)) {
                                                        i = i16;
                                                        it2 = it;
                                                        iVar2.q.a.c(Long.parseLong(strA5));
                                                    } else {
                                                        i = i16;
                                                        it2 = it;
                                                    }
                                                    if (mu1.a.a.contains(strA3)) {
                                                        pair2 = new Pair(new pu1.a("300", strA3, strA4, true), null);
                                                    } else if ("20021".equalsIgnoreCase(strA3) && !"20022".equalsIgnoreCase(strA3) && !"20020".equalsIgnoreCase(strA3)) {
                                                        pair2 = new Pair(new pu1.a("300", strA3, strA4, false), null);
                                                    }
                                                    bVar2 = bVar6;
                                                    break;
                                                case 6:
                                                    if (iu1.b.b(2)) {
                                                        obj5 = null;
                                                        iu1.b.a(2, "UploaderAction", iVar2.a + " retrieveStatus ,response=" + aVar, null);
                                                    } else {
                                                        obj5 = null;
                                                    }
                                                    strA6 = aVar.a("x-arup-session-status");
                                                    if (TextUtils.isEmpty(strA6)) {
                                                        pair2 = new Pair(obj5, strA6);
                                                    } else {
                                                        pair2 = new Pair(obj5, obj5);
                                                    }
                                                    c0145b3 = c0145b3;
                                                    i = i16;
                                                    it2 = it;
                                                    bVar2 = bVar6;
                                                    break;
                                                default:
                                                    c0145b3 = c0145b3;
                                                    i = i16;
                                                    it2 = it;
                                                    bVar2 = bVar6;
                                                    pair2 = null;
                                                    break;
                                            }
                                            aVarA = (pu1.a) pair2.first;
                                            switch (i2) {
                                                case 1:
                                                    eVar3 = eVar2;
                                                    bVar = bVar2;
                                                    if (aVarA == null) {
                                                        if (!iVar2.i()) {
                                                            iVar2.f(3);
                                                            bVar.l(eVar3);
                                                            weakReference = iVar2.c;
                                                            if (weakReference == null) {
                                                                dVar = null;
                                                            } else {
                                                                dVar = weakReference.get();
                                                            }
                                                            if (dVar != null) {
                                                                dVar.b(iVar2);
                                                            }
                                                        } else {
                                                            iVar2.f(2);
                                                            aVarA = iVar2.a(bVar, eVar3);
                                                        }
                                                    }
                                                    break;
                                                case 2:
                                                    eVar3 = eVar2;
                                                    bVar = bVar2;
                                                    obj6 = pair2.second;
                                                    if (obj6 != null) {
                                                        iVar2.d(3, obj6);
                                                    }
                                                    break;
                                                case 3:
                                                    eVar3 = eVar2;
                                                    bVar = bVar2;
                                                    obj7 = pair2.second;
                                                    if (obj7 != null) {
                                                        aVarA = iVar2.m(bVar, eVar3, (Pair) obj7);
                                                    }
                                                    break;
                                                case 4:
                                                    bVar = bVar2;
                                                    iVar2.f(3);
                                                    bVar.a = null;
                                                    eVar3 = eVar2;
                                                    bVar.l(eVar3);
                                                    iVar2.d(0, pair2.second);
                                                    weakReference2 = iVar2.c;
                                                    if (weakReference2 == null) {
                                                        dVar2 = null;
                                                    } else {
                                                        dVar2 = weakReference2.get();
                                                    }
                                                    if (dVar2 != null) {
                                                        dVar2.b(iVar2);
                                                    }
                                                    break;
                                                case 5:
                                                    if (aVarA == null && "300".equals(aVarA.a) && "2".equals(aVarA.b)) {
                                                        iVar2.f(1);
                                                        bVar = bVar2;
                                                        aVarA = iVar2.a(bVar, null);
                                                    } else {
                                                        bVar = bVar2;
                                                    }
                                                    eVar3 = eVar2;
                                                    break;
                                                case 6:
                                                    Object obj9 = pair2.second;
                                                    aVarA = new pu1.a("300", MessageService.MSG_DB_NOTIFY_DISMISS, obj9 != null ? obj9.toString() : "", true);
                                                default:
                                                    eVar3 = eVar2;
                                                    bVar = bVar2;
                                                    break;
                                            }
                                            iVar2.k(bVar, eVar3, aVarA);
                                        }
                                    } else {
                                        c0145b3 = c0145b3;
                                        i = i16;
                                        it2 = it;
                                        bVar = bVar6;
                                    }
                                    bVar6 = bVar;
                                    c0145b3 = c0145b3;
                                    i16 = i;
                                    it = it2;
                                    exc = null;
                                } else if (((Integer) pair.second).intValue() < 0) {
                                    bVar6.k(i16, new pu1.a("400", "2", "response == null && divide < 0", true));
                                }
                                break;
                            }
                            break;
                        } while (c0145b3.j.position() >= 4);
                        it = arrayList4.iterator();
                        while (it.hasNext()) {
                            pair = (Pair) it.next();
                            obj = pair.first;
                            if (obj == null) {
                                iVar = bVar6.a;
                                if (iVar != null) {
                                    eVar = c0145b3.a;
                                    aVar = (lu1.a) ((f) obj);
                                    i2 = aVar.a;
                                    if (iu1.b.b(2)) {
                                        iu1.b.a(2, "AbstractUploaderAction", iVar.a + " onReceive, session:" + bVar6.hashCode() + " request:" + eVar.hashCode() + " response:" + aVar.hashCode() + " state:" + iVar.d + " type:" + i2 + " content:" + aVar.b.toString(), exc);
                                    }
                                    if (iVar.d == 3) {
                                        if (iu1.b.b(8)) {
                                            iu1.b.a(8, "AbstractUploaderAction", com.alibaba.fastjson.serializer.b.c(iVar.a, " onReceive, state is finish", new StringBuilder()), exc);
                                        }
                                        c0145b3 = c0145b3;
                                        i = i16;
                                        it2 = it;
                                        bVar = bVar6;
                                    } else {
                                        if (iVar.k != null) {
                                            iVar2 = iVar;
                                            eVar2 = eVar;
                                            c = 3;
                                        } else {
                                            iVar2 = iVar;
                                            eVar2 = eVar;
                                            c = 3;
                                        }
                                        switch (aVar.a) {
                                            case 1:
                                                c0145b3 = c0145b3;
                                                i = i16;
                                                it2 = it;
                                                bVar2 = bVar6;
                                                cVar = iVar2.q;
                                                Object[] objArr5 = aVar.c;
                                                cVar.a.d((String) objArr5[0], ((Long) objArr5[1]).longValue(), (List) objArr5[2], (List) objArr5[c]);
                                                zB = iu1.b.b(8);
                                                i3 = iVar2.a;
                                                if (zB) {
                                                    iu1.b.a(8, "UploaderAction", i3 + " ConnectionStrategy update:" + cVar.a.toString(), null);
                                                }
                                                cVar2 = iVar2.k;
                                                if (cVar2 != null) {
                                                    cVar2.g = 1;
                                                    cVar2.q = (String) cVar.a.a().first;
                                                    iVar2.k.m = System.currentTimeMillis();
                                                    iVar2.j = "Declare" + iVar2.k.a();
                                                    if (iu1.b.b(8)) {
                                                        StringBuilder sbA9 = androidx.recyclerview.widget.a.a(i3, " retrieveDeclare, statistics:");
                                                        sbA9.append(iVar2.k.hashCode());
                                                        sbA9.append(" costTimeMillisEnd:");
                                                        sbA9.append(iVar2.k.m);
                                                        obj3 = null;
                                                        iu1.b.a(8, "UploaderAction", sbA9.toString(), null);
                                                    } else {
                                                        obj3 = null;
                                                    }
                                                } else {
                                                    obj3 = null;
                                                }
                                                pair2 = new Pair(obj3, obj3);
                                                break;
                                            case 2:
                                                c0145b3 = c0145b3;
                                                i = i16;
                                                it2 = it;
                                                bVar2 = bVar6;
                                                strA = aVar.a("x-arup-process");
                                                zB2 = iu1.b.b(4);
                                                i4 = iVar2.a;
                                                if (zB2) {
                                                    iu1.b.a(4, "UploaderAction", i4 + " progress :" + strA, null);
                                                }
                                                i5 = Integer.parseInt(strA);
                                                pair3 = new Pair(null, Integer.valueOf(i5));
                                                pair2 = pair3;
                                                break;
                                            case 3:
                                                c0145b3 = c0145b3;
                                                i = i16;
                                                it2 = it;
                                                bVar2 = bVar6;
                                                strA2 = aVar.a("x-arup-offset");
                                                if (TextUtils.isEmpty(strA2)) {
                                                    pair2 = new Pair(new pu1.a("200", "7", "onReceiveOffset:1", true), null);
                                                } else {
                                                    iIndexOf = strA2.indexOf("=");
                                                    if (iIndexOf == -1) {
                                                        pair2 = new Pair(new pu1.a("200", "7", "onReceiveOffset:2", true), null);
                                                    } else if (iVar2.l.d.equals(strA2.substring(0, iIndexOf))) {
                                                        pair2 = new Pair(new pu1.a("200", "7", "onReceiveOffset:3", true), null);
                                                    } else {
                                                        iIndexOf2 = strA2.indexOf(",");
                                                        i6 = iIndexOf + 1;
                                                        if (iIndexOf2 <= i6) {
                                                        }
                                                    }
                                                }
                                                break;
                                            case 4:
                                                c0145b3 = c0145b3;
                                                i = i16;
                                                it2 = it;
                                                if (iu1.b.b(2)) {
                                                    iu1.b.a(2, "UploaderAction", iVar2.a + " onReceiveResult ,response=" + aVar.b, null);
                                                }
                                                if (!iVar2.l.d.equals(aVar.a("x-arup-file-id"))) {
                                                    map = aVar.b;
                                                    String strA12 = aVar.a("x-arup-file-url");
                                                    String strA13 = aVar.a("x-arup-biz-ret");
                                                    i.b bVar9 = new i.b();
                                                    bVar9.a = map;
                                                    bVar9.c = strA12;
                                                    bVar9.b = strA13;
                                                    cVar3 = iVar2.k;
                                                    if (cVar3 != null) {
                                                        cVar3.g = 1;
                                                        bVar2 = bVar6;
                                                        cVar3.m = System.currentTimeMillis();
                                                        iVar2.j += ", File" + iVar2.k.a();
                                                        if (iu1.b.b(8)) {
                                                            obj4 = null;
                                                            iu1.b.a(8, "UploaderAction", iVar2.a + " retrieveResult, statistics:" + iVar2.k.hashCode() + " costTimeMillisEnd:" + iVar2.k.m, null);
                                                        }
                                                        if (map != null) {
                                                            map.put("", iVar2.j);
                                                        }
                                                        pair3 = new Pair(obj4, bVar9);
                                                        pair2 = pair3;
                                                    } else {
                                                        bVar2 = bVar6;
                                                    }
                                                    obj4 = null;
                                                    if (map != null) {
                                                        map.put("", iVar2.j);
                                                    }
                                                    pair3 = new Pair(obj4, bVar9);
                                                    pair2 = pair3;
                                                } else {
                                                    pair2 = new Pair(new pu1.a("300", "1", "fileId!=", true), null);
                                                    bVar2 = bVar6;
                                                }
                                                break;
                                            case 5:
                                                zB3 = iu1.b.b(2);
                                                i7 = iVar2.a;
                                                if (zB3) {
                                                    iu1.b.a(2, "UploaderAction", i7 + " onReceiveError ,response=" + aVar, null);
                                                }
                                                strA3 = aVar.a("x-arup-error-code");
                                                strA4 = aVar.a("x-arup-error-msg");
                                                strA5 = aVar.a("x-arup-server-timestamp");
                                                if (TextUtils.isEmpty(strA5)) {
                                                    i = i16;
                                                    it2 = it;
                                                    iVar2.q.a.c(Long.parseLong(strA5));
                                                } else {
                                                    i = i16;
                                                    it2 = it;
                                                }
                                                if (mu1.a.a.contains(strA3)) {
                                                    pair2 = new Pair(new pu1.a("300", strA3, strA4, true), null);
                                                } else if ("20021".equalsIgnoreCase(strA3)) {
                                                }
                                                bVar2 = bVar6;
                                                break;
                                            case 6:
                                                if (iu1.b.b(2)) {
                                                    obj5 = null;
                                                    iu1.b.a(2, "UploaderAction", iVar2.a + " retrieveStatus ,response=" + aVar, null);
                                                } else {
                                                    obj5 = null;
                                                }
                                                strA6 = aVar.a("x-arup-session-status");
                                                if (TextUtils.isEmpty(strA6)) {
                                                    pair2 = new Pair(obj5, strA6);
                                                } else {
                                                    pair2 = new Pair(obj5, obj5);
                                                }
                                                c0145b3 = c0145b3;
                                                i = i16;
                                                it2 = it;
                                                bVar2 = bVar6;
                                                break;
                                            default:
                                                c0145b3 = c0145b3;
                                                i = i16;
                                                it2 = it;
                                                bVar2 = bVar6;
                                                pair2 = null;
                                                break;
                                        }
                                        aVarA = (pu1.a) pair2.first;
                                        switch (i2) {
                                            case 1:
                                                eVar3 = eVar2;
                                                bVar = bVar2;
                                                if (aVarA == null) {
                                                    if (!iVar2.i()) {
                                                        iVar2.f(3);
                                                        bVar.l(eVar3);
                                                        weakReference = iVar2.c;
                                                        if (weakReference == null) {
                                                            dVar = null;
                                                        } else {
                                                            dVar = weakReference.get();
                                                        }
                                                        if (dVar != null) {
                                                            dVar.b(iVar2);
                                                        }
                                                    } else {
                                                        iVar2.f(2);
                                                        aVarA = iVar2.a(bVar, eVar3);
                                                    }
                                                }
                                                break;
                                            case 2:
                                                eVar3 = eVar2;
                                                bVar = bVar2;
                                                obj6 = pair2.second;
                                                if (obj6 != null) {
                                                    iVar2.d(3, obj6);
                                                }
                                                break;
                                            case 3:
                                                eVar3 = eVar2;
                                                bVar = bVar2;
                                                obj7 = pair2.second;
                                                if (obj7 != null) {
                                                    aVarA = iVar2.m(bVar, eVar3, (Pair) obj7);
                                                }
                                                break;
                                            case 4:
                                                bVar = bVar2;
                                                iVar2.f(3);
                                                bVar.a = null;
                                                eVar3 = eVar2;
                                                bVar.l(eVar3);
                                                iVar2.d(0, pair2.second);
                                                weakReference2 = iVar2.c;
                                                if (weakReference2 == null) {
                                                    dVar2 = null;
                                                } else {
                                                    dVar2 = weakReference2.get();
                                                }
                                                if (dVar2 != null) {
                                                    dVar2.b(iVar2);
                                                }
                                                break;
                                            case 5:
                                                if (aVarA == null) {
                                                    bVar = bVar2;
                                                } else {
                                                    bVar = bVar2;
                                                }
                                                eVar3 = eVar2;
                                                break;
                                            case 6:
                                                Object obj10 = pair2.second;
                                                aVarA = new pu1.a("300", MessageService.MSG_DB_NOTIFY_DISMISS, obj10 != null ? obj10.toString() : "", true);
                                            default:
                                                eVar3 = eVar2;
                                                bVar = bVar2;
                                                break;
                                        }
                                        iVar2.k(bVar, eVar3, aVarA);
                                    }
                                } else {
                                    c0145b3 = c0145b3;
                                    i = i16;
                                    it2 = it;
                                    bVar = bVar6;
                                }
                                bVar6 = bVar;
                                c0145b3 = c0145b3;
                                i16 = i;
                                it = it2;
                                exc = null;
                            } else if (((Integer) pair.second).intValue() < 0) {
                                bVar6.k(i16, new pu1.a("400", "2", "response == null && divide < 0", true));
                            }
                        }
                    } else if (iu1.b.b(8)) {
                        iu1.b.a(8, "UploaderSession", bVar6.g + " doReceive, NO_POSITION, connection:" + dVar6.hashCode(), null);
                    }
                    break;
                case 5:
                    b bVar10 = this.b;
                    Object[] objArr6 = this.c;
                    bVar10.m((nu1.d) objArr6[0], ((Integer) objArr6[1]).intValue(), false);
                    break;
                case 6:
                    b bVar11 = this.b;
                    Object[] objArr7 = this.c;
                    bVar11.m((nu1.d) objArr7[0], ((Integer) objArr7[1]).intValue(), true);
                    break;
                case 7:
                    b bVar12 = this.b;
                    Object[] objArr8 = this.c;
                    qu1.a aVar3 = (qu1.a) objArr8[0];
                    e eVar6 = (e) objArr8[1];
                    nu1.d dVar7 = (nu1.d) objArr8[2];
                    boolean zRemove = bVar12.b.remove(eVar6);
                    boolean z = !zRemove;
                    boolean zD = dVar7.d();
                    if (iu1.b.b(4)) {
                        i8 = 8;
                        StringBuilder sb2 = new StringBuilder();
                        i9 = 2;
                        sb2.append(bVar12.g);
                        sb2.append(" onAvailable.session:");
                        sb2.append(aVar3.hashCode());
                        sb2.append(" request:");
                        sb2.append(eVar6.hashCode());
                        sb2.append(" noWaitingRequest:");
                        sb2.append(z);
                        sb2.append(" connection:");
                        sb2.append(dVar7.hashCode());
                        sb2.append(" needConnect:");
                        sb2.append(zD);
                        sb2.append(" target:");
                        sb2.append(eVar6.a());
                        iu1.b.a(4, "UploaderSession", sb2.toString(), null);
                    } else {
                        i8 = 8;
                        i9 = 2;
                    }
                    if (zRemove) {
                        dVar7.a(bVar12);
                        C0145b c0145b4 = new C0145b(eVar6, dVar7);
                        ArrayList<C0145b> arrayList5 = bVar12.c;
                        arrayList5.add(c0145b4);
                        if (!zD) {
                            i iVar6 = bVar12.a;
                            if (iVar6 != null) {
                                iVar6.p(bVar12, eVar6);
                            }
                            bVar12.j(arrayList5.size() - 1);
                        } else {
                            i iVar7 = bVar12.a;
                            if (iVar7 != null) {
                                boolean zB4 = iu1.b.b(i9);
                                int i17 = iVar7.a;
                                if (zB4) {
                                    StringBuilder sbA10 = androidx.recyclerview.widget.a.a(i17, " onConnectBegin, session:");
                                    sbA10.append(bVar12.hashCode());
                                    sbA10.append(" request:");
                                    sbA10.append(eVar6.hashCode());
                                    iu1.b.a(2, "UploaderAction", sbA10.toString(), null);
                                }
                                ju1.c cVar5 = iVar7.k;
                                if (cVar5 != null) {
                                    cVar5.n = System.currentTimeMillis();
                                    if (iu1.b.b(i8)) {
                                        StringBuilder sbA11 = androidx.recyclerview.widget.a.a(i17, " onConnectBegin statistics:");
                                        sbA11.append(iVar7.k.hashCode());
                                        sbA11.append(" connectedTimeMillisStart:");
                                        sbA11.append(iVar7.k.n);
                                        iu1.b.a(8, "UploaderAction", sbA11.toString(), null);
                                    }
                                }
                            }
                            dVar7.b();
                        }
                        break;
                    }
                    break;
                case 8:
                    b bVar13 = this.b;
                    nu1.d dVar8 = (nu1.d) this.c[0];
                    bVar13.d.remove(bVar13);
                    int i18 = b.i(dVar8, bVar13.c);
                    int i19 = bVar13.g;
                    if (i18 != -1) {
                        if (iu1.b.b(2)) {
                            StringBuilder sbA12 = androidx.recyclerview.widget.a.a(i19, " timeout, connection:");
                            sbA12.append(dVar8.hashCode());
                            iu1.b.a(2, "UploaderSession", sbA12.toString(), null);
                        }
                        bVar13.k(i18, new pu1.a(MessageService.MSG_DB_COMPLETE, "2", "data send or receive timeout", true));
                    } else if (iu1.b.b(8)) {
                        StringBuilder sbA13 = androidx.recyclerview.widget.a.a(i19, " timeout, NO_POSITION, connection:");
                        sbA13.append(dVar8.hashCode());
                        iu1.b.a(8, "UploaderSession", sbA13.toString(), null);
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: qu1.b$b, reason: collision with other inner class name */
    public static final class C0145b {
        public final e a;
        public final h b;
        public final nu1.d c;
        public boolean d;
        public boolean e;
        public int f;
        public int g;
        public int h;
        public int i;
        public ByteBuffer j;
        public HashMap k;
        public nu1.e l;
        public ByteBuffer m;

        public C0145b(@NonNull e eVar, @NonNull nu1.d dVar) {
            this.a = eVar;
            h hVarB = eVar.b();
            this.b = hVarB;
            this.c = dVar;
            HashMap map = hVarB.e;
            boolean z = true;
            this.d = map == null || map.size() == 0;
            byte[] bArr = hVarB.g;
            if (bArr != null && bArr.length != 0) {
                z = false;
            }
            this.e = z;
        }

        public final void a() {
            h hVar = this.b;
            HashMap map = hVar.e;
            boolean z = true;
            this.d = map == null || map.size() == 0;
            byte[] bArr = hVar.g;
            if (bArr != null && bArr.length != 0) {
                z = false;
            }
            this.e = z;
            this.g = 0;
            this.f = 0;
            this.h = 0;
            this.j = null;
            this.k = null;
        }
    }

    public b(iu1.c cVar, c cVar2, Looper looper) {
        this.h = cVar;
        this.e = cVar2;
        this.f = new Handler(looper);
    }

    public static int i(nu1.d dVar, ArrayList<C0145b> arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (arrayList.get(i2).c.equals(dVar)) {
                return i2;
            }
        }
        return -1;
    }

    public static int o(nu1.d dVar, ArrayList<a> arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (arrayList.get(i2).c[0].equals(dVar)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // qu1.a
    public final void a() {
        this.b.clear();
        this.c.clear();
        ArrayList<a> arrayList = this.d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            this.f.removeCallbacks(arrayList.remove(size));
        }
        ou1.b bVar = (ou1.b) this.e;
        ArrayList<ou1.b.a> arrayList2 = bVar.c;
        boolean z = false;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            if (arrayList2.get(size2).a.equals(this)) {
                arrayList2.remove(size2);
                z = true;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList<Pair<ou1.b.a, nu1.d>> arrayList4 = bVar.d;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            Pair<ou1.b.a, nu1.d> pair = arrayList4.get(size3);
            if (((ou1.b.a) pair.first).a.equals(this)) {
                arrayList4.remove(size3);
                arrayList3.add(bVar.b(((ou1.b.a) pair.first).b.a(), (nu1.d) pair.second, false));
                z = true;
            }
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            bVar.d((nu1.d) it.next());
        }
        if (iu1.b.b(2)) {
            iu1.b.a(2, "ConnectionRecycler", bVar.f + " unregister, session:" + hashCode() + " removed:" + z, null);
        }
        if (iu1.b.b(2)) {
            iu1.b.a(2, "UploaderSession", com.alibaba.fastjson.serializer.b.c(this.g, " release", new StringBuilder()), null);
        }
    }

    @Override // qu1.a
    public final void b(i iVar) {
        this.a = iVar;
    }

    @Override // nu1.b
    public final void c(ou1.d dVar) {
        this.f.post(new a(1, this, dVar));
    }

    @Override // nu1.b
    public final void d(nu1.d dVar, int i2) {
        this.f.post(new a(5, this, dVar, Integer.valueOf(i2)));
    }

    @Override // nu1.b
    public final void e(nu1.d dVar, nu1.e eVar) {
        this.f.post(new a(4, this, dVar, eVar));
    }

    @Override // nu1.b
    public final void f(nu1.d dVar, int i2) {
        this.f.postDelayed(new a(6, this, dVar, Integer.valueOf(i2)), this.h.b.enableFlowControl() ? 100L : 0L);
    }

    @Override // qu1.a
    public final void g(@NonNull e eVar, @NonNull e eVar2, boolean z) {
        ArrayList<e> arrayList = this.b;
        int iIndexOf = arrayList.indexOf(eVar);
        c cVar = this.e;
        int i2 = this.g;
        if (iIndexOf != -1) {
            arrayList.set(iIndexOf, eVar2);
            ou1.b bVar = (ou1.b) cVar;
            boolean zF = bVar.f(this, eVar, eVar2, this, z);
            if (!zF) {
                bVar.g(this, eVar, z);
                bVar.e(this, eVar2, this);
            }
            if (iu1.b.b(2)) {
                iu1.b.a(2, "UploaderSession", i2 + " replace:" + zF + " waiting request:" + eVar.hashCode(), null);
                return;
            }
            return;
        }
        ArrayList<C0145b> arrayList2 = this.c;
        int size = arrayList2.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (arrayList2.get(i3).a.equals(eVar)) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 == -1) {
            arrayList.add(eVar2);
            ou1.b bVar2 = (ou1.b) cVar;
            boolean zF2 = bVar2.f(this, eVar, eVar2, this, z);
            if (!zF2) {
                bVar2.g(this, eVar, z);
                bVar2.e(this, eVar2, this);
            }
            if (iu1.b.b(2)) {
                iu1.b.a(2, "UploaderSession", i2 + " replace:" + zF2 + " request:" + eVar.hashCode() + " newRequest:" + eVar2.hashCode(), null);
                return;
            }
            return;
        }
        C0145b c0145bRemove = arrayList2.remove(i3);
        arrayList.add(eVar2);
        ou1.b bVar3 = (ou1.b) cVar;
        boolean zF3 = bVar3.f(this, eVar, eVar2, this, z);
        if (!zF3) {
            bVar3.g(this, eVar, z);
            bVar3.e(this, eVar2, this);
        }
        nu1.d dVar = c0145bRemove.c;
        ArrayList<a> arrayList3 = this.d;
        int iO = o(dVar, arrayList3);
        if (iO != -1) {
            this.f.removeCallbacks(arrayList3.remove(iO));
        }
        if (iu1.b.b(2)) {
            iu1.b.a(2, "UploaderSession", i2 + " replace:" + zF3 + " sending request:" + eVar.hashCode() + " newRequest:" + eVar2.hashCode(), null);
        }
    }

    @Override // qu1.a
    public final void h(@NonNull e eVar) {
        this.b.add(eVar);
        ((ou1.b) this.e).e(this, eVar, this);
        if (iu1.b.b(2)) {
            iu1.b.a(2, "UploaderSession", this.g + " send, request:" + eVar.hashCode() + " register:true", null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x023c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0240  */
    /* JADX WARN: Code duplicated, block: B:130:0x0257  */
    /* JADX WARN: Code duplicated, block: B:133:0x0263  */
    /* JADX WARN: Code duplicated, block: B:136:0x026f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0284  */
    /* JADX WARN: Code duplicated, block: B:141:0x028d  */
    /* JADX WARN: Code duplicated, block: B:144:0x02af  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r11v8 */
    public final void j(int i2) throws Throwable {
        int length;
        pu1.a aVar;
        ByteBuffer byteBuffer;
        long j;
        long j2;
        ByteBuffer byteBufferAllocate;
        pu1.a aVar2;
        nu1.e eVar;
        boolean zB;
        nu1.d dVar;
        byte[] bArr;
        ByteBuffer byteBufferAllocate2;
        pu1.a aVar3;
        Throwable th;
        ?? r11;
        FileInputStream fileInputStream;
        pu1.a aVar4;
        StringBuilder sb;
        C0145b c0145b = this.c.get(i2);
        boolean z = c0145b.a.a().c;
        h hVar = c0145b.b;
        if (z) {
            length = 307200;
        } else {
            byte[] bArr2 = hVar.f;
            length = bArr2 != null ? bArr2.length : 0;
            if (hVar.a != null) {
                length = (int) (((long) length) + hVar.d);
            }
            byte[] bArr3 = hVar.g;
            if (bArr3 != null) {
                length += bArr3.length;
            }
            if (length <= 0) {
                length = 307200;
            }
        }
        ByteBuffer byteBufferAllocate3 = c0145b.m;
        if (byteBufferAllocate3 != null) {
            byteBufferAllocate3.clear();
        }
        byte[] bArr4 = hVar.f;
        if (bArr4 == null || c0145b.f >= bArr4.length) {
            aVar = null;
        } else {
            if (byteBufferAllocate3 == null) {
                try {
                    byteBufferAllocate3 = ByteBuffer.allocate(length);
                } catch (OutOfMemoryError unused) {
                    length >>= 1;
                    byteBufferAllocate3 = ByteBuffer.allocate(length);
                }
                c0145b.m = byteBufferAllocate3;
            }
            byte[] bArr5 = hVar.f;
            int iMin = Math.min(bArr5.length - c0145b.f, byteBufferAllocate3.remaining());
            if (iMin < 0) {
                aVar = new pu1.a("200", "1", "readFromBytes", false);
            } else {
                byteBufferAllocate3.put(bArr5, c0145b.f, iMin);
                c0145b.f += iMin;
                aVar = null;
            }
        }
        long j3 = hVar.c;
        long j4 = hVar.d;
        int i3 = this.g;
        if (aVar == null) {
            byteBuffer = byteBufferAllocate3;
            if (c0145b.g < j4) {
                if (byteBuffer == null) {
                    try {
                        byteBufferAllocate2 = ByteBuffer.allocate(length);
                    } catch (OutOfMemoryError unused2) {
                        byteBufferAllocate2 = ByteBuffer.allocate(length >> 1);
                    }
                    byteBufferAllocate = byteBufferAllocate2;
                    c0145b.m = byteBufferAllocate;
                } else {
                    byteBufferAllocate = byteBuffer;
                }
                byte[] bArr6 = hVar.h;
                if (bArr6 != null) {
                    j2 = j4;
                    long j5 = c0145b.g;
                    int i4 = (int) (j3 + j5);
                    j = j3;
                    int iMin2 = (int) Math.min(j2 - j5, byteBufferAllocate.remaining());
                    if (iMin2 < 0 || j2 > bArr6.length) {
                        aVar3 = new pu1.a("200", AgooConstants.ACK_BODY_NULL, "readFromBytes", false);
                        aVar2 = aVar3;
                    } else {
                        byteBufferAllocate.put(bArr6, i4, iMin2);
                        c0145b.g += iMin2;
                        if (iu1.b.b(4)) {
                            iu1.b.a(4, "UploaderSession", i3 + " readFromEntity, from copy:" + iMin2, null);
                        }
                        aVar2 = null;
                    }
                } else {
                    j = j3;
                    j2 = j4;
                    File file = hVar.a;
                    if (file == null || !file.exists()) {
                        aVar3 = new pu1.a("200", MessageService.MSG_DB_NOTIFY_DISMISS, "file == null || !file.exists()", false);
                    } else {
                        long jLastModified = file.lastModified();
                        long j6 = hVar.b;
                        try {
                            if (jLastModified != j6) {
                                if (iu1.b.b(8)) {
                                    iu1.b.a(8, "UploaderSession", i3 + " readFromEntity, file has been modified, origin:" + j6 + " current:" + jLastModified, null);
                                }
                                aVar3 = 0 == jLastModified ? new pu1.a("200", AgooConstants.ACK_REMOVE_PACKAGE, "file.lastModified()==0", false) : new pu1.a("200", "6", "file has been modified", false);
                            } else {
                                try {
                                    fileInputStream = new FileInputStream(file);
                                    try {
                                        int i5 = fileInputStream.getChannel().read(byteBufferAllocate, j + ((long) c0145b.g));
                                        if (i5 < 0) {
                                            aVar4 = new pu1.a("200", MessageService.MSG_DB_NOTIFY_DISMISS, "file read failed", false);
                                            try {
                                                fileInputStream.close();
                                            } catch (IOException e) {
                                                e = e;
                                                if (iu1.b.b(8)) {
                                                    sb = new StringBuilder();
                                                    sb.append(i3);
                                                    sb.append(" readFromEntity:");
                                                    iu1.b.a(8, "UploaderSession", sb.toString(), e);
                                                }
                                            }
                                            aVar2 = aVar4;
                                        } else {
                                            int i6 = (int) (((long) (c0145b.g + i5)) - j2);
                                            if (i6 > 0) {
                                                byteBufferAllocate.position(byteBufferAllocate.position() - i6);
                                                i5 -= i6;
                                            }
                                            if (i5 > 0) {
                                                c0145b.g += i5;
                                            }
                                            try {
                                                fileInputStream.close();
                                            } catch (IOException e2) {
                                                if (iu1.b.b(8)) {
                                                    iu1.b.a(8, "UploaderSession", i3 + " readFromEntity:", e2);
                                                }
                                            }
                                            aVar2 = null;
                                        }
                                    } catch (Exception e3) {
                                        e = e3;
                                        aVar4 = new pu1.a("200", MessageService.MSG_DB_NOTIFY_DISMISS, e.toString(), false);
                                        if (fileInputStream != null) {
                                            try {
                                                fileInputStream.close();
                                            } catch (IOException e4) {
                                                e = e4;
                                                if (iu1.b.b(8)) {
                                                    sb = new StringBuilder();
                                                    sb.append(i3);
                                                    sb.append(" readFromEntity:");
                                                    iu1.b.a(8, "UploaderSession", sb.toString(), e);
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    fileInputStream = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    r11 = 0;
                                    if (r11 == 0) {
                                        throw th;
                                    }
                                    try {
                                        r11.close();
                                        throw th;
                                    } catch (IOException e6) {
                                        if (!iu1.b.b(8)) {
                                            throw th;
                                        }
                                        iu1.b.a(8, "UploaderSession", i3 + " readFromEntity:", e6);
                                        throw th;
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r11 = jLastModified;
                        }
                    }
                    aVar2 = aVar3;
                }
            }
            if (aVar2 != null) {
                k(i2, aVar2);
                return;
            }
            c0145b.h = i.getAndIncrement();
            if (!c0145b.e && c0145b.g == j2) {
                bArr = hVar.g;
                if (byteBufferAllocate == null) {
                    byteBufferAllocate = ByteBuffer.allocate(bArr.length);
                }
                if (byteBufferAllocate.remaining() >= bArr.length) {
                    byteBufferAllocate.put(bArr, 0, bArr.length);
                    c0145b.e = true;
                }
            }
            eVar = c0145b.l;
            if (eVar == null) {
                eVar = new nu1.e();
                c0145b.l = eVar;
            }
            eVar.c = 0;
            eVar.d = 0;
            eVar.a = null;
            eVar.b = null;
            if (!c0145b.d) {
                eVar.a = hVar.e;
                c0145b.d = true;
            }
            if (byteBufferAllocate != null) {
                c0145b.i = byteBufferAllocate.position();
                eVar.b = byteBufferAllocate.array();
                eVar.c = byteBufferAllocate.arrayOffset();
                eVar.d = byteBufferAllocate.position();
            }
            zB = iu1.b.b(4);
            dVar = c0145b.c;
            if (zB) {
                StringBuilder sbA = androidx.recyclerview.widget.a.a(i3, " sendRequest, request:");
                sbA.append(c0145b.a.hashCode());
                sbA.append(" connection:");
                sbA.append(dVar.hashCode());
                sbA.append(" requestData:");
                sbA.append(eVar.toString());
                sbA.append(" currentSendSequence:");
                sbA.append(c0145b.h);
                sbA.append(" tailFinish:");
                sbA.append(c0145b.e);
                sbA.append(" headerFinish:");
                sbA.append(c0145b.d);
                sbA.append(" entitySizeSent:");
                sbA.append(c0145b.g);
                sbA.append(" bytesSizeSent:");
                sbA.append(c0145b.f);
                sbA.append(" offset:");
                sbA.append(j);
                sbA.append(" length:");
                sbA.append(j2);
                sbA.append(" requestData length:");
                sbA.append(eVar.d);
                iu1.b.a(4, "UploaderSession", sbA.toString(), null);
            }
            dVar.b(eVar, c0145b.h);
            p(dVar, c0145b.i);
        }
        byteBuffer = byteBufferAllocate3;
        j = j3;
        j2 = j4;
        byteBufferAllocate = byteBuffer;
        aVar2 = aVar;
        if (aVar2 != null) {
            k(i2, aVar2);
            return;
        }
        c0145b.h = i.getAndIncrement();
        if (!c0145b.e) {
            bArr = hVar.g;
            if (byteBufferAllocate == null) {
                byteBufferAllocate = ByteBuffer.allocate(bArr.length);
            }
            if (byteBufferAllocate.remaining() >= bArr.length) {
                byteBufferAllocate.put(bArr, 0, bArr.length);
                c0145b.e = true;
            }
        }
        eVar = c0145b.l;
        if (eVar == null) {
            eVar = new nu1.e();
            c0145b.l = eVar;
        }
        eVar.c = 0;
        eVar.d = 0;
        eVar.a = null;
        eVar.b = null;
        if (!c0145b.d) {
            eVar.a = hVar.e;
            c0145b.d = true;
        }
        if (byteBufferAllocate != null) {
            c0145b.i = byteBufferAllocate.position();
            eVar.b = byteBufferAllocate.array();
            eVar.c = byteBufferAllocate.arrayOffset();
            eVar.d = byteBufferAllocate.position();
        }
        zB = iu1.b.b(4);
        dVar = c0145b.c;
        if (zB) {
            StringBuilder sbA2 = androidx.recyclerview.widget.a.a(i3, " sendRequest, request:");
            sbA2.append(c0145b.a.hashCode());
            sbA2.append(" connection:");
            sbA2.append(dVar.hashCode());
            sbA2.append(" requestData:");
            sbA2.append(eVar.toString());
            sbA2.append(" currentSendSequence:");
            sbA2.append(c0145b.h);
            sbA2.append(" tailFinish:");
            sbA2.append(c0145b.e);
            sbA2.append(" headerFinish:");
            sbA2.append(c0145b.d);
            sbA2.append(" entitySizeSent:");
            sbA2.append(c0145b.g);
            sbA2.append(" bytesSizeSent:");
            sbA2.append(c0145b.f);
            sbA2.append(" offset:");
            sbA2.append(j);
            sbA2.append(" length:");
            sbA2.append(j2);
            sbA2.append(" requestData length:");
            sbA2.append(eVar.d);
            iu1.b.a(4, "UploaderSession", sbA2.toString(), null);
        }
        dVar.b(eVar, c0145b.h);
        p(dVar, c0145b.i);
    }

    public final void k(int i2, pu1.a aVar) {
        C0145b c0145bRemove = this.c.remove(i2);
        if (iu1.b.b(2)) {
            iu1.b.a(2, "UploaderSession", this.g + " notifyError, request:" + c0145bRemove.a.hashCode(), null);
        }
        i iVar = this.a;
        if (iVar != null) {
            e eVar = c0145bRemove.a;
            if (iu1.b.b(2)) {
                iu1.b.a(2, "AbstractUploaderAction", iVar.a + " onError, session:" + hashCode() + " request:" + eVar.hashCode() + " error:" + aVar.toString(), null);
            }
            if (iVar.d == 3) {
                if (iu1.b.b(8)) {
                    iu1.b.a(8, "AbstractUploaderAction", com.alibaba.fastjson.serializer.b.c(iVar.a, " onError, state is finish", new StringBuilder()), null);
                    return;
                }
                return;
            }
            if (MessageService.MSG_DB_COMPLETE.equals(aVar.a)) {
                boolean zA = com.alibaba.felin.motion.flyto.c.a(iVar.b);
                if (iu1.b.b(2)) {
                    iu1.b.a(2, "AbstractUploaderAction", iVar.a + " onError, connection error, isConnected:" + zA + " error:" + aVar.toString(), null);
                }
                if (!zA || "-1".equals(aVar.b)) {
                    iVar.e(this, aVar, 2);
                    return;
                }
            }
            iVar.k(this, eVar, aVar);
        }
    }

    public final void l(@NonNull e eVar) {
        boolean zRemove = this.b.remove(eVar);
        int i2 = this.g;
        if (zRemove) {
            if (iu1.b.b(2)) {
                StringBuilder sbA = androidx.recyclerview.widget.a.a(i2, " cancel, waiting request:");
                sbA.append(eVar.hashCode());
                iu1.b.a(2, "UploaderSession", sbA.toString(), null);
                return;
            }
            return;
        }
        ArrayList<C0145b> arrayList = this.c;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (arrayList.get(i3).a.equals(eVar)) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 == -1) {
            if (iu1.b.b(2)) {
                StringBuilder sbA2 = androidx.recyclerview.widget.a.a(i2, " cancel, no sending request:");
                sbA2.append(eVar.hashCode());
                iu1.b.a(2, "UploaderSession", sbA2.toString(), null);
                return;
            }
            return;
        }
        C0145b c0145bRemove = arrayList.remove(i3);
        boolean zG = ((ou1.b) this.e).g(this, eVar, true);
        nu1.d dVar = c0145bRemove.c;
        ArrayList<a> arrayList2 = this.d;
        int iO = o(dVar, arrayList2);
        if (iO != -1) {
            this.f.removeCallbacks(arrayList2.remove(iO));
        }
        if (iu1.b.b(2)) {
            StringBuilder sbA3 = androidx.recyclerview.widget.a.a(i2, " cancel, sendingList request");
            sbA3.append(eVar.hashCode());
            sbA3.append(" remove timeout:");
            sbA3.append(iO != -1);
            sbA3.append(" unregister:");
            sbA3.append(zG);
            iu1.b.a(2, "UploaderSession", sbA3.toString(), null);
        }
    }

    public final void m(nu1.d dVar, int i2, boolean z) throws Throwable {
        int i3 = i(dVar, this.c);
        Pair<Integer, Integer> pairRemove = null;
        if (i3 == -1) {
            if (iu1.b.b(8)) {
                iu1.b.a(8, "UploaderSession", this.g + " doSend, NO_POSITION, connection:" + dVar.hashCode(), null);
                return;
            }
            return;
        }
        C0145b c0145b = this.c.get(i3);
        h hVar = c0145b.b;
        byte[] bArr = hVar.f;
        boolean z2 = c0145b.e && c0145b.d && (bArr == null || c0145b.f == bArr.length) && (hVar.a == null || (((long) c0145b.g) > hVar.d ? 1 : (((long) c0145b.g) == hVar.d ? 0 : -1)) == 0);
        if (iu1.b.b(2)) {
            iu1.b.a(2, "UploaderSession", this.g + " doSend, begin:" + z + " connection:" + dVar.hashCode() + " sendSequence:" + i2 + " isFinished:" + z2, null);
        }
        if (z) {
            i iVar = this.a;
            if (iVar != null) {
                e eVar = c0145b.a;
                int i4 = c0145b.g;
                if (iu1.b.b(2)) {
                    iu1.b.a(2, "UploaderAction", iVar.a + " onUploading, session:" + hashCode() + " request:" + eVar.hashCode() + " fileSizeSent:" + i4 + ", sendOffset=" + iVar.f, null);
                }
                long j = ((long) i4) + eVar.b().c;
                iVar.f = j;
                ju1.c cVar = iVar.k;
                if (cVar != null) {
                    cVar.b = j;
                }
            }
        } else {
            if (!z2) {
                j(i3);
                return;
            }
            i iVar2 = this.a;
            if (iVar2 != null) {
                e eVar2 = c0145b.a;
                if (iu1.b.b(2)) {
                    iu1.b.a(2, "AbstractUploaderAction", iVar2.a + " onSend, session:" + hashCode() + " request:" + eVar2.hashCode(), null);
                }
                if (iVar2.d != 3) {
                    if (iu1.b.b(4)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(iVar2.a);
                        sb.append(" onActionDeliver, session:");
                        sb.append(hashCode());
                        sb.append(" request:");
                        sb.append(eVar2.hashCode());
                        sb.append(" currentRequest:");
                        e eVar3 = iVar2.i;
                        sb.append(eVar3 == null ? "null" : Integer.valueOf(eVar3.hashCode()));
                        iu1.b.a(4, "UploaderAction", sb.toString(), null);
                    }
                    if (iVar2.k != null) {
                        h hVarB = eVar2.b();
                        byte[] bArr2 = hVarB.f;
                        int length = bArr2 == null ? 0 : bArr2.length;
                        byte[] bArr3 = hVarB.g;
                        iVar2.k.b = hVarB.d + ((long) length) + ((long) (bArr3 == null ? 0 : bArr3.length));
                    }
                    if (iVar2.i == eVar2) {
                        iVar2.i = null;
                        ArrayList<Pair<Integer, Integer>> arrayList = iVar2.e;
                        if (arrayList.size() > 0) {
                            pairRemove = arrayList.remove(0);
                        }
                    }
                    if (pairRemove != null) {
                        iVar2.k(this, eVar2, iVar2.m(this, eVar2, pairRemove));
                    }
                } else if (iu1.b.b(8)) {
                    iu1.b.a(8, "AbstractUploaderAction", com.alibaba.fastjson.serializer.b.c(iVar2.a, " onSend, state is finish", new StringBuilder()), null);
                }
            }
        }
        p(c0145b.c, c0145b.i);
    }

    public final void n(b bVar, e eVar, nu1.d dVar) {
        this.f.post(new a(7, this, bVar, eVar, dVar));
    }

    public final void p(nu1.d dVar, int i2) {
        a aVar;
        ArrayList<a> arrayList = this.d;
        int iO = o(dVar, arrayList);
        Handler handler = this.f;
        if (iO == -1) {
            aVar = new a(8, this, dVar);
            arrayList.add(aVar);
        } else {
            aVar = arrayList.get(iO);
            handler.removeCallbacks(aVar);
        }
        handler.postDelayed(aVar, (i2 / 102400) + SyncConstants.SMART_HEARTBEAT_STEP);
    }

    public final void q(nu1.d dVar) {
        ArrayList<a> arrayList = this.d;
        int iO = o(dVar, arrayList);
        int i2 = this.g;
        if (iO == -1) {
            if (iu1.b.b(8)) {
                StringBuilder sbA = androidx.recyclerview.widget.a.a(i2, " clearTimeout, NO_POSITION, connection:");
                sbA.append(dVar.hashCode());
                iu1.b.a(8, "UploaderSession", sbA.toString(), null);
                return;
            }
            return;
        }
        this.f.removeCallbacks(arrayList.remove(iO));
        if (iu1.b.b(2)) {
            StringBuilder sbA2 = androidx.recyclerview.widget.a.a(i2, " clearTimeout, connection:");
            sbA2.append(dVar.hashCode());
            iu1.b.a(2, "UploaderSession", sbA2.toString(), null);
        }
    }

    @Override // nu1.b
    public final void a(nu1.d dVar, pu1.a aVar) {
        this.f.post(new a(3, this, dVar, aVar));
    }
}
