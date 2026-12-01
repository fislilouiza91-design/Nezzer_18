package com.taobao.message.kit.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MD5Util {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: me, reason: collision with root package name */
    private static MD5Util f48938me;
    private MessageDigest mHasher;
    private final ReentrantLock opLock = new ReentrantLock();
    private static char[] digits = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static Map<Character, Integer> rDigits = new HashMap(16);

    static {
        int i12 = 0;
        while (true) {
            char[] cArr = digits;
            if (i12 >= cArr.length) {
                f48938me = new MD5Util();
                return;
            } else {
                rDigits.put(Character.valueOf(cArr[i12]), Integer.valueOf(i12));
                i12++;
            }
        }
    }

    private MD5Util() {
        try {
            this.mHasher = MessageDigest.getInstance("md5");
        } catch (Exception e12) {
            throw new RuntimeException(e12);
        }
    }

    public static MD5Util getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-877975349") ? (MD5Util) iSurgeon.surgeon$dispatch("-877975349", new Object[0]) : f48938me;
    }

    public String bytes2string(byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1335505331")) {
            return (String) iSurgeon.surgeon$dispatch("1335505331", new Object[]{this, bArr});
        }
        char[] cArr = new char[bArr.length << 1];
        int i12 = 0;
        for (byte b12 : bArr) {
            int i13 = i12 + 1;
            char[] cArr2 = digits;
            cArr[i12] = cArr2[(b12 & 240) >>> 4];
            i12 += 2;
            cArr[i13] = cArr2[b12 & 15];
        }
        return new String(cArr);
    }

    public byte[] getMD5Bytes(byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-271785331") ? (byte[]) iSurgeon.surgeon$dispatch("-271785331", new Object[]{this, bArr}) : hash(bArr);
    }

    public String getMD5String(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1634776335") ? (String) iSurgeon.surgeon$dispatch("-1634776335", new Object[]{this, str}) : bytes2string(hash(str));
    }

    public byte[] hash(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2085370595")) {
            return (byte[]) iSurgeon.surgeon$dispatch("2085370595", new Object[]{this, str});
        }
        if (str == null) {
            return null;
        }
        this.opLock.lock();
        try {
            try {
                byte[] bArrDigest = this.mHasher.digest(str.getBytes("GBK"));
                if (bArrDigest == null || bArrDigest.length != 16) {
                    throw new IllegalArgumentException("md5 need");
                }
                this.opLock.unlock();
                return bArrDigest;
            } catch (UnsupportedEncodingException e12) {
                throw new RuntimeException("unsupported utf-8 encoding", e12);
            }
        } catch (Throwable th2) {
            this.opLock.unlock();
            throw th2;
        }
    }

    public byte[] string2bytes(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "428874911")) {
            return (byte[]) iSurgeon.surgeon$dispatch("428874911", new Object[]{this, str});
        }
        if (str == null) {
            throw new NullPointerException("input string is null!");
        }
        if (str.length() != 32) {
            throw new IllegalArgumentException("input string length is not 32!");
        }
        byte[] bArr = new byte[16];
        char[] charArray = str.toCharArray();
        for (int i12 = 0; i12 < 16; i12++) {
            int i13 = i12 * 2;
            bArr[i12] = (byte) (((rDigits.get(Character.valueOf(charArray[i13])).intValue() & 15) << 4) | (rDigits.get(Character.valueOf(charArray[i13 + 1])).intValue() & 15));
        }
        return bArr;
    }

    public String getMD5String(byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-123285612") ? (String) iSurgeon.surgeon$dispatch("-123285612", new Object[]{this, bArr}) : bytes2string(hash(bArr));
    }

    public byte[] hash(byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-177508474")) {
            return (byte[]) iSurgeon.surgeon$dispatch("-177508474", new Object[]{this, bArr});
        }
        if (bArr == null) {
            return null;
        }
        this.opLock.lock();
        try {
            byte[] bArrDigest = this.mHasher.digest(bArr);
            if (bArrDigest != null && bArrDigest.length == 16) {
                this.opLock.unlock();
                return bArrDigest;
            }
            throw new IllegalArgumentException("md5 need");
        } catch (Throwable th2) {
            this.opLock.unlock();
            throw th2;
        }
    }
}
