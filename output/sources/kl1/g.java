package kl1;

import com.taobao.tao.util.OssImageUrlStrategy;
import com.ugc.aaf.base.util.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g extends j {
    @Override // com.ugc.aaf.base.util.j
    public final int g(char c12, StringBuilder sb2) {
        if (c12 == ' ') {
            sb2.append((char) 3);
            return 1;
        }
        if (c12 >= '0' && c12 <= '9') {
            sb2.append((char) (c12 - ','));
            return 1;
        }
        if (c12 >= 'a' && c12 <= 'z') {
            sb2.append((char) (c12 - 'S'));
            return 1;
        }
        if (c12 < ' ') {
            sb2.append((char) 0);
            sb2.append(c12);
            return 2;
        }
        if (c12 >= '!' && c12 <= '/') {
            sb2.append((char) 1);
            sb2.append((char) (c12 - '!'));
            return 2;
        }
        if (c12 >= ':' && c12 <= '@') {
            sb2.append((char) 1);
            sb2.append((char) (c12 - '+'));
            return 2;
        }
        if (c12 >= '[' && c12 <= '_') {
            sb2.append((char) 1);
            sb2.append((char) (c12 - 'E'));
            return 2;
        }
        if (c12 == '`') {
            sb2.append((char) 2);
            sb2.append((char) (c12 - '`'));
            return 2;
        }
        if (c12 >= 'A' && c12 <= 'Z') {
            sb2.append((char) 2);
            sb2.append((char) (c12 - OssImageUrlStrategy.FIRST_LEVEL_CONCAT));
            return 2;
        }
        if (c12 < '{' || c12 > 127) {
            sb2.append("\u0001\u001e");
            return g((char) (c12 - 128), sb2) + 2;
        }
        sb2.append((char) 2);
        sb2.append((char) (c12 - '`'));
        return 2;
    }

    @Override // com.ugc.aaf.base.util.j
    public final int h() {
        return 2;
    }
}
