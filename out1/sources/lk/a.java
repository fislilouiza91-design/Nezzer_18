package lk;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.google.android.datatransport.Priority;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.Set;
import nh1.s;
import th1.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements g0, n.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f14620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14621b;

    public /* synthetic */ a(Object obj, Object obj2) {
        this.f14620a = obj;
        this.f14621b = obj2;
    }

    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        n nVar = (n) this.f14620a;
        th1.e eVar = nVar.d;
        int iC = eVar.c();
        nh1.j jVar = (nh1.j) this.f14621b;
        ArrayList arrayListY = nVar.y(sQLiteDatabase, jVar, iC);
        for (Priority priority : Priority.values()) {
            if (priority != jVar.c) {
                int iC2 = eVar.c() - arrayListY.size();
                if (iC2 <= 0) {
                    break;
                }
                nh1.j.a aVarA = s.a();
                aVarA.b(jVar.b());
                if (priority == null) {
                    throw new NullPointerException("Null priority");
                }
                aVarA.c = priority;
                aVarA.b = jVar.c();
                arrayListY.addAll(nVar.y(sQLiteDatabase, aVarA.a(), iC2));
            }
        }
        HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i10 = 0; i10 < arrayListY.size(); i10++) {
            sb2.append(((th1.g) arrayListY.get(i10)).b());
            if (i10 < arrayListY.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        Cursor cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", WVPluginManager.KEY_NAME, "value"}, sb2.toString(), null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                long j10 = cursorQuery.getLong(0);
                Set hashSet = (Set) map.get(Long.valueOf(j10));
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(Long.valueOf(j10), hashSet);
                }
                hashSet.add(new n.b(cursorQuery.getString(1), cursorQuery.getString(2)));
            } catch (Throwable th2) {
                cursorQuery.close();
                throw th2;
            }
        }
        cursorQuery.close();
        ListIterator listIterator = arrayListY.listIterator();
        while (listIterator.hasNext()) {
            th1.g gVar = (th1.g) listIterator.next();
            if (map.containsKey(Long.valueOf(gVar.b()))) {
                nh1.h.a aVarI = gVar.a().i();
                for (n.b bVar : (Set) map.get(Long.valueOf(gVar.b()))) {
                    aVarI.a(bVar.a, bVar.b);
                }
                listIterator.set(new th1.b(gVar.b(), gVar.c(), aVarI.b()));
            }
        }
        return arrayListY;
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return com.alibaba.global.payment.ui.edge.a.a((j) this.f14620a, (j) this.f14621b, view, windowInsetsCompat);
    }
}
