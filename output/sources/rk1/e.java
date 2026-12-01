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

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final rk1.a f67496e = new rk1.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f67497f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f67498g = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f67499h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f67500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f67501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rk1.a f67502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f67503d;

    public static final class a implements pk1.e<Date> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SimpleDateFormat f67504a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f67504a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        @Override // pk1.a
        public final void encode(@NonNull Object obj, @NonNull pk1.f fVar) throws IOException {
            fVar.a(f67504a.format((Date) obj));
        }
    }

    public e() {
        HashMap map = new HashMap();
        this.f67500a = map;
        HashMap map2 = new HashMap();
        this.f67501b = map2;
        this.f67502c = f67496e;
        this.f67503d = false;
        map2.put(String.class, f67497f);
        map.remove(String.class);
        map2.put(Boolean.class, f67498g);
        map.remove(Boolean.class);
        map2.put(Date.class, f67499h);
        map.remove(Date.class);
    }

    @Override // qk1.b
    @NonNull
    public final qk1.b a(@NonNull Class cls, @NonNull pk1.c cVar) {
        this.f67500a.put(cls, cVar);
        this.f67501b.remove(cls);
        return this;
    }
}
