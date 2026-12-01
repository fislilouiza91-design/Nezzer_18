package u1;

import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f70204a = new e(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f70205b = new e(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f70206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f70207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f70208e;

    public static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f70209a = new a();

        @Override // u1.j.c
        public final int a(int i12, CharSequence charSequence) {
            int i13 = 0;
            boolean z12 = false;
            while (true) {
                char c12 = 2;
                if (i13 >= i12) {
                    return z12 ? 1 : 2;
                }
                byte directionality = Character.getDirectionality(charSequence.charAt(i13));
                e eVar = j.f70204a;
                if (directionality == 0) {
                    c12 = 1;
                } else if (directionality == 1 || directionality == 2) {
                    c12 = 0;
                }
                if (c12 == 0) {
                    return 0;
                }
                if (c12 == 1) {
                    z12 = true;
                }
                i13++;
            }
        }
    }

    public static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f70210a = new b();

        /* JADX WARN: Code duplicated, block: B:11:0x001e  */
        /* JADX WARN: Code duplicated, block: B:12:0x0020  */
        @Override // u1.j.c
        public final int a(int i12, CharSequence charSequence) {
            int i13 = 2;
            for (int i14 = 0; i14 < i12 && i13 == 2; i14++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i14));
                e eVar = j.f70204a;
                if (directionality == 0) {
                    i13 = 1;
                } else if (directionality != 1 && directionality != 2) {
                    switch (directionality) {
                        case 14:
                        case 15:
                            i13 = 1;
                            break;
                        case 16:
                        case 17:
                            i13 = 0;
                            break;
                        default:
                            i13 = 2;
                            break;
                    }
                } else {
                    i13 = 0;
                }
            }
            return i13;
        }
    }

    public interface c {
        int a(int i12, CharSequence charSequence);
    }

    public static abstract class d implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f70211a;

        public d(c cVar) {
            this.f70211a = cVar;
        }

        public abstract boolean a();

        public final boolean b(int i12, CharSequence charSequence) {
            if (charSequence == null || i12 < 0 || charSequence.length() - i12 < 0) {
                throw new IllegalArgumentException();
            }
            c cVar = this.f70211a;
            if (cVar == null) {
                return a();
            }
            int iA = cVar.a(i12, charSequence);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return a();
            }
            return false;
        }
    }

    public static class e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f70212b;

        public e(c cVar, boolean z12) {
            super(cVar);
            this.f70212b = z12;
        }

        @Override // u1.j.d
        public final boolean a() {
            return this.f70212b;
        }
    }

    public static class f extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f70213b = new f(null);

        @Override // u1.j.d
        public final boolean a() {
            Locale locale = Locale.getDefault();
            int i12 = k.f70214a;
            return k.a.a(locale) == 1;
        }
    }

    static {
        b bVar = b.f70210a;
        f70206c = new e(bVar, false);
        f70207d = new e(bVar, true);
        f70208e = new e(a.f70209a, false);
    }
}
