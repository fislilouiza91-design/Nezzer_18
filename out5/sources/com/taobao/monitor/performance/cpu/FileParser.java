package com.taobao.monitor.performance.cpu;

import java.nio.CharBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class FileParser {
    private final byte[] mBuffer;
    private final int mBufferSize;
    private char mChar;
    private char mPrev;
    private int mPosition = -1;
    private boolean mIsValid = true;
    private boolean mRewound = false;

    public FileParser(byte[] bArr, int i) {
        this.mBuffer = bArr;
        this.mBufferSize = i;
    }

    private void next() {
        int i = this.mPosition + 1;
        this.mPosition = i;
        this.mPrev = this.mChar;
        this.mChar = (char) this.mBuffer[i];
        this.mRewound = false;
    }

    private void rewind() {
        if (this.mRewound) {
            throw new RuntimeException("Can only rewind one step!");
        }
        this.mPosition--;
        this.mChar = this.mPrev;
        this.mRewound = true;
    }

    public boolean hasNext() {
        if (this.mIsValid) {
            int i = this.mPosition;
            int i2 = this.mBufferSize;
            if (i <= i2 - 1 && i < i2 - 1) {
                return true;
            }
        }
        return false;
    }

    public boolean hasReachedEOF() {
        return this.mBufferSize == -1;
    }

    public long readNumber() {
        long j = 1;
        long j2 = 0;
        boolean z = true;
        while (hasNext()) {
            next();
            char c = this.mChar;
            if (c >= '0' && c <= '9') {
                j2 = (j2 * 10) + ((long) (c - '0'));
            } else {
                if (!z) {
                    rewind();
                    break;
                }
                if (c != '-') {
                    throw new RuntimeException("Couldn't read number!");
                }
                j = -1;
            }
            z = false;
        }
        if (z) {
            throw new RuntimeException("Couldn't read number because the file ended!");
        }
        return j * j2;
    }

    public CharBuffer readToSymbol(char c, CharBuffer charBuffer) {
        charBuffer.clear();
        boolean z = true;
        while (hasNext()) {
            next();
            if (c == this.mChar) {
                if (!z) {
                    rewind();
                    break;
                }
                return charBuffer;
            }
            if (!charBuffer.hasRemaining()) {
                CharBuffer charBufferAllocate = CharBuffer.allocate(charBuffer.capacity() * 2);
                charBuffer.flip();
                charBufferAllocate.put(charBuffer);
                charBuffer = charBufferAllocate;
            }
            charBuffer.put(this.mChar);
            z = false;
        }
        if (z) {
            throw new RuntimeException("Couldn't read string because file ended!");
        }
        charBuffer.flip();
        return charBuffer;
    }

    public CharBuffer readWord(CharBuffer charBuffer) {
        charBuffer.clear();
        boolean z = true;
        while (hasNext()) {
            next();
            if (Character.isWhitespace(this.mChar)) {
                if (!z) {
                    rewind();
                    break;
                }
                throw new RuntimeException("Couldn't read string!");
            }
            if (!charBuffer.hasRemaining()) {
                CharBuffer charBufferAllocate = CharBuffer.allocate(charBuffer.capacity() * 2);
                charBuffer.flip();
                charBufferAllocate.put(charBuffer);
                charBuffer = charBufferAllocate;
            }
            charBuffer.put(this.mChar);
            z = false;
        }
        if (z) {
            throw new RuntimeException("Couldn't read string because file ended!");
        }
        charBuffer.flip();
        return charBuffer;
    }

    public FileParser reset() throws ParseException {
        if (this.mBuffer == null || this.mBufferSize <= 0) {
            throw new RuntimeException("can not parse null buffer.");
        }
        this.mIsValid = true;
        this.mPosition = -1;
        this.mChar = (char) 0;
        this.mPrev = (char) 0;
        this.mRewound = false;
        return this;
    }

    public void skipLeftBrace() {
        skipPast('(');
    }

    public void skipLine() {
        skipPast('\n');
    }

    public void skipPast(char c) {
        boolean z = false;
        while (hasNext()) {
            next();
            if (this.mChar == c) {
                z = true;
            } else if (z) {
                rewind();
                return;
            }
        }
    }

    public void skipRightBrace() {
        skipPast(')');
    }

    public void skipSpaces() {
        skipPast(' ');
    }
}
