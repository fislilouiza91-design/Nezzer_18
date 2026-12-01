package nz1;

import org.greenrobot.greendao.DaoException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d<T> extends nz1.a<T> {

    public static final class a<T2> extends b<T2, d<T2>> {
        @Override // nz1.b
        public final nz1.a a() {
            return new d(this.b, this.a, (String[]) this.c.clone());
        }
    }

    public d() {
        throw null;
    }

    public final void a() {
        if (Thread.currentThread() != this.e) {
            throw new DaoException("Method may be called only in owner thread, use forCurrentThread to get an instance for this thread");
        }
        org.greenrobot.greendao.a<T, ?> aVar = this.a;
        kz1.a database = aVar.getDatabase();
        boolean zM = database.m();
        String[] strArr = this.d;
        String str = this.c;
        if (zM) {
            aVar.getDatabase().l(str, strArr);
            return;
        }
        database.a();
        try {
            aVar.getDatabase().l(str, strArr);
            database.e();
        } finally {
            database.g();
        }
    }
}
