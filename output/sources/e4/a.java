package e4;

import androidx.core.os.l;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f51900a;

    public a() {
        this.f51900a = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0010  */
    public final Object a(int i12) throws b.a.a.b {
        Object obj;
        if (i12 >= 0) {
            ArrayList arrayList = this.f51900a;
            if (i12 >= arrayList.size()) {
                obj = null;
            } else {
                obj = arrayList.get(i12);
            }
        } else {
            obj = null;
        }
        if (obj != null) {
            return obj;
        }
        throw new b.a.a.b(l.c(i12, "JSONArray[", "] not found."));
    }

    public final String toString() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            ArrayList arrayList = this.f51900a;
            int size = arrayList.size();
            StringBuffer stringBuffer = new StringBuffer();
            for (int i12 = 0; i12 < size; i12++) {
                if (i12 > 0) {
                    stringBuffer.append(",");
                }
                stringBuffer.append(b.c(arrayList.get(i12)));
            }
            sb2.append(stringBuffer.toString());
            sb2.append(']');
            return sb2.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public a(c cVar) throws b.a.a.b {
        char c12;
        char cE;
        this();
        char cE2 = cVar.e();
        if (cE2 == '[') {
            c12 = ']';
        } else {
            if (cE2 != '(') {
                throw cVar.a("A JSONArray text must start with '['");
            }
            c12 = ')';
        }
        if (cVar.e() == ']') {
            return;
        }
        cVar.c();
        while (true) {
            if (cVar.e() == ',') {
                cVar.c();
                this.f51900a.add(null);
            } else {
                cVar.c();
                this.f51900a.add(cVar.f());
            }
            cE = cVar.e();
            if (cE != ')') {
                if (cE != ',' && cE != ';') {
                    if (cE == ']') {
                        break;
                    } else {
                        throw cVar.a("Expected a ',' or ']'");
                    }
                } else if (cVar.e() == ']') {
                    return;
                } else {
                    cVar.c();
                }
            } else {
                break;
            }
        }
        if (c12 == cE) {
            return;
        }
        throw cVar.a("Expected a '" + new Character(c12) + "'");
    }

    public a(Collection collection) {
        this.f51900a = new ArrayList(collection);
    }
}
