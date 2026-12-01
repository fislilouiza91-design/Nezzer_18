package rk1;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements qk1.b<e> {
    public static final rk1.a e = new rk1.a();
    public static final b f = new b();
    public static final c g = new c();
    public static final a h = new a();
    public final HashMap a;
    public final HashMap b;
    public final rk1.a c;
    public boolean d;

    public static final class a implements pk1.e<Date> {
        public static final SimpleDateFormat a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        @Override // pk1.a
        public final void encode(@NonNull Object obj, @NonNull pk1.f fVar) throws IOException {
            fVar.a(a.format((Date) obj));
        }
    }

    public e() {
        HashMap map = new HashMap();
        this.a = map;
        HashMap map2 = new HashMap();
        this.b = map2;
        this.c = e;
        this.d = false;
        map2.put(String.class, f);
        map.remove(String.class);
        map2.put(Boolean.class, g);
        map.remove(Boolean.class);
        map2.put(Date.class, h);
        map.remove(Date.class);
    }

    @Override // qk1.b
    @NonNull
    public final qk1.b a(@NonNull Class cls, @NonNull pk1.c cVar) {
        this.a.put(cls, cVar);
        this.b.remove(cls);
        return this;
    }
}
