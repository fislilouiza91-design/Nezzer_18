package uk1;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import com.google.firebase.iid.FirebaseInstanceId;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class b implements xi1.a {
    public final FirebaseInstanceId a;
    public final String b;
    public final String c;

    public b(FirebaseInstanceId firebaseInstanceId, String str, String str2) {
        this.a = firebaseInstanceId;
        this.b = str;
        this.c = str2;
    }

    @Override // xi1.a
    public final Object a(xi1.g gVar) {
        final FirebaseInstanceId firebaseInstanceId = this.a;
        final String str = this.b;
        final String str2 = this.c;
        final String strF = firebaseInstanceId.f();
        final com.google.firebase.iid.a.C0039a c0039aI = firebaseInstanceId.i(str, str2);
        if (!firebaseInstanceId.m(c0039aI)) {
            return xi1.j.e(new j(c0039aI.a));
        }
        final p pVar = firebaseInstanceId.e;
        synchronized (pVar) {
            final Pair pair = new Pair(str, str2);
            xi1.g gVar2 = (xi1.g) pVar.b.get(pair);
            if (gVar2 != null) {
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    new StringBuilder(String.valueOf(pair).length() + 29);
                }
                return gVar2;
            }
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                new StringBuilder(String.valueOf(pair).length() + 24);
            }
            h hVar = firebaseInstanceId.d;
            hVar.getClass();
            xi1.g gVarI = hVar.a(strF, str, str2, new Bundle()).h(a.a, new g(hVar)).p(firebaseInstanceId.a, new xi1.f(firebaseInstanceId, str, str2, strF) { // from class: uk1.d
                public final FirebaseInstanceId a;
                public final String b;
                public final String c;

                {
                    this.a = firebaseInstanceId;
                    this.b = str;
                    this.c = str2;
                }

                @Override // xi1.f
                public final xi1.g a(Object obj) {
                    String string;
                    FirebaseInstanceId firebaseInstanceId2 = this.a;
                    String str3 = this.b;
                    String str4 = this.c;
                    String str5 = (String) obj;
                    com.google.firebase.iid.a aVar = FirebaseInstanceId.j;
                    String strG = firebaseInstanceId2.g();
                    String strA = firebaseInstanceId2.c.a();
                    synchronized (aVar) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        int i = com.google.firebase.iid.a.C0039a.e;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("token", str5);
                            jSONObject.put("appVersion", strA);
                            jSONObject.put("timestamp", jCurrentTimeMillis);
                            string = jSONObject.toString();
                        } catch (JSONException e) {
                            new StringBuilder(String.valueOf(e).length() + 24);
                            string = null;
                        }
                        if (string != null) {
                            SharedPreferences.Editor editorEdit = aVar.a.edit();
                            editorEdit.putString(com.google.firebase.iid.a.b(strG, str3, str4), string);
                            editorEdit.commit();
                        }
                    }
                    return xi1.j.e(new j(str5));
                }
            }).f(e.a, new xi1.e(firebaseInstanceId, c0039aI) { // from class: uk1.f
                public final FirebaseInstanceId a;
                public final com.google.firebase.iid.a.C0039a b;

                {
                    this.a = firebaseInstanceId;
                    this.b = c0039aI;
                }

                @Override // xi1.e
                public final void onSuccess(Object obj) {
                    FirebaseInstanceId firebaseInstanceId2 = this.a;
                    firebaseInstanceId2.getClass();
                    String strA = ((i) obj).a();
                    com.google.firebase.iid.a.C0039a c0039a = this.b;
                    if (c0039a == null || !strA.equals(c0039a.a)) {
                        Iterator it = firebaseInstanceId2.h.iterator();
                        while (it.hasNext()) {
                            ((vk1.a.InterfaceC0137a) it.next()).a(strA);
                        }
                    }
                }
            }).i(pVar.a, new xi1.a(pVar, pair) { // from class: uk1.o
                public final p a;
                public final Pair b;

                {
                    this.a = pVar;
                    this.b = pair;
                }

                @Override // xi1.a
                public final Object a(xi1.g gVar3) {
                    p pVar2 = this.a;
                    Pair pair2 = this.b;
                    synchronized (pVar2) {
                        pVar2.b.remove(pair2);
                    }
                    return gVar3;
                }
            });
            pVar.b.put(pair, gVarI);
            return gVarI;
        }
    }
}
